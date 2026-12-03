// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class nb9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ sc9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ob9 d;
    public final /* synthetic */ e07 e;

    public nb9(e07 e07Var, sc9 sc9Var, ArrayList arrayList, boolean z, ob9 ob9Var) {
        this.e = e07Var;
        this.a = sc9Var;
        this.b = arrayList;
        this.c = z;
        this.d = ob9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        e07 e07Var = this.e;
        HashMap hashMap = (HashMap) e07Var.w;
        mc9 mc9Var = (mc9) e07Var.e;
        mc9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        mc9Var.G0();
        int childCount = mc9Var.getChildCount();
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
            View childAt = mc9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof lo5) {
                ((lo5) childAt).b(true, false);
            }
            sc9 sc9Var = this.a;
            if (sc9Var != null && (sc9Var.b || e07Var.c)) {
                mc9Var.getClass();
                long c = sc9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof lo5) {
                        ((lo5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    x3f x3fVar = (x3f) e07Var.r;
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
                mc9Var.addView(view3);
                ((w86) e07Var.f).L(view3);
            }
            if (view3 instanceof lo5) {
                ((lo5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        x3f x3fVar2 = (x3f) e07Var.r;
        if (x3fVar2 != null) {
            x3fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = mc9Var.getHeight() - i17;
                height = i12 - mc9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = mc9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) e07Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) e07Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        e07Var.h = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new l12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) e07Var.h).addListener(new aj8(this, arrayList2, (byte) 6));
        if (!e07Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / mc9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) e07Var.h).setDuration(min);
            ((ValueAnimator) e07Var.h).setInterpolator(k63.h);
        } else if (z) {
            ((ValueAnimator) e07Var.h).setDuration(150L);
            ((ValueAnimator) e07Var.h).setInterpolator(k63.g);
        } else {
            long measuredHeight2 = (long) (((i18 / mc9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) e07Var.h).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) e07Var.h).setInterpolator(k63.h);
        }
        ((ValueAnimator) e07Var.h).start();
    }
}
