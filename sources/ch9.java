// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ch9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ gi9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ dh9 d;
    public final /* synthetic */ q37 e;

    public ch9(q37 q37Var, gi9 gi9Var, ArrayList arrayList, boolean z, dh9 dh9Var) {
        this.e = q37Var;
        this.a = gi9Var;
        this.b = arrayList;
        this.c = z;
        this.d = dh9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        q37 q37Var = this.e;
        HashMap hashMap = (HashMap) q37Var.k;
        bi9 bi9Var = (bi9) q37Var.e;
        bi9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        bi9Var.I0();
        int childCount = bi9Var.getChildCount();
        int i10 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        boolean z = false;
        while (true) {
            arrayList = this.b;
            if (i10 >= childCount) {
                break;
            }
            View childAt = bi9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof mr5) {
                ((mr5) childAt).b(true, false);
            }
            gi9 gi9Var = this.a;
            if (gi9Var != null && (gi9Var.b || q37Var.c)) {
                bi9Var.getClass();
                long c = gi9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof mr5) {
                        ((mr5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    ybf ybfVar = (ybf) q37Var.i;
                    if (ybfVar != null) {
                        ybfVar.d(view2);
                    }
                    int top = childAt.getTop() - view2.getTop();
                    if (top != 0) {
                        i13 = top;
                    }
                    z = true;
                }
            }
            i10++;
        }
        hashMap.clear();
        int size = arrayList.size();
        int i14 = 0;
        int i15 = 0;
        int i16 = ConnectionsManager.DEFAULT_DATACENTER_ID;
        while (i15 < size) {
            Object obj = arrayList.get(i15);
            i15++;
            View view3 = (View) obj;
            int bottom = view3.getBottom();
            int top2 = view3.getTop();
            if (bottom > i14) {
                i14 = bottom;
            }
            if (top2 < i16) {
                i16 = top2;
            }
            if (view3.getParent() == null) {
                bi9Var.addView(view3);
                ((cc6) q37Var.f).L(view3);
            }
            if (view3 instanceof mr5) {
                ((mr5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        ybf ybfVar2 = (ybf) q37Var.i;
        if (ybfVar2 != null) {
            ybfVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = bi9Var.getHeight() - i17;
                height = i12 - bi9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = bi9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) q37Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) q37Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        q37Var.g = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new i12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) q37Var.g).addListener(new sa8(this, arrayList2, (byte) 8));
        if (!q37Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / bi9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) q37Var.g).setDuration(min);
            ((ValueAnimator) q37Var.g).setInterpolator(a73.h);
        } else if (z) {
            ((ValueAnimator) q37Var.g).setDuration(150L);
            ((ValueAnimator) q37Var.g).setInterpolator(a73.g);
        } else {
            long measuredHeight2 = (long) (((i18 / bi9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) q37Var.g).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) q37Var.g).setInterpolator(a73.h);
        }
        ((ValueAnimator) q37Var.g).start();
    }
}
