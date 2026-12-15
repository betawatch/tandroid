// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Random;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class dt8 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, sv7.m1, sv7.n1, sv7.o1, sv7.p1, sv7.q1, sv7.r1, sv7.s1, sv7.t1, sv7.u1, sv7.v1, sv7.w1, sv7.x1, sv7.y1, sv7.z1, sv7.A1, sv7.B1, sv7.C1, sv7.D1, sv7.E1, sv7.F1, sv7.G1, 123, sv7.H1, sv7.I1, sv7.J1, sv7.K1, 128, sv7.M1, sv7.N1, sv7.O1, sv7.P1, sv7.Q1, sv7.R1, sv7.S1, 136, 137, sv7.T1};

    public static void A(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ boolean B(Object obj) {
        return obj != null;
    }

    public static int C(float f, int i, int i2) {
        return i2 - (bm.M(f) + i);
    }

    public static int D(hp5 hp5Var, float f, int i) {
        hp5Var.getClass();
        return bm.M(f) + i;
    }

    public static int E(float f, int i, int i2) {
        return (i - bm.M(f)) / i2;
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

    public static int a(ax axVar) {
        int boundLeft = axVar.getBoundLeft();
        int boundRight = axVar.getBoundRight();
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

    public static float e(Random random, float f, float f2) {
        return (random.nextFloat() * f) + f2;
    }

    public static int f(float f, int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(i - bm.M(f), i2);
    }

    public static int g(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    public static int h(hp5 hp5Var, float f, int i) {
        hp5Var.getClass();
        return i - bm.M(f);
    }

    public static vy0 i(Activity activity, boolean z, int i, ayb aybVar) {
        vy0 vy0Var = new vy0(i, aybVar, activity, z);
        vy0Var.G();
        return vy0Var;
    }

    public static su2 j(String str, int i, int i2, int i3, yu2 yu2Var) {
        ru2 e = ds1.e();
        e.b = str;
        e.w(i);
        e.x(i2, i3);
        return e.v(yu2Var);
    }

    public static su2 k(String str, String str2, int i, yu2 yu2Var) {
        ru2 e = ds1.e();
        e.b = str;
        e.c = str2;
        e.w(i);
        return e.v(yu2Var);
    }

    public static TextView l(FrameLayout frameLayout, TextView textView, FrameLayout.LayoutParams layoutParams, Context context) {
        frameLayout.addView(textView, layoutParams);
        return new TextView(context);
    }

    public static TextView m(LinearLayout linearLayout, TextView textView, LinearLayout.LayoutParams layoutParams, Context context) {
        linearLayout.addView(textView, layoutParams);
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
        lqd.f(str2, str + i);
    }

    public static void r(long j, StringBuilder sb) {
        sb.append(j);
        cg4.b(sb.toString());
    }

    public static void s(rm0 rm0Var, float f, float f2) {
        rm0Var.s(f);
        rm0Var.r(bm.M(f2));
    }

    public static void t(ViewPropertyAnimator viewPropertyAnimator, float f, long j) {
        viewPropertyAnimator.alpha(f).setDuration(j).start();
    }

    public static void u(ViewPropertyAnimator viewPropertyAnimator, f73 f73Var, long j) {
        viewPropertyAnimator.setInterpolator(f73Var).setDuration(j).start();
    }

    public static void v(FrameLayout frameLayout, ayb aybVar, TLRPC.TL_error tL_error, boolean z) {
        new m41(frameLayout, aybVar).g0(tL_error, z);
    }

    public static void w(TextView textView, int i, float f) {
        textView.setTypeface(bm.o());
        textView.setTextSize(i, f);
    }

    public static void x(TextView textView, int i, float f, int i2, int i3) {
        textView.setTextSize(i, f);
        textView.setLines(i2);
        textView.setMaxLines(i3);
    }

    public static void y(TextView textView, int i, ayb aybVar, String str, int i2) {
        gzb.X(textView, i, aybVar);
        textView.setText(ii6.M0(i2, str));
    }

    public static void z(String str, int i, AlertDialog$Builder alertDialog$Builder, vd vdVar) {
        alertDialog$Builder.g(ii6.M0(i, str), vdVar);
        alertDialog$Builder.o();
    }
}
