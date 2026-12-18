// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class cm9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ gn9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ dm9 d;
    public final /* synthetic */ f87 e;

    public cm9(f87 f87Var, gn9 gn9Var, ArrayList arrayList, boolean z, dm9 dm9Var) {
        this.e = f87Var;
        this.a = gn9Var;
        this.b = arrayList;
        this.c = z;
        this.d = dm9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        f87 f87Var = this.e;
        HashMap hashMap = (HashMap) f87Var.k;
        bn9 bn9Var = (bn9) f87Var.e;
        bn9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        bn9Var.I0();
        int childCount = bn9Var.getChildCount();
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
            View childAt = bn9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof tv5) {
                ((tv5) childAt).b(true, false);
            }
            gn9 gn9Var = this.a;
            if (gn9Var != null && (gn9Var.b || f87Var.c)) {
                bn9Var.getClass();
                long c = gn9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof tv5) {
                        ((tv5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    ojf ojfVar = (ojf) f87Var.i;
                    if (ojfVar != null) {
                        ojfVar.d(view2);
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
                bn9Var.addView(view3);
                ((ug6) f87Var.f).L(view3);
            }
            if (view3 instanceof tv5) {
                ((tv5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        ojf ojfVar2 = (ojf) f87Var.i;
        if (ojfVar2 != null) {
            ojfVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = bn9Var.getHeight() - i17;
                height = i12 - bn9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = bn9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) f87Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) f87Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        f87Var.g = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new r22(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) f87Var.g).addListener(new sf8(this, arrayList2, (byte) 8));
        if (!f87Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / bn9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) f87Var.g).setDuration(min);
            ((ValueAnimator) f87Var.g).setInterpolator(i83.h);
        } else if (z) {
            ((ValueAnimator) f87Var.g).setDuration(150L);
            ((ValueAnimator) f87Var.g).setInterpolator(i83.g);
        } else {
            long measuredHeight2 = (long) (((i18 / bn9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) f87Var.g).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) f87Var.g).setInterpolator(i83.h);
        }
        ((ValueAnimator) f87Var.g).start();
    }
}
