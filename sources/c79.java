// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class c79 implements View.OnLayoutChangeListener {
    public final /* synthetic */ d89 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ d79 d;
    public final /* synthetic */ ox6 e;

    public c79(ox6 ox6Var, d89 d89Var, ArrayList arrayList, boolean z, d79 d79Var) {
        this.e = ox6Var;
        this.a = d89Var;
        this.b = arrayList;
        this.c = z;
        this.d = d79Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        ox6 ox6Var = this.e;
        HashMap hashMap = (HashMap) ox6Var.k;
        a89 a89Var = (a89) ox6Var.f;
        a89Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        a89Var.I0();
        int childCount = a89Var.getChildCount();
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
            View childAt = a89Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof am5) {
                ((am5) childAt).b(true, false);
            }
            d89 d89Var = this.a;
            if (d89Var != null && (d89Var.b || ox6Var.c)) {
                a89Var.getClass();
                long c = d89Var.c(RecyclerView.U(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof am5) {
                        ((am5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    x7i x7iVar = (x7i) ox6Var.d;
                    if (x7iVar != null) {
                        x7iVar.d(view2);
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
                a89Var.addView(view3);
                ((h66) ox6Var.g).L(view3);
            }
            if (view3 instanceof am5) {
                ((am5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        x7i x7iVar2 = (x7i) ox6Var.d;
        if (x7iVar2 != null) {
            x7iVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = a89Var.getHeight() - i17;
                height = i12 - a89Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = a89Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) ox6Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) ox6Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ox6Var.h = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new wz1(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) ox6Var.h).addListener(new t38(this, arrayList2, (byte) 9));
        if (!ox6Var.e) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / a89Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) ox6Var.h).setDuration(min);
            ((ValueAnimator) ox6Var.h).setInterpolator(q33.h);
        } else if (z) {
            ((ValueAnimator) ox6Var.h).setDuration(150L);
            ((ValueAnimator) ox6Var.h).setInterpolator(q33.g);
        } else {
            long measuredHeight2 = (long) (((i18 / a89Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) ox6Var.h).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) ox6Var.h).setInterpolator(q33.h);
        }
        ((ValueAnimator) ox6Var.h).start();
    }
}
