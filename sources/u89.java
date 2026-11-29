// default package

import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class u89 implements View.OnLayoutChangeListener {
    public final /* synthetic */ aa9 a;
    public final /* synthetic */ ArrayList b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ v89 d;
    public final /* synthetic */ ey6 e;

    public u89(ey6 ey6Var, aa9 aa9Var, ArrayList arrayList, boolean z, v89 v89Var) {
        this.e = ey6Var;
        this.a = aa9Var;
        this.b = arrayList;
        this.c = z;
        this.d = v89Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        final ArrayList arrayList;
        int height;
        int i9;
        long min;
        View view2;
        ey6 ey6Var = this.e;
        HashMap hashMap = (HashMap) ey6Var.w;
        u99 u99Var = (u99) ey6Var.e;
        u99Var.removeOnLayoutChangeListener(this);
        final ArrayList arrayList2 = new ArrayList();
        u99Var.E0();
        int childCount = u99Var.getChildCount();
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
            View childAt = u99Var.getChildAt(i10);
            arrayList2.add(childAt);
            if (childAt.getTop() < i11) {
                i11 = childAt.getTop();
            }
            if (childAt.getBottom() > i12) {
                i12 = childAt.getBottom();
            }
            if (childAt instanceof jm5) {
                ((jm5) childAt).b(true, false);
            }
            aa9 aa9Var = this.a;
            if (aa9Var != null && (aa9Var.b || ey6Var.c)) {
                u99Var.getClass();
                long c = aa9Var.c(RecyclerView.S(childAt));
                if (hashMap.containsKey(Long.valueOf(c)) && (view2 = (View) hashMap.get(Long.valueOf(c))) != 0) {
                    if (view2 instanceof jm5) {
                        ((jm5) view2).b(false, false);
                    }
                    arrayList.remove(view2);
                    m0f m0fVar = (m0f) ey6Var.r;
                    if (m0fVar != null) {
                        m0fVar.d(view2);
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
                u99Var.addView(view3);
                ((v66) ey6Var.f).L(view3);
            }
            if (view3 instanceof jm5) {
                ((jm5) view3).b(true, true);
            }
        }
        int i17 = i16 == Integer.MAX_VALUE ? 0 : i16;
        m0f m0fVar2 = (m0f) ey6Var.r;
        if (m0fVar2 != null) {
            m0fVar2.b();
        }
        if (arrayList.isEmpty()) {
            i9 = Math.abs(i13);
        } else {
            if (this.c) {
                height = -i11;
            } else {
                i14 = u99Var.getHeight() - i17;
                height = i12 - u99Var.getHeight();
            }
            i9 = height + i14;
        }
        final int paddingBottom = u99Var.getPaddingBottom();
        ValueAnimator valueAnimator = (ValueAnimator) ey6Var.h;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            ((ValueAnimator) ey6Var.h).cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ey6Var.h = ofFloat;
        final boolean z2 = this.c;
        final int i18 = i9;
        ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: t89
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                boolean z3;
                int i19;
                ey6 ey6Var2 = u89.this.e;
                u99 u99Var2 = (u99) ey6Var2.e;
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
                    if (view4.getY() + view4.getMeasuredHeight() >= 0.0f && y <= u99Var2.getMeasuredHeight()) {
                        if (z3) {
                            view4.setTranslationY((-i19) * floatValue);
                        } else {
                            view4.setTranslationY(i19 * floatValue);
                        }
                    }
                    i20++;
                }
                int paddingBottom2 = paddingBottom - u99Var2.getPaddingBottom();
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
                u99Var2.invalidate();
                w89 w89Var = (w89) ey6Var2.n;
                if (w89Var != null) {
                    w89Var.f();
                }
            }
        });
        ((ValueAnimator) ey6Var.h).addListener(new gg8((Object) this, (Object) arrayList2, (byte) 6));
        if (!ey6Var.d) {
            if (z) {
                min = 600;
            } else {
                long measuredHeight = (long) (((i18 / u99Var.getMeasuredHeight()) + 1.0f) * 200.0f);
                min = Math.min(measuredHeight >= 300 ? measuredHeight : 300L, 1300L);
            }
            ((ValueAnimator) ey6Var.h).setDuration(min);
            ((ValueAnimator) ey6Var.h).setInterpolator(r53.h);
        } else if (z) {
            ((ValueAnimator) ey6Var.h).setDuration(150L);
            ((ValueAnimator) ey6Var.h).setInterpolator(r53.g);
        } else {
            long measuredHeight2 = (long) (((i18 / u99Var.getMeasuredHeight()) + 1.0f) * 200.0f);
            ((ValueAnimator) ey6Var.h).setDuration(Math.min(measuredHeight2 >= 300 ? measuredHeight2 : 300L, 1300L));
            ((ValueAnimator) ey6Var.h).setInterpolator(r53.h);
        }
        ((ValueAnimator) ey6Var.h).start();
    }
}
