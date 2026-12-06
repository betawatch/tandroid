// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class dd9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ ie9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ed9 d;
    public final /* synthetic */ v07 e;

    public dd9(v07 v07Var, ie9 ie9Var, ArrayList arrayList, boolean z, ed9 ed9Var) {
        this.e = v07Var;
        this.a = ie9Var;
        this.b = arrayList;
        this.c = z;
        this.d = ed9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        v07 v07Var = this.e;
        HashMap hashMap = (HashMap) v07Var.w;
        ce9 ce9Var = (ce9) v07Var.e;
        ce9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        ce9Var.G0();
        int childCount = ce9Var.getChildCount();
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
            View childAt = ce9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof yo5) {
                ((yo5) childAt).b(true, false);
            }
            ie9 ie9Var = this.a;
            if (ie9Var != null && (ie9Var.b || v07Var.c)) {
                ce9Var.getClass();
                long c = ie9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof yo5) {
                        ((yo5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    y5f y5fVar = (y5f) v07Var.r;
                    if (y5fVar != null) {
                        y5fVar.d(view2);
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
                ce9Var.addView(view3);
                ((l96) v07Var.f).L(view3);
            }
            if (view3 instanceof yo5) {
                ((yo5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        y5f y5fVar2 = (y5f) v07Var.r;
        if (y5fVar2 != null) {
            y5fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = ce9Var.getHeight() - i17;
                height = i12 - ce9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = ce9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) v07Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) v07Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        v07Var.h = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new p12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) v07Var.h).addListener(new li8(this, arrayList2, (byte) 7));
        if (!v07Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / ce9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) v07Var.h).setDuration(min);
            ((ValueAnimator) v07Var.h).setInterpolator(n63.h);
        } else if (z) {
            ((ValueAnimator) v07Var.h).setDuration(150L);
            ((ValueAnimator) v07Var.h).setInterpolator(n63.g);
        } else {
            long measuredHeight2 = (long) (((i18 / ce9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) v07Var.h).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) v07Var.h).setInterpolator(n63.h);
        }
        ((ValueAnimator) v07Var.h).start();
    }
}
