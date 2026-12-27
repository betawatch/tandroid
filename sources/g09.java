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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class g09 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, q28.m1, q28.n1, q28.o1, q28.p1, q28.q1, q28.r1, q28.s1, q28.t1, q28.u1, q28.v1, q28.w1, q28.x1, q28.y1, q28.z1, q28.A1, q28.B1, q28.C1, q28.D1, q28.E1, q28.F1, q28.G1, 123, q28.H1, q28.I1, q28.J1, q28.K1, 128, q28.M1, q28.N1, q28.O1, q28.P1, q28.Q1, q28.R1, q28.S1, 136, 137, q28.T1};

    public static void A(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ boolean B(Object obj) {
        return obj != null;
    }

    public static int C(float f, int i, int i2) {
        return i2 - (an.M(f) + i);
    }

    public static int D(xu5 xu5Var, float f, int i) {
        xu5Var.getClass();
        return an.M(f) + i;
    }

    public static int E(float f, int i, int i2) {
        return (i - an.M(f)) / i2;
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

    public static int a(ay ayVar) {
        int boundLeft = ayVar.getBoundLeft();
        int boundRight = ayVar.getBoundRight();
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
        return View.MeasureSpec.makeMeasureSpec(i - an.M(f), i2);
    }

    public static int h(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    public static int i(xu5 xu5Var, float f, int i) {
        xu5Var.getClass();
        return i - an.M(f);
    }

    public static d01 j(Activity activity, boolean z, int i, bqd bqdVar) {
        d01 d01Var = new d01(i, bqdVar, activity, z);
        d01Var.D();
        return d01Var;
    }

    public static tw2 k(String str, int i, int i2, int i3, zw2 zw2Var) {
        sw2 b = rw2.b();
        b.b = str;
        b.w(i);
        b.x(i2, i3);
        return b.v(zw2Var);
    }

    public static tw2 l(String str, String str2, int i, zw2 zw2Var) {
        sw2 b = rw2.b();
        b.b = str;
        b.c = str2;
        b.w(i);
        return b.v(zw2Var);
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
        flf.g(str2, str + i);
    }

    public static void r(long j, StringBuilder sb) {
        sb.append(j);
        lk4.b(sb.toString());
    }

    public static void s(eo0 eo0Var, float f, float f2) {
        eo0Var.s(f);
        eo0Var.r(an.M(f2));
    }

    public static void t(ViewPropertyAnimator viewPropertyAnimator, float f, long j) {
        viewPropertyAnimator.alpha(f).setDuration(j).start();
    }

    public static void u(ViewPropertyAnimator viewPropertyAnimator, c93 c93Var, long j) {
        viewPropertyAnimator.setInterpolator(c93Var).setDuration(j).start();
    }

    public static void v(FrameLayout frameLayout, bqd bqdVar, TLRPC.TL_error tL_error, boolean z) {
        new w51(frameLayout, bqdVar).g0(tL_error, z);
    }

    public static void w(TextView textView, int i, float f) {
        textView.setTypeface(an.o());
        textView.setTextSize(i, f);
    }

    public static void x(TextView textView, int i, float f, int i2, int i3) {
        textView.setTextSize(i, f);
        textView.setLines(i2);
        textView.setMaxLines(i3);
    }

    public static void y(TextView textView, int i, bqd bqdVar, String str, int i2) {
        hrd.X(textView, i, bqdVar);
        textView.setText(oo6.M0(i2, str));
    }

    public static void z(String str, int i, AlertDialog$Builder alertDialog$Builder, ve veVar) {
        alertDialog$Builder.g(oo6.M0(i, str), veVar);
        alertDialog$Builder.o();
    }
}
