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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class a04 extends kf9 {
    public static final /* synthetic */ int r3 = 0;
    public m27 i3;
    public boolean j3;
    public float k3;
    public float l3;
    public boolean m3;
    public final SparseArray n3;
    public final ArrayList o3;
    public final wq p3;
    public final PorterDuffColorFilter q3;

    public a04(Context context) {
        super(context, null);
        this.m3 = false;
        this.n3 = new SparseArray();
        this.o3 = new ArrayList();
        this.p3 = new wq(this, (byte) 4);
        this.q3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void I1(int i, int i2) {
        if (this.i3 == null || !(getLayoutManager() instanceof nd5)) {
            return;
        }
        nd5 nd5Var = (nd5) getLayoutManager();
        View m = nd5Var.m(i);
        int K0 = nd5Var.K0();
        if ((m == null && Math.abs(i - K0) > nd5Var.J * 9.0f) || !fna.c()) {
            this.i3.b = nd5Var.K0() < i ? 0 : 1;
            this.i3.d(i, i2, false, false);
        } else {
            yz3 yz3Var = new yz3((byte) 0, getContext(), this);
            yz3Var.a = i;
            yz3Var.p = i2;
            nd5Var.v0(yz3Var);
        }
    }

    @Override // kf9, android.view.ViewGroup, android.view.View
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
            ov2 ov2Var = this.q2;
            if (ov2Var != null) {
                ov2Var.accept(canvas);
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
            if (childAt instanceof zz3) {
                zz3 zz3Var = (zz3) childAt;
                if (zz3Var.getY() < this.l3 && zz3Var.getY() + zz3Var.getHeight() > this.k3) {
                    int y = this.m3 ? (int) zz3Var.getY() : zz3Var.getTop();
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(y);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) rh4.n(1, arrayList) : new ArrayList();
                        sparseArray.put(y, arrayList4);
                    }
                    arrayList4.add(zz3Var);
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
            zz3 zz3Var2 = (zz3) arrayList5.get(i2);
            wqVar.c = arrayList5;
            canvas.save();
            canvas.translate(zz3Var2.getLeft(), zz3Var2.getY());
            wqVar.b = zz3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (zz3Var2.getLeft() << i);
            int measuredHeight = zz3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                float alpha = getAlpha();
                PorterDuffColorFilter porterDuffColorFilter = ((a04) wqVar.d).q3;
                if (((ArrayList) wqVar.c) != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i6 = i2;
                    while (true) {
                        int size3 = ((ArrayList) wqVar.c).size();
                        arrayList2 = (ArrayList) wqVar.c;
                        if (i6 >= size3) {
                            break;
                        }
                        zz3 zz3Var3 = (zz3) arrayList2.get(i6);
                        zz3Var3.getClass();
                        cn cnVar2 = zz3Var3.d;
                        ImageReceiver imageReceiver = cnVar2 != null ? cnVar2.k : zz3Var3.f;
                        if (imageReceiver != null) {
                            imageReceiver.setAlpha(zz3Var3.getAlpha());
                            cn cnVar3 = zz3Var3.d;
                            if (cnVar3 != null) {
                                cnVar3.setColorFilter(porterDuffColorFilter);
                            }
                            zz3Var3.n = imageReceiver;
                            if (imageReceiver.x() != null) {
                                zz3Var3.n.x().R(currentTimeMillis);
                            }
                            if (zz3Var3.n.l() != null) {
                                zz3Var3.n.l().D(currentTimeMillis);
                            }
                        }
                        i6++;
                    }
                    if (arrayList2 != null) {
                        canvas.save();
                        canvas.translate(-wqVar.b, f);
                        int i7 = 0;
                        while (i7 < ((ArrayList) wqVar.c).size()) {
                            zz3 zz3Var4 = (zz3) ((ArrayList) wqVar.c).get(i7);
                            zz3Var4.getClass();
                            float scale = zz3Var4.getScale();
                            float alpha2 = zz3Var4.getAlpha() * alpha;
                            Rect rect2 = nm.Q;
                            int i8 = i7;
                            rect2.set(zz3Var4.getPaddingLeft() + ((int) zz3Var4.getX()), zz3Var4.getPaddingTop(), (zz3Var4.getWidth() + ((int) zz3Var4.getX())) - zz3Var4.getPaddingRight(), zz3Var4.getHeight() - zz3Var4.getPaddingBottom());
                            cn cnVar4 = zz3Var4.d;
                            if (cnVar4 != null) {
                                cnVar4.setBounds(rect2);
                            }
                            ImageReceiver imageReceiver2 = zz3Var4.f;
                            if (imageReceiver2 != null) {
                                imageReceiver2.h0(rect2);
                            }
                            if (porterDuffColorFilter != null && (cnVar = zz3Var4.d) != null) {
                                cnVar.setColorFilter(porterDuffColorFilter);
                            }
                            if (scale != 1.0f) {
                                canvas.save();
                                canvas.scale(scale, scale, rect2.centerX(), rect2.centerY());
                                wq.j(canvas, cnVar4, zz3Var4, alpha2);
                                canvas.restore();
                            } else {
                                wq.j(canvas, cnVar4, zz3Var4, alpha2);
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
            if (childAt2 != null && !(childAt2 instanceof zz3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(vf9 vf9Var) {
        super.setLayoutManager(vf9Var);
        this.i3 = null;
        if (vf9Var instanceof tb6) {
            m27 m27Var = new m27(this, (tb6) vf9Var);
            this.i3 = m27Var;
            m27Var.i = new xz3(this, (byte) 0);
            m27Var.h = new tu3(this, (byte) 4);
        }
    }
}
