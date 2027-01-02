// default package

import android.app.Activity;
import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Random;
import org.telegram.ui.ActionBar.AlertDialog$Builder;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class qm8 {
    public static final /* synthetic */ int[] a = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 92, 93, 94, 95, 96, 97, 98, 99, 100, 101, jq7.m1, jq7.n1, jq7.o1, jq7.p1, jq7.q1, jq7.r1, jq7.s1, jq7.t1, jq7.u1, jq7.v1, jq7.w1, jq7.x1, jq7.y1, jq7.z1, jq7.A1, jq7.B1, jq7.C1, jq7.D1, jq7.E1, jq7.F1, jq7.G1, 123, jq7.H1, jq7.I1, jq7.J1, jq7.K1, 128, jq7.M1, jq7.N1, jq7.O1, jq7.P1, jq7.Q1, jq7.R1, jq7.S1, 136, 137, jq7.T1};

    public static void A(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static /* synthetic */ boolean B(Object obj) {
        return obj != null;
    }

    public static int C(float f, int i, int i2) {
        return i2 - (pm.M(f) + i);
    }

    public static int D(ik5 ik5Var, float f, int i) {
        ik5Var.getClass();
        return pm.M(f) + i;
    }

    public static int E(float f, int i, int i2) {
        return (i - pm.M(f)) / i2;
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

    public static int a(ix ixVar) {
        int boundLeft = ixVar.getBoundLeft();
        int boundRight = ixVar.getBoundRight();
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
        return View.MeasureSpec.makeMeasureSpec(i - pm.M(f), i2);
    }

    public static int h(int i, int i2, int i3, int i4) {
        return ((i - i2) / i3) + i4;
    }

    public static int i(ik5 ik5Var, float f, int i) {
        ik5Var.getClass();
        return i - pm.M(f);
    }

    public static ny0 j(Activity activity, boolean z, int i, ave aveVar) {
        ny0 ny0Var = new ny0(i, aveVar, activity, z);
        ny0Var.D();
        return ny0Var;
    }

    public static ur2 k(int i, int i2, int i3, qg2 qg2Var, String str) {
        tr2 b = sr2.b();
        b.b = str;
        b.w(i);
        b.x(i2, i3);
        return b.v(qg2Var);
    }

    public static ur2 l(String str, String str2, int i, qg2 qg2Var) {
        tr2 b = sr2.b();
        b.b = str;
        b.c = str2;
        b.w(i);
        return b.v(qg2Var);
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
        dog.g(str2, str + i);
    }

    public static void r(long j, StringBuilder sb) {
        sb.append(j);
        xc4.b(sb.toString());
    }

    public static void s(zm0 zm0Var, float f, float f2) {
        zm0Var.s(f);
        zm0Var.r(pm.M(f2));
    }

    public static void t(ViewPropertyAnimator viewPropertyAnimator, float f, long j) {
        viewPropertyAnimator.alpha(f).setDuration(j).start();
    }

    public static void u(ViewPropertyAnimator viewPropertyAnimator, q33 q33Var, long j) {
        viewPropertyAnimator.setInterpolator(q33Var).setDuration(j).start();
    }

    public static void v(FrameLayout frameLayout, ave aveVar, bvb bvbVar, boolean z) {
        new d41(frameLayout, aveVar).f0(bvbVar, z);
    }

    public static void w(TextView textView, int i, float f) {
        textView.setTypeface(pm.o());
        textView.setTextSize(i, f);
    }

    public static void x(TextView textView, int i, float f, int i2, int i3) {
        textView.setTextSize(i, f);
        textView.setLines(i2);
        textView.setMaxLines(i3);
    }

    public static void y(TextView textView, int i, ave aveVar, String str, int i2) {
        fwe.X(textView, i, aveVar);
        textView.setText(md6.M0(i2, str));
    }

    public static void z(String str, int i, AlertDialog$Builder alertDialog$Builder, te teVar) {
        alertDialog$Builder.g(md6.M0(i, str), teVar);
        alertDialog$Builder.o();
    }
}
