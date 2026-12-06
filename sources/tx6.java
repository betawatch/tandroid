// default package

import android.net.Uri;
import android.os.Bundle;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class tx6 {
    public static final tx6 g = new gx6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final ox6 b;
    public final nx6 c;
    public final by6 d;
    public final jx6 e;
    public final px6 f;

    public tx6(String str, jx6 jx6Var, ox6 ox6Var, nx6 nx6Var, by6 by6Var, px6 px6Var) {
        this.a = str;
        this.b = ox6Var;
        this.c = nx6Var;
        this.d = by6Var;
        this.e = jx6Var;
        this.f = px6Var;
    }

    public static tx6 a(int i2, Bundle bundle) {
        nx6 nx6Var;
        jx6 jx6Var;
        px6 px6Var;
        Map b;
        lx6 lx6Var;
        fx6 fx6Var;
        ig9 f;
        ig9 b2;
        ox6 ox6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            nx6Var = nx6.f;
        } else {
            mx6 mx6Var = new mx6();
            String str = nx6.g;
            nx6 nx6Var2 = nx6.f;
            mx6Var.a = bundle2.getLong(str, nx6Var2.a);
            mx6Var.b = bundle2.getLong(nx6.h, nx6Var2.b);
            mx6Var.c = bundle2.getLong(nx6.i, nx6Var2.c);
            mx6Var.d = bundle2.getFloat(nx6.j, nx6Var2.d);
            mx6Var.e = bundle2.getFloat(nx6.k, nx6Var2.e);
            nx6Var = new nx6(mx6Var);
        }
        nx6 nx6Var3 = nx6Var;
        Bundle bundle3 = bundle.getBundle(j);
        by6 b3 = bundle3 == null ? by6.M : by6.b(i2, bundle3);
        Bundle bundle4 = bundle.getBundle(k);
        boolean z = false;
        if (bundle4 == null) {
            jx6Var = jx6.r;
        } else {
            hx6 hx6Var = new hx6();
            String str2 = ix6.j;
            ix6 ix6Var = ix6.i;
            long j2 = ix6Var.a;
            long j3 = ix6Var.d;
            long j4 = ix6Var.b;
            long T = dkc.T(bundle4.getLong(str2, j2));
            boolean z2 = true;
            u4f.f(T >= 0);
            hx6Var.a = T;
            long T2 = dkc.T(bundle4.getLong(ix6.k, ix6Var.c));
            u4f.f(T2 == Long.MIN_VALUE || T2 >= 0);
            hx6Var.b = T2;
            hx6Var.c = bundle4.getBoolean(ix6.l, ix6Var.e);
            hx6Var.d = bundle4.getBoolean(ix6.m, ix6Var.f);
            hx6Var.e = bundle4.getBoolean(ix6.n, ix6Var.g);
            hx6Var.f = bundle4.getBoolean(ix6.q, ix6Var.h);
            long j5 = bundle4.getLong(ix6.o, j4);
            if (j5 != j4) {
                u4f.f(j5 >= 0);
                hx6Var.a = j5;
            }
            long j6 = bundle4.getLong(ix6.p, j3);
            if (j6 != j3) {
                if (j6 != Long.MIN_VALUE && j6 < 0) {
                    z2 = false;
                }
                u4f.f(z2);
                hx6Var.b = j6;
            }
            jx6Var = new jx6(hx6Var);
        }
        jx6 jx6Var2 = jx6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            px6Var = px6.d;
        } else {
            uo3 uo3Var = new uo3((byte) 17, z);
            uo3Var.b = (Uri) bundle5.getParcelable(px6.e);
            uo3Var.c = bundle5.getString(px6.f);
            uo3Var.d = dkc.o(bundle5.getBundle(px6.g));
            px6Var = new px6(uo3Var);
        }
        px6 px6Var2 = px6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            ox6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(ox6.k);
            if (bundle7 == null) {
                lx6Var = null;
            } else {
                String string2 = bundle7.getString(lx6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(lx6.j);
                String str3 = lx6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b = ng9.h;
                } else {
                    HashMap hashMap = new HashMap();
                    if (bundle9 != bundle8) {
                        for (String str4 : bundle9.keySet()) {
                            String string3 = bundle9.getString(str4);
                            if (string3 != null) {
                                hashMap.put(str4, string3);
                            }
                        }
                    }
                    b = ct5.b(hashMap);
                }
                boolean z3 = bundle7.getBoolean(lx6.l, false);
                boolean z4 = bundle7.getBoolean(lx6.m, false);
                boolean z5 = bundle7.getBoolean(lx6.n, false);
                String str5 = lx6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                ys5 q = ys5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(lx6.p);
                kx6 kx6Var = new kx6();
                kx6Var.a = fromString;
                kx6Var.b = uri;
                kx6Var.c = ct5.b(b);
                kx6Var.d = z3;
                kx6Var.f = z5;
                kx6Var.e = z4;
                kx6Var.g = ys5.q(q);
                kx6Var.h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                lx6Var = new lx6(kx6Var);
            }
            Bundle bundle10 = bundle6.getBundle(ox6.l);
            if (bundle10 == null) {
                fx6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(fx6.b);
                uri2.getClass();
                xu4 xu4Var = new xu4((byte) 13, z);
                xu4Var.b = uri2;
                fx6Var = new fx6(xu4Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(ox6.m);
            if (parcelableArrayList == null) {
                ws5 ws5Var = ys5.b;
                f = ig9.e;
            } else {
                vs5 p = ys5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new kkb(bundle11.getInt(kkb.d, 0), bundle11.getInt(kkb.e, 0), bundle11.getInt(kkb.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                f = p.f();
            }
            ig9 ig9Var = f;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(ox6.o);
            if (parcelableArrayList2 == null) {
                ws5 ws5Var2 = ys5.b;
                b2 = ig9.e;
            } else {
                b2 = i41.b(new t41((byte) 11), parcelableArrayList2);
            }
            ig9 ig9Var2 = b2;
            long j7 = bundle6.getLong(ox6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(ox6.i);
            uri3.getClass();
            ox6Var = new ox6(uri3, bundle6.getString(ox6.j), lx6Var, fx6Var, ig9Var, bundle6.getString(ox6.n), ig9Var2, j7);
        }
        return new tx6(string, jx6Var2, ox6Var, nx6Var3, b3, px6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        ox6 ox6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        nx6 nx6Var = nx6.f;
        nx6 nx6Var2 = this.c;
        if (!nx6Var2.equals(nx6Var)) {
            bundle.putBundle(i, nx6Var2.b());
        }
        by6 by6Var = by6.M;
        by6 by6Var2 = this.d;
        if (!by6Var2.equals(by6Var)) {
            bundle.putBundle(j, by6Var2.c(i2));
        }
        ix6 ix6Var = ix6.i;
        jx6 jx6Var = this.e;
        if (!jx6Var.equals(ix6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = jx6Var.a;
            if (j2 != ix6Var.a) {
                bundle2.putLong(ix6.j, j2);
            }
            long j3 = jx6Var.c;
            if (j3 != ix6Var.c) {
                bundle2.putLong(ix6.k, j3);
            }
            long j4 = jx6Var.b;
            if (j4 != ix6Var.b) {
                bundle2.putLong(ix6.o, j4);
            }
            long j5 = jx6Var.d;
            if (j5 != ix6Var.d) {
                bundle2.putLong(ix6.p, j5);
            }
            boolean z2 = jx6Var.e;
            if (z2 != ix6Var.e) {
                bundle2.putBoolean(ix6.l, z2);
            }
            boolean z3 = jx6Var.f;
            if (z3 != ix6Var.f) {
                bundle2.putBoolean(ix6.m, z3);
            }
            boolean z4 = jx6Var.g;
            if (z4 != ix6Var.g) {
                bundle2.putBoolean(ix6.n, z4);
            }
            boolean z5 = jx6Var.h;
            if (z5 != ix6Var.h) {
                bundle2.putBoolean(ix6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        px6 px6Var = px6.d;
        px6 px6Var2 = this.f;
        if (!px6Var2.equals(px6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = px6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(px6.e, uri);
            }
            String str2 = px6Var2.b;
            if (str2 != null) {
                bundle3.putString(px6.f, str2);
            }
            Bundle bundle4 = px6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(px6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (ox6Var = this.b) != null) {
            ys5 ys5Var = ox6Var.g;
            List list = ox6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(ox6.i, ox6Var.a);
            String str3 = ox6Var.b;
            if (str3 != null) {
                bundle5.putString(ox6.j, str3);
            }
            lx6 lx6Var = ox6Var.c;
            if (lx6Var != null) {
                String str4 = ox6.k;
                ys5 ys5Var2 = lx6Var.g;
                ct5 ct5Var = lx6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(lx6.i, lx6Var.a.toString());
                Uri uri2 = lx6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(lx6.j, uri2);
                }
                if (!ct5Var.isEmpty()) {
                    String str5 = lx6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : ct5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = lx6Var.d;
                if (z6) {
                    bundle6.putBoolean(lx6.l, z6);
                }
                boolean z7 = lx6Var.e;
                if (z7) {
                    bundle6.putBoolean(lx6.m, z7);
                }
                boolean z8 = lx6Var.f;
                if (z8) {
                    bundle6.putBoolean(lx6.n, z8);
                }
                if (!ys5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(lx6.o, new ArrayList<>(ys5Var2));
                }
                byte[] bArr = lx6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(lx6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            fx6 fx6Var = ox6Var.d;
            if (fx6Var != null) {
                String str6 = ox6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(fx6.b, fx6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(ox6.m, i41.c(list, new t41((byte) 9)));
            }
            String str7 = ox6Var.f;
            if (str7 != null) {
                bundle5.putString(ox6.n, str7);
            }
            if (!ys5Var.isEmpty()) {
                bundle5.putParcelableArrayList(ox6.o, i41.c(ys5Var, new t41((byte) 10)));
            }
            long j6 = ox6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(ox6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tx6)) {
            return false;
        }
        tx6 tx6Var = (tx6) obj;
        return Objects.equals(this.a, tx6Var.a) && this.e.equals(tx6Var.e) && Objects.equals(this.b, tx6Var.b) && this.c.equals(tx6Var.c) && Objects.equals(this.d, tx6Var.d) && Objects.equals(this.f, tx6Var.f);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        ox6 ox6Var = this.b;
        return this.f.hashCode() + ((this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((hashCode + (ox6Var != null ? ox6Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
