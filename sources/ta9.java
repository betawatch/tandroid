// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class ta9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ vb9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ ua9 d;
    public final /* synthetic */ vz6 e;

    public ta9(vz6 vz6Var, vb9 vb9Var, ArrayList arrayList, boolean z, ua9 ua9Var) {
        this.e = vz6Var;
        this.a = vb9Var;
        this.b = arrayList;
        this.c = z;
        this.d = ua9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        vz6 vz6Var = this.e;
        HashMap hashMap = (HashMap) vz6Var.k;
        rb9 rb9Var = (rb9) vz6Var.e;
        rb9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        rb9Var.I0();
        int childCount = rb9Var.getChildCount();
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
            View childAt = rb9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof yn5) {
                ((yn5) childAt).b(true, false);
            }
            vb9 vb9Var = this.a;
            if (vb9Var != null && (vb9Var.b || vz6Var.c)) {
                rb9Var.getClass();
                long c = vb9Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof yn5) {
                        ((yn5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    s7i s7iVar = (s7i) vz6Var.i;
                    if (s7iVar != null) {
                        s7iVar.d(view2);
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
                rb9Var.addView(view3);
                ((l86) vz6Var.f).L(view3);
            }
            if (view3 instanceof yn5) {
                ((yn5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        s7i s7iVar2 = (s7i) vz6Var.i;
        if (s7iVar2 != null) {
            s7iVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = rb9Var.getHeight() - i17;
                height = i12 - rb9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = rb9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) vz6Var.g;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) vz6Var.g).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        vz6Var.g = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new j02(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) vz6Var.g).addListener(new j68(this, arrayList2, (byte) 9));
        if (!vz6Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / rb9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) vz6Var.g).setDuration(min);
            ((ValueAnimator) vz6Var.g).setInterpolator(t43.h);
        } else if (z) {
            ((ValueAnimator) vz6Var.g).setDuration(150L);
            ((ValueAnimator) vz6Var.g).setInterpolator(t43.g);
        } else {
            long measuredHeight2 = (long) (((i18 / rb9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) vz6Var.g).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) vz6Var.g).setInterpolator(t43.h);
        }
        ((ValueAnimator) vz6Var.g).start();
    }
}
