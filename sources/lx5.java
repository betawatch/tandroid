// default package

import android.graphics.Canvas;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public abstract class lx5 {
    public static final ng3 c = new ng3(1);
    public static final ng3 d = new ng3(2);
    public final /* synthetic */ byte a;
    public int b;

    public lx5() {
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
        return "" + ((char) ((i >> 24) & nr7.d4)) + ((char) ((i >> 16) & nr7.d4)) + ((char) ((i >> 8) & nr7.d4)) + ((char) (i & nr7.d4));
    }

    public static int m(int i, int i2) {
        return i2 | i | (i2 << 8) | (i << 16);
    }

    public static void t(StringBuilder sb) {
        sb.delete(0, sb.length());
    }

    public void a(RecyclerView recyclerView, yc9 yc9Var) {
        View view = yc9Var.a;
        Object tag = view.getTag();
        if (tag instanceof Float) {
            float floatValue = ((Float) tag).floatValue();
            WeakHashMap weakHashMap = lmc.a;
            dmc.h(view, floatValue);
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
        gc9 itemAnimator = recyclerView.getItemAnimator();
        return itemAnimator == null ? i == 8 ? 200L : 250L : i == 8 ? itemAnimator.j() : itemAnimator.d;
    }

    public int f(RecyclerView recyclerView, yc9 yc9Var) {
        return yc9Var.f != 3 ? m(0, 0) : m(3, 0);
    }

    public float h() {
        return 0.5f;
    }

    public final int j(int i, int i2, long j) {
        int i3 = this.b;
        if (i3 == -1) {
            i3 = gl.M(20.0f);
            this.b = i3;
        }
        int interpolation = (int) (c.getInterpolation(j <= 500 ? j / 500.0f : 1.0f) * ((int) (d.getInterpolation(Math.min(1.0f, (Math.abs(i2) * 1.0f) / i)) * ((int) Math.signum(i2)) * i3)));
        return interpolation == 0 ? i2 > 0 ? 1 : -1 : interpolation;
    }

    public boolean k() {
        return true;
    }

    public boolean l() {
        return !(this instanceof aw3);
    }

    public void n(Canvas canvas, RecyclerView recyclerView, yc9 yc9Var, float f, float f2, int i, boolean z) {
        View view = yc9Var.a;
        if (z && view.getTag() == null) {
            WeakHashMap weakHashMap = lmc.a;
            Float valueOf = Float.valueOf(dmc.e(view));
            int childCount = recyclerView.getChildCount();
            float f3 = 0.0f;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = recyclerView.getChildAt(i2);
                if (childAt != view) {
                    WeakHashMap weakHashMap2 = lmc.a;
                    float e = dmc.e(childAt);
                    if (e > f3) {
                        f3 = e;
                    }
                }
            }
            dmc.h(view, f3 + 1.0f);
            view.setTag(valueOf);
        }
        view.setTranslationX(f);
        view.setTranslationY(f2);
    }

    public abstract boolean o(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2);

    public void p(RecyclerView recyclerView, yc9 yc9Var, yc9 yc9Var2, int i, int i2, int i3) {
        View view = yc9Var2.a;
        jc9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof b86) {
            ((b86) layoutManager).a1(yc9Var.a, view, i2, i3);
            return;
        }
        if (layoutManager.d()) {
            if (jc9.w(view) <= recyclerView.getPaddingLeft()) {
                recyclerView.z0(i);
            }
            if (jc9.x(view) >= recyclerView.getWidth() - recyclerView.getPaddingRight()) {
                recyclerView.z0(i);
            }
        }
        if (layoutManager.e()) {
            if (jc9.y(view) <= recyclerView.getPaddingTop()) {
                recyclerView.z0(i);
            }
            if (jc9.v(view) >= recyclerView.getHeight() - recyclerView.getPaddingBottom()) {
                recyclerView.z0(i);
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

    public /* synthetic */ lx5(int i, byte b) {
        this.a = b;
        this.b = i;
    }

    public lx5 s() {
        return this;
    }

    public float g(float f) {
        return f;
    }

    public float i(float f) {
        return f;
    }

    public void r(yc9 yc9Var) {
    }

    public void q(yc9 yc9Var, int i) {
    }
}
