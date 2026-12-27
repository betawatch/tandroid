// default package

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.text.TextPaint;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public abstract /* synthetic */ class dd9 {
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
        bo9 layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof vh6) {
            ((vh6) layoutManager).g1(0, 0);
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
        return f4 - ((f - f2) * f3);
    }

    public static int e(float f, float f2, int i) {
        return Math.max(i, Math.round(f / f2));
    }

    public static int f(float f, int i, int i2) {
        return i2 - (i - an.M(f));
    }

    public static int g(int i, int i2, int i3, int i4) {
        return ((i * i2) / i3) + i4;
    }

    public static d01 h(int i, bqd bqdVar, Context context, boolean z) {
        d01 d01Var = new d01(i, bqdVar, context, z);
        d01Var.D();
        return d01Var;
    }

    public static Bundle i(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt(str, i);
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

    public static void m(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.translate(f4, f3 - (f / f2));
    }

    public static void n(int i, String str, ArrayList arrayList) {
        arrayList.add(new ls9(i, str));
    }

    public static void o(TextPaint textPaint, float f) {
        textPaint.setTextSize(f);
        textPaint.setTypeface(an.o());
    }

    public static void p(TextView textView, int i, String str, int i2) {
        textView.setGravity(i);
        textView.setText(oo6.M0(i2, str));
    }

    public static void q(String str, String str2, int i, Object[] objArr, TextView textView) {
        textView.setText(an.X2(oo6.a0(str, str2, i, objArr)));
    }

    public static void r(String str, StringBuilder sb) {
        sb.append(str);
        lk4.b(sb.toString());
    }

    public static boolean s(String str, String str2, String str3) {
        return str3.contains(str + str2);
    }

    public static /* synthetic */ boolean t(TLRPC.TL_inputMediaUploadedDocument tL_inputMediaUploadedDocument) {
        return tL_inputMediaUploadedDocument != null;
    }

    public static float u(float f, float f2, float f3, float f4) {
        return (f3 - (f / f2)) * f4;
    }

    public static int v(float f, int i, int i2) {
        return an.M(f) + i + i2;
    }

    public static int w(int i, int i2, int i3, int i4) {
        return Math.max(i4, Math.min(Math.max(i, i2), i3));
    }

    public static int x(float f, int i, int i2) {
        return (an.M(f) * i) + i2;
    }

    public static int y(int i, int i2, int i3, int i4) {
        return Math.max(i4, Math.min(Math.min(i, i2), i3));
    }

    public static /* synthetic */ String z(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "null" : "SCREEN" : "TORCH" : "NONE";
    }
}
