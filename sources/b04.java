// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class b04 extends ch9 {
    public static final /* synthetic */ int r3 = 0;
    public t37 i3;
    public boolean j3;
    public float k3;
    public float l3;
    public boolean m3;
    public final SparseArray n3;
    public final ArrayList o3;
    public final wq p3;
    public final PorterDuffColorFilter q3;

    public b04(Context context) {
        super(context, null);
        this.m3 = false;
        this.n3 = new SparseArray();
        this.o3 = new ArrayList();
        this.p3 = new wq(this, (byte) 4);
        this.q3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void I1(int i, int i2) {
        if (this.i3 == null || !(getLayoutManager() instanceof pd5)) {
            return;
        }
        pd5 pd5Var = (pd5) getLayoutManager();
        View m = pd5Var.m(i);
        int K0 = pd5Var.K0();
        if ((m == null && Math.abs(i - K0) > pd5Var.J * 9.0f) || !apa.c()) {
            this.i3.b = pd5Var.K0() < i ? 0 : 1;
            this.i3.d(i, i2, false, false);
        } else {
            zz3 zz3Var = new zz3((byte) 0, getContext(), this);
            zz3Var.a = i;
            zz3Var.p = i2;
            pd5Var.v0(zz3Var);
        }
    }

    @Override // ch9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        int i;
        wq wqVar;
        ArrayList arrayList2;
        cn cnVar;
        if (getVisibility() != 0) {
            return;
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        float f = 0.0f;
        canvas.clipRect(0.0f, this.k3, getWidth(), this.l3);
        if (!this.j3) {
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        Rect rect = this.I1;
        if (!rect.isEmpty()) {
            this.F1.setBounds(rect);
            canvas.save();
            pv2 pv2Var = this.q2;
            if (pv2Var != null) {
                pv2Var.accept(canvas);
            }
            this.F1.draw(canvas);
            canvas.restore();
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            sparseArray = this.n3;
            int size = sparseArray.size();
            arrayList = this.o3;
            if (i3 >= size) {
                break;
            }
            ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i3);
            arrayList3.clear();
            arrayList.add(arrayList3);
            i3++;
        }
        sparseArray.clear();
        int i4 = 0;
        while (true) {
            i = 1;
            if (i4 >= getChildCount()) {
                break;
            }
            View childAt = getChildAt(i4);
            if (childAt instanceof a04) {
                a04 a04Var = (a04) childAt;
                if (a04Var.getY() < this.l3 && a04Var.getY() + a04Var.getHeight() > this.k3) {
                    int y = this.m3 ? (int) a04Var.getY() : a04Var.getTop();
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(y);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) sh4.n(1, arrayList) : new ArrayList();
                        sparseArray.put(y, arrayList4);
                    }
                    arrayList4.add(a04Var);
                }
            }
            i4++;
        }
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getWidth(), getHeight() - getPaddingBottom());
        int i5 = 0;
        while (true) {
            int size2 = sparseArray.size();
            wqVar = this.p3;
            if (i5 >= size2) {
                break;
            }
            ArrayList arrayList5 = (ArrayList) sparseArray.valueAt(i5);
            a04 a04Var2 = (a04) arrayList5.get(i2);
            wqVar.c = arrayList5;
            canvas.save();
            canvas.translate(a04Var2.getLeft(), a04Var2.getY());
            wqVar.b = a04Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (a04Var2.getLeft() << i);
            int measuredHeight = a04Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                float alpha = getAlpha();
                PorterDuffColorFilter porterDuffColorFilter = ((b04) wqVar.d).q3;
                if (((ArrayList) wqVar.c) != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i6 = i2;
                    while (true) {
                        int size3 = ((ArrayList) wqVar.c).size();
                        arrayList2 = (ArrayList) wqVar.c;
                        if (i6 >= size3) {
                            break;
                        }
                        a04 a04Var3 = (a04) arrayList2.get(i6);
                        a04Var3.getClass();
                        cn cnVar2 = a04Var3.d;
                        ImageReceiver imageReceiver = cnVar2 != null ? cnVar2.k : a04Var3.f;
                        if (imageReceiver != null) {
                            imageReceiver.setAlpha(a04Var3.getAlpha());
                            cn cnVar3 = a04Var3.d;
                            if (cnVar3 != null) {
                                cnVar3.setColorFilter(porterDuffColorFilter);
                            }
                            a04Var3.n = imageReceiver;
                            if (imageReceiver.x() != null) {
                                a04Var3.n.x().R(currentTimeMillis);
                            }
                            if (a04Var3.n.l() != null) {
                                a04Var3.n.l().D(currentTimeMillis);
                            }
                        }
                        i6++;
                    }
                    if (arrayList2 != null) {
                        canvas.save();
                        canvas.translate(-wqVar.b, f);
                        int i7 = 0;
                        while (i7 < ((ArrayList) wqVar.c).size()) {
                            a04 a04Var4 = (a04) ((ArrayList) wqVar.c).get(i7);
                            a04Var4.getClass();
                            float scale = a04Var4.getScale();
                            float alpha2 = a04Var4.getAlpha() * alpha;
                            Rect rect2 = nm.Q;
                            int i8 = i7;
                            rect2.set(a04Var4.getPaddingLeft() + ((int) a04Var4.getX()), a04Var4.getPaddingTop(), (a04Var4.getWidth() + ((int) a04Var4.getX())) - a04Var4.getPaddingRight(), a04Var4.getHeight() - a04Var4.getPaddingBottom());
                            cn cnVar4 = a04Var4.d;
                            if (cnVar4 != null) {
                                cnVar4.setBounds(rect2);
                            }
                            ImageReceiver imageReceiver2 = a04Var4.f;
                            if (imageReceiver2 != null) {
                                imageReceiver2.h0(rect2);
                            }
                            if (porterDuffColorFilter != null && (cnVar = a04Var4.d) != null) {
                                cnVar.setColorFilter(porterDuffColorFilter);
                            }
                            if (scale != 1.0f) {
                                canvas.save();
                                canvas.scale(scale, scale, rect2.centerX(), rect2.centerY());
                                wq.j(canvas, cnVar4, a04Var4, alpha2);
                                canvas.restore();
                            } else {
                                wq.j(canvas, cnVar4, a04Var4, alpha2);
                            }
                            i7 = i8 + 1;
                        }
                        canvas.restore();
                    }
                }
            }
            canvas.restore();
            i5++;
            i2 = 0;
            f = 0.0f;
            i = 1;
        }
        wqVar.c = null;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt2 = getChildAt(i9);
            if (childAt2 != null && !(childAt2 instanceof a04) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
                canvas.save();
                canvas.translate((int) childAt2.getX(), (int) childAt2.getY());
                childAt2.draw(canvas);
                canvas.restore();
            }
        }
        canvas.restore();
        canvas.restoreToCount(saveCount);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public final void setLayoutManager(nh9 nh9Var) {
        super.setLayoutManager(nh9Var);
        this.i3 = null;
        if (nh9Var instanceof xb6) {
            t37 t37Var = new t37(this, (xb6) nh9Var);
            this.i3 = t37Var;
            t37Var.i = new yz3(this, (byte) 0);
            t37Var.h = new uu3(this, (byte) 4);
        }
    }
}
