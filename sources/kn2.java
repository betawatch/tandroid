// default package

import android.os.Bundle;
import j$.util.Objects;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class kn2 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public final zca a;
    public final int b;
    public final int c;
    public final Bundle d;
    public final sr5 e;
    public final boolean f;
    public final Object g;

    static {
        String str = pjf.a;
        h = "0";
        i = "1";
        j = "2";
        k = "4";
        l = "5";
        m = "8";
        n = "9";
    }

    public kn2(zca zcaVar, int i2, int i3, Bundle bundle, boolean z, sr5 sr5Var, Object obj) {
        this.a = zcaVar;
        this.b = i2;
        this.c = i3;
        this.d = new Bundle(bundle);
        this.f = z;
        this.e = sr5Var;
        this.g = obj;
    }

    public static boolean b(int i2, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((kn2) list.get(i3)).e.b(0) == i2) {
                return true;
            }
        }
        return false;
    }

    public static kn2 c(zca zcaVar) {
        String str = zcaVar.b;
        Bundle bundle = zcaVar.c;
        if (str.startsWith("androidx.media3.session.PLAYER_COMMAND_")) {
            int parseInt = Integer.parseInt(str.substring(39));
            Object g = g(h(parseInt), bundle);
            jn2 jn2Var = new jn2();
            a7i.e("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", ((zca) jn2Var.d) == null);
            jn2Var.a = parseInt;
            jn2Var.g = k(h(parseInt), g);
            return jn2Var.a();
        }
        int parseInt2 = Integer.parseInt(str.substring(40));
        Object g2 = g(parseInt2 == 40010 ? 5 : 0, bundle);
        jn2 jn2Var2 = new jn2();
        zca zcaVar2 = new zca(parseInt2);
        a7i.e("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", jn2Var2.a == -1);
        jn2Var2.d = zcaVar2;
        jn2Var2.g = k(zcaVar2.a == 40010 ? 5 : 0, g2);
        return jn2Var2.a();
    }

    public static wd9 f(List list) {
        int b;
        if (list.isEmpty()) {
            mp4 mp4Var = vr5.b;
            return wd9.e;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < list.size(); i4++) {
            kn2 kn2Var = (kn2) list.get(i4);
            boolean z = kn2Var.f;
            sr5 sr5Var = kn2Var.e;
            if (z && kn2Var.a()) {
                int i5 = 0;
                while (true) {
                    if (i5 < sr5Var.b && (b = sr5Var.b(i5)) != 6) {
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
        tr5 p = vr5.p();
        if (i2 != -1) {
            p.c(((kn2) list.get(i2)).d(2));
        }
        if (i3 != -1) {
            p.c(((kn2) list.get(i3)).d(3));
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            kn2 kn2Var2 = (kn2) list.get(i6);
            if (kn2Var2.f && kn2Var2.a() && i6 != i2 && i6 != i3 && kn2Var2.e.a(6)) {
                p.c(kn2Var2.d(6));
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
                return s79.a(bundle2);
            case 6:
                Bundle bundle3 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle3.getClass();
                return ww6.a(10, bundle3);
            case 7:
                Bundle bundle4 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle4.getClass();
                return ex6.b(10, bundle4);
            case 8:
                Bundle bundle5 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle5.getClass();
                return r8f.b(bundle5);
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
                a7i.e("Parameter has incorrect type.", obj instanceof Long);
                break;
            case 2:
                a7i.e("Parameter has incorrect type.", obj instanceof Integer);
                break;
            case 3:
                a7i.e("Parameter has incorrect type.", obj instanceof Boolean);
                break;
            case 4:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                a7i.e("Parameter has incorrect type.", obj instanceof Float);
                break;
            case 5:
                a7i.e("Parameter has incorrect type.", obj instanceof s79);
                break;
            case 6:
                a7i.e("Parameter has incorrect type.", obj instanceof ww6);
                break;
            case 7:
                a7i.e("Parameter has incorrect type.", obj instanceof ex6);
                break;
            case 8:
                a7i.e("Parameter has incorrect type.", obj instanceof r8f);
                break;
        }
        return null;
    }

    public final boolean a() {
        Object obj = this.g;
        zca zcaVar = this.a;
        if (zcaVar != null) {
            int i2 = zcaVar.a;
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

    public final kn2 d(int i2) {
        String str;
        Bundle bundle = this.d;
        zca zcaVar = this.a;
        if (zcaVar != null && zcaVar.a == 0) {
            sr5 sr5Var = new sr5(new int[]{i2}, 1);
            if (this.e.equals(sr5Var)) {
                return this;
            }
            return new kn2(this.a, this.b, this.c, new Bundle(bundle), this.f, sr5Var, this.g);
        }
        Bundle bundle2 = Bundle.EMPTY;
        if (this.g != null) {
            bundle2 = new Bundle();
            l("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", 10, bundle2);
        }
        if (zcaVar != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + zcaVar.a;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + this.b;
        }
        return new kn2(new zca(str, bundle2), -1, this.c, bundle, this.f, new sr5(new int[]{i2}, 1), null);
    }

    public final void e(nl8 nl8Var) {
        if (this.f) {
            Object obj = this.g;
            int i2 = this.b;
            if (i2 == 19) {
                if (obj != null) {
                    nl8Var.j0((ex6) obj);
                    return;
                }
                return;
            }
            if (i2 == 24) {
                if (obj != null) {
                    nl8Var.R(((Float) obj).floatValue());
                    return;
                } else if (nl8Var.D() == 0.0f) {
                    nl8Var.a0();
                    return;
                } else {
                    nl8Var.C0();
                    return;
                }
            }
            if (i2 == 29) {
                if (obj != null) {
                    nl8Var.M((r8f) obj);
                    return;
                }
                return;
            }
            if (i2 == 31) {
                if (obj != null) {
                    nl8Var.q0((ww6) obj);
                    return;
                }
                return;
            }
            switch (i2) {
                case 1:
                    if (obj == null) {
                        nl8Var.V(!nl8Var.s());
                        break;
                    } else {
                        nl8Var.V(((Boolean) obj).booleanValue());
                        break;
                    }
                case 2:
                    nl8Var.a();
                    break;
                case 3:
                    nl8Var.stop();
                    break;
                case 4:
                    nl8Var.E();
                    break;
                case 5:
                    if (obj != null) {
                        nl8Var.f(((Long) obj).longValue());
                        break;
                    }
                    break;
                case 6:
                    nl8Var.C();
                    break;
                case 7:
                    nl8Var.S();
                    break;
                case 8:
                    nl8Var.d0();
                    break;
                case 9:
                    nl8Var.J0();
                    break;
                case 10:
                    if (obj != null) {
                        nl8Var.W(((Integer) obj).intValue());
                        break;
                    }
                    break;
                case 11:
                    nl8Var.L0();
                    break;
                case 12:
                    nl8Var.K0();
                    break;
                case 13:
                    if (obj != null) {
                        nl8Var.c(((Float) obj).floatValue());
                        break;
                    }
                    break;
                case 14:
                    if (obj == null) {
                        nl8Var.v(!nl8Var.F0());
                        break;
                    } else {
                        nl8Var.v(((Boolean) obj).booleanValue());
                        break;
                    }
                case 15:
                    if (obj != null) {
                        nl8Var.n0(((Integer) obj).intValue());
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
        if (!(obj instanceof kn2)) {
            return false;
        }
        kn2 kn2Var = (kn2) obj;
        return Objects.equals(this.a, kn2Var.a) && this.b == kn2Var.b && this.c == kn2Var.c && this.f == kn2Var.f && this.e.equals(kn2Var.e) && Objects.equals(this.g, kn2Var.g);
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), 0, Integer.valueOf(this.c), "", Boolean.valueOf(this.f), null, this.e, this.g);
    }

    public final Bundle j(int i2) {
        Bundle bundle = new Bundle();
        zca zcaVar = this.a;
        if (zcaVar != null) {
            bundle.putBundle(h, zcaVar.a());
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
        sr5 sr5Var = this.e;
        if (sr5Var.b != 1 || sr5Var.b(0) != 6) {
            bundle.putIntArray(m, Arrays.copyOfRange(sr5Var.a, 0, sr5Var.b));
        }
        if (this.g != null) {
            l(n, i2, bundle);
        }
        return bundle;
    }

    public final void l(String str, int i2, Bundle bundle) {
        zca zcaVar = this.a;
        int h2 = zcaVar != null ? zcaVar.a == 40010 ? 5 : 0 : h(this.b);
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
                bundle.putBundle(str, ((s79) obj).c());
                break;
            case 6:
                bundle.putBundle(str, ((ww6) obj).b(i2, false));
                break;
            case 7:
                bundle.putBundle(str, ((ex6) obj).c(i2));
                break;
            case 8:
                bundle.putBundle(str, ((r8f) obj).c());
                break;
        }
    }
}
