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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ky3 extends rb9 {
    public static final /* synthetic */ int r3 = 0;
    public vz6 i3;
    public boolean j3;
    public float k3;
    public float l3;
    public boolean m3;
    public final SparseArray n3;
    public final ArrayList o3;
    public final yq p3;
    public final PorterDuffColorFilter q3;

    public ky3(Context context) {
        super(context, null);
        this.m3 = false;
        this.n3 = new SparseArray();
        this.o3 = new ArrayList();
        this.p3 = new yq((rb9) this, (byte) 4);
        this.q3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void I1(int i, int i2) {
        if (this.i3 == null || !(getLayoutManager() instanceof va5)) {
            return;
        }
        va5 va5Var = (va5) getLayoutManager();
        View m = va5Var.m(i);
        int K0 = va5Var.K0();
        if ((m == null && Math.abs(i - K0) > va5Var.J * 9.0f) || !oia.c()) {
            this.i3.b = va5Var.K0() < i ? 0 : 1;
            this.i3.d(i, i2, false, false);
        } else {
            iy3 iy3Var = new iy3((byte) 0, getContext(), this);
            iy3Var.a = i;
            iy3Var.p = i2;
            va5Var.v0(iy3Var);
        }
    }

    @Override // rb9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        int i;
        yq yqVar;
        ArrayList arrayList2;
        en enVar;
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
            au2 au2Var = this.q2;
            if (au2Var != null) {
                au2Var.accept(canvas);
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
            if (childAt instanceof jy3) {
                jy3 jy3Var = (jy3) childAt;
                if (jy3Var.getY() < this.l3 && jy3Var.getY() + jy3Var.getHeight() > this.k3) {
                    int y = this.m3 ? (int) jy3Var.getY() : jy3Var.getTop();
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(y);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) of4.o(1, arrayList) : new ArrayList();
                        sparseArray.put(y, arrayList4);
                    }
                    arrayList4.add(jy3Var);
                }
            }
            i4++;
        }
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getWidth(), getHeight() - getPaddingBottom());
        int i5 = 0;
        while (true) {
            int size2 = sparseArray.size();
            yqVar = this.p3;
            if (i5 >= size2) {
                break;
            }
            ArrayList arrayList5 = (ArrayList) sparseArray.valueAt(i5);
            jy3 jy3Var2 = (jy3) arrayList5.get(i2);
            yqVar.c = arrayList5;
            canvas.save();
            canvas.translate(jy3Var2.getLeft(), jy3Var2.getY());
            yqVar.b = jy3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (jy3Var2.getLeft() << i);
            int measuredHeight = jy3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                float alpha = getAlpha();
                PorterDuffColorFilter porterDuffColorFilter = ((ky3) yqVar.d).q3;
                if (((ArrayList) yqVar.c) != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i6 = i2;
                    while (true) {
                        int size3 = ((ArrayList) yqVar.c).size();
                        arrayList2 = (ArrayList) yqVar.c;
                        if (i6 >= size3) {
                            break;
                        }
                        jy3 jy3Var3 = (jy3) arrayList2.get(i6);
                        jy3Var3.getClass();
                        en enVar2 = jy3Var3.d;
                        ImageReceiver imageReceiver = enVar2 != null ? enVar2.k : jy3Var3.f;
                        if (imageReceiver != null) {
                            imageReceiver.setAlpha(jy3Var3.getAlpha());
                            en enVar3 = jy3Var3.d;
                            if (enVar3 != null) {
                                enVar3.setColorFilter(porterDuffColorFilter);
                            }
                            jy3Var3.n = imageReceiver;
                            if (imageReceiver.x() != null) {
                                jy3Var3.n.x().R(currentTimeMillis);
                            }
                            if (jy3Var3.n.l() != null) {
                                jy3Var3.n.l().D(currentTimeMillis);
                            }
                        }
                        i6++;
                    }
                    if (arrayList2 != null) {
                        canvas.save();
                        canvas.translate(-yqVar.b, f);
                        int i7 = 0;
                        while (i7 < ((ArrayList) yqVar.c).size()) {
                            jy3 jy3Var4 = (jy3) ((ArrayList) yqVar.c).get(i7);
                            jy3Var4.getClass();
                            float scale = jy3Var4.getScale();
                            float alpha2 = jy3Var4.getAlpha() * alpha;
                            Rect rect2 = pm.Q;
                            int i8 = i7;
                            rect2.set(jy3Var4.getPaddingLeft() + ((int) jy3Var4.getX()), jy3Var4.getPaddingTop(), (jy3Var4.getWidth() + ((int) jy3Var4.getX())) - jy3Var4.getPaddingRight(), jy3Var4.getHeight() - jy3Var4.getPaddingBottom());
                            en enVar4 = jy3Var4.d;
                            if (enVar4 != null) {
                                enVar4.setBounds(rect2);
                            }
                            ImageReceiver imageReceiver2 = jy3Var4.f;
                            if (imageReceiver2 != null) {
                                imageReceiver2.h0(rect2);
                            }
                            if (porterDuffColorFilter != null && (enVar = jy3Var4.d) != null) {
                                enVar.setColorFilter(porterDuffColorFilter);
                            }
                            if (scale != 1.0f) {
                                canvas.save();
                                canvas.scale(scale, scale, rect2.centerX(), rect2.centerY());
                                yq.k(canvas, enVar4, jy3Var4, alpha2);
                                canvas.restore();
                            } else {
                                yq.k(canvas, enVar4, jy3Var4, alpha2);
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
        yqVar.c = null;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt2 = getChildAt(i9);
            if (childAt2 != null && !(childAt2 instanceof jy3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(cc9 cc9Var) {
        super.setLayoutManager(cc9Var);
        this.i3 = null;
        if (cc9Var instanceof l86) {
            vz6 vz6Var = new vz6(this, (l86) cc9Var);
            this.i3 = vz6Var;
            vz6Var.i = new hy3(this, (byte) 0);
            vz6Var.h = new et3(this, (byte) 4);
        }
    }
}
