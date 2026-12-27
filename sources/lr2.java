// default package

import android.os.Bundle;
import j$.util.Objects;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class lr2 {
    public static final String h;
    public static final String i;
    public static final String j;
    public static final String k;
    public static final String l;
    public static final String m;
    public static final String n;
    public final wqa a;
    public final int b;
    public final int c;
    public final Bundle d;
    public final o06 e;
    public final boolean f;
    public final Object g;

    static {
        String str = ufe.a;
        h = "0";
        i = "1";
        j = "2";
        k = "4";
        l = "5";
        m = "8";
        n = "9";
    }

    public lr2(wqa wqaVar, int i2, int i3, Bundle bundle, boolean z, o06 o06Var, Object obj) {
        this.a = wqaVar;
        this.b = i2;
        this.c = i3;
        this.d = new Bundle(bundle);
        this.f = z;
        this.e = o06Var;
        this.g = obj;
    }

    public static boolean b(int i2, List list) {
        for (int i3 = 0; i3 < list.size(); i3++) {
            if (((lr2) list.get(i3)).e.b(0) == i2) {
                return true;
            }
        }
        return false;
    }

    public static lr2 c(wqa wqaVar) {
        String str = wqaVar.b;
        Bundle bundle = wqaVar.c;
        if (str.startsWith("androidx.media3.session.PLAYER_COMMAND_")) {
            int parseInt = Integer.parseInt(str.substring(39));
            Object g = g(h(parseInt), bundle);
            kr2 kr2Var = new kr2();
            v2h.e("sessionCommand is already set. Only one of sessionCommand and playerCommand should be set.", ((wqa) kr2Var.d) == null);
            kr2Var.a = parseInt;
            kr2Var.g = k(h(parseInt), g);
            return kr2Var.a();
        }
        int parseInt2 = Integer.parseInt(str.substring(40));
        Object g2 = g(parseInt2 == 40010 ? 5 : 0, bundle);
        kr2 kr2Var2 = new kr2();
        wqa wqaVar2 = new wqa(parseInt2);
        v2h.e("playerCommands is already set. Only one of sessionCommand and playerCommand should be set.", kr2Var2.a == -1);
        kr2Var2.d = wqaVar2;
        kr2Var2.g = k(wqaVar2.a == 40010 ? 5 : 0, g2);
        return kr2Var2.a();
    }

    public static up9 f(List list) {
        int b;
        if (list.isEmpty()) {
            uv4 uv4Var = r06.b;
            return up9.e;
        }
        int i2 = -1;
        int i3 = -1;
        for (int i4 = 0; i4 < list.size(); i4++) {
            lr2 lr2Var = (lr2) list.get(i4);
            boolean z = lr2Var.f;
            o06 o06Var = lr2Var.e;
            if (z && lr2Var.a()) {
                int i5 = 0;
                while (true) {
                    if (i5 < o06Var.b && (b = o06Var.b(i5)) != 6) {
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
        p06 p = r06.p();
        if (i2 != -1) {
            p.c(((lr2) list.get(i2)).d(2));
        }
        if (i3 != -1) {
            p.c(((lr2) list.get(i3)).d(3));
        }
        for (int i6 = 0; i6 < list.size(); i6++) {
            lr2 lr2Var2 = (lr2) list.get(i6);
            if (lr2Var2.f && lr2Var2.a() && i6 != i2 && i6 != i3 && lr2Var2.e.a(6)) {
                p.c(lr2Var2.d(6));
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
                return ij9.a(bundle2);
            case 6:
                Bundle bundle3 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle3.getClass();
                return x57.a(10, bundle3);
            case 7:
                Bundle bundle4 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle4.getClass();
                return f67.b(10, bundle4);
            case 8:
                Bundle bundle5 = bundle.getBundle("androidx.media3.session.CUSTOM_COMMAND_PARAMETER");
                bundle5.getClass();
                return r4e.b(bundle5);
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
                v2h.e("Parameter has incorrect type.", obj instanceof Long);
                break;
            case 2:
                v2h.e("Parameter has incorrect type.", obj instanceof Integer);
                break;
            case 3:
                v2h.e("Parameter has incorrect type.", obj instanceof Boolean);
                break;
            case 4:
                if (obj instanceof Double) {
                    obj = Float.valueOf(((Double) obj).floatValue());
                }
                v2h.e("Parameter has incorrect type.", obj instanceof Float);
                break;
            case 5:
                v2h.e("Parameter has incorrect type.", obj instanceof ij9);
                break;
            case 6:
                v2h.e("Parameter has incorrect type.", obj instanceof x57);
                break;
            case 7:
                v2h.e("Parameter has incorrect type.", obj instanceof f67);
                break;
            case 8:
                v2h.e("Parameter has incorrect type.", obj instanceof r4e);
                break;
        }
        return null;
    }

    public final boolean a() {
        Object obj = this.g;
        wqa wqaVar = this.a;
        if (wqaVar != null) {
            int i2 = wqaVar.a;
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

    public final lr2 d(int i2) {
        String str;
        Bundle bundle = this.d;
        wqa wqaVar = this.a;
        if (wqaVar != null && wqaVar.a == 0) {
            o06 o06Var = new o06(new int[]{i2}, 1);
            if (this.e.equals(o06Var)) {
                return this;
            }
            return new lr2(this.a, this.b, this.c, new Bundle(bundle), this.f, o06Var, this.g);
        }
        Bundle bundle2 = Bundle.EMPTY;
        if (this.g != null) {
            bundle2 = new Bundle();
            l("androidx.media3.session.CUSTOM_COMMAND_PARAMETER", 10, bundle2);
        }
        if (wqaVar != null) {
            str = "androidx.media3.session.SESSION_COMMAND_" + wqaVar.a;
        } else {
            str = "androidx.media3.session.PLAYER_COMMAND_" + this.b;
        }
        return new lr2(new wqa(str, bundle2), -1, this.c, bundle, this.f, new o06(new int[]{i2}, 1), null);
    }

    public final void e(zv8 zv8Var) {
        if (this.f) {
            Object obj = this.g;
            int i2 = this.b;
            if (i2 == 19) {
                if (obj != null) {
                    zv8Var.j0((f67) obj);
                    return;
                }
                return;
            }
            if (i2 == 24) {
                if (obj != null) {
                    zv8Var.R(((Float) obj).floatValue());
                    return;
                } else if (zv8Var.D() == 0.0f) {
                    zv8Var.a0();
                    return;
                } else {
                    zv8Var.C0();
                    return;
                }
            }
            if (i2 == 29) {
                if (obj != null) {
                    zv8Var.M((r4e) obj);
                    return;
                }
                return;
            }
            if (i2 == 31) {
                if (obj != null) {
                    zv8Var.q0((x57) obj);
                    return;
                }
                return;
            }
            switch (i2) {
                case 1:
                    if (obj == null) {
                        zv8Var.V(!zv8Var.s());
                        break;
                    } else {
                        zv8Var.V(((Boolean) obj).booleanValue());
                        break;
                    }
                case 2:
                    zv8Var.d();
                    break;
                case 3:
                    zv8Var.stop();
                    break;
                case 4:
                    zv8Var.E();
                    break;
                case 5:
                    if (obj != null) {
                        zv8Var.c(((Long) obj).longValue());
                        break;
                    }
                    break;
                case 6:
                    zv8Var.C();
                    break;
                case 7:
                    zv8Var.S();
                    break;
                case 8:
                    zv8Var.d0();
                    break;
                case 9:
                    zv8Var.J0();
                    break;
                case 10:
                    if (obj != null) {
                        zv8Var.W(((Integer) obj).intValue());
                        break;
                    }
                    break;
                case 11:
                    zv8Var.L0();
                    break;
                case 12:
                    zv8Var.K0();
                    break;
                case 13:
                    if (obj != null) {
                        zv8Var.e(((Float) obj).floatValue());
                        break;
                    }
                    break;
                case 14:
                    if (obj == null) {
                        zv8Var.v(!zv8Var.F0());
                        break;
                    } else {
                        zv8Var.v(((Boolean) obj).booleanValue());
                        break;
                    }
                case 15:
                    if (obj != null) {
                        zv8Var.n0(((Integer) obj).intValue());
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
        if (!(obj instanceof lr2)) {
            return false;
        }
        lr2 lr2Var = (lr2) obj;
        return Objects.equals(this.a, lr2Var.a) && this.b == lr2Var.b && this.c == lr2Var.c && this.f == lr2Var.f && this.e.equals(lr2Var.e) && Objects.equals(this.g, lr2Var.g);
    }

    public final int hashCode() {
        return Objects.hash(this.a, Integer.valueOf(this.b), 0, Integer.valueOf(this.c), "", Boolean.valueOf(this.f), null, this.e, this.g);
    }

    public final Bundle j(int i2) {
        Bundle bundle = new Bundle();
        wqa wqaVar = this.a;
        if (wqaVar != null) {
            bundle.putBundle(h, wqaVar.a());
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
        o06 o06Var = this.e;
        if (o06Var.b != 1 || o06Var.b(0) != 6) {
            bundle.putIntArray(m, Arrays.copyOfRange(o06Var.a, 0, o06Var.b));
        }
        if (this.g != null) {
            l(n, i2, bundle);
        }
        return bundle;
    }

    public final void l(String str, int i2, Bundle bundle) {
        wqa wqaVar = this.a;
        int h2 = wqaVar != null ? wqaVar.a == 40010 ? 5 : 0 : h(this.b);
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
                bundle.putBundle(str, ((ij9) obj).c());
                break;
            case 6:
                bundle.putBundle(str, ((x57) obj).b(i2, false));
                break;
            case 7:
                bundle.putBundle(str, ((f67) obj).c(i2));
                break;
            case 8:
                bundle.putBundle(str, ((r4e) obj).c());
                break;
        }
    }
}
