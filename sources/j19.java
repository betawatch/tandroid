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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class j19 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, j38.m1, j38.n1, j38.o1, j38.p1, j38.q1, j38.r1, j38.s1, j38.t1, j38.u1, j38.v1, j38.w1, j38.x1, j38.y1, j38.z1, j38.A1, j38.B1, j38.C1, j38.D1, j38.E1, j38.F1, j38.G1, 123, j38.H1, j38.I1, j38.J1, j38.K1, 128, j38.M1, j38.N1, j38.O1, j38.P1, j38.Q1, j38.R1, j38.S1, 136, 137, j38.T1};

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

    public static int D(iv5 iv5Var, float f, int i) {
        iv5Var.getClass();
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

    public static int i(iv5 iv5Var, float f, int i) {
        iv5Var.getClass();
        return i - cn.M(f);
    }

    public static i01 j(Activity activity, boolean z, int i, h8c h8cVar) {
        i01 i01Var = new i01(i, h8cVar, activity, z);
        i01Var.E();
        return i01Var;
    }

    public static cx2 k(String str, int i, int i2, int i3, ix2 ix2Var) {
        bx2 b = ax2.b();
        b.b = str;
        b.w(i);
        b.x(i2, i3);
        return b.v(ix2Var);
    }

    public static cx2 l(String str, String str2, int i, ix2 ix2Var) {
        bx2 b = ax2.b();
        b.b = str;
        b.c = str2;
        b.w(i);
        return b.v(ix2Var);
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
        j3e.g(str2, str + i);
    }

    public static void r(long j, StringBuilder sb) {
        sb.append(j);
        tk4.b(sb.toString());
    }

    public static void s(io0 io0Var, float f, float f2) {
        io0Var.s(f);
        io0Var.r(cn.M(f2));
    }

    public static void t(ViewPropertyAnimator viewPropertyAnimator, float f, long j) {
        viewPropertyAnimator.alpha(f).setDuration(j).start();
    }

    public static void u(ViewPropertyAnimator viewPropertyAnimator, m93 m93Var, long j) {
        viewPropertyAnimator.setInterpolator(m93Var).setDuration(j).start();
    }

    public static void v(FrameLayout frameLayout, h8c h8cVar, TLRPC.TL_error tL_error, boolean z) {
        new d61(frameLayout, h8cVar).g0(tL_error, z);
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

    public static void y(TextView textView, int i, h8c h8cVar, String str, int i2) {
        n9c.X(textView, i, h8cVar);
        textView.setText(xo6.M0(i2, str));
    }

    public static void z(String str, int i, AlertDialog$Builder alertDialog$Builder, we weVar) {
        alertDialog$Builder.g(xo6.M0(i, str), weVar);
        alertDialog$Builder.o();
    }
}
