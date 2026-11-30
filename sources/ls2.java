// default package

import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class ls2 {
    public static void A(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
        sQLiteDatabase.executeFast(str4).stepThis().dispose();
    }

    public static float B(float f, float f2, float f3, float f4) {
        return f4 - ((f + f2) / f3);
    }

    public static void C(wr3 wr3Var, wr3 wr3Var2) {
        if (wr3Var != wr3Var2) {
            if (wr3Var2 != null) {
                wr3Var2.d(null);
            }
            if (wr3Var != null) {
                wr3Var.c(null);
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

    public static ms2 b() {
        ms2 ms2Var = new ms2();
        ms2Var.f = TLObject.FLAG_31;
        ms2Var.g = ConnectionsManager.DEFAULT_DATACENTER_ID;
        return ms2Var;
    }

    public static ps2 c() {
        ps2 ps2Var = new ps2();
        ps2Var.e = Long.MIN_VALUE;
        ps2Var.f = Long.MAX_VALUE;
        return ps2Var;
    }

    public static rs2 d() {
        rs2 rs2Var = new rs2();
        rs2Var.d = Collections.EMPTY_SET;
        return rs2Var;
    }

    public static xs2 e() {
        return new xs2();
    }

    public static rs2 f() {
        return new rs2();
    }

    public static rs2 g() {
        rs2 rs2Var = new rs2();
        rs2Var.d = Collections.EMPTY_SET;
        return rs2Var;
    }

    public static /* synthetic */ byte h(int i) {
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

    public static float i(float f, float f2, float f3, float f4) {
        return (f * f2) + f3 + f4;
    }

    public static int j(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int k(int i, int i2, ArrayList arrayList) {
        return i2 - (arrayList.size() + i);
    }

    public static Bundle l(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        return bundle;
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
        textView.setText(xd6.M0(i2, str));
    }

    public static void r(rk3 rk3Var, int i, ArrayList arrayList) {
        arrayList.add(new pk3(rk3Var, i));
    }

    public static void s(TextView textView, int i, float f) {
        textView.setTextSize(i, f);
        textView.setTypeface(hl.o());
    }

    public static /* synthetic */ void t(Object obj) {
        if (obj == null) {
            return;
        }
        fhc.d();
    }

    public static void u(String str, int i, e31 e31Var, int i2, int i3) {
        e31Var.Q(i2, i3, xd6.M0(i, str)).j();
    }

    public static void v(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
    }

    public static void w(StringBuilder sb, String str, String str2) {
        sb.append(str);
        Log.d(str2, sb.toString());
    }

    public static void x(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
    }

    public static void y(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
    }

    public static void z(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
    }
}
