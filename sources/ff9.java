// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class ff9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ jg9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ gf9 d;
    public final /* synthetic */ l27 e;

    public ff9(l27 l27Var, jg9 jg9Var, ArrayList arrayList, boolean z, gf9 gf9Var) {
        this.e = l27Var;
        this.a = jg9Var;
        this.b = arrayList;
        this.c = z;
        this.d = gf9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        l27 l27Var = this.e;
        HashMap hashMap = (HashMap) l27Var.k;
        eg9 eg9Var = (eg9) l27Var.e;
        eg9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        eg9Var.H0();
        int childCount = eg9Var.getChildCount();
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
            View childAt = eg9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof zq5) {
                ((zq5) childAt).b(true, false);
            }
            jg9 jg9Var = this.a;
            if (jg9Var != null && (jg9Var.b || l27Var.c)) {
                eg9Var.getClass();
                long c = jg9Var.c(RecyclerView.T(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof zq5) {
                        ((zq5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    u8f u8fVar = (u8f) l27Var.i;
                    if (u8fVar != null) {
                        u8fVar.d(view2);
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
                eg9Var.addView(view3);
                ((ob6) l27Var.f).L(view3);
            }
            if (view3 instanceof zq5) {
                ((zq5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        u8f u8fVar2 = (u8f) l27Var.i;
        if (u8fVar2 != null) {
            u8fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = eg9Var.getHeight() - i17;
                height = i12 - eg9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = eg9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) l27Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) l27Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        l27Var.g = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new p12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) l27Var.g).addListener(new a98(this, arrayList2, (byte) 8));
        if (!l27Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / eg9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) l27Var.g).setDuration(min);
            ((ValueAnimator) l27Var.g).setInterpolator(f73.h);
        } else if (z) {
            ((ValueAnimator) l27Var.g).setDuration(150L);
            ((ValueAnimator) l27Var.g).setInterpolator(f73.g);
        } else {
            long measuredHeight2 = (long) (((i18 / eg9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) l27Var.g).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) l27Var.g).setInterpolator(f73.h);
        }
        ((ValueAnimator) l27Var.g).start();
    }
}
