// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class hf9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ lg9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ if9 d;
    public final /* synthetic */ n27 e;

    public hf9(n27 n27Var, lg9 lg9Var, ArrayList arrayList, boolean z, if9 if9Var) {
        this.e = n27Var;
        this.a = lg9Var;
        this.b = arrayList;
        this.c = z;
        this.d = if9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        n27 n27Var = this.e;
        HashMap hashMap = (HashMap) n27Var.k;
        gg9 gg9Var = (gg9) n27Var.e;
        gg9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        gg9Var.H0();
        int childCount = gg9Var.getChildCount();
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
            View childAt = gg9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof br5) {
                ((br5) childAt).b(true, false);
            }
            lg9 lg9Var = this.a;
            if (lg9Var != null && (lg9Var.b || n27Var.c)) {
                gg9Var.getClass();
                long c = lg9Var.c(RecyclerView.T(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof br5) {
                        ((br5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    w8f w8fVar = (w8f) n27Var.i;
                    if (w8fVar != null) {
                        w8fVar.d(view2);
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
                gg9Var.addView(view3);
                ((qb6) n27Var.f).L(view3);
            }
            if (view3 instanceof br5) {
                ((br5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        w8f w8fVar2 = (w8f) n27Var.i;
        if (w8fVar2 != null) {
            w8fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = gg9Var.getHeight() - i17;
                height = i12 - gg9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = gg9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) n27Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) n27Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        n27Var.g = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new p12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) n27Var.g).addListener(new c98(this, arrayList2, (byte) 8));
        if (!n27Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / gg9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) n27Var.g).setDuration(min);
            ((ValueAnimator) n27Var.g).setInterpolator(f73.h);
        } else if (z) {
            ((ValueAnimator) n27Var.g).setDuration(150L);
            ((ValueAnimator) n27Var.g).setInterpolator(f73.g);
        } else {
            long measuredHeight2 = (long) (((i18 / gg9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) n27Var.g).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) n27Var.g).setInterpolator(f73.h);
        }
        ((ValueAnimator) n27Var.g).start();
    }
}
