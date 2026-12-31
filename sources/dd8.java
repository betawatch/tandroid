// default package

import android.content.Context;
import android.os.Bundle;
import android.text.TextPaint;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class dd8 {
    public static /* synthetic */ String A(int i) {
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "null" : "ERROR" : "CANCELLED" : "AUDIO_REMOVED" : "TRIMMED";
    }

    public static /* synthetic */ String B(int i) {
        switch (i) {
            case 1:
                return "IDLE";
            case 2:
                return "STARTING";
            case 3:
                return "RECORDING";
            case 4:
                return "PAUSING";
            case 5:
                return "PREVIEWING";
            case 6:
                return "RESUMING";
            case 7:
                return "FINISHING";
            case 8:
                return "COMPLETED";
            case 9:
                return "ERROR";
            case 10:
                return "RELEASED";
            default:
                return "null";
        }
    }

    public static void a(RecyclerView recyclerView) {
        recyclerView.I0();
        cc9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof l86) {
            ((l86) layoutManager).g1(0, 0);
        } else {
            recyclerView.B0(0);
        }
    }

    public static int b(int i, int i2, int i3, int i4) {
        return i | i2 | i3 | 128 | i4;
    }

    public static boolean c(int i, boolean z) {
        int i2 = i & 7;
        if (i2 != 4) {
            return z && i2 == 3;
        }
        return true;
    }

    public static float d(float f, float f2, float f3, float f4) {
        return Math.min(f4, (f / f2) + f3);
    }

    public static int e(float f, int i, int i2) {
        return i2 - (i - pm.M(f));
    }

    public static int f(int i, int i2, int i3, int i4) {
        return ((i * i2) / i3) + i4;
    }

    public static sy0 g(int i, wue wueVar, Context context, boolean z) {
        sy0 sy0Var = new sy0(i, wueVar, context, z);
        sy0Var.D();
        return sy0Var;
    }

    public static Bundle h(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(str, i);
        return bundle;
    }

    public static Bundle i(long j, String str) {
        Bundle bundle = new Bundle();
        bundle.putLong(str, j);
        return bundle;
    }

    public static LinearLayout j(Context context, int i) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(i);
        return linearLayout;
    }

    public static TextView k(Context context, int i, float f) {
        TextView textView = new TextView(context);
        textView.setTextSize(i, f);
        return textView;
    }

    public static TextView l(LinearLayout linearLayout, TextView textView, LinearLayout.LayoutParams layoutParams, Context context) {
        linearLayout.addView(textView, layoutParams);
        return new TextView(context);
    }

    public static void m(int i, String str, ArrayList arrayList) {
        arrayList.add(new mg9(i, str));
    }

    public static void n(TextPaint textPaint, float f) {
        textPaint.setTextSize(f);
        textPaint.setTypeface(pm.o());
    }

    public static void o(TextView textView, int i, String str, int i2) {
        textView.setGravity(i);
        textView.setText(rf6.M0(i2, str));
    }

    public static void p(String str, String str2, int i, Object[] objArr, TextView textView) {
        textView.setText(pm.X2(rf6.a0(str, str2, i, objArr)));
    }

    public static void q(String str, StringBuilder sb) {
        sb.append(str);
        qe4.b(sb.toString());
    }

    public static void r(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static /* synthetic */ boolean s(n3c n3cVar) {
        return n3cVar != null;
    }

    public static boolean t(String str, String str2, String str3) {
        return str3.contains(str + str2);
    }

    public static float u(float f, float f2, float f3, float f4) {
        return f4 - ((f - f2) * f3);
    }

    public static int v(float f, int i, int i2) {
        return pm.M(f) + i + i2;
    }

    public static int w(int i, int i2, int i3, int i4) {
        return Math.max(i4, Math.min(Math.max(i, i2), i3));
    }

    public static int x(float f, int i, int i2) {
        return (pm.M(f) * i) + i2;
    }

    public static int y(int i, int i2, int i3, int i4) {
        return Math.max(i4, Math.min(Math.min(i, i2), i3));
    }

    public static /* synthetic */ String z(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "SCREEN" : "TORCH" : "NONE";
    }
}
