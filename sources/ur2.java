// default package

import android.os.Bundle;
import j$.util.Objects;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class ur2 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public final dsa a;
    public final int b;
    public final int c;
    public final Bundle d;
    public final y06 e;
    public final boolean f;
    public final Object g;

    static {
        String str = ayc.a;
        h = "0";
        i = "1";
        j = "2";
        k = "4";
        l = "5";
        m = "8";
        n = "9";
    }

    public ur2(dsa dsaVar, int i2, int i3, Bundle bundle, boolean z, y06 y06Var, Object obj) {
        this.a = dsaVar;
        this.b = i2;
        this.c = i3;
        this.d = new Bundle(bundle);
        this.f = z;
        this.e = y06Var;
        this.g = obj;
    }

    public static boolean b(int i2, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((ur2) list.get(i3)).e.b(0) == i2) {
                return true;
            }
        }
        return false;
    }

    public static ur2 c(dsa dsaVar) {
        String str = dsaVar.b;
        Bundle bundle = dsaVar.c;
        if (str.startsWith("androidx.media3.session.PLAYER_COMMAND_")) {
            int parseInt = Integer.parseInt(str.substring(39));
            Object g = g(h(parseInt), bundle);
            tr2 tr2Var = new tr2();
            alf.e("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", ((dsa) tr2Var.d) == null);
            tr2Var.a = parseInt;
            tr2Var.g = k(h(parseInt), g);
            return tr2Var.a();
        }
        int parseInt2 = Integer.parseInt(str.substring(40));
        Object g2 = g(parseInt2 == 40010 ? 5 : 0, bundle);
        tr2 tr2Var2 = new tr2();
        dsa dsaVar2 = new dsa(parseInt2);
        alf.e("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", tr2Var2.a == -1);
        tr2Var2.d = dsaVar2;
        tr2Var2.g = k(dsaVar2.a == 40010 ? 5 : 0, g2);
        return tr2Var2.a();
    }

    public static zq9 f(List list) {
        int b;
        if (list.isEmpty()) {
            bw4 bw4Var = b16.b;
            return zq9.e;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < list.size(); i4++) {
            ur2 ur2Var = (ur2) list.get(i4);
            boolean z = ur2Var.f;
            y06 y06Var = ur2Var.e;
            if (z && ur2Var.a()) {
                int i5 = 0;
                while (true) {
                    if (i5 < y06Var.b && (b = y06Var.b(i5)) != 6) {
                        if (i2 == -1 && b == 2) {
                            i2 = i4;
                            break;
                        }
                        if (i3 == -1 && b == 3) {
                            i3 = i4;
                            break;
                        }
                        i5++;
                    }
                }
            }
        }
        z06 p = b16.p();
        if (i2 != -1) {
            p.c(((ur2) list.get(i2)).d(2));
        }
        if (i3 != -1) {
            p.c(((ur2) list.get(i3)).d(3));
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            ur2 ur2Var2 = (ur2) list.get(i6);
            if (ur2Var2.f && ur2Var2.a() && i6 != i2 && i6 != i3 && ur2Var2.e.a(6)) {
                p.c(ur2Var2.d(6));
            }
        }
        return p.g();
    }

    public static Object g(int i2, Bundle bundle) {
        if (!bundle.containsKey("androidx.media3.session.CUSTOM_COMMAND_PARAMETER")) {
            return null;
        }
        switch (i2) {
            case 1:
                return Long.valueOf(bundle.getLong("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case 2:
                return Integer.valueOf(bundle.getInt("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case 3:
                return Boolean.valueOf(bundle.getBoolean("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case 4:
                return Float.valueOf(bundle.getFloat("androidx.media3.session.CUSTOM_COMMAND_PARAMETER"));
            case 5:
                Bundle bundle2 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle2.getClass();
                return ok9.a(bundle2);
            case 6:
                Bundle bundle3 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle3.getClass();
                return s67.a(10, bundle3);
            case 7:
                Bundle bundle4 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle4.getClass();
                return a77.b(10, bundle4);
            case 8:
                Bundle bundle5 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle5.getClass();
                return anc.b(bundle5);
            default:
                return null;
        }
    }

    public static int h(int i2) {
        if (i2 == 1) {
            return 3;
        }
        if (i2 == 5) {
            return 1;
        }
        if (i2 == 10) {
            return 2;
        }
        if (i2 == 19) {
            return 7;
        }
        if (i2 == 24) {
            return 4;
        }
        if (i2 == 29) {
            return 8;
        }
        if (i2 == 31) {
            return 6;
        }
        switch (i2) {
            case 13:
                return 4;
            case 14:
                return 3;
            case 15:
                return 2;
            default:
                return 0;
        }
    }

    public static boolean i(String str) {
        return str.startsWith("androidx.media3.session.PLAYER_COMMAND_") || str.startsWith("androidx.media3.session.SESSION_COMMAND_");
    }

    public static Object k(int i2, Object obj) {
        if (obj == null) {
            return null;
        }
        switch (i2) {
            case 1:
                if (obj instanceof Integer) {
                    obj = Long.valueOf(((Integer) obj).longValue());
                }
                alf.e("Parameter has incorrect type.", obj instanceof Long);
                break;
            case 2:
                alf.e("Parameter has incorrect type.", obj instanceof Integer);
                break;
            case 3:
                alf.e("Parameter has incorrect type.", obj instanceof Boolean);
                break;
            case 4:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                alf.e("Parameter has incorrect type.", obj instanceof Float);
                break;
            case 5:
                alf.e("Parameter has incorrect type.", obj instanceof ok9);
                break;
            case 6:
                alf.e("Parameter has incorrect type.", obj instanceof s67);
                break;
            case 7:
                alf.e("Parameter has incorrect type.", obj instanceof a77);
                break;
            case 8:
                alf.e("Parameter has incorrect type.", obj instanceof anc);
                break;
        }
        return null;
    }

    public final boolean a() {
        Object obj = this.g;
        dsa dsaVar = this.a;
        if (dsaVar != null) {
            int i2 = dsaVar.a;
            if (i2 != 0) {
                return i2 == 40010 && obj != null;
            }
            return true;
        }
        int i3 = this.b;
        if (i3 != 19) {
            if (i3 != 24) {
                if (i3 != 29 && i3 != 31) {
                    switch (i3) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                        case 6:
                        case 7:
                        case 8:
                        case 9:
                        case 11:
                        case 12:
                        case 14:
                            break;
                        case 5:
                        case 10:
                        case 13:
                        case 15:
                            break;
                        default:
                            return false;
                    }
                }
            }
            return true;
        }
        return obj != null;
    }

    public final ur2 d(int i2) {
        String str;
        Bundle bundle = this.d;
        dsa dsaVar = this.a;
        if (dsaVar != null && dsaVar.a == 0) {
            y06 y06Var = new y06(new int[]{i2}, 1);
            if (this.e.equals(y06Var)) {
                return this;
            }
            return new ur2(this.a, this.b, this.c, new Bundle(bundle), this.f, y06Var, this.g);
        }
        Bundle bundle2 = Bundle.EMPTY;
        if (this.g != null) {
            bundle2 = new Bundle();
            l("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", 10, bundle2);
        }
        if (dsaVar != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + dsaVar.a;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + this.b;
        }
        return new ur2(new dsa(str, bundle2), -1, this.c, bundle, this.f, new y06(new int[]{i2}, 1), null);
    }

    public final void e(ex8 ex8Var) {
        if (this.f) {
            Object obj = this.g;
            int i2 = this.b;
            if (i2 == 19) {
                if (obj != null) {
                    ex8Var.j0((a77) obj);
                    return;
                }
                return;
            }
            if (i2 == 24) {
                if (obj != null) {
                    ex8Var.R(((Float) obj).floatValue());
                    return;
                } else if (ex8Var.D() == 0.0f) {
                    ex8Var.a0();
                    return;
                } else {
                    ex8Var.C0();
                    return;
                }
            }
            if (i2 == 29) {
                if (obj != null) {
                    ex8Var.M((anc) obj);
                    return;
                }
                return;
            }
            if (i2 == 31) {
                if (obj != null) {
                    ex8Var.q0((s67) obj);
                    return;
                }
                return;
            }
            switch (i2) {
                case 1:
                    if (obj == null) {
                        ex8Var.V(!ex8Var.s());
                        break;
                    } else {
                        ex8Var.V(((Boolean) obj).booleanValue());
                        break;
                    }
                case 2:
                    ex8Var.d();
                    break;
                case 3:
                    ex8Var.stop();
                    break;
                case 4:
                    ex8Var.E();
                    break;
                case 5:
                    if (obj != null) {
                        ex8Var.c(((Long) obj).longValue());
                        break;
                    }
                    break;
                case 6:
                    ex8Var.C();
                    break;
                case 7:
                    ex8Var.S();
                    break;
                case 8:
                    ex8Var.d0();
                    break;
                case 9:
                    ex8Var.J0();
                    break;
                case 10:
                    if (obj != null) {
                        ex8Var.W(((Integer) obj).intValue());
                        break;
                    }
                    break;
                case 11:
                    ex8Var.L0();
                    break;
                case 12:
                    ex8Var.K0();
                    break;
                case 13:
                    if (obj != null) {
                        ex8Var.e(((Float) obj).floatValue());
                        break;
                    }
                    break;
                case 14:
                    if (obj == null) {
                        ex8Var.v(!ex8Var.F0());
                        break;
                    } else {
                        ex8Var.v(((Boolean) obj).booleanValue());
                        break;
                    }
                case 15:
                    if (obj != null) {
                        ex8Var.n0(((Integer) obj).intValue());
                        break;
                    }
                    break;
            }
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ur2)) {
            return false;
        }
        ur2 ur2Var = (ur2) obj;
        return Objects.equals(this.a, ur2Var.a) && this.b == ur2Var.b && this.c == ur2Var.c && this.f == ur2Var.f && this.e.equals(ur2Var.e) && Objects.equals(this.g, ur2Var.g);
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), 0, Integer.valueOf(this.c), "", Boolean.valueOf(this.f), null, this.e, this.g);
    }

    public final Bundle j(int i2) {
        Bundle bundle = new Bundle();
        dsa dsaVar = this.a;
        if (dsaVar != null) {
            bundle.putBundle(h, dsaVar.a());
        }
        int i3 = this.b;
        if (i3 != -1) {
            bundle.putInt(i, i3);
        }
        int i4 = this.c;
        if (i4 != 0) {
            bundle.putInt(j, i4);
        }
        Bundle bundle2 = this.d;
        if (!bundle2.isEmpty()) {
            bundle.putBundle(k, bundle2);
        }
        boolean z = this.f;
        if (!z) {
            bundle.putBoolean(l, z);
        }
        y06 y06Var = this.e;
        if (y06Var.b != 1 || y06Var.b(0) != 6) {
            bundle.putIntArray(m, Arrays.copyOfRange(y06Var.a, 0, y06Var.b));
        }
        if (this.g != null) {
            l(n, i2, bundle);
        }
        return bundle;
    }

    public final void l(String str, int i2, Bundle bundle) {
        dsa dsaVar = this.a;
        int h2 = dsaVar != null ? dsaVar.a == 40010 ? 5 : 0 : h(this.b);
        Object obj = this.g;
        switch (h2) {
            case 1:
                bundle.putLong(str, ((Long) obj).longValue());
                break;
            case 2:
                bundle.putInt(str, ((Integer) obj).intValue());
                break;
            case 3:
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
                break;
            case 4:
                bundle.putFloat(str, ((Float) obj).floatValue());
                break;
            case 5:
                bundle.putBundle(str, ((ok9) obj).c());
                break;
            case 6:
                bundle.putBundle(str, ((s67) obj).b(i2, false));
                break;
            case 7:
                bundle.putBundle(str, ((a77) obj).c(i2));
                break;
            case 8:
                bundle.putBundle(str, ((anc) obj).c());
                break;
        }
    }
}
