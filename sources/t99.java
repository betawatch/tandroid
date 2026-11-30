// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t99 implements View.OnLayoutChangeListener {
    public final /* synthetic */ xa9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ u99 d;
    public final /* synthetic */ my6 e;

    public t99(my6 my6Var, xa9 xa9Var, ArrayList arrayList, boolean z, u99 u99Var) {
        this.e = my6Var;
        this.a = xa9Var;
        this.b = arrayList;
        this.c = z;
        this.d = u99Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        final ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        my6 my6Var = this.e;
        HashMap hashMap = (HashMap) my6Var.w;
        ra9 ra9Var = (ra9) my6Var.e;
        ra9Var.removeOnLayoutChangeListener(this);
        final ArrayList arrayList2 = new ArrayList();
        ra9Var.F0();
        int childCount = ra9Var.getChildCount();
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
            View childAt = ra9Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof sm5) {
                ((sm5) childAt).b(true, false);
            }
            xa9 xa9Var = this.a;
            if (xa9Var != null && (xa9Var.b || my6Var.c)) {
                ra9Var.getClass();
                long c = xa9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof sm5) {
                        ((sm5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    v1f v1fVar = (v1f) my6Var.r;
                    if (v1fVar != null) {
                        v1fVar.d(view2);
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
                ra9Var.addView(view3);
                ((e76) my6Var.f).L(view3);
            }
            if (view3 instanceof sm5) {
                ((sm5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        v1f v1fVar2 = (v1f) my6Var.r;
        if (v1fVar2 != null) {
            v1fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = ra9Var.getHeight() - i17;
                height = i12 - ra9Var.getHeight();
            }
            i9 = height + i14;
        }
        final int paddingBottom = ra9Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) my6Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) my6Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        my6Var.h = ofFloat;
        final boolean z2 = this.c;
        final int i18 = i9;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: s99
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                boolean z3;
                int i19;
                my6 my6Var2 = t99.this.e;
                ra9 ra9Var2 = (ra9) my6Var2.e;
                float floatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                ArrayList arrayList3 = arrayList;
                int size2 = arrayList3.size();
                int i20 = 0;
                while (true) {
                    z3 = z2;
                    i19 = i18;
                    if (i20 >= size2) {
                        break;
                    }
                    View view4 = (View) arrayList3.get(i20);
                    float y = view4.getY();
                    if (view4.getY() + view4.getMeasuredHeight() >= 0.0f && y <= ra9Var2.getMeasuredHeight()) {
                        if (z3) {
                            view4.setTranslationY((-i19) * floatValue);
                        } else {
                            view4.setTranslationY(i19 * floatValue);
                        }
                    }
                    i20++;
                }
                int paddingBottom2 = paddingBottom - ra9Var2.getPaddingBottom();
                ArrayList arrayList4 = arrayList2;
                int size3 = arrayList4.size();
                for (int i21 = 0; i21 < size3; i21++) {
                    View view5 = (View) arrayList4.get(i21);
                    if (z3) {
                        view5.setTranslationY(((1.0f - floatValue) * i19) + paddingBottom2);
                    } else {
                        view5.setTranslationY((1.0f - floatValue) * (-i19));
                    }
                }
                ra9Var2.invalidate();
                v99 v99Var = (v99) my6Var2.n;
                if (v99Var != null) {
                    v99Var.e();
                }
            }
        });
        ((ValueAnimator) my6Var.h).addListener(new fh8(this, arrayList2, (byte) 6));
        if (!my6Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / ra9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) my6Var.h).setDuration(min);
            ((ValueAnimator) my6Var.h).setInterpolator(v43.h);
        } else if (z) {
            ((ValueAnimator) my6Var.h).setDuration(150L);
            ((ValueAnimator) my6Var.h).setInterpolator(v43.g);
        } else {
            long measuredHeight2 = (long) (((i18 / ra9Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) my6Var.h).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) my6Var.h).setInterpolator(v43.h);
        }
        ((ValueAnimator) my6Var.h).start();
    }
}
