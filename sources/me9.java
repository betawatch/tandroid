// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class me9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ of9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ne9 d;
    public final /* synthetic */ m27 e;

    public me9(m27 m27Var, of9 of9Var, ArrayList arrayList, boolean z, ne9 ne9Var) {
        this.e = m27Var;
        this.a = of9Var;
        this.b = arrayList;
        this.c = z;
        this.d = ne9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        m27 m27Var = this.e;
        HashMap hashMap = (HashMap) m27Var.k;
        kf9 kf9Var = (kf9) m27Var.e;
        kf9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        kf9Var.I0();
        int childCount = kf9Var.getChildCount();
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
            View childAt = kf9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof cr5) {
                ((cr5) childAt).b(true, false);
            }
            of9 of9Var = this.a;
            if (of9Var != null && (of9Var.b || m27Var.c)) {
                kf9Var.getClass();
                long c = of9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof cr5) {
                        ((cr5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    awh awhVar = (awh) m27Var.i;
                    if (awhVar != null) {
                        awhVar.d(view2);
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
                kf9Var.addView(view3);
                ((tb6) m27Var.f).L(view3);
            }
            if (view3 instanceof cr5) {
                ((cr5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        awh awhVar2 = (awh) m27Var.i;
        if (awhVar2 != null) {
            awhVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = kf9Var.getHeight() - i17;
                height = i12 - kf9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = kf9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) m27Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) m27Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        m27Var.g = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new m12(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) m27Var.g).addListener(new e98(this, arrayList2, (byte) 9));
        if (!m27Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / kf9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) m27Var.g).setDuration(min);
            ((ValueAnimator) m27Var.g).setInterpolator(h63.h);
        } else if (z) {
            ((ValueAnimator) m27Var.g).setDuration(150L);
            ((ValueAnimator) m27Var.g).setInterpolator(h63.g);
        } else {
            long measuredHeight2 = (long) (((i18 / kf9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) m27Var.g).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) m27Var.g).setInterpolator(h63.h);
        }
        ((ValueAnimator) m27Var.g).start();
    }
}
