// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ef9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ ig9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ff9 d;
    public final /* synthetic */ k27 e;

    public ef9(k27 k27Var, ig9 ig9Var, ArrayList arrayList, boolean z, ff9 ff9Var) {
        this.e = k27Var;
        this.a = ig9Var;
        this.b = arrayList;
        this.c = z;
        this.d = ff9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        k27 k27Var = this.e;
        HashMap hashMap = (HashMap) k27Var.k;
        dg9 dg9Var = (dg9) k27Var.e;
        dg9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        dg9Var.H0();
        int childCount = dg9Var.getChildCount();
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
            View childAt = dg9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof yq5) {
                ((yq5) childAt).b(true, false);
            }
            ig9 ig9Var = this.a;
            if (ig9Var != null && (ig9Var.b || k27Var.c)) {
                dg9Var.getClass();
                long c = ig9Var.c(RecyclerView.T(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof yq5) {
                        ((yq5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    s8f s8fVar = (s8f) k27Var.i;
                    if (s8fVar != null) {
                        s8fVar.d(view2);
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
                dg9Var.addView(view3);
                ((nb6) k27Var.f).L(view3);
            }
            if (view3 instanceof yq5) {
                ((yq5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        s8f s8fVar2 = (s8f) k27Var.i;
        if (s8fVar2 != null) {
            s8fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = dg9Var.getHeight() - i17;
                height = i12 - dg9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = dg9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) k27Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) k27Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        k27Var.g = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new p12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) k27Var.g).addListener(new z88(this, arrayList2, (byte) 8));
        if (!k27Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / dg9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) k27Var.g).setDuration(min);
            ((ValueAnimator) k27Var.g).setInterpolator(f73.h);
        } else if (z) {
            ((ValueAnimator) k27Var.g).setDuration(150L);
            ((ValueAnimator) k27Var.g).setInterpolator(f73.g);
        } else {
            long measuredHeight2 = (long) (((i18 / dg9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) k27Var.g).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) k27Var.g).setInterpolator(f73.h);
        }
        ((ValueAnimator) k27Var.g).start();
    }
}
