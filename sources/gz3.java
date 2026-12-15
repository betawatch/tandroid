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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class gz3 extends gg9 {
    public static final /* synthetic */ int r3 = 0;
    public n27 g3;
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

    public gz3(Context context) {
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
        if (this.g3 == null || !(getLayoutManager() instanceof dc5)) {
            return;
        }
        dc5 dc5Var = (dc5) getLayoutManager();
        View m = dc5Var.m(i);
        int K0 = dc5Var.K0();
        if ((m == null && Math.abs(i - K0) > dc5Var.J * 9.0f) || !joa.c()) {
            this.g3.b = dc5Var.K0() < i ? 0 : 1;
            this.g3.d(i, i2, false, false);
        } else {
            dz3 dz3Var = new dz3((byte) 0, getContext(), this);
            dz3Var.a = i;
            dz3Var.p = i2;
            dc5Var.v0(dz3Var);
        }
    }

    @Override // gg9, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SparseArray sparseArray;
        ArrayList arrayList;
        ArrayList arrayList2;
        ez3 ez3Var;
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
            if (childAt instanceof fz3) {
                fz3 fz3Var = (fz3) childAt;
                if (fz3Var.getY() < this.j3 && fz3Var.getY() + fz3Var.getHeight() > this.i3) {
                    int y = this.k3 ? (int) fz3Var.getY() : fz3Var.getTop();
                    ArrayList arrayList4 = (ArrayList) sparseArray.get(y);
                    if (arrayList4 == null) {
                        arrayList4 = !arrayList.isEmpty() ? (ArrayList) jo4.l(1, arrayList) : new ArrayList();
                        sparseArray.put(y, arrayList4);
                    }
                    arrayList4.add(fz3Var);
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
            fz3 fz3Var2 = (fz3) arrayList7.get(i);
            int T = RecyclerView.T(fz3Var2);
            while (true) {
                if (i >= arrayList5.size()) {
                    ez3Var = null;
                    break;
                } else {
                    if (((ez3) arrayList5.get(i)).N == T) {
                        ez3Var = (ez3) arrayList5.get(i);
                        arrayList5.remove(i);
                        break;
                    }
                    i++;
                }
            }
            if (ez3Var == null) {
                if (arrayList2.isEmpty()) {
                    ez3Var = new ez3(this);
                    ez3Var.l(7);
                } else {
                    ez3Var = (ez3) jo4.l(1, arrayList2);
                }
                ez3Var.N = T;
                ez3Var.e();
            }
            arrayList6.add(ez3Var);
            ez3Var.P = arrayList7;
            canvas.save();
            canvas.translate(fz3Var2.getLeft(), fz3Var2.getY());
            ez3Var.O = fz3Var2.getLeft();
            int measuredWidth = getMeasuredWidth() - (fz3Var2.getLeft() << 1);
            int measuredHeight = fz3Var2.getMeasuredHeight();
            if (measuredWidth > 0 && measuredHeight > 0) {
                ez3Var.a(canvas, currentTimeMillis, measuredWidth, measuredHeight, getAlpha());
            }
            canvas.restore();
            i4++;
            i = 0;
        }
        for (int i5 = 0; i5 < arrayList5.size(); i5++) {
            if (arrayList2.size() < 3) {
                arrayList2.add((ez3) arrayList5.get(i5));
                ((ez3) arrayList5.get(i5)).P = null;
                ((ez3) arrayList5.get(i5)).k();
            } else {
                ((ez3) arrayList5.get(i5)).f();
            }
        }
        arrayList5.clear();
        for (int i6 = 0; i6 < getChildCount(); i6++) {
            View childAt2 = getChildAt(i6);
            if (childAt2 != null && !(childAt2 instanceof fz3) && childAt2.getY() <= getHeight() - getPaddingBottom() && childAt2.getY() + childAt2.getHeight() >= getPaddingTop()) {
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
    public final void setLayoutManager(sg9 sg9Var) {
        super.setLayoutManager(sg9Var);
        this.g3 = null;
        if (sg9Var instanceof qb6) {
            n27 n27Var = new n27(this, (qb6) sg9Var);
            this.g3 = n27Var;
            n27Var.i = new cz3(this, (byte) 0);
            n27Var.h = new hx3(this, (byte) 2);
        }
    }
}
