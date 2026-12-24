// default package

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class j16 {
    public static final ci3 c = new ci3(1);
    public static final ci3 d = new ci3(2);
    public final /* synthetic */ byte a;
    public int b;

    public j16() {
        this.a = (byte) 0;
        this.b = -1;
    }

    public static int c(int i, int i2) {
        int i3 = i & 789516;
        if (i3 == 0) {
            return i;
        }
        int i4 = i & (~i3);
        if (i2 != 0) {
            int i5 = i3 << 1;
            i4 |= (-789517) & i5;
            i3 = i5 & 789516;
        }
        return i4 | (i3 << 2);
    }

    public static String e(int i) {
        return "" + ((char) ((i >> 24) & xw7.d4)) + ((char) ((i >> 16) & xw7.d4)) + ((char) ((i >> 8) & xw7.d4)) + ((char) (i & xw7.d4));
    }

    public static int m(int i, int i2) {
        return i2 | i | (i2 << 8) | (i << 16);
    }

    public static void t(StringBuilder sb) {
        sb.delete(0, sb.length());
    }

    public void a(RecyclerView recyclerView, cj9 cj9Var) {
        View view = cj9Var.a;
        Object tag = view.getTag();
        if (tag instanceof Float) {
            float floatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = cvc.a;
            uuc.h(view, floatValue);
        }
        view.setTag(null);
        view.setTranslationX(0.0f);
        view.setTranslationY(0.0f);
    }

    public int b(int i, int i2) {
        int i3 = i & 3158064;
        if (i3 == 0) {
            return i;
        }
        int i4 = i & (~i3);
        if (i2 != 0) {
            int i5 = i3 >> 1;
            i4 |= (-3158065) & i5;
            i3 = i5 & 3158064;
        }
        return i4 | (i3 >> 2);
    }

    public long d(RecyclerView recyclerView, int i, float f, float f2) {
        li9 itemAnimator = recyclerView.getItemAnimator();
        return itemAnimator == null ? i == 8 ? 200L : 250L : i == 8 ? itemAnimator.j() : itemAnimator.d;
    }

    public int f(RecyclerView recyclerView, cj9 cj9Var) {
        return cj9Var.f != 3 ? m(0, 0) : m(3, 0);
    }

    public float h() {
        return 0.5f;
    }

    public final int j(int i, int i2, long j) {
        int i3 = this.b;
        if (i3 == -1) {
            i3 = bm.M(20.0f);
            this.b = i3;
        }
        int interpolation = (int) (c.getInterpolation(j <= 500 ? j / 500.0f : 1.0f) * ((int) (d.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)) * ((int) Math.signum(i2)) * i3)));
        return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
    }

    public boolean k() {
        return true;
    }

    public boolean l() {
        return !(this instanceof tx3);
    }

    public void n(Canvas canvas, RecyclerView recyclerView, cj9 cj9Var, float f, float f2, int i, boolean z) {
        View view = cj9Var.a;
        if (z && view.getTag() == null) {
            WeakHashMap weakHashMap = cvc.a;
            Float valueOf = Float.valueOf(uuc.e(view));
            int childCount = recyclerView.getChildCount();
            float f3 = 0.0f;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = cvc.a;
                    float e = uuc.e(childAt);
                    if (e > f3) {
                        f3 = e;
                    }
                }
            }
            uuc.h(view, f3 + 1.0f);
            view.setTag(valueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    public abstract boolean o(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2);

    public void p(RecyclerView recyclerView, cj9 cj9Var, cj9 cj9Var2, int i, int i2, int i3) {
        View view = cj9Var2.a;
        ni9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof cc6) {
            ((cc6) layoutManager).a1(cj9Var.a, view, i2, i3);
            return;
        }
        if (layoutManager.d()) {
            if (ni9.w(view) <= recyclerView.getPaddingLeft()) {
                recyclerView.B0(i);
            }
            if (ni9.x(view) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                recyclerView.B0(i);
            }
        }
        if (layoutManager.e()) {
            if (ni9.y(view) <= recyclerView.getPaddingTop()) {
                recyclerView.B0(i);
            }
            if (ni9.v(view) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                recyclerView.B0(i);
            }
        }
    }

    public String toString() {
        switch (this.a) {
            case 1:
                return e(this.b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ j16(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    public j16 s() {
        return this;
    }

    public float g(float f) {
        return f;
    }

    public float i(float f) {
        return f;
    }

    public void r(cj9 cj9Var) {
    }

    public void q(cj9 cj9Var, int i) {
    }
}
