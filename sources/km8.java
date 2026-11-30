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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class km8 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, ep7.m1, ep7.n1, ep7.o1, ep7.p1, ep7.q1, ep7.r1, ep7.s1, ep7.t1, ep7.u1, ep7.v1, ep7.w1, ep7.x1, ep7.y1, ep7.z1, ep7.A1, ep7.B1, ep7.C1, ep7.D1, ep7.E1, 121, ep7.F1, ep7.G1, ep7.H1, ep7.I1, ep7.J1, ep7.K1, 128, ep7.M1, ep7.N1, ep7.O1, ep7.P1, ep7.Q1, 134, 135, ep7.R1, ep7.S1, ep7.T1};

    public static /* synthetic */ boolean A(Object obj) {
        return obj != null;
    }

    public static int B(float f, int i, int i2) {
        return i2 - (gl.M(f) + i);
    }

    public static int C(wj5 wj5Var, float f, int i) {
        wj5Var.getClass();
        return gl.M(f) + i;
    }

    public static int D(float f, int i, int i2) {
        return (i - gl.M(f)) / i2;
    }

    public static int E(float f, int i, int i2) {
        return View.MeasureSpec.makeMeasureSpec(gl.M(f) + i, i2);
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

    public static int a(dw dwVar) {
        int boundLeft = dwVar.getBoundLeft();
        int boundRight = dwVar.getBoundRight();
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
        return View.MeasureSpec.makeMeasureSpec(i - gl.M(f), i2);
    }

    public static int g(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    public static int h(wj5 wj5Var, float f, int i) {
        wj5Var.getClass();
        return i - gl.M(f);
    }

    public static nx0 i(Activity activity, boolean z, int i, kqb kqbVar) {
        nx0 nx0Var = new nx0(i, kqbVar, activity, z);
        nx0Var.J();
        return nx0Var;
    }

    public static ms2 j(String str, int i, int i2, int i3, ss2 ss2Var) {
        ls2 b = ks2.b();
        b.b = str;
        b.w(i);
        b.x(i2, i3);
        return b.v(ss2Var);
    }

    public static ms2 k(String str, String str2, int i, ss2 ss2Var) {
        ls2 b = ks2.b();
        b.b = str;
        b.c = str2;
        b.w(i);
        return b.v(ss2Var);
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

    public static void q(long j, StringBuilder sb) {
        sb.append(j);
        yc4.b(sb.toString());
    }

    public static void r(jl0 jl0Var, float f, float f2) {
        jl0Var.s(f);
        jl0Var.r(gl.M(f2));
    }

    public static void s(ViewPropertyAnimator viewPropertyAnimator, float f, long j) {
        viewPropertyAnimator.alpha(f).setDuration(j).start();
    }

    public static void t(ViewPropertyAnimator viewPropertyAnimator, t43 t43Var, long j) {
        viewPropertyAnimator.setInterpolator(t43Var).setDuration(j).start();
    }

    public static void u(FrameLayout frameLayout, kqb kqbVar, TLRPC.TL_error tL_error, boolean z) {
        new e31(frameLayout, kqbVar).g0(tL_error, z);
    }

    public static void v(TextView textView, int i, float f) {
        textView.setTypeface(gl.o());
        textView.setTextSize(i, f);
    }

    public static void w(TextView textView, int i, float f, int i2, int i3) {
        textView.setTextSize(i, f);
        textView.setLines(i2);
        textView.setMaxLines(i3);
    }

    public static void x(TextView textView, int i, kqb kqbVar, String str, int i2) {
        nrb.X(textView, i, kqbVar);
        textView.setText(sc6.M0(i2, str));
    }

    public static void y(String str, int i, AlertDialog$Builder alertDialog$Builder, ed edVar) {
        alertDialog$Builder.g(sc6.M0(i, str), edVar);
        alertDialog$Builder.o();
    }

    public static void z(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }
}
