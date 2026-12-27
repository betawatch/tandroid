// default package

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.res.TypedArray;
import android.drm.DrmManagerClient;
import android.media.MediaDrm;
import android.media.MediaMetadataRetriever;
import android.os.Parcel;
import android.text.TextPaint;
import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ThemeActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract /* synthetic */ class uwb {
    public static float A(float f, float f2, float f3, float f4) {
        return ((f * f2) + f3) * f4;
    }

    public static float B(float f, float f2, float f3, float f4) {
        return (f3 - (f * f2)) * f4;
    }

    public static float C(float f, float f2, float f3, float f4) {
        return f * f2 * f3 * f4;
    }

    public static ime a(lme lmeVar, rm2 rm2Var, w63 w63Var) {
        w63Var.getClass();
        Class a = rm2Var.a();
        a.getClass();
        return lmeVar.o(a, w63Var);
    }

    public static byte[] b(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        TL_keyboard.ButtonTypeProto type = keyboardButtonProto.getType();
        if (type instanceof TL_keyboard.TL_inlineButtonTypeCallback) {
            return ((TL_keyboard.TL_inlineButtonTypeCallback) type).data;
        }
        return null;
    }

    public static String c(TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
        TL_keyboard.ButtonTypeProto type = keyboardButtonProto.getType();
        if (type instanceof TL_keyboard.TL_inlineButtonTypeUrl) {
            return ((TL_keyboard.TL_inlineButtonTypeUrl) type).url;
        }
        if (type instanceof TL_keyboard.TL_inlineButtonTypeUrlAuth) {
            return ((TL_keyboard.TL_inlineButtonTypeUrlAuth) type).url;
        }
        if (type instanceof TL_keyboard.TL_inlineButtonTypeWebView) {
            return ((TL_keyboard.TL_inlineButtonTypeWebView) type).url;
        }
        if (type instanceof TL_keyboard.TL_buttonTypeSimpleWebView) {
            return ((TL_keyboard.TL_buttonTypeSimpleWebView) type).url;
        }
        return null;
    }

    public static i93 d(nxb nxbVar, byte[] bArr, int i) {
        p06 p = r06.p();
        nxbVar.u(bArr, 0, i, mxb.c, new vja(p, (byte) 28));
        return new i93(p.g());
    }

    public static void e(m4e m4eVar, td8 td8Var, int i) {
        m4eVar.b(td8Var, i, 0);
    }

    public static float f(float f, float f2, float f3, float f4) {
        return ((f + f2) * f3) + f4;
    }

    public static y71 g(int i, bqd bqdVar, Context context, boolean z) {
        y71 y71Var = new y71(bqdVar, context, z);
        y71Var.setRoundRadius(i);
        return y71Var;
    }

    public static TextPaint h(TextPaint textPaint, int i) {
        textPaint.setTypeface(an.o());
        return new TextPaint(i);
    }

    public static String i(int i, String str) {
        return str + i;
    }

    public static String j(StringBuilder sb, int i, String str) {
        sb.append(i);
        sb.append(str);
        return sb.toString();
    }

    public static String k(StringBuilder sb, String str, wm8 wm8Var) {
        sb.append(str);
        return wm8Var.f(sb.toString());
    }

    public static StringBuilder l(int i, String str, String str2) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        return sb;
    }

    public static StringBuilder m(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static UnsupportedOperationException n(Parcel parcel) {
        krf.b(parcel);
        return new UnsupportedOperationException();
    }

    public static HashMap o(Class cls, sgf sgfVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, sgfVar);
        return hashMap;
    }

    public static HashMap p(Class cls, ohf ohfVar) {
        HashMap hashMap = new HashMap();
        hashMap.put(cls, ohfVar);
        return hashMap;
    }

    public static sgf q(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new sgf(i);
    }

    public static ohf r(HashMap hashMap, int i) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
        return new ohf(i);
    }

    public static void s(int i, e eVar) {
        eVar.presentFragment(new ThemeActivity(i));
    }

    public static void t(ax4 ax4Var, m4e m4eVar) {
        m4eVar.g(new bx4(ax4Var));
    }

    public static /* synthetic */ void u(AutoCloseable autoCloseable) {
        if (autoCloseable instanceof AutoCloseable) {
            autoCloseable.close();
            return;
        }
        if (autoCloseable instanceof ExecutorService) {
            a3.k((ExecutorService) autoCloseable);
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
            le8.d();
        }
    }

    public static void v(String str, int i, w51 w51Var, bqd bqdVar) {
        w51Var.t(oo6.M0(i, str), bqdVar).j();
    }

    public static void w(HashMap hashMap) {
        DesugarCollections.unmodifiableMap(new HashMap(hashMap));
    }

    public static float x(float f, float f2, float f3, float f4) {
        return f4 - ((f / f2) * f3);
    }

    public static float y(float f, float f2, float f3, float f4) {
        return Math.max(f4, Math.min(f3, f + f2));
    }

    public static float z(float f, float f2, float f3, float f4) {
        return Math.max(f4, Math.min(f3, f - f2));
    }
}
