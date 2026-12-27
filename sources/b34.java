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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b34 extends pn9 {
    public static final /* synthetic */ int r3 = 0;
    public v87 i3;
    public boolean j3;
    public float k3;
    public float l3;
    public boolean m3;
    public final SparseArray n3;
    public final ArrayList o3;
    public final jr p3;
    public final PorterDuffColorFilter q3;

    public b34(Context context) {
        super(context, null);
        this.m3 = false;
        this.n3 = new SparseArray();
        this.o3 = new ArrayList();
        this.p3 = new jr(this, (byte) 4);
        this.q3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void I1(int i, int i2) {
        if (this.i3 == null || !(getLayoutManager() instanceof ph5)) {
            return;
        }
        ph5 ph5Var = (ph5) getLayoutManager();
        View m = ph5Var.m(i);
        int K0 = ph5Var.K0();
        if ((m == null && Math.abs(i - K0) > ph5Var.J * 9.0f) || !pwa.c()) {
            this.i3.b = ph5Var.K0() < i ? 0 : 1;
            this.i3.d(i, i2, false, false);
        } else {
            z24 z24Var = new z24((byte) 0, getContext(), this);
            z24Var.a = i;
            z24Var.p = i2;
            ph5Var.v0(z24Var);
        }
    }

    @Override // pn9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        int i;
        jr jrVar;
        ArrayList arrayList2;
        pn pnVar;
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
            fy2 fy2Var = this.q2;
            if (fy2Var != null) {
                fy2Var.accept(canvas);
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
            if (childAt instanceof a34) {
                a34 a34Var = (a34) childAt;
                if (a34Var.getY() < this.l3 && a34Var.getY() + a34Var.getHeight() > this.k3) {
                    int y = this.m3 ? (int) a34Var.getY() : a34Var.getTop();
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(y);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) jl4.n(1, arrayList) : new ArrayList();
                        sparseArray.put(y, arrayList4);
                    }
                    arrayList4.add(a34Var);
                }
            }
            i4++;
        }
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getWidth(), getHeight() - getPaddingBottom());
        int i5 = 0;
        while (true) {
            int size2 = sparseArray.size();
            jrVar = this.p3;
            if (i5 >= size2) {
                break;
            }
            ArrayList arrayList5 = (ArrayList) sparseArray.valueAt(i5);
            a34 a34Var2 = (a34) arrayList5.get(i2);
            jrVar.c = arrayList5;
            canvas.save();
            canvas.translate(a34Var2.getLeft(), a34Var2.getY());
            jrVar.b = a34Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (a34Var2.getLeft() << i);
            int measuredHeight = a34Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                float alpha = getAlpha();
                PorterDuffColorFilter porterDuffColorFilter = ((b34) jrVar.d).q3;
                if (((ArrayList) jrVar.c) != null) {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i6 = i2;
                    while (true) {
                        int size3 = ((ArrayList) jrVar.c).size();
                        arrayList2 = (ArrayList) jrVar.c;
                        if (i6 >= size3) {
                            break;
                        }
                        a34 a34Var3 = (a34) arrayList2.get(i6);
                        a34Var3.getClass();
                        pn pnVar2 = a34Var3.d;
                        ImageReceiver imageReceiver = pnVar2 != null ? pnVar2.k : a34Var3.f;
                        if (imageReceiver != null) {
                            imageReceiver.setAlpha(a34Var3.getAlpha());
                            pn pnVar3 = a34Var3.d;
                            if (pnVar3 != null) {
                                pnVar3.setColorFilter(porterDuffColorFilter);
                            }
                            a34Var3.n = imageReceiver;
                            if (imageReceiver.x() != null) {
                                a34Var3.n.x().R(currentTimeMillis);
                            }
                            if (a34Var3.n.l() != null) {
                                a34Var3.n.l().D(currentTimeMillis);
                            }
                        }
                        i6++;
                    }
                    if (arrayList2 != null) {
                        canvas.save();
                        canvas.translate(-jrVar.b, f);
                        int i7 = 0;
                        while (i7 < ((ArrayList) jrVar.c).size()) {
                            a34 a34Var4 = (a34) ((ArrayList) jrVar.c).get(i7);
                            a34Var4.getClass();
                            float scale = a34Var4.getScale();
                            float alpha2 = a34Var4.getAlpha() * alpha;
                            Rect rect2 = an.Q;
                            int i8 = i7;
                            rect2.set(a34Var4.getPaddingLeft() + ((int) a34Var4.getX()), a34Var4.getPaddingTop(), (a34Var4.getWidth() + ((int) a34Var4.getX())) - a34Var4.getPaddingRight(), a34Var4.getHeight() - a34Var4.getPaddingBottom());
                            pn pnVar4 = a34Var4.d;
                            if (pnVar4 != null) {
                                pnVar4.setBounds(rect2);
                            }
                            ImageReceiver imageReceiver2 = a34Var4.f;
                            if (imageReceiver2 != null) {
                                imageReceiver2.i0(rect2);
                            }
                            if (porterDuffColorFilter != null && (pnVar = a34Var4.d) != null) {
                                pnVar.setColorFilter(porterDuffColorFilter);
                            }
                            if (scale != 1.0f) {
                                canvas.save();
                                canvas.scale(scale, scale, rect2.centerX(), rect2.centerY());
                                jr.k(canvas, pnVar4, a34Var4, alpha2);
                                canvas.restore();
                            } else {
                                jr.k(canvas, pnVar4, a34Var4, alpha2);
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
        jrVar.c = null;
        for (int i9 = 0; i9 < getChildCount(); i9++) {
            View childAt2 = getChildAt(i9);
            if (childAt2 != null && !(childAt2 instanceof a34) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(bo9 bo9Var) {
        super.setLayoutManager(bo9Var);
        this.i3 = null;
        if (bo9Var instanceof vh6) {
            v87 v87Var = new v87(this, (vh6) bo9Var);
            this.i3 = v87Var;
            v87Var.i = new y24(this, (byte) 0);
            v87Var.h = new tx3(this, (byte) 4);
        }
    }
}
