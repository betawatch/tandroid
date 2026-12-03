// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class mb9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ rc9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ nb9 d;
    public final /* synthetic */ d07 e;

    public mb9(d07 d07Var, rc9 rc9Var, ArrayList arrayList, boolean z, nb9 nb9Var) {
        this.e = d07Var;
        this.a = rc9Var;
        this.b = arrayList;
        this.c = z;
        this.d = nb9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        d07 d07Var = this.e;
        HashMap hashMap = (HashMap) d07Var.w;
        lc9 lc9Var = (lc9) d07Var.e;
        lc9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        lc9Var.G0();
        int childCount = lc9Var.getChildCount();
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
            View childAt = lc9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof jo5) {
                ((jo5) childAt).b(true, false);
            }
            rc9 rc9Var = this.a;
            if (rc9Var != null && (rc9Var.b || d07Var.c)) {
                lc9Var.getClass();
                long c = rc9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof jo5) {
                        ((jo5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    x3f x3fVar = (x3f) d07Var.r;
                    if (x3fVar != null) {
                        x3fVar.d(view2);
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
                lc9Var.addView(view3);
                ((u86) d07Var.f).L(view3);
            }
            if (view3 instanceof jo5) {
                ((jo5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        x3f x3fVar2 = (x3f) d07Var.r;
        if (x3fVar2 != null) {
            x3fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = lc9Var.getHeight() - i17;
                height = i12 - lc9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = lc9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) d07Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) d07Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        d07Var.h = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new k12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) d07Var.h).addListener(new zi8(this, arrayList2, (byte) 6));
        if (!d07Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / lc9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) d07Var.h).setDuration(min);
            ((ValueAnimator) d07Var.h).setInterpolator(j63.h);
        } else if (z) {
            ((ValueAnimator) d07Var.h).setDuration(150L);
            ((ValueAnimator) d07Var.h).setInterpolator(j63.g);
        } else {
            long measuredHeight2 = (long) (((i18 / lc9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) d07Var.h).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) d07Var.h).setInterpolator(j63.h);
        }
        ((ValueAnimator) d07Var.h).start();
    }
}
