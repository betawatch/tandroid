// default package

import android.os.Bundle;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.ExecutorService;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract /* synthetic */ class sw2 {
    public static void A(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3, String str4) {
        sQLiteDatabase.executeFast(str).stepThis().dispose();
        sQLiteDatabase.executeFast(str2).stepThis().dispose();
        sQLiteDatabase.executeFast(str3).stepThis().dispose();
        sQLiteDatabase.executeFast(str4).stepThis().dispose();
    }

    public static float B(float f, float f2, float f3, float f4) {
        return f4 - ((f + f2) / f3);
    }

    public static float C(float f, float f2, float f3, float f4) {
        return Math.max(f4, (f - f2) / f3);
    }

    public static void D(zx3 zx3Var, zx3 zx3Var2) {
        if (zx3Var != zx3Var2) {
            if (zx3Var2 != null) {
                zx3Var2.d(null);
            }
            if (zx3Var != null) {
                zx3Var.c(null);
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

    public static tw2 b() {
        tw2 tw2Var = new tw2();
        tw2Var.f = TLObject.FLAG_31;
        tw2Var.g = ConnectionsManager.DEFAULT_DATACENTER_ID;
        return tw2Var;
    }

    public static ww2 c() {
        ww2 ww2Var = new ww2();
        ww2Var.e = Long.MIN_VALUE;
        ww2Var.f = Long.MAX_VALUE;
        return ww2Var;
    }

    public static yw2 d() {
        yw2 yw2Var = new yw2();
        yw2Var.d = Collections.EMPTY_SET;
        return yw2Var;
    }

    public static ex2 e() {
        return new ex2();
    }

    public static yw2 f() {
        return new yw2();
    }

    public static yw2 g() {
        yw2 yw2Var = new yw2();
        yw2Var.d = Collections.EMPTY_SET;
        return yw2Var;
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

    public static void q(float f, int i, int i2, TextView textView, String str) {
        textView.setTextSize(i, f);
        textView.setText(qo6.M0(i2, str));
    }

    public static void r(kq3 kq3Var, int i, ArrayList arrayList) {
        arrayList.add(new iq3(kq3Var, i));
    }

    public static /* synthetic */ void s(o14 o14Var) {
        if (o14Var instanceof AutoCloseable) {
            o14Var.close();
        } else {
            if (o14Var instanceof ExecutorService) {
                throw null;
            }
            lf8.d();
        }
    }

    public static void t(TextView textView, int i, float f) {
        textView.setTextSize(i, f);
        textView.setTypeface(an.o());
    }

    public static /* synthetic */ void u(Object obj) {
        if (obj == null) {
            return;
        }
        zwd.f();
    }

    public static void v(String str, int i, x51 x51Var, int i2, int i3) {
        x51Var.Q(i2, i3, qo6.M0(i, str)).j();
    }

    public static void w(StringBuilder sb, int i, String str, int i2, String str2) {
        sb.append(i);
        sb.append(str);
        sb.append(i2);
        sb.append(str2);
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
