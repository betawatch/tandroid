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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class b41 implements du4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ b41(byte b) {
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
    @Override // du4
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
        ce9 f3;
        ce9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((l94) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(s53.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(s53.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = parcelableArrayList.get(i6);
                            i6++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i7 = bundle2.getInt(u63.a);
                            int i8 = bundle2.getInt(u63.b);
                            int i9 = bundle2.getInt(u63.c);
                            int i10 = bundle2.getInt(u63.d, -1);
                            Bundle bundle3 = bundle2.getBundle(u63.e);
                            if (i10 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(pw9.c);
                                string.getClass();
                                charSequence2.setSpan(new pw9(string, bundle3.getInt(pw9.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new jqb(bundle3.getInt(jqb.d), bundle3.getInt(jqb.e), bundle3.getInt(jqb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new bl5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(htc.b);
                                string2.getClass();
                                charSequence2.setSpan(new htc(string2), i7, i8, i9);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(s53.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(s53.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(s53.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(s53.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = s53.y;
                        containsKey = bundle.containsKey(str4);
                        int i11 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = s53.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = s53.A;
                                int i12 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = s53.B;
                                float f4 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = s53.C;
                                int i13 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = s53.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = s53.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = s53.F;
                                        float f5 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = s53.G;
                                        float f6 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = s53.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            b3 = 0;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i14 = i3;
                                        ?? r30 = bundle.getBoolean(s53.I, false) ? 0 : b3;
                                        str3 = s53.J;
                                        if (bundle.containsKey(str3)) {
                                            i11 = bundle.getInt(str3);
                                        }
                                        int i15 = i11;
                                        String str12 = s53.K;
                                        float f7 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = s53.L;
                                        return new s53(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6, r30, i14, i15, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = s53.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = s53.G;
                                float f62 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = s53.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i142 = i3;
                                if (bundle.getBoolean(s53.I, false)) {
                                }
                                str3 = s53.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i152 = i11;
                                String str122 = s53.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = s53.L;
                                return new s53(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f62, r30, i142, i152, f7, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = s53.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = s53.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = s53.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = s53.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = s53.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = s53.G;
                        float f622 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = s53.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1422 = i3;
                        if (bundle.getBoolean(s53.I, false)) {
                        }
                        str3 = s53.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1522 = i11;
                        String str1222 = s53.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = s53.L;
                        return new s53(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f622, r30, i1422, i1522, f7, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = s53.y;
                containsKey = bundle.containsKey(str42);
                int i112 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = s53.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = s53.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = s53.C;
                if (bundle.containsKey(str822)) {
                }
                str = s53.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = s53.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = s53.G;
                float f6222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = s53.H;
                if (bundle.containsKey(str2)) {
                }
                int i14222 = i3;
                if (bundle.getBoolean(s53.I, false)) {
                }
                str3 = s53.J;
                if (bundle.containsKey(str3)) {
                }
                int i15222 = i112;
                String str12222 = s53.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = s53.L;
                return new s53(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6222, r30, i14222, i15222, f7, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((s53) obj).r);
            case 3:
                long j = ((v53) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return pr5.u(Integer.valueOf(((yi2) obj).a));
            case 5:
                x6c x6cVar = (x6c) obj;
                x6cVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = x6c.e;
                ce9 ce9Var = x6cVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ce9Var.d);
                nr5 listIterator = ce9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((w6c) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new kb3((xlb) obj);
            case 7:
                a26 a26Var = (a26) obj;
                return a26Var.a + ": " + a26Var.b;
            case 8:
                wk5 wk5Var = (wk5) obj;
                wk5Var.g();
                return pr5.q(lye.b(wk5Var.Z.b, new b41(b2)));
            case 9:
                uhb uhbVar = (uhb) obj;
                uhbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = uhbVar.a;
                if (i16 != 0) {
                    bundle5.putInt(uhb.d, i16);
                }
                int i17 = uhbVar.b;
                if (i17 != 0) {
                    bundle5.putInt(uhb.e, i17);
                }
                int i18 = uhbVar.c;
                if (i18 != 0) {
                    bundle5.putInt(uhb.f, i18);
                }
                return bundle5;
            case 10:
                iw6 iw6Var = (iw6) obj;
                iw6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(iw6.h, iw6Var.a);
                String str15 = iw6Var.b;
                if (str15 != null) {
                    bundle6.putString(iw6.i, str15);
                }
                String str16 = iw6Var.c;
                if (str16 != null) {
                    bundle6.putString(iw6.j, str16);
                }
                int i19 = iw6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(iw6.k, i19);
                }
                int i20 = iw6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(iw6.l, i20);
                }
                String str17 = iw6Var.f;
                if (str17 != null) {
                    bundle6.putString(iw6.m, str17);
                }
                String str18 = iw6Var.g;
                if (str18 != null) {
                    bundle6.putString(iw6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(iw6.h);
                uri.getClass();
                String string3 = bundle7.getString(iw6.i);
                String string4 = bundle7.getString(iw6.j);
                int i21 = bundle7.getInt(iw6.k, 0);
                int i22 = bundle7.getInt(iw6.l, 0);
                String string5 = bundle7.getString(iw6.m);
                String string6 = bundle7.getString(iw6.n);
                hw6 hw6Var = new hw6();
                hw6Var.a = uri;
                hw6Var.b = pj7.n(string3);
                hw6Var.c = string4;
                hw6Var.d = i21;
                hw6Var.e = i22;
                hw6Var.f = string5;
                hw6Var.g = string6;
                return new iw6(hw6Var);
            case 12:
                String str19 = (String) obj;
                mk1 mk1Var = t37.g;
                mk1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (mk1Var.b(str19.charAt(length))) {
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
                int i23 = zr5.d;
                if (collection instanceof zr5) {
                    return (zr5) collection;
                }
                boolean z = collection instanceof zr5;
                if (z) {
                    ie9 ie9Var = (ie9) ((zr5) collection);
                    yr5 yr5Var = ie9Var.h;
                    if (yr5Var == null) {
                        yr5Var = new yr5(ie9Var, b3);
                        ie9Var.h = yr5Var;
                    }
                    i4 = yr5Var.size();
                } else {
                    i4 = 11;
                }
                xr5 xr5Var = new xr5();
                xr5Var.b = false;
                dv7 dv7Var = new dv7();
                dv7Var.d(i4);
                xr5Var.a = dv7Var;
                if (z) {
                    zr5 zr5Var = (zr5) collection;
                    dv7 dv7Var2 = zr5Var instanceof ie9 ? ((ie9) zr5Var).e : null;
                    if (dv7Var2 != null) {
                        dv7Var.a(Math.max(dv7Var.c, dv7Var2.c));
                        if (dv7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                x1f.j(i5, dv7Var2.c);
                                Object obj3 = dv7Var2.a[i5];
                                x1f.j(i5, dv7Var2.c);
                                xr5Var.c(dv7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= dv7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        bs5 o = zr5Var.o();
                        dv7 dv7Var3 = xr5Var.a;
                        dv7Var3.a(Math.max(dv7Var3.c, o.size()));
                        for (cv7 cv7Var : zr5Var.o()) {
                            xr5Var.c(cv7Var.a(), cv7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        xr5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(xr5Var.a);
                if (xr5Var.a.c == 0) {
                    return ie9.n;
                }
                xr5Var.b = true;
                return new ie9(xr5Var.a);
            case 14:
                return Long.valueOf(((v53) obj).b);
            case 15:
                return Long.valueOf(((v53) obj).c);
            case 16:
                return pr5.q(lye.b(((cx6) obj).q().b, new b41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                kq4 kq4Var = kq4.Z;
                jq4 jq4Var = new jq4();
                if (bundle8 != null) {
                    ClassLoader classLoader = q31.class.getClassLoader();
                    String str20 = jhc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(kq4.a0);
                String str21 = kq4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                jq4Var.a = string7;
                String string8 = bundle8.getString(kq4.b0);
                String str22 = kq4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                jq4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(kq4.F0);
                if (parcelableArrayList2 == null) {
                    nr5 nr5Var = pr5.b;
                    f3 = ce9.e;
                } else {
                    mr5 p = pr5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(a26.c);
                        String string10 = bundle9.getString(a26.d);
                        string10.getClass();
                        p.c(new a26(string9, string10));
                    }
                    f3 = p.f();
                }
                jq4Var.c = pr5.q(f3);
                String string11 = bundle8.getString(kq4.c0);
                String str23 = kq4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                jq4Var.d = string11;
                jq4Var.e = bundle8.getInt(kq4.d0, kq4Var.e);
                jq4Var.f = bundle8.getInt(kq4.e0, kq4Var.f);
                jq4Var.g = bundle8.getFloat(kq4.O0, kq4Var.g);
                jq4Var.h = bundle8.getInt(kq4.G0, kq4Var.h);
                jq4Var.i = bundle8.getInt(kq4.f0, kq4Var.i);
                jq4Var.j = bundle8.getInt(kq4.g0, kq4Var.j);
                String string12 = bundle8.getString(kq4.h0);
                String str24 = kq4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                jq4Var.k = string12;
                String string13 = bundle8.getString(kq4.K0);
                String str25 = kq4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                jq4Var.m = string13;
                String string14 = bundle8.getString(kq4.i0);
                String str26 = kq4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                jq4Var.r = pj7.n(string14);
                String string15 = bundle8.getString(kq4.j0);
                String str27 = kq4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                jq4Var.s = pj7.n(string15);
                jq4Var.t = bundle8.getInt(kq4.k0, kq4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(kq4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(kq4.q0, kq4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        jq4Var.v = arrayList2;
                        jq4Var.w = (ps3) bundle8.getParcelable(kq4.m0);
                        jq4Var.x = bundle8.getLong(kq4.n0, kq4Var.y);
                        jq4Var.z = bundle8.getInt(kq4.o0, kq4Var.A);
                        jq4Var.A = bundle8.getInt(kq4.p0, kq4Var.B);
                        jq4Var.B = bundle8.getInt(kq4.N0, kq4Var.C);
                        jq4Var.C = bundle8.getInt(kq4.I0, kq4Var.D);
                        jq4Var.D = bundle8.getInt(kq4.J0, kq4Var.E);
                        jq4Var.a(f8);
                        jq4Var.F = bundle8.getInt(kq4.r0, kq4Var.G);
                        jq4Var.G = bundle8.getBoolean(kq4.M0, kq4Var.H);
                        jq4Var.H = bundle8.getFloat(kq4.s0, kq4Var.I);
                        jq4Var.I = bundle8.getByteArray(kq4.t0);
                        jq4Var.J = bundle8.getInt(kq4.u0, kq4Var.K);
                        jq4Var.L = bundle8.getInt(kq4.H0, kq4Var.M);
                        Bundle bundle10 = bundle8.getBundle(kq4.v0);
                        if (bundle10 != null) {
                            jq4Var.K = new en2(bundle10.getInt(en2.i, -1), bundle10.getInt(en2.j, -1), bundle10.getInt(en2.k, -1), bundle10.getByteArray(en2.l), bundle10.getInt(en2.m, -1), bundle10.getInt(en2.n, -1));
                        }
                        jq4Var.M = bundle8.getInt(kq4.w0, kq4Var.N);
                        jq4Var.N = bundle8.getInt(kq4.L0, kq4Var.O);
                        jq4Var.O = bundle8.getInt(kq4.x0, kq4Var.P);
                        jq4Var.P = bundle8.getInt(kq4.y0, kq4Var.Q);
                        jq4Var.Q = bundle8.getInt(kq4.z0, kq4Var.R);
                        jq4Var.R = bundle8.getInt(kq4.A0, kq4Var.S);
                        jq4Var.S = bundle8.getInt(kq4.B0, kq4Var.T);
                        jq4Var.U = bundle8.getInt(kq4.D0, kq4Var.V);
                        jq4Var.V = bundle8.getInt(kq4.E0, kq4Var.W);
                        jq4Var.W = bundle8.getInt(kq4.C0, kq4Var.X);
                        return new kq4(jq4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((w6c) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(c7c.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(w6c.f);
                if (parcelableArrayList3 == null) {
                    nr5 nr5Var2 = pr5.b;
                    b = ce9.e;
                } else {
                    b = q31.b(new b41((byte) 17), parcelableArrayList3);
                }
                w6c w6cVar = new w6c(bundle12.getString(w6c.g, ""), (kq4[]) b.toArray(new kq4[0]));
                int[] intArray = bundle11.getIntArray(c7c.d);
                intArray.getClass();
                return new c7c(w6cVar, vve.a(intArray));
            default:
                h7c h7cVar = (h7c) obj;
                h7cVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(h7c.f, h7cVar.b.c());
                bundle13.putIntArray(h7c.g, h7cVar.d);
                bundle13.putBooleanArray(h7c.h, h7cVar.e);
                bundle13.putBoolean(h7c.i, h7cVar.c);
                return bundle13;
        }
    }
}
