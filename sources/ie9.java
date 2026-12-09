// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class ie9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ mf9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ je9 d;
    public final /* synthetic */ z17 e;

    public ie9(z17 z17Var, mf9 mf9Var, ArrayList arrayList, boolean z, je9 je9Var) {
        this.e = z17Var;
        this.a = mf9Var;
        this.b = arrayList;
        this.c = z;
        this.d = je9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        z17 z17Var = this.e;
        HashMap hashMap = (HashMap) z17Var.w;
        hf9 hf9Var = (hf9) z17Var.e;
        hf9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        hf9Var.G0();
        int childCount = hf9Var.getChildCount();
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
            View childAt = hf9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof cq5) {
                ((cq5) childAt).b(true, false);
            }
            mf9 mf9Var = this.a;
            if (mf9Var != null && (mf9Var.b || z17Var.c)) {
                hf9Var.getClass();
                long c = mf9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof cq5) {
                        ((cq5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    t6f t6fVar = (t6f) z17Var.r;
                    if (t6fVar != null) {
                        t6fVar.d(view2);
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
                hf9Var.addView(view3);
                ((ra6) z17Var.f).L(view3);
            }
            if (view3 instanceof cq5) {
                ((cq5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        t6f t6fVar2 = (t6f) z17Var.r;
        if (t6fVar2 != null) {
            t6fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = hf9Var.getHeight() - i17;
                height = i12 - hf9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = hf9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) z17Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) z17Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        z17Var.h = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new t12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) z17Var.h).addListener(new qj8(this, arrayList2, (byte) 7));
        if (!z17Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / hf9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) z17Var.h).setDuration(min);
            ((ValueAnimator) z17Var.h).setInterpolator(t63.h);
        } else if (z) {
            ((ValueAnimator) z17Var.h).setDuration(150L);
            ((ValueAnimator) z17Var.h).setInterpolator(t63.g);
        } else {
            long measuredHeight2 = (long) (((i18 / hf9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) z17Var.h).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) z17Var.h).setInterpolator(t63.h);
        }
        ((ValueAnimator) z17Var.h).start();
    }
}
