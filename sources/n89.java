// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n89 implements View.OnLayoutChangeListener {
    public final /* synthetic */ r99 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ o89 d;
    public final /* synthetic */ lx6 e;

    public n89(lx6 lx6Var, r99 r99Var, ArrayList arrayList, boolean z, o89 o89Var) {
        this.e = lx6Var;
        this.a = r99Var;
        this.b = arrayList;
        this.c = z;
        this.d = o89Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        final ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        lx6 lx6Var = this.e;
        HashMap hashMap = (HashMap) lx6Var.w;
        l99 l99Var = (l99) lx6Var.e;
        l99Var.removeOnLayoutChangeListener(this);
        final ArrayList arrayList2 = new ArrayList();
        l99Var.F0();
        int childCount = l99Var.getChildCount();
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
            View childAt = l99Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof ol5) {
                ((ol5) childAt).b(true, false);
            }
            r99 r99Var = this.a;
            if (r99Var != null && (r99Var.b || lx6Var.c)) {
                l99Var.getClass();
                long c = r99Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof ol5) {
                        ((ol5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    a0f a0fVar = (a0f) lx6Var.r;
                    if (a0fVar != null) {
                        a0fVar.d(view2);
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
                l99Var.addView(view3);
                ((a66) lx6Var.f).L(view3);
            }
            if (view3 instanceof ol5) {
                ((ol5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        a0f a0fVar2 = (a0f) lx6Var.r;
        if (a0fVar2 != null) {
            a0fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = l99Var.getHeight() - i17;
                height = i12 - l99Var.getHeight();
            }
            i9 = height + i14;
        }
        final int paddingBottom = l99Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) lx6Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) lx6Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        lx6Var.h = ofFloat;
        final boolean z2 = this.c;
        final int i18 = i9;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: m89
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                boolean z3;
                int i19;
                lx6 lx6Var2 = n89.this.e;
                l99 l99Var2 = (l99) lx6Var2.e;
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
                    if (view4.getY() + view4.getMeasuredHeight() >= 0.0f && y <= l99Var2.getMeasuredHeight()) {
                        if (z3) {
                            view4.setTranslationY((-i19) * floatValue);
                        } else {
                            view4.setTranslationY(i19 * floatValue);
                        }
                    }
                    i20++;
                }
                int paddingBottom2 = paddingBottom - l99Var2.getPaddingBottom();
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
                l99Var2.invalidate();
                p89 p89Var = (p89) lx6Var2.n;
                if (p89Var != null) {
                    p89Var.f();
                }
            }
        });
        ((ValueAnimator) lx6Var.h).addListener(new xf8(this, arrayList2, (byte) 6));
        if (!lx6Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / l99Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) lx6Var.h).setDuration(min);
            ((ValueAnimator) lx6Var.h).setInterpolator(t43.h);
        } else if (z) {
            ((ValueAnimator) lx6Var.h).setDuration(150L);
            ((ValueAnimator) lx6Var.h).setInterpolator(t43.g);
        } else {
            long measuredHeight2 = (long) (((i18 / l99Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) lx6Var.h).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) lx6Var.h).setInterpolator(t43.h);
        }
        ((ValueAnimator) lx6Var.h).start();
    }
}
