// default package

import android.os.Bundle;
import j$.util.Objects;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class om2 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public final m8a a;
    public final int b;
    public final int c;
    public final Bundle d;
    public final up5 e;
    public final boolean f;
    public final Object g;

    static {
        String str = ojf.a;
        h = "0";
        i = "1";
        j = "2";
        k = "4";
        l = "5";
        m = "8";
        n = "9";
    }

    public om2(m8a m8aVar, int i2, int i3, Bundle bundle, boolean z, up5 up5Var, Object obj) {
        this.a = m8aVar;
        this.b = i2;
        this.c = i3;
        this.d = new Bundle(bundle);
        this.f = z;
        this.e = up5Var;
        this.g = obj;
    }

    public static boolean b(int i2, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((om2) list.get(i3)).e.b(0) == i2) {
                return true;
            }
        }
        return false;
    }

    public static om2 c(m8a m8aVar) {
        String str = m8aVar.b;
        Bundle bundle = m8aVar.c;
        if (str.startsWith("androidx.media3.session.PLAYER_COMMAND_")) {
            int parseInt = Integer.parseInt(str.substring(39));
            Object g = g(h(parseInt), bundle);
            nm2 nm2Var = new nm2();
            d7i.e("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", ((m8a) nm2Var.d) == null);
            nm2Var.a = parseInt;
            nm2Var.g = k(h(parseInt), g);
            return nm2Var.a();
        }
        int parseInt2 = Integer.parseInt(str.substring(40));
        Object g2 = g(parseInt2 == 40010 ? 5 : 0, bundle);
        nm2 nm2Var2 = new nm2();
        m8a m8aVar2 = new m8a(parseInt2);
        d7i.e("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", nm2Var2.a == -1);
        nm2Var2.d = m8aVar2;
        nm2Var2.g = k(m8aVar2.a == 40010 ? 5 : 0, g2);
        return nm2Var2.a();
    }

    public static da9 f(List list) {
        int b;
        if (list.isEmpty()) {
            sn4 sn4Var = xp5.b;
            return da9.e;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < list.size(); i4++) {
            om2 om2Var = (om2) list.get(i4);
            boolean z = om2Var.f;
            up5 up5Var = om2Var.e;
            if (z && om2Var.a()) {
                int i5 = 0;
                while (true) {
                    if (i5 < up5Var.b && (b = up5Var.b(i5)) != 6) {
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
        vp5 p = xp5.p();
        if (i2 != -1) {
            p.c(((om2) list.get(i2)).d(2));
        }
        if (i3 != -1) {
            p.c(((om2) list.get(i3)).d(3));
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            om2 om2Var2 = (om2) list.get(i6);
            if (om2Var2.f && om2Var2.a() && i6 != i2 && i6 != i3 && om2Var2.e.a(6)) {
                p.c(om2Var2.d(6));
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
                return e49.a(bundle2);
            case 6:
                Bundle bundle3 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle3.getClass();
                return pu6.a(10, bundle3);
            case 7:
                Bundle bundle4 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle4.getClass();
                return xu6.b(10, bundle4);
            case 8:
                Bundle bundle5 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle5.getClass();
                return u8f.b(bundle5);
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
                d7i.e("Parameter has incorrect type.", obj instanceof Long);
                break;
            case 2:
                d7i.e("Parameter has incorrect type.", obj instanceof Integer);
                break;
            case 3:
                d7i.e("Parameter has incorrect type.", obj instanceof Boolean);
                break;
            case 4:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                d7i.e("Parameter has incorrect type.", obj instanceof Float);
                break;
            case 5:
                d7i.e("Parameter has incorrect type.", obj instanceof e49);
                break;
            case 6:
                d7i.e("Parameter has incorrect type.", obj instanceof pu6);
                break;
            case 7:
                d7i.e("Parameter has incorrect type.", obj instanceof xu6);
                break;
            case 8:
                d7i.e("Parameter has incorrect type.", obj instanceof u8f);
                break;
        }
        return null;
    }

    public final boolean a() {
        Object obj = this.g;
        m8a m8aVar = this.a;
        if (m8aVar != null) {
            int i2 = m8aVar.a;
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

    public final om2 d(int i2) {
        String str;
        Bundle bundle = this.d;
        m8a m8aVar = this.a;
        if (m8aVar != null && m8aVar.a == 0) {
            up5 up5Var = new up5(new int[]{i2}, 1);
            if (this.e.equals(up5Var)) {
                return this;
            }
            return new om2(this.a, this.b, this.c, new Bundle(bundle), this.f, up5Var, this.g);
        }
        Bundle bundle2 = Bundle.EMPTY;
        if (this.g != null) {
            bundle2 = new Bundle();
            l("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", 10, bundle2);
        }
        if (m8aVar != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + m8aVar.a;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + this.b;
        }
        return new om2(new m8a(str, bundle2), -1, this.c, bundle, this.f, new up5(new int[]{i2}, 1), null);
    }

    public final void e(ti8 ti8Var) {
        if (this.f) {
            Object obj = this.g;
            int i2 = this.b;
            if (i2 == 19) {
                if (obj != null) {
                    ti8Var.j0((xu6) obj);
                    return;
                }
                return;
            }
            if (i2 == 24) {
                if (obj != null) {
                    ti8Var.R(((Float) obj).floatValue());
                    return;
                } else if (ti8Var.D() == 0.0f) {
                    ti8Var.a0();
                    return;
                } else {
                    ti8Var.C0();
                    return;
                }
            }
            if (i2 == 29) {
                if (obj != null) {
                    ti8Var.M((u8f) obj);
                    return;
                }
                return;
            }
            if (i2 == 31) {
                if (obj != null) {
                    ti8Var.q0((pu6) obj);
                    return;
                }
                return;
            }
            switch (i2) {
                case 1:
                    if (obj == null) {
                        ti8Var.V(!ti8Var.s());
                        break;
                    } else {
                        ti8Var.V(((Boolean) obj).booleanValue());
                        break;
                    }
                case 2:
                    ti8Var.a();
                    break;
                case 3:
                    ti8Var.stop();
                    break;
                case 4:
                    ti8Var.E();
                    break;
                case 5:
                    if (obj != null) {
                        ti8Var.f(((Long) obj).longValue());
                        break;
                    }
                    break;
                case 6:
                    ti8Var.C();
                    break;
                case 7:
                    ti8Var.S();
                    break;
                case 8:
                    ti8Var.d0();
                    break;
                case 9:
                    ti8Var.J0();
                    break;
                case 10:
                    if (obj != null) {
                        ti8Var.W(((Integer) obj).intValue());
                        break;
                    }
                    break;
                case 11:
                    ti8Var.L0();
                    break;
                case 12:
                    ti8Var.K0();
                    break;
                case 13:
                    if (obj != null) {
                        ti8Var.c(((Float) obj).floatValue());
                        break;
                    }
                    break;
                case 14:
                    if (obj == null) {
                        ti8Var.v(!ti8Var.F0());
                        break;
                    } else {
                        ti8Var.v(((Boolean) obj).booleanValue());
                        break;
                    }
                case 15:
                    if (obj != null) {
                        ti8Var.n0(((Integer) obj).intValue());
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
        if (!(obj instanceof om2)) {
            return false;
        }
        om2 om2Var = (om2) obj;
        return Objects.equals(this.a, om2Var.a) && this.b == om2Var.b && this.c == om2Var.c && this.f == om2Var.f && this.e.equals(om2Var.e) && Objects.equals(this.g, om2Var.g);
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), 0, Integer.valueOf(this.c), "", Boolean.valueOf(this.f), null, this.e, this.g);
    }

    public final Bundle j(int i2) {
        Bundle bundle = new Bundle();
        m8a m8aVar = this.a;
        if (m8aVar != null) {
            bundle.putBundle(h, m8aVar.a());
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
        up5 up5Var = this.e;
        if (up5Var.b != 1 || up5Var.b(0) != 6) {
            bundle.putIntArray(m, Arrays.copyOfRange(up5Var.a, 0, up5Var.b));
        }
        if (this.g != null) {
            l(n, i2, bundle);
        }
        return bundle;
    }

    public final void l(String str, int i2, Bundle bundle) {
        m8a m8aVar = this.a;
        int h2 = m8aVar != null ? m8aVar.a == 40010 ? 5 : 0 : h(this.b);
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
                bundle.putBundle(str, ((e49) obj).c());
                break;
            case 6:
                bundle.putBundle(str, ((pu6) obj).b(i2, false));
                break;
            case 7:
                bundle.putBundle(str, ((xu6) obj).c(i2));
                break;
            case 8:
                bundle.putBundle(str, ((u8f) obj).c());
                break;
        }
    }
}
