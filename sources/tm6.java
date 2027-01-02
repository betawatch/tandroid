// default package

import android.content.SharedPreferences;
import android.graphics.RectF;
import android.media.MediaMetadataRetriever;
import android.opengl.Matrix;
import android.text.SpannableStringBuilder;
import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import org.telegram.tgnet.OutputSerializedData;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract /* synthetic */ class tm6 {
    public static float A(float f, float f2, float f3, float f4) {
        return Math.max(f4, Math.min(f3, f / f2));
    }

    public static int B(float f, int i, int i2) {
        return (i - pm.M(f)) - i2;
    }

    public static /* synthetic */ String C(int i) {
        if (i == 1) {
            return "PAID";
        }
        if (i == 2) {
            return "CANCELLED";
        }
        if (i == 3) {
            return "PENDING";
        }
        if (i == 4) {
            return "FAILED";
        }
        throw null;
    }

    public static /* synthetic */ int D(String str) {
        if (str == null) {
            tag.j("Name is null");
            return 0;
        }
        if (str.equals("GET")) {
            return 1;
        }
        if (str.equals("PUT")) {
            return 2;
        }
        if (str.equals("POST")) {
            return 3;
        }
        if (str.equals("DELETE")) {
            return 4;
        }
        if (str.equals("HEAD")) {
            return 5;
        }
        if (str.equals("OPTIONS")) {
            return 6;
        }
        if (str.equals("TRACE")) {
            return 7;
        }
        if (str.equals("CONNECT")) {
            return 8;
        }
        if (str.equals("PATCH")) {
            return 9;
        }
        if (str.equals("PROPFIND")) {
            return 10;
        }
        if (str.equals("PROPPATCH")) {
            return 11;
        }
        if (str.equals("MKCOL")) {
            return 12;
        }
        if (str.equals("MOVE")) {
            return 13;
        }
        if (str.equals("COPY")) {
            return 14;
        }
        if (str.equals("LOCK")) {
            return 15;
        }
        if (str.equals("UNLOCK")) {
            return 16;
        }
        ld6.l("No enum constant fi.iki.elonen.NanoHTTPD.Method.".concat(str));
        return 0;
    }

    public static float[] a(rn6 rn6Var, long j) {
        float[] fArr = new float[9];
        rn6Var.a().getValues(fArr);
        float[] fArr2 = new float[16];
        fArr2[10] = 1.0f;
        int i = 0;
        while (i < 3) {
            int i2 = 0;
            while (i2 < 3) {
                fArr2[((i == 2 ? 3 : i) << 2) + (i2 == 2 ? 3 : i2)] = fArr[(i * 3) + i2];
                i2++;
            }
            i++;
        }
        float[] fArr3 = new float[16];
        Matrix.transposeM(fArr3, 0, fArr2, 0);
        return fArr3;
    }

    public static void b(o37 o37Var, RectF rectF) {
        View menuLiftedView = o37Var.getMenuLiftedView();
        rectF.set(0.0f, 0.0f, menuLiftedView.getWidth(), menuLiftedView.getHeight());
    }

    public static void c(OutputSerializedData outputSerializedData, boolean z) {
        outputSerializedData.writeInt32((z ? xfb.b : xfb.a).constructor);
    }

    public static int d(String str) {
        if (str == null) {
            return 0;
        }
        try {
            return D(str);
        } catch (IllegalArgumentException unused) {
            return 0;
        }
    }

    public static /* synthetic */ String e(int i) {
        switch (i) {
            case 1:
                return "Switching Protocols";
            case 2:
                return "OK";
            case 3:
                return "Created";
            case 4:
                return "Accepted";
            case 5:
                return "No Content";
            case 6:
                return "Partial Content";
            case 7:
                return "Multi-Status";
            case 8:
                return "Moved Permanently";
            case 9:
                return "Found";
            case 10:
                return "See Other";
            case 11:
                return "Not Modified";
            case 12:
                return "Temporary Redirect";
            case 13:
                return "Bad Request";
            case 14:
                return "Unauthorized";
            case 15:
                return "Forbidden";
            case 16:
                return "Not Found";
            case 17:
                return "Method Not Allowed";
            case 18:
                return "Not Acceptable";
            case 19:
                return "Request Timeout";
            case 20:
                return "Conflict";
            case 21:
                return "Gone";
            case 22:
                return "Length Required";
            case 23:
                return "Precondition Failed";
            case 24:
                return "Payload Too Large";
            case 25:
                return "Unsupported Media Type";
            case 26:
                return "Requested Range Not Satisfiable";
            case 27:
                return "Expectation Failed";
            case 28:
                return "Too Many Requests";
            case 29:
                return "Internal Server Error";
            case jq7.S /* 30 */:
                return "Not Implemented";
            case 31:
                return "Service Unavailable";
            case 32:
                return "HTTP Version Not Supported";
            default:
                throw null;
        }
    }

    public static float f(float f, float f2, float f3, float f4) {
        return ((f * f2) / f3) + f4;
    }

    public static int g(float f, int i, int i2) {
        return Math.max(i2, pm.M(f) + i);
    }

    public static int h(int i, int i2, int i3, int i4) {
        return jk2.h(i) + i2 + i3 + i4;
    }

    public static int i(int i, int i2, int i3, ArrayList arrayList) {
        arrayList.add(Integer.valueOf(i));
        return i2 + i3;
    }

    public static int j(String str, String str2, SharedPreferences sharedPreferences, int i) {
        return sharedPreferences.getInt(str + str2, i);
    }

    public static k79 k(View view, View view2, int i, int i2) {
        view.setLayoutParams(new l89(i, i2));
        return new k79(view2);
    }

    public static SharedPreferences.Editor l(SharedPreferences.Editor editor, String str, String str2, String str3, String str4) {
        return editor.remove(str).remove(str2).remove(str3).remove(str4);
    }

    public static ClassCastException m(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String n(long j, char c, StringBuilder sb) {
        sb.append(md6.E(j, c));
        return sb.toString();
    }

    public static String o(long j, String str) {
        return str + j;
    }

    public static String p(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String q(String str, String str2, String str3, String str4) {
        return str + str2 + str3 + str4;
    }

    public static String r(String str, String str2, String str3, StringBuilder sb) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        return sb.toString();
    }

    public static String s(StringBuilder sb, long j, String str) {
        sb.append(j);
        sb.append(str);
        return sb.toString();
    }

    public static ArrayList t(xj6 xj6Var, long j) {
        ArrayList arrayList = new ArrayList();
        xj6Var.k(j, arrayList);
        return arrayList;
    }

    public static ArrayList u(n57 n57Var) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(n57Var);
        return arrayList;
    }

    public static /* synthetic */ void v(MediaMetadataRetriever mediaMetadataRetriever) {
        if (mediaMetadataRetriever instanceof AutoCloseable) {
            mediaMetadataRetriever.close();
        } else {
            if (mediaMetadataRetriever instanceof ExecutorService) {
                throw null;
            }
            if (qm8.B(mediaMetadataRetriever)) {
                mediaMetadataRetriever.release();
            } else {
                r28.d();
            }
        }
    }

    public static void w(String str, String str2, int i, Object[] objArr, SpannableStringBuilder spannableStringBuilder) {
        spannableStringBuilder.append((CharSequence) pm.X2(md6.a0(str, str2, i, objArr)));
    }

    public static void x(StringBuilder sb, char c, char c2, int i) {
        sb.append(c);
        sb.append(c2);
        sb.append(md6.M0(i, null));
    }

    public static /* synthetic */ boolean y(xvb xvbVar) {
        return xvbVar != null;
    }

    public static boolean z(String str, long j, SharedPreferences sharedPreferences, boolean z) {
        return sharedPreferences.getBoolean(str + j, z);
    }
}
