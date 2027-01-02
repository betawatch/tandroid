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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class pu6 {
    public static final pu6 g = new cu6().a();
    public static final String h = "0";
    public static final String i = "1";
    public static final String j = "2";
    public static final String k = "3";
    public static final String l = "4";
    public static final String m = "5";
    public final String a;
    public final ku6 b;
    public final ju6 c;
    public final xu6 d;
    public final fu6 e;
    public final mu6 f;

    public pu6(String str, fu6 fu6Var, ku6 ku6Var, ju6 ju6Var, xu6 xu6Var, mu6 mu6Var) {
        this.a = str;
        this.b = ku6Var;
        this.c = ju6Var;
        this.d = xu6Var;
        this.e = fu6Var;
        this.f = mu6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static pu6 a(int i2, Bundle bundle) {
        ju6 ju6Var;
        fu6 fu6Var;
        mu6 mu6Var;
        Map b;
        hu6 hu6Var;
        bu6 bu6Var;
        da9 g2;
        da9 b2;
        ku6 ku6Var;
        String string = bundle.getString(h, "");
        string.getClass();
        Bundle bundle2 = bundle.getBundle(i);
        if (bundle2 == null) {
            ju6Var = ju6.f;
        } else {
            iu6 iu6Var = new iu6();
            String str = ju6.g;
            ju6 ju6Var2 = ju6.f;
            iu6Var.a = bundle2.getLong(str, ju6Var2.a);
            iu6Var.b = bundle2.getLong(ju6.h, ju6Var2.b);
            iu6Var.c = bundle2.getLong(ju6.i, ju6Var2.c);
            iu6Var.d = bundle2.getFloat(ju6.j, ju6Var2.d);
            iu6Var.e = bundle2.getFloat(ju6.k, ju6Var2.e);
            ju6Var = new ju6(iu6Var);
        }
        ju6 ju6Var3 = ju6Var;
        Bundle bundle3 = bundle.getBundle(j);
        xu6 b3 = bundle3 == null ? xu6.M : xu6.b(i2, bundle3);
        Bundle bundle4 = bundle.getBundle(k);
        byte b4 = 0;
        Object[] objArr = 0;
        if (bundle4 == null) {
            fu6Var = fu6.r;
        } else {
            du6 du6Var = new du6();
            String str2 = eu6.j;
            eu6 eu6Var = eu6.i;
            long j2 = eu6Var.a;
            long j3 = eu6Var.d;
            long j4 = eu6Var.b;
            long X = ojf.X(bundle4.getLong(str2, j2));
            d7i.f(X >= 0);
            du6Var.a = X;
            du6Var.a(ojf.X(bundle4.getLong(eu6.k, eu6Var.c)));
            du6Var.c = bundle4.getBoolean(eu6.l, eu6Var.e);
            du6Var.d = bundle4.getBoolean(eu6.m, eu6Var.f);
            du6Var.e = bundle4.getBoolean(eu6.n, eu6Var.g);
            du6Var.f = bundle4.getBoolean(eu6.q, eu6Var.h);
            long j5 = bundle4.getLong(eu6.o, j4);
            if (j5 != j4) {
                d7i.f(j5 >= 0);
                du6Var.a = j5;
            }
            long j6 = bundle4.getLong(eu6.p, j3);
            if (j6 != j3) {
                du6Var.a(j6);
            }
            fu6Var = new fu6(du6Var);
        }
        fu6 fu6Var2 = fu6Var;
        Bundle bundle5 = bundle.getBundle(l);
        if (bundle5 == null) {
            mu6Var = mu6.d;
        } else {
            lu6 lu6Var = new lu6(b4, (boolean) (objArr == true ? 1 : 0));
            lu6Var.b = (Uri) bundle5.getParcelable(mu6.e);
            lu6Var.c = bundle5.getString(mu6.f);
            lu6Var.d = ojf.p(bundle5.getBundle(mu6.g));
            mu6Var = new mu6(lu6Var);
        }
        mu6 mu6Var2 = mu6Var;
        Bundle bundle6 = bundle.getBundle(m);
        if (bundle6 == null) {
            ku6Var = null;
        } else {
            Bundle bundle7 = bundle6.getBundle(ku6.k);
            if (bundle7 == null) {
                hu6Var = null;
            } else {
                String string2 = bundle7.getString(hu6.i);
                string2.getClass();
                UUID fromString = UUID.fromString(string2);
                Uri uri = (Uri) bundle7.getParcelable(hu6.j);
                String str3 = hu6.k;
                Bundle bundle8 = Bundle.EMPTY;
                Bundle bundle9 = bundle7.getBundle(str3);
                if (bundle9 == null) {
                    bundle9 = bundle8;
                }
                if (bundle9 == bundle8) {
                    b = ia9.h;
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
                    b = bq5.b(hashMap);
                }
                boolean z = bundle7.getBoolean(hu6.l, false);
                boolean z2 = bundle7.getBoolean(hu6.m, false);
                boolean z3 = bundle7.getBoolean(hu6.n, false);
                String str5 = hu6.o;
                ArrayList<Integer> arrayList = new ArrayList<>();
                ArrayList<Integer> integerArrayList = bundle7.getIntegerArrayList(str5);
                if (integerArrayList != null) {
                    arrayList = integerArrayList;
                }
                xp5 q = xp5.q(arrayList);
                byte[] byteArray = bundle7.getByteArray(hu6.p);
                gu6 gu6Var = new gu6();
                gu6Var.a = fromString;
                gu6Var.b = uri;
                gu6Var.c = bq5.b(b);
                gu6Var.d = z;
                gu6Var.f = z3;
                gu6Var.e = z2;
                gu6Var.g = xp5.q(q);
                gu6Var.h = byteArray != null ? Arrays.copyOf(byteArray, byteArray.length) : null;
                hu6Var = new hu6(gu6Var);
            }
            Bundle bundle10 = bundle6.getBundle(ku6.l);
            if (bundle10 == null) {
                bu6Var = null;
            } else {
                Uri uri2 = (Uri) bundle10.getParcelable(bu6.b);
                uri2.getClass();
                se3 se3Var = new se3((byte) 24);
                se3Var.b = uri2;
                bu6Var = new bu6(se3Var);
            }
            ArrayList parcelableArrayList = bundle6.getParcelableArrayList(ku6.m);
            if (parcelableArrayList == null) {
                sn4 sn4Var = xp5.b;
                g2 = da9.e;
            } else {
                vp5 p = xp5.p();
                int i3 = 0;
                while (i3 < parcelableArrayList.size()) {
                    Bundle bundle11 = (Bundle) parcelableArrayList.get(i3);
                    bundle11.getClass();
                    p.c(new aab(bundle11.getInt(aab.d, 0), bundle11.getInt(aab.e, 0), bundle11.getInt(aab.f, 0)));
                    i3++;
                    parcelableArrayList = parcelableArrayList;
                }
                g2 = p.g();
            }
            da9 da9Var = g2;
            ArrayList parcelableArrayList2 = bundle6.getParcelableArrayList(ku6.o);
            if (parcelableArrayList2 == null) {
                sn4 sn4Var2 = xp5.b;
                b2 = da9.e;
            } else {
                b2 = e41.b(new p41((byte) 11), parcelableArrayList2);
            }
            da9 da9Var2 = b2;
            long j7 = bundle6.getLong(ku6.p, -9223372036854775807L);
            Uri uri3 = (Uri) bundle6.getParcelable(ku6.i);
            uri3.getClass();
            ku6Var = new ku6(uri3, bundle6.getString(ku6.j), hu6Var, bu6Var, da9Var, bundle6.getString(ku6.n), da9Var2, j7);
        }
        return new pu6(string, fu6Var2, ku6Var, ju6Var3, b3, mu6Var2);
    }

    public final Bundle b(int i2, boolean z) {
        ku6 ku6Var;
        Bundle bundle = new Bundle();
        String str = this.a;
        if (!str.equals("")) {
            bundle.putString(h, str);
        }
        ju6 ju6Var = ju6.f;
        ju6 ju6Var2 = this.c;
        if (!ju6Var2.equals(ju6Var)) {
            bundle.putBundle(i, ju6Var2.b());
        }
        xu6 xu6Var = xu6.M;
        xu6 xu6Var2 = this.d;
        if (!xu6Var2.equals(xu6Var)) {
            bundle.putBundle(j, xu6Var2.c(i2));
        }
        eu6 eu6Var = eu6.i;
        fu6 fu6Var = this.e;
        if (!fu6Var.equals(eu6Var)) {
            Bundle bundle2 = new Bundle();
            long j2 = fu6Var.a;
            if (j2 != eu6Var.a) {
                bundle2.putLong(eu6.j, j2);
            }
            long j3 = fu6Var.c;
            if (j3 != eu6Var.c) {
                bundle2.putLong(eu6.k, j3);
            }
            long j4 = fu6Var.b;
            if (j4 != eu6Var.b) {
                bundle2.putLong(eu6.o, j4);
            }
            long j5 = fu6Var.d;
            if (j5 != eu6Var.d) {
                bundle2.putLong(eu6.p, j5);
            }
            boolean z2 = fu6Var.e;
            if (z2 != eu6Var.e) {
                bundle2.putBoolean(eu6.l, z2);
            }
            boolean z3 = fu6Var.f;
            if (z3 != eu6Var.f) {
                bundle2.putBoolean(eu6.m, z3);
            }
            boolean z4 = fu6Var.g;
            if (z4 != eu6Var.g) {
                bundle2.putBoolean(eu6.n, z4);
            }
            boolean z5 = fu6Var.h;
            if (z5 != eu6Var.h) {
                bundle2.putBoolean(eu6.q, z5);
            }
            bundle.putBundle(k, bundle2);
        }
        mu6 mu6Var = mu6.d;
        mu6 mu6Var2 = this.f;
        if (!mu6Var2.equals(mu6Var)) {
            Bundle bundle3 = new Bundle();
            Uri uri = mu6Var2.a;
            if (uri != null) {
                bundle3.putParcelable(mu6.e, uri);
            }
            String str2 = mu6Var2.b;
            if (str2 != null) {
                bundle3.putString(mu6.f, str2);
            }
            Bundle bundle4 = mu6Var2.c;
            if (bundle4 != null) {
                bundle3.putBundle(mu6.g, bundle4);
            }
            bundle.putBundle(l, bundle3);
        }
        if (z && (ku6Var = this.b) != null) {
            xp5 xp5Var = ku6Var.g;
            List list = ku6Var.e;
            Bundle bundle5 = new Bundle();
            bundle5.putParcelable(ku6.i, ku6Var.a);
            String str3 = ku6Var.b;
            if (str3 != null) {
                bundle5.putString(ku6.j, str3);
            }
            hu6 hu6Var = ku6Var.c;
            if (hu6Var != null) {
                String str4 = ku6.k;
                xp5 xp5Var2 = hu6Var.g;
                bq5 bq5Var = hu6Var.c;
                Bundle bundle6 = new Bundle();
                bundle6.putString(hu6.i, hu6Var.a.toString());
                Uri uri2 = hu6Var.b;
                if (uri2 != null) {
                    bundle6.putParcelable(hu6.j, uri2);
                }
                if (!bq5Var.isEmpty()) {
                    String str5 = hu6.k;
                    Bundle bundle7 = new Bundle();
                    for (Map.Entry entry : bq5Var.entrySet()) {
                        bundle7.putString((String) entry.getKey(), (String) entry.getValue());
                    }
                    bundle6.putBundle(str5, bundle7);
                }
                boolean z6 = hu6Var.d;
                if (z6) {
                    bundle6.putBoolean(hu6.l, z6);
                }
                boolean z7 = hu6Var.e;
                if (z7) {
                    bundle6.putBoolean(hu6.m, z7);
                }
                boolean z8 = hu6Var.f;
                if (z8) {
                    bundle6.putBoolean(hu6.n, z8);
                }
                if (!xp5Var2.isEmpty()) {
                    bundle6.putIntegerArrayList(hu6.o, new ArrayList<>(xp5Var2));
                }
                byte[] bArr = hu6Var.h;
                if (bArr != null) {
                    bundle6.putByteArray(hu6.p, bArr);
                }
                bundle5.putBundle(str4, bundle6);
            }
            bu6 bu6Var = ku6Var.d;
            if (bu6Var != null) {
                String str6 = ku6.l;
                Bundle bundle8 = new Bundle();
                bundle8.putParcelable(bu6.b, bu6Var.a);
                bundle5.putBundle(str6, bundle8);
            }
            if (!list.isEmpty()) {
                bundle5.putParcelableArrayList(ku6.m, e41.e(list, new p41((byte) 9)));
            }
            String str7 = ku6Var.f;
            if (str7 != null) {
                bundle5.putString(ku6.n, str7);
            }
            if (!xp5Var.isEmpty()) {
                bundle5.putParcelableArrayList(ku6.o, e41.e(xp5Var, new p41((byte) 10)));
            }
            long j6 = ku6Var.h;
            if (j6 != -9223372036854775807L) {
                bundle5.putLong(ku6.p, j6);
            }
            bundle.putBundle(m, bundle5);
        }
        return bundle;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pu6)) {
            return false;
        }
        pu6 pu6Var = (pu6) obj;
        return Objects.equals(this.a, pu6Var.a) && this.e.equals(pu6Var.e) && Objects.equals(this.b, pu6Var.b) && this.c.equals(pu6Var.c) && Objects.equals(this.d, pu6Var.d) && Objects.equals(this.f, pu6Var.f);
    }

    public final int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        ku6 ku6Var = this.b;
        return this.f.hashCode() + ((this.d.hashCode() + ((this.e.hashCode() + ((this.c.hashCode() + ((hashCode + (ku6Var != null ? ku6Var.hashCode() : 0)) * 31)) * 31)) * 31)) * 31);
    }
}
