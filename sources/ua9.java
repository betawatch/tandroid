// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ua9 implements View.OnLayoutChangeListener {
    public final /* synthetic */ bc9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ va9 d;
    public final /* synthetic */ lz6 e;

    public ua9(lz6 lz6Var, bc9 bc9Var, ArrayList arrayList, boolean z, va9 va9Var) {
        this.e = lz6Var;
        this.a = bc9Var;
        this.b = arrayList;
        this.c = z;
        this.d = va9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        lz6 lz6Var = this.e;
        HashMap hashMap = (HashMap) lz6Var.w;
        tb9 tb9Var = (tb9) lz6Var.e;
        tb9Var.removeOnLayoutChangeListener(this);
        ArrayList arrayList2 = new ArrayList();
        tb9Var.G0();
        int childCount = tb9Var.getChildCount();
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
            View childAt = tb9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof qn5) {
                ((qn5) childAt).b(true, false);
            }
            bc9 bc9Var = this.a;
            if (bc9Var != null && (bc9Var.b || lz6Var.c)) {
                tb9Var.getClass();
                long c = bc9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof qn5) {
                        ((qn5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    z2f z2fVar = (z2f) lz6Var.r;
                    if (z2fVar != null) {
                        z2fVar.d(view2);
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
                tb9Var.addView(view3);
                ((b86) lz6Var.f).L(view3);
            }
            if (view3 instanceof qn5) {
                ((qn5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        z2f z2fVar2 = (z2f) lz6Var.r;
        if (z2fVar2 != null) {
            z2fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = tb9Var.getHeight() - i17;
                height = i12 - tb9Var.getHeight();
            }
            i9 = height + i14;
        }
        int paddingBottom = tb9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) lz6Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) lz6Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        lz6Var.h = ofFloat;
        int i18 = i9;
        ofFloat.addUpdateListener(new x02(this, arrayList, this.c, i18, paddingBottom, arrayList2));
        ((ValueAnimator) lz6Var.h).addListener(new ji8(this, arrayList2, (byte) 6));
        if (!lz6Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / tb9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) lz6Var.h).setDuration(min);
            ((ValueAnimator) lz6Var.h).setInterpolator(q53.h);
        } else if (z) {
            ((ValueAnimator) lz6Var.h).setDuration(150L);
            ((ValueAnimator) lz6Var.h).setInterpolator(q53.g);
        } else {
            long measuredHeight2 = (long) (((i18 / tb9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) lz6Var.h).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) lz6Var.h).setInterpolator(q53.h);
        }
        ((ValueAnimator) lz6Var.h).start();
    }
}
