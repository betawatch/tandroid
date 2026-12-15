// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bf9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ fg9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ cf9 d;
    public final /* synthetic */ h27 e;

    public bf9(h27 h27Var, fg9 fg9Var, ArrayList arrayList, boolean z, cf9 cf9Var) {
        this.e = h27Var;
        this.a = fg9Var;
        this.b = arrayList;
        this.c = z;
        this.d = cf9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        h27 h27Var = this.e;
        HashMap hashMap = (HashMap) h27Var.k;
        ag9 ag9Var = (ag9) h27Var.e;
        ag9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        ag9Var.H0();
        int childCount = ag9Var.getChildCount();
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
            View childAt = ag9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof wq5) {
                ((wq5) childAt).b(true, false);
            }
            fg9 fg9Var = this.a;
            if (fg9Var != null && (fg9Var.b || h27Var.c)) {
                ag9Var.getClass();
                long c = fg9Var.c(RecyclerView.T(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof wq5) {
                        ((wq5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    i8f i8fVar = (i8f) h27Var.i;
                    if (i8fVar != null) {
                        i8fVar.d(view2);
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
                ag9Var.addView(view3);
                ((lb6) h27Var.f).L(view3);
            }
            if (view3 instanceof wq5) {
                ((wq5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        i8f i8fVar2 = (i8f) h27Var.i;
        if (i8fVar2 != null) {
            i8fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = ag9Var.getHeight() - i17;
                height = i12 - ag9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = ag9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) h27Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) h27Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        h27Var.g = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new p12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) h27Var.g).addListener(new w88(this, arrayList2, (byte) 8));
        if (!h27Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / ag9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) h27Var.g).setDuration(min);
            ((ValueAnimator) h27Var.g).setInterpolator(f73.h);
        } else if (z) {
            ((ValueAnimator) h27Var.g).setDuration(150L);
            ((ValueAnimator) h27Var.g).setInterpolator(f73.g);
        } else {
            long measuredHeight2 = (long) (((i18 / ag9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) h27Var.g).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) h27Var.g).setInterpolator(f73.h);
        }
        ((ValueAnimator) h27Var.g).start();
    }
}
