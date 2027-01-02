// default package

import android.os.Bundle;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public abstract /* synthetic */ class sr2 {
    public static boolean A(String str, String str2, String str3) {
        return str3.contains(str + str2);
    }

    public static float B(float f, float f2, float f3, float f4) {
        return f4 - ((f + f2) / f3);
    }

    public static float C(float f, float f2, float f3, float f4) {
        return Math.max(f4, (f - f2) / f3);
    }

    public static void D(zr3 zr3Var, zr3 zr3Var2) {
        if (zr3Var != zr3Var2) {
            if (zr3Var2 != null) {
                zr3Var2.d(null);
            }
            if (zr3Var != null) {
                zr3Var.c(null);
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

    public static tr2 b() {
        tr2 tr2Var = new tr2();
        tr2Var.f = TLObject.FLAG_31;
        tr2Var.g = ConnectionsManager.DEFAULT_DATACENTER_ID;
        return tr2Var;
    }

    public static wr2 c() {
        wr2 wr2Var = new wr2();
        wr2Var.e = Long.MIN_VALUE;
        wr2Var.f = Long.MAX_VALUE;
        return wr2Var;
    }

    public static yr2 d() {
        yr2 yr2Var = new yr2();
        yr2Var.d = Collections.EMPTY_SET;
        return yr2Var;
    }

    public static bs2 e() {
        return new bs2();
    }

    public static yr2 f() {
        return new yr2();
    }

    public static yr2 g() {
        yr2 yr2Var = new yr2();
        yr2Var.d = Collections.EMPTY_SET;
        return yr2Var;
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

    public static float j(float f, float f2, float f3, float f4, float f5) {
        return Math.max(f5, Math.min(f4, (f - f2) / f3));
    }

    public static int k(int i, int i2, String str) {
        return (str.hashCode() + i) * i2;
    }

    public static int l(int i, int i2, ArrayList arrayList) {
        return i2 - (arrayList.size() + i);
    }

    public static Bundle m(String str, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putBoolean(str, z);
        return bundle;
    }

    public static String n(int i, int i2, String str) {
        return str.substring(i2, str.length() - i);
    }

    public static String o(String str, StringBuilder sb) {
        return str + ((Object) sb);
    }

    public static StringBuilder p(String str, int i, String str2, int i2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(i);
        sb.append(str2);
        sb.append(i2);
        sb.append(str3);
        return sb;
    }

    public static void q(ok3 ok3Var, int i, ArrayList arrayList) {
        arrayList.add(new mk3(ok3Var, i));
    }

    public static /* synthetic */ void r(lv3 lv3Var) {
        if (lv3Var instanceof AutoCloseable) {
            lv3Var.close();
        } else {
            if (lv3Var instanceof ExecutorService) {
                throw null;
            }
            r28.d();
        }
    }

    public static void s(TextView textView, int i, float f) {
        textView.setTextSize(i, f);
        textView.setTypeface(pm.o());
    }

    public static /* synthetic */ void t(Object obj) {
        if (obj == null) {
            return;
        }
        o7f.e();
    }

    public static void u(String str, int i, d41 d41Var, int i2, int i3) {
        d41Var.Q(i2, i3, md6.M0(i, str)).j();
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
