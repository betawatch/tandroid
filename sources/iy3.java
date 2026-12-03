// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.util.SparseArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class iy3 extends mc9 {
    public static final /* synthetic */ int q3 = 0;
    public e07 f3;
    public boolean g3;
    public float h3;
    public float i3;
    public boolean j3;
    public final SparseArray k3;
    public final ArrayList l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public final PorterDuffColorFilter p3;

    public iy3(Context context) {
        super(context, null);
        this.j3 = false;
        this.k3 = new SparseArray();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void G1(int i, int i2) {
        if (this.f3 == null || !(getLayoutManager() instanceof n95)) {
            return;
        }
        n95 n95Var = (n95) getLayoutManager();
        View m = n95Var.m(i);
        int K0 = n95Var.K0();
        if ((m == null && Math.abs(i - K0) > n95Var.J * 9.0f) || !mka.c()) {
            this.f3.b = n95Var.K0() < i ? 0 : 1;
            this.f3.o(i, i2, false, false);
        } else {
            fy3 fy3Var = new fy3((byte) 0, getContext(), this);
            fy3Var.a = i;
            fy3Var.p = i2;
            n95Var.v0(fy3Var);
        }
    }

    @Override // mc9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        gy3 gy3Var;
        if (getVisibility() != 0) {
            return;
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.clipRect(0.0f, this.h3, getWidth(), this.i3);
        if (!this.g3) {
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        Rect rect = this.F1;
        if (!rect.isEmpty()) {
            this.C1.setBounds(rect);
            canvas.save();
            mv2 mv2Var = this.n2;
            if (mv2Var != null) {
                mv2Var.accept(canvas);
            }
            this.C1.draw(canvas);
            canvas.restore();
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            sparseArray = this.k3;
            int size = sparseArray.size();
            arrayList = this.l3;
            if (i2 >= size) {
                break;
            }
            ArrayList arrayList3 = (ArrayList) sparseArray.valueAt(i2);
            arrayList3.clear();
            arrayList.add(arrayList3);
            i2++;
        }
        sparseArray.clear();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof hy3) {
                hy3 hy3Var = (hy3) childAt;
                if (hy3Var.getY() < this.i3 && hy3Var.getY() + hy3Var.getHeight() > this.h3) {
                    int y = this.j3 ? (int) hy3Var.getY() : hy3Var.getTop();
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(y);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) en4.l(1, arrayList) : new ArrayList();
                        sparseArray.put(y, arrayList4);
                    }
                    arrayList4.add(hy3Var);
                }
            }
        }
        ArrayList arrayList5 = this.o3;
        arrayList5.clear();
        ArrayList arrayList6 = this.n3;
        arrayList5.addAll(arrayList6);
        arrayList6.clear();
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getWidth(), getHeight() - getPaddingBottom());
        long currentTimeMillis = System.currentTimeMillis();
        int i4 = 0;
        while (true) {
            int size2 = sparseArray.size();
            arrayList2 = this.m3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            hy3 hy3Var2 = (hy3) arrayList7.get(i);
            int S = RecyclerView.S(hy3Var2);
            while (true) {
                if (i >= arrayList5.size()) {
                    gy3Var = null;
                    break;
                } else {
                    if (((gy3) arrayList5.get(i)).N == S) {
                        gy3Var = (gy3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                }
            }
            if (gy3Var == null) {
                if (arrayList2.isEmpty()) {
                    gy3Var = new gy3(this);
                    gy3Var.l(7);
                } else {
                    gy3Var = (gy3) en4.l(1, arrayList2);
                }
                gy3Var.N = S;
                gy3Var.e();
            }
            arrayList6.add(gy3Var);
            gy3Var.P = arrayList7;
            canvas.save();
            canvas.translate(hy3Var2.getLeft(), hy3Var2.getY());
            gy3Var.O = hy3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (hy3Var2.getLeft() << 1);
            int measuredHeight = hy3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                gy3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((gy3) arrayList5.get(i5));
                ((gy3) arrayList5.get(i5)).P = null;
                ((gy3) arrayList5.get(i5)).k();
            } else {
                ((gy3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof hy3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(ad9 ad9Var) {
        super.setLayoutManager(ad9Var);
        this.f3 = null;
        if (ad9Var instanceof w86) {
            e07 e07Var = new e07(this, (w86) ad9Var);
            this.f3 = e07Var;
            e07Var.r = new ey3(this, (byte) 0);
            e07Var.n = new jw3(this, (byte) 2);
        }
    }
}
