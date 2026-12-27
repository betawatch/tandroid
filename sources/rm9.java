// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class rm9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ un9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ sm9 d;
    public final /* synthetic */ v87 e;

    public rm9(v87 v87Var, un9 un9Var, ArrayList arrayList, boolean z, sm9 sm9Var) {
        this.e = v87Var;
        this.a = un9Var;
        this.b = arrayList;
        this.c = z;
        this.d = sm9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        v87 v87Var = this.e;
        HashMap hashMap = (HashMap) v87Var.k;
        pn9 pn9Var = (pn9) v87Var.e;
        pn9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        pn9Var.I0();
        int childCount = pn9Var.getChildCount();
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
            View childAt = pn9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof pw5) {
                ((pw5) childAt).b(true, false);
            }
            un9 un9Var = this.a;
            if (un9Var != null && (un9Var.b || v87Var.c)) {
                pn9Var.getClass();
                long c = un9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof pw5) {
                        ((pw5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    w3h w3hVar = (w3h) v87Var.i;
                    if (w3hVar != null) {
                        w3hVar.d(view2);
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
                pn9Var.addView(view3);
                ((vh6) v87Var.f).L(view3);
            }
            if (view3 instanceof pw5) {
                ((pw5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        w3h w3hVar2 = (w3h) v87Var.i;
        if (w3hVar2 != null) {
            w3hVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = pn9Var.getHeight() - i17;
                height = i12 - pn9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = pn9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) v87Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) v87Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        v87Var.g = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new g32(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) v87Var.g).addListener(new ag8(this, arrayList2, (byte) 8));
        if (!v87Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / pn9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) v87Var.g).setDuration(min);
            ((ValueAnimator) v87Var.g).setInterpolator(c93.h);
        } else if (z) {
            ((ValueAnimator) v87Var.g).setDuration(150L);
            ((ValueAnimator) v87Var.g).setInterpolator(c93.g);
        } else {
            long measuredHeight2 = (long) (((i18 / pn9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) v87Var.g).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) v87Var.g).setInterpolator(c93.h);
        }
        ((ValueAnimator) v87Var.g).start();
    }
}
