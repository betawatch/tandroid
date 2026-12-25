// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Random;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class k09 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, v28.m1, v28.n1, v28.o1, v28.p1, v28.q1, v28.r1, v28.s1, v28.t1, v28.u1, v28.v1, v28.w1, v28.x1, v28.y1, v28.z1, v28.A1, v28.B1, v28.C1, v28.D1, v28.E1, v28.F1, v28.G1, 123, v28.H1, v28.I1, v28.J1, v28.K1, 128, v28.M1, v28.N1, v28.O1, v28.P1, v28.Q1, v28.R1, v28.S1, 136, 137, v28.T1};

    public static void A(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ boolean B(Object obj) {
        return obj != null;
    }

    public static int C(float f, int i, int i2) {
        return i2 - (cn.M(f) + i);
    }

    public static int D(ev5 ev5Var, float f, int i) {
        ev5Var.getClass();
        return cn.M(f) + i;
    }

    public static int E(float f, int i, int i2) {
        return (i - cn.M(f)) / i2;
    }

    public static /* synthetic */ int F(int i) {
        if (i != 0) {
            return i - 1;
        }
        throw null;
    }

    public static /* synthetic */ int[] G(int i) {
        int[] iArr = new int[i];
        System.arraycopy(a, 0, iArr, 0, i);
        return iArr;
    }

    public static int a(dy dyVar) {
        int boundLeft = dyVar.getBoundLeft();
        int boundRight = dyVar.getBoundRight();
        if (boundLeft < 0 || boundRight < 0 || boundRight < boundLeft) {
            return -1;
        }
        return boundRight - boundLeft;
    }

    public static /* synthetic */ Integer b(int i) {
        if (i == 0) {
            return null;
        }
        return Integer.valueOf(i - 1);
    }

    public static /* synthetic */ boolean c(int i, int i2) {
        if (i != 0) {
            return i == i2;
        }
        throw null;
    }

    public static double d(double d, double d2, double d3) {
        return (Math.cos(d) * d2) + d3;
    }

    public static float e(TextView textView, TextPaint textPaint) {
        return textPaint.measureText(textView.getText().toString());
    }

    public static float f(Random random, float f, float f2) {
        return (random.nextFloat() * f) + f2;
    }

    public static int g(float f, int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(i - cn.M(f), i2);
    }

    public static int h(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    public static int i(ev5 ev5Var, float f, int i) {
        ev5Var.getClass();
        return i - cn.M(f);
    }

    public static h01 j(Activity activity, boolean z, int i, z6c z6cVar) {
        h01 h01Var = new h01(i, z6cVar, activity, z);
        h01Var.E();
        return h01Var;
    }

    public static ax2 k(String str, int i, int i2, int i3, gx2 gx2Var) {
        zw2 b = yw2.b();
        b.b = str;
        b.w(i);
        b.x(i2, i3);
        return b.v(gx2Var);
    }

    public static ax2 l(String str, String str2, int i, gx2 gx2Var) {
        zw2 b = yw2.b();
        b.b = str;
        b.c = str2;
        b.w(i);
        return b.v(gx2Var);
    }

    public static TextView m(FrameLayout frameLayout, TextView textView, FrameLayout.LayoutParams layoutParams, Context context) {
        frameLayout.addView(textView, layoutParams);
        return new TextView(context);
    }

    public static String n(long j, String str, String str2) {
        return str + j + str2;
    }

    public static StringBuilder o(long j, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(j);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder p(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void q(int i, String str, String str2) {
        b2e.g(str2, str + i);
    }

    public static void r(long j, StringBuilder sb) {
        sb.append(j);
        rk4.b(sb.toString());
    }

    public static void s(ho0 ho0Var, float f, float f2) {
        ho0Var.s(f);
        ho0Var.r(cn.M(f2));
    }

    public static void t(ViewPropertyAnimator viewPropertyAnimator, float f, long j) {
        viewPropertyAnimator.alpha(f).setDuration(j).start();
    }

    public static void u(ViewPropertyAnimator viewPropertyAnimator, k93 k93Var, long j) {
        viewPropertyAnimator.setInterpolator(k93Var).setDuration(j).start();
    }

    public static void v(FrameLayout frameLayout, z6c z6cVar, TLRPC.TL_error tL_error, boolean z) {
        new b61(frameLayout, z6cVar).g0(tL_error, z);
    }

    public static void w(TextView textView, int i, float f) {
        textView.setTypeface(cn.o());
        textView.setTextSize(i, f);
    }

    public static void x(TextView textView, int i, float f, int i2, int i3) {
        textView.setTextSize(i, f);
        textView.setLines(i2);
        textView.setMaxLines(i3);
    }

    public static void y(TextView textView, int i, z6c z6cVar, String str, int i2) {
        f8c.X(textView, i, z6cVar);
        textView.setText(uo6.M0(i2, str));
    }

    public static void z(String str, int i, AlertDialog$Builder alertDialog$Builder, we weVar) {
        alertDialog$Builder.g(uo6.M0(i, str), weVar);
        alertDialog$Builder.o();
    }
}
