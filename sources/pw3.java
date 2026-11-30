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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class pw3 extends ra9 {
    public static final /* synthetic */ int q3 = 0;
    public my6 f3;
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

    public pw3(Context context) {
        super(context, null);
        this.j3 = false;
        this.k3 = new SparseArray();
        this.l3 = new ArrayList();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void C1(int i, int i2) {
        if (this.f3 == null || !(getLayoutManager() instanceof u75)) {
            return;
        }
        u75 u75Var = (u75) getLayoutManager();
        View m = u75Var.m(i);
        int K0 = u75Var.K0();
        if ((m == null && Math.abs(i - K0) > u75Var.J * 9.0f) || !qia.c()) {
            this.f3.b = u75Var.K0() < i ? 0 : 1;
            this.f3.k(i, i2, false, false);
        } else {
            mw3 mw3Var = new mw3((byte) 0, getContext(), this);
            mw3Var.a = i;
            mw3Var.p = i2;
            u75Var.v0(mw3Var);
        }
    }

    @Override // ra9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        nw3 nw3Var;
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
            yt2 yt2Var = this.n2;
            if (yt2Var != null) {
                yt2Var.accept(canvas);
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
            if (childAt instanceof ow3) {
                ow3 ow3Var = (ow3) childAt;
                if (ow3Var.getY() < this.i3 && ow3Var.getY() + ow3Var.getHeight() > this.h3) {
                    int y = this.j3 ? (int) ow3Var.getY() : ow3Var.getTop();
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(y);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) se4.m(1, arrayList) : new ArrayList();
                        sparseArray.put(y, arrayList4);
                    }
                    arrayList4.add(ow3Var);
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
            ow3 ow3Var2 = (ow3) arrayList7.get(i);
            int S = RecyclerView.S(ow3Var2);
            while (true) {
                if (i >= arrayList5.size()) {
                    nw3Var = null;
                    break;
                } else {
                    if (((nw3) arrayList5.get(i)).N == S) {
                        nw3Var = (nw3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                }
            }
            if (nw3Var == null) {
                if (arrayList2.isEmpty()) {
                    nw3Var = new nw3(this);
                    nw3Var.l(7);
                } else {
                    nw3Var = (nw3) se4.m(1, arrayList2);
                }
                nw3Var.N = S;
                nw3Var.e();
            }
            arrayList6.add(nw3Var);
            nw3Var.P = arrayList7;
            canvas.save();
            canvas.translate(ow3Var2.getLeft(), ow3Var2.getY());
            nw3Var.O = ow3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (ow3Var2.getLeft() << 1);
            int measuredHeight = ow3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                nw3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((nw3) arrayList5.get(i5));
                ((nw3) arrayList5.get(i5)).P = null;
                ((nw3) arrayList5.get(i5)).k();
            } else {
                ((nw3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof ow3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(fb9 fb9Var) {
        super.setLayoutManager(fb9Var);
        this.f3 = null;
        if (fb9Var instanceof e76) {
            my6 my6Var = new my6(this, (e76) fb9Var);
            this.f3 = my6Var;
            my6Var.r = new lw3(this, (byte) 0);
            my6Var.n = new yu3(this, (byte) 1);
        }
    }
}
