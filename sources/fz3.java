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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class fz3 extends dg9 {
    public static final /* synthetic */ int r3 = 0;
    public k27 g3;
    public boolean h3;
    public float i3;
    public float j3;
    public boolean k3;
    public final SparseArray l3;
    public final ArrayList m3;
    public final ArrayList n3;
    public final ArrayList o3;
    public final ArrayList p3;
    public final PorterDuffColorFilter q3;

    public fz3(Context context) {
        super(context, null);
        this.k3 = false;
        this.l3 = new SparseArray();
        this.m3 = new ArrayList();
        this.n3 = new ArrayList();
        this.o3 = new ArrayList();
        this.p3 = new ArrayList();
        this.q3 = new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN);
    }

    public final void G1(int i, int i2) {
        if (this.g3 == null || !(getLayoutManager() instanceof ac5)) {
            return;
        }
        ac5 ac5Var = (ac5) getLayoutManager();
        View m = ac5Var.m(i);
        int K0 = ac5Var.K0();
        if ((m == null && Math.abs(i - K0) > ac5Var.J * 9.0f) || !goa.c()) {
            this.g3.b = ac5Var.K0() < i ? 0 : 1;
            this.g3.d(i, i2, false, false);
        } else {
            cz3 cz3Var = new cz3((byte) 0, getContext(), this);
            cz3Var.a = i;
            cz3Var.p = i2;
            ac5Var.v0(cz3Var);
        }
    }

    @Override // dg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        dz3 dz3Var;
        if (getVisibility() != 0) {
            return;
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.clipRect(0.0f, this.i3, getWidth(), this.j3);
        if (!this.h3) {
            super.dispatchDraw(canvas);
            canvas.restore();
            return;
        }
        Rect rect = this.F1;
        if (!rect.isEmpty()) {
            this.C1.setBounds(rect);
            canvas.save();
            fw2 fw2Var = this.n2;
            if (fw2Var != null) {
                fw2Var.accept(canvas);
            }
            this.C1.draw(canvas);
            canvas.restore();
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            sparseArray = this.l3;
            int size = sparseArray.size();
            arrayList = this.m3;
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
            if (childAt instanceof ez3) {
                ez3 ez3Var = (ez3) childAt;
                if (ez3Var.getY() < this.j3 && ez3Var.getY() + ez3Var.getHeight() > this.i3) {
                    int y = this.k3 ? (int) ez3Var.getY() : ez3Var.getTop();
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(y);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) io4.l(1, arrayList) : new ArrayList();
                        sparseArray.put(y, arrayList4);
                    }
                    arrayList4.add(ez3Var);
                }
            }
        }
        ArrayList arrayList5 = this.p3;
        arrayList5.clear();
        ArrayList arrayList6 = this.o3;
        arrayList5.addAll(arrayList6);
        arrayList6.clear();
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getWidth(), getHeight() - getPaddingBottom());
        long currentTimeMillis = System.currentTimeMillis();
        int i4 = 0;
        while (true) {
            int size2 = sparseArray.size();
            arrayList2 = this.n3;
            if (i4 >= size2) {
                break;
            }
            ArrayList arrayList7 = (ArrayList) sparseArray.valueAt(i4);
            ez3 ez3Var2 = (ez3) arrayList7.get(i);
            int T = RecyclerView.T(ez3Var2);
            while (true) {
                if (i >= arrayList5.size()) {
                    dz3Var = null;
                    break;
                } else {
                    if (((dz3) arrayList5.get(i)).N == T) {
                        dz3Var = (dz3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                }
            }
            if (dz3Var == null) {
                if (arrayList2.isEmpty()) {
                    dz3Var = new dz3(this);
                    dz3Var.l(7);
                } else {
                    dz3Var = (dz3) io4.l(1, arrayList2);
                }
                dz3Var.N = T;
                dz3Var.e();
            }
            arrayList6.add(dz3Var);
            dz3Var.P = arrayList7;
            canvas.save();
            canvas.translate(ez3Var2.getLeft(), ez3Var2.getY());
            dz3Var.O = ez3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (ez3Var2.getLeft() << 1);
            int measuredHeight = ez3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                dz3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((dz3) arrayList5.get(i5));
                ((dz3) arrayList5.get(i5)).P = null;
                ((dz3) arrayList5.get(i5)).k();
            } else {
                ((dz3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof ez3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(pg9 pg9Var) {
        super.setLayoutManager(pg9Var);
        this.g3 = null;
        if (pg9Var instanceof nb6) {
            k27 k27Var = new k27(this, (nb6) pg9Var);
            this.g3 = k27Var;
            k27Var.i = new bz3(this, (byte) 0);
            k27Var.h = new gx3(this, (byte) 2);
        }
    }
}
