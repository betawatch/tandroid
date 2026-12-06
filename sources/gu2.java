// default package

import android.app.Activity;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class gu2 {
    public static float A(float f, float f2, float f3, float f4) {
        return f4 - ((f + f2) / f3);
    }

    public static float B(float f, float f2, float f3, float f4) {
        return Math.max(f4, (f - f2) / f3);
    }

    public static void C(qt3 qt3Var, qt3 qt3Var2) {
        if (qt3Var != qt3Var2) {
            if (qt3Var2 != null) {
                qt3Var2.d(null);
            }
            if (qt3Var != null) {
                qt3Var.c(null);
            }
        }
    }

    public static boolean a(int i, int i2, int i3) {
        switch (i) {
            case 1:
                if (((i2 + i3) & 1) != 0) {
                }
                break;
            case 2:
                if ((i2 & 1) != 0) {
                }
                break;
            case 3:
                if (i3 % 3 == 0) {
                }
                break;
            case 4:
                if ((i2 + i3) % 3 == 0) {
                }
                break;
            case 5:
                if ((((i3 / 3) + (i2 / 2)) & 1) != 0) {
                }
                break;
            case 6:
                if ((i2 * i3) % 6 == 0) {
                }
                break;
            case 7:
                if ((i2 * i3) % 6 < 3) {
                }
                break;
            default:
                if (((((i2 * i3) % 3) + i2 + i3) & 1) != 0) {
                }
                break;
        }
        return true;
    }

    public static hu2 b() {
        hu2 hu2Var = new hu2();
        hu2Var.d = Collections.EMPTY_SET;
        return hu2Var;
    }

    public static nu2 c() {
        return new nu2();
    }

    public static hu2 d() {
        return new hu2();
    }

    public static hu2 e() {
        hu2 hu2Var = new hu2();
        hu2Var.d = Collections.EMPTY_SET;
        return hu2Var;
    }

    public static /* synthetic */ byte f(int i) {
        byte b = 1;
        if (i != 1) {
            b = 2;
            if (i != 2) {
                b = 3;
                if (i != 3) {
                    if (i == 4) {
                        return (byte) 4;
                    }
                    throw null;
                }
            }
        }
        return b;
    }

    public static float g(float f, float f2, float f3, float f4) {
        return (f * f2) + f3 + f4;
    }

    public static float h(float f, float f2, float f3, float f4, float f5) {
        return Math.max(f5, Math.min(f4, (f - f2) / f3));
    }

    public static int i(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int j(int i, int i2, ArrayList arrayList) {
        return i2 - (arrayList.size() + i);
    }

    public static Bundle k(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        return bundle;
    }

    public static LinearLayout l(Activity activity, int i) {
        LinearLayout linearLayout = new LinearLayout(activity);
        linearLayout.setOrientation(i);
        return linearLayout;
    }

    public static String m(int i, int i2, String str) {
        return str.substring(i2, str.length() - i);
    }

    public static String n(String str, StringBuilder sb) {
        return str + ((Object) sb);
    }

    public static StringBuilder o(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static /* synthetic */ void p() {
    }

    public static void q(float f, int i, int i2, TextView textView, String str) {
        textView.setTextSize(i, f);
        textView.setText(fg6.M0(i2, str));
    }

    public static void r(im3 im3Var, int i, ArrayList arrayList) {
        arrayList.add(new gm3(im3Var, i));
    }

    public static void s(TextView textView, int i, float f) {
        textView.setTextSize(i, f);
        textView.setTypeface(ul.o());
    }

    public static /* synthetic */ void t(Object obj) {
        if (obj == null) {
            return;
        }
        lec.d();
    }

    public static void u(String str, int i, h41 h41Var, int i2, int i3) {
        h41Var.Q(i2, i3, fg6.M0(i, str)).j();
    }

    public static void v(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void w(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
    }

    public static void x(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
    }

    public static void y(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
    }

    public static void z(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
        sQLiteDatabase.executeFast(str4).stepThis().dispose();
    }
}
