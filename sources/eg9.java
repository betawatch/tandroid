// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class eg9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ gh9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ fg9 d;
    public final /* synthetic */ t37 e;

    public eg9(t37 t37Var, gh9 gh9Var, ArrayList arrayList, boolean z, fg9 fg9Var) {
        this.e = t37Var;
        this.a = gh9Var;
        this.b = arrayList;
        this.c = z;
        this.d = fg9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        t37 t37Var = this.e;
        HashMap hashMap = (HashMap) t37Var.k;
        ch9 ch9Var = (ch9) t37Var.e;
        ch9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        ch9Var.I0();
        int childCount = ch9Var.getChildCount();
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
            View childAt = ch9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof er5) {
                ((er5) childAt).b(true, false);
            }
            gh9 gh9Var = this.a;
            if (gh9Var != null && (gh9Var.b || t37Var.c)) {
                ch9Var.getClass();
                long c = gh9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof er5) {
                        ((er5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    rzh rzhVar = (rzh) t37Var.i;
                    if (rzhVar != null) {
                        rzhVar.d(view2);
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
                ch9Var.addView(view3);
                ((xb6) t37Var.f).L(view3);
            }
            if (view3 instanceof er5) {
                ((er5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        rzh rzhVar2 = (rzh) t37Var.i;
        if (rzhVar2 != null) {
            rzhVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = ch9Var.getHeight() - i17;
                height = i12 - ch9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = ch9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) t37Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) t37Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        t37Var.g = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new n12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) t37Var.g).addListener(new wa8(this, arrayList2, (byte) 9));
        if (!t37Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / ch9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) t37Var.g).setDuration(min);
            ((ValueAnimator) t37Var.g).setInterpolator(i63.h);
        } else if (z) {
            ((ValueAnimator) t37Var.g).setDuration(150L);
            ((ValueAnimator) t37Var.g).setInterpolator(i63.g);
        } else {
            long measuredHeight2 = (long) (((i18 / ch9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) t37Var.g).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) t37Var.g).setInterpolator(i63.h);
        }
        ((ValueAnimator) t37Var.g).start();
    }
}
