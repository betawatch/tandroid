// default package

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Layout;
import android.text.SpannableString;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class q31 implements bt4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ q31(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:234:0x06ae  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06cf  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x06e0  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06f1  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0702  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0723  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0734  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x0742  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0755  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0762  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0770  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0781  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0777  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0758  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0749  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x072a  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x06f8  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06e7  */
    /* JADX WARN: Removed duplicated region for block: B:282:0x06d6  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.text.Spannable, android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r30v2 */
    @Override // bt4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object apply(Object obj) {
        CharSequence charSequence;
        Bitmap bitmap;
        boolean containsKey;
        float f;
        int i;
        String str;
        float f2;
        int i2;
        String str2;
        int i3;
        String str3;
        int i4;
        int i5;
        rb9 f3;
        rb9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((n84) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(v43.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(v43.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = parcelableArrayList.get(i6);
                            i6++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i7 = bundle2.getInt(x53.a);
                            int i8 = bundle2.getInt(x53.b);
                            int i9 = bundle2.getInt(x53.c);
                            int i10 = bundle2.getInt(x53.d, -1);
                            Bundle bundle3 = bundle2.getBundle(x53.e);
                            if (i10 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(fu9.c);
                                string.getClass();
                                charSequence2.setSpan(new fu9(string, bundle3.getInt(fu9.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new vnb(bundle3.getInt(vnb.d), bundle3.getInt(vnb.e), bundle3.getInt(vnb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new zi5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(uqc.b);
                                string2.getClass();
                                charSequence2.setSpan(new uqc(string2), i7, i8, i9);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(v43.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(v43.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(v43.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(v43.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = v43.y;
                        containsKey = bundle.containsKey(str4);
                        int i11 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = v43.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = v43.A;
                                int i12 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = v43.B;
                                float f4 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = v43.C;
                                int i13 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = v43.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = v43.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = v43.F;
                                        float f5 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = v43.G;
                                        float f6 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = v43.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            b3 = 0;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i14 = i3;
                                        ?? r30 = bundle.getBoolean(v43.I, false) ? 0 : b3;
                                        str3 = v43.J;
                                        if (bundle.containsKey(str3)) {
                                            i11 = bundle.getInt(str3);
                                        }
                                        int i15 = i11;
                                        String str12 = v43.K;
                                        float f7 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = v43.L;
                                        return new v43(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6, r30, i14, i15, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = v43.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = v43.G;
                                float f62 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = v43.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i142 = i3;
                                if (bundle.getBoolean(v43.I, false)) {
                                }
                                str3 = v43.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i152 = i11;
                                String str122 = v43.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = v43.L;
                                return new v43(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f62, r30, i142, i152, f7, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = v43.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = v43.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = v43.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = v43.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = v43.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = v43.G;
                        float f622 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = v43.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1422 = i3;
                        if (bundle.getBoolean(v43.I, false)) {
                        }
                        str3 = v43.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1522 = i11;
                        String str1222 = v43.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = v43.L;
                        return new v43(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f622, r30, i1422, i1522, f7, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = v43.y;
                containsKey = bundle.containsKey(str42);
                int i112 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = v43.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = v43.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = v43.C;
                if (bundle.containsKey(str822)) {
                }
                str = v43.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = v43.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = v43.G;
                float f6222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = v43.H;
                if (bundle.containsKey(str2)) {
                }
                int i14222 = i3;
                if (bundle.getBoolean(v43.I, false)) {
                }
                str3 = v43.J;
                if (bundle.containsKey(str3)) {
                }
                int i15222 = i112;
                String str12222 = v43.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = v43.L;
                return new v43(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6222, r30, i14222, i15222, f7, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((v43) obj).r);
            case 3:
                long j = ((y43) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return op5.u(Integer.valueOf(((ei2) obj).a));
            case 5:
                l4c l4cVar = (l4c) obj;
                l4cVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = l4c.e;
                rb9 rb9Var = l4cVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(rb9Var.d);
                mp5 listIterator = rb9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((k4c) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new na3((ljb) obj);
            case 7:
                zz5 zz5Var = (zz5) obj;
                return zz5Var.a + ": " + zz5Var.b;
            case 8:
                ui5 ui5Var = (ui5) obj;
                ui5Var.g();
                return op5.q(lve.b(ui5Var.Z.b, new q31(b2)));
            case 9:
                jfb jfbVar = (jfb) obj;
                jfbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = jfbVar.a;
                if (i16 != 0) {
                    bundle5.putInt(jfb.d, i16);
                }
                int i17 = jfbVar.b;
                if (i17 != 0) {
                    bundle5.putInt(jfb.e, i17);
                }
                int i18 = jfbVar.c;
                if (i18 != 0) {
                    bundle5.putInt(jfb.f, i18);
                }
                return bundle5;
            case 10:
                iu6 iu6Var = (iu6) obj;
                iu6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(iu6.h, iu6Var.a);
                String str15 = iu6Var.b;
                if (str15 != null) {
                    bundle6.putString(iu6.i, str15);
                }
                String str16 = iu6Var.c;
                if (str16 != null) {
                    bundle6.putString(iu6.j, str16);
                }
                int i19 = iu6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(iu6.k, i19);
                }
                int i20 = iu6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(iu6.l, i20);
                }
                String str17 = iu6Var.f;
                if (str17 != null) {
                    bundle6.putString(iu6.m, str17);
                }
                String str18 = iu6Var.g;
                if (str18 != null) {
                    bundle6.putString(iu6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(iu6.h);
                uri.getClass();
                String string3 = bundle7.getString(iu6.i);
                String string4 = bundle7.getString(iu6.j);
                int i21 = bundle7.getInt(iu6.k, 0);
                int i22 = bundle7.getInt(iu6.l, 0);
                String string5 = bundle7.getString(iu6.m);
                String string6 = bundle7.getString(iu6.n);
                hu6 hu6Var = new hu6();
                hu6Var.a = uri;
                hu6Var.b = lh7.n(string3);
                hu6Var.c = string4;
                hu6Var.d = i21;
                hu6Var.e = i22;
                hu6Var.f = string5;
                hu6Var.g = string6;
                return new iu6(hu6Var);
            case 12:
                String str19 = (String) obj;
                ak1 ak1Var = s17.g;
                ak1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (ak1Var.b(str19.charAt(length))) {
                            length--;
                        } else {
                            b3 = 0;
                        }
                    }
                }
                if (b3 != 0 && !str19.isEmpty()) {
                    return str19;
                }
                StringBuilder sb = new StringBuilder(str19.length() + 16);
                sb.append('\"');
                while (r6 < str19.length()) {
                    char charAt = str19.charAt(r6);
                    if (charAt == '\r' || charAt == '\\' || charAt == '\"') {
                        sb.append('\\');
                    }
                    sb.append(charAt);
                    r6++;
                }
                sb.append('\"');
                return sb.toString();
            case 13:
                Collection collection = (Collection) obj;
                int i23 = yp5.d;
                if (collection instanceof yp5) {
                    return (yp5) collection;
                }
                boolean z = collection instanceof yp5;
                if (z) {
                    xb9 xb9Var = (xb9) ((yp5) collection);
                    xp5 xp5Var = xb9Var.h;
                    if (xp5Var == null) {
                        xp5Var = new xp5(xb9Var, b3);
                        xb9Var.h = xp5Var;
                    }
                    i4 = xp5Var.size();
                } else {
                    i4 = 11;
                }
                wp5 wp5Var = new wp5();
                wp5Var.b = false;
                rs7 rs7Var = new rs7();
                rs7Var.d(i4);
                wp5Var.a = rs7Var;
                if (z) {
                    yp5 yp5Var = (yp5) collection;
                    rs7 rs7Var2 = yp5Var instanceof xb9 ? ((xb9) yp5Var).e : null;
                    if (rs7Var2 != null) {
                        rs7Var.a(Math.max(rs7Var.c, rs7Var2.c));
                        if (rs7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                yye.j(i5, rs7Var2.c);
                                Object obj3 = rs7Var2.a[i5];
                                yye.j(i5, rs7Var2.c);
                                wp5Var.c(rs7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= rs7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        aq5 o = yp5Var.o();
                        rs7 rs7Var3 = wp5Var.a;
                        rs7Var3.a(Math.max(rs7Var3.c, o.size()));
                        for (qs7 qs7Var : yp5Var.o()) {
                            wp5Var.c(qs7Var.a(), qs7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        wp5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(wp5Var.a);
                if (wp5Var.a.c == 0) {
                    return xb9.n;
                }
                wp5Var.b = true;
                return new xb9(wp5Var.a);
            case 14:
                return Long.valueOf(((y43) obj).b);
            case 15:
                return Long.valueOf(((y43) obj).c);
            case 16:
                return op5.q(lve.b(((bv6) obj).r().b, new q31(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                ip4 ip4Var = ip4.Z;
                hp4 hp4Var = new hp4();
                if (bundle8 != null) {
                    ClassLoader classLoader = f31.class.getClassLoader();
                    String str20 = xec.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(ip4.a0);
                String str21 = ip4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                hp4Var.a = string7;
                String string8 = bundle8.getString(ip4.b0);
                String str22 = ip4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                hp4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(ip4.F0);
                if (parcelableArrayList2 == null) {
                    mp5 mp5Var = op5.b;
                    f3 = rb9.e;
                } else {
                    lp5 p = op5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(zz5.c);
                        String string10 = bundle9.getString(zz5.d);
                        string10.getClass();
                        p.c(new zz5(string9, string10));
                    }
                    f3 = p.f();
                }
                hp4Var.c = op5.q(f3);
                String string11 = bundle8.getString(ip4.c0);
                String str23 = ip4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                hp4Var.d = string11;
                hp4Var.e = bundle8.getInt(ip4.d0, ip4Var.e);
                hp4Var.f = bundle8.getInt(ip4.e0, ip4Var.f);
                hp4Var.g = bundle8.getFloat(ip4.O0, ip4Var.g);
                hp4Var.h = bundle8.getInt(ip4.G0, ip4Var.h);
                hp4Var.i = bundle8.getInt(ip4.f0, ip4Var.i);
                hp4Var.j = bundle8.getInt(ip4.g0, ip4Var.j);
                String string12 = bundle8.getString(ip4.h0);
                String str24 = ip4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                hp4Var.k = string12;
                String string13 = bundle8.getString(ip4.K0);
                String str25 = ip4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                hp4Var.m = string13;
                String string14 = bundle8.getString(ip4.i0);
                String str26 = ip4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                hp4Var.r = lh7.n(string14);
                String string15 = bundle8.getString(ip4.j0);
                String str27 = ip4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                hp4Var.s = lh7.n(string15);
                hp4Var.t = bundle8.getInt(ip4.k0, ip4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(ip4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(ip4.q0, ip4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        hp4Var.v = arrayList2;
                        hp4Var.w = (rr3) bundle8.getParcelable(ip4.m0);
                        hp4Var.x = bundle8.getLong(ip4.n0, ip4Var.y);
                        hp4Var.z = bundle8.getInt(ip4.o0, ip4Var.A);
                        hp4Var.A = bundle8.getInt(ip4.p0, ip4Var.B);
                        hp4Var.B = bundle8.getInt(ip4.N0, ip4Var.C);
                        hp4Var.C = bundle8.getInt(ip4.I0, ip4Var.D);
                        hp4Var.D = bundle8.getInt(ip4.J0, ip4Var.E);
                        hp4Var.a(f8);
                        hp4Var.F = bundle8.getInt(ip4.r0, ip4Var.G);
                        hp4Var.G = bundle8.getBoolean(ip4.M0, ip4Var.H);
                        hp4Var.H = bundle8.getFloat(ip4.s0, ip4Var.I);
                        hp4Var.I = bundle8.getByteArray(ip4.t0);
                        hp4Var.J = bundle8.getInt(ip4.u0, ip4Var.K);
                        hp4Var.L = bundle8.getInt(ip4.H0, ip4Var.M);
                        Bundle bundle10 = bundle8.getBundle(ip4.v0);
                        if (bundle10 != null) {
                            hp4Var.K = new km2(bundle10.getInt(km2.i, -1), bundle10.getInt(km2.j, -1), bundle10.getInt(km2.k, -1), bundle10.getByteArray(km2.l), bundle10.getInt(km2.m, -1), bundle10.getInt(km2.n, -1));
                        }
                        hp4Var.M = bundle8.getInt(ip4.w0, ip4Var.N);
                        hp4Var.N = bundle8.getInt(ip4.L0, ip4Var.O);
                        hp4Var.O = bundle8.getInt(ip4.x0, ip4Var.P);
                        hp4Var.P = bundle8.getInt(ip4.y0, ip4Var.Q);
                        hp4Var.Q = bundle8.getInt(ip4.z0, ip4Var.R);
                        hp4Var.R = bundle8.getInt(ip4.A0, ip4Var.S);
                        hp4Var.S = bundle8.getInt(ip4.B0, ip4Var.T);
                        hp4Var.U = bundle8.getInt(ip4.D0, ip4Var.V);
                        hp4Var.V = bundle8.getInt(ip4.E0, ip4Var.W);
                        hp4Var.W = bundle8.getInt(ip4.C0, ip4Var.X);
                        return new ip4(hp4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((k4c) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(q4c.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(k4c.f);
                if (parcelableArrayList3 == null) {
                    mp5 mp5Var2 = op5.b;
                    b = rb9.e;
                } else {
                    b = f31.b(new q31((byte) 17), parcelableArrayList3);
                }
                k4c k4cVar = new k4c(bundle12.getString(k4c.g, ""), (ip4[]) b.toArray(new ip4[0]));
                int[] intArray = bundle11.getIntArray(q4c.d);
                intArray.getClass();
                return new q4c(k4cVar, vse.a(intArray));
            default:
                v4c v4cVar = (v4c) obj;
                v4cVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(v4c.f, v4cVar.b.c());
                bundle13.putIntArray(v4c.g, v4cVar.d);
                bundle13.putBooleanArray(v4c.h, v4cVar.e);
                bundle13.putBoolean(v4c.i, v4cVar.c);
                return bundle13;
        }
    }
}
