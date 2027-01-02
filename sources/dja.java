// default package

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.res.TypedArray;
import android.drm.DrmManagerClient;
import android.graphics.Canvas;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import android.text.TextPaint;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.TLEnum;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract /* synthetic */ class dja {
    public static float A(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static float B(float f, float f2, float f3, float f4) {
        return f * f2 * f3 * f4;
    }

    public static jqf a(nqf nqfVar, xh2 xh2Var, i13 i13Var) {
        i13Var.getClass();
        Class a = xh2Var.a();
        a.getClass();
        return nqfVar.t(a, i13Var);
    }

    public static boolean b(TLEnum tLEnum, TLObject tLObject) {
        return (tLObject instanceof TLEnumObject) && ((TLEnumObject) tLObject).value == tLEnum;
    }

    public static w33 c(mcb mcbVar, byte[] bArr, int i) {
        vp5 p = xp5.p();
        mcbVar.S(bArr, 0, i, lcb.c, new d4b((Object) p, (byte) 4));
        return new w33(p.g());
    }

    public static void d(p8f p8fVar, r18 r18Var, int i) {
        p8fVar.b(r18Var, i, 0);
    }

    public static float e(float f, float f2, float f3, float f4) {
        return (f3 - (f / f2)) * f4;
    }

    public static int f(float f, float f2, int i) {
        return Math.max(i, Math.round(f / f2));
    }

    public static e61 g(int i, ave aveVar, Context context, boolean z) {
        e61 e61Var = new e61(aveVar, context, z);
        e61Var.setRoundRadius(i);
        return e61Var;
    }

    public static TextPaint h(TextPaint textPaint, int i) {
        textPaint.setTypeface(pm.o());
        return new TextPaint(i);
    }

    public static TextView i(LinearLayout linearLayout, TextView textView, LinearLayout.LayoutParams layoutParams, Context context) {
        linearLayout.addView(textView, layoutParams);
        return new TextView(context);
    }

    public static String j(int i, String str) {
        return str + i;
    }

    public static String k(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String l(StringBuilder sb, String str, x98 x98Var) {
        sb.append(str);
        return x98Var.f(sb.toString());
    }

    public static StringBuilder m(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder n(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static UnsupportedOperationException o(Parcel parcel) {
        jug.b(parcel);
        return new UnsupportedOperationException();
    }

    public static HashMap p(Class cls, rjg rjgVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, rjgVar);
        return hashMap;
    }

    public static void q(float f, float f2, float f3, float f4, Canvas canvas) {
        canvas.translate(f4, f3 - (f / f2));
    }

    public static void r(int i, e eVar) {
        eVar.presentFragment(new ThemeActivity(i));
    }

    public static void s(vo4 vo4Var, p8f p8fVar) {
        p8fVar.g(new wo4(vo4Var));
    }

    public static /* synthetic */ void t(AutoCloseable autoCloseable) {
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (autoCloseable instanceof ExecutorService) {
            b3.k((ExecutorService) autoCloseable);
            return;
        }
        if (autoCloseable instanceof TypedArray) {
            ((TypedArray) autoCloseable).recycle();
            return;
        }
        if (autoCloseable instanceof MediaMetadataRetriever) {
            ((MediaMetadataRetriever) autoCloseable).release();
            return;
        }
        if (autoCloseable instanceof MediaDrm) {
            ((MediaDrm) autoCloseable).release();
            return;
        }
        if (autoCloseable instanceof DrmManagerClient) {
            ((DrmManagerClient) autoCloseable).release();
        } else if (autoCloseable instanceof ContentProviderClient) {
            ((ContentProviderClient) autoCloseable).release();
        } else {
            r28.d();
        }
    }

    public static void u(String str, int i, d41 d41Var, ave aveVar) {
        d41Var.t(md6.M0(i, str), aveVar).j();
    }

    public static float v(float f, float f2, float f3, float f4) {
        return ((f + f2) * f3) + f4;
    }

    public static float w(float f, float f2, float f3, float f4) {
        return f4 - ((f / f2) * f3);
    }

    public static float x(float f, float f2, float f3, float f4) {
        return Math.max(f4, Math.min(f3, f + f2));
    }

    public static float y(float f, float f2, float f3, float f4) {
        return Math.max(f4, Math.min(f3, f - f2));
    }

    public static float z(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }
}
