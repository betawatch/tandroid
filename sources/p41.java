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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class p41 implements gt4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ p41(byte b) {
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
    @Override // gt4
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
        bc9 f3;
        bc9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((h94) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(t53.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(t53.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = parcelableArrayList.get(i6);
                            i6++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i7 = bundle2.getInt(v63.a);
                            int i8 = bundle2.getInt(v63.b);
                            int i9 = bundle2.getInt(v63.c);
                            int i10 = bundle2.getInt(v63.d, -1);
                            Bundle bundle3 = bundle2.getBundle(v63.e);
                            if (i10 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(pu9.c);
                                string.getClass();
                                charSequence2.setSpan(new pu9(string, bundle3.getInt(pu9.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new hob(bundle3.getInt(hob.d), bundle3.getInt(hob.e), bundle3.getInt(hob.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new uj5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(erc.b);
                                string2.getClass();
                                charSequence2.setSpan(new erc(string2), i7, i8, i9);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(t53.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(t53.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(t53.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(t53.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = t53.y;
                        containsKey = bundle.containsKey(str4);
                        int i11 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = t53.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = t53.A;
                                int i12 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = t53.B;
                                float f4 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = t53.C;
                                int i13 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = t53.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = t53.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = t53.F;
                                        float f5 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = t53.G;
                                        float f6 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = t53.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            b3 = 0;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i14 = i3;
                                        ?? r30 = bundle.getBoolean(t53.I, false) ? 0 : b3;
                                        str3 = t53.J;
                                        if (bundle.containsKey(str3)) {
                                            i11 = bundle.getInt(str3);
                                        }
                                        int i15 = i11;
                                        String str12 = t53.K;
                                        float f7 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = t53.L;
                                        return new t53(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6, r30, i14, i15, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = t53.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = t53.G;
                                float f62 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = t53.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i142 = i3;
                                if (bundle.getBoolean(t53.I, false)) {
                                }
                                str3 = t53.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i152 = i11;
                                String str122 = t53.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = t53.L;
                                return new t53(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f62, r30, i142, i152, f7, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = t53.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = t53.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = t53.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = t53.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = t53.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = t53.G;
                        float f622 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = t53.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1422 = i3;
                        if (bundle.getBoolean(t53.I, false)) {
                        }
                        str3 = t53.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1522 = i11;
                        String str1222 = t53.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = t53.L;
                        return new t53(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f622, r30, i1422, i1522, f7, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = t53.y;
                containsKey = bundle.containsKey(str42);
                int i112 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = t53.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = t53.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = t53.C;
                if (bundle.containsKey(str822)) {
                }
                str = t53.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = t53.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = t53.G;
                float f6222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = t53.H;
                if (bundle.containsKey(str2)) {
                }
                int i14222 = i3;
                if (bundle.getBoolean(t53.I, false)) {
                }
                str3 = t53.J;
                if (bundle.containsKey(str3)) {
                }
                int i15222 = i112;
                String str12222 = t53.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = t53.L;
                return new t53(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6222, r30, i14222, i15222, f7, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((t53) obj).r);
            case 3:
                long j = ((w53) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return kq5.u(Integer.valueOf(((dj2) obj).a));
            case 5:
                v4c v4cVar = (v4c) obj;
                v4cVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = v4c.e;
                bc9 bc9Var = v4cVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(bc9Var.d);
                iq5 listIterator = bc9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((u4c) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new mb3((vjb) obj);
            case 7:
                u06 u06Var = (u06) obj;
                return u06Var.a + ": " + u06Var.b;
            case 8:
                pj5 pj5Var = (pj5) obj;
                pj5Var.g();
                return kq5.q(yve.b(pj5Var.Z.b, new p41(b2)));
            case 9:
                sfb sfbVar = (sfb) obj;
                sfbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = sfbVar.a;
                if (i16 != 0) {
                    bundle5.putInt(sfb.d, i16);
                }
                int i17 = sfbVar.b;
                if (i17 != 0) {
                    bundle5.putInt(sfb.e, i17);
                }
                int i18 = sfbVar.c;
                if (i18 != 0) {
                    bundle5.putInt(sfb.f, i18);
                }
                return bundle5;
            case 10:
                cv6 cv6Var = (cv6) obj;
                cv6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(cv6.h, cv6Var.a);
                String str15 = cv6Var.b;
                if (str15 != null) {
                    bundle6.putString(cv6.i, str15);
                }
                String str16 = cv6Var.c;
                if (str16 != null) {
                    bundle6.putString(cv6.j, str16);
                }
                int i19 = cv6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(cv6.k, i19);
                }
                int i20 = cv6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(cv6.l, i20);
                }
                String str17 = cv6Var.f;
                if (str17 != null) {
                    bundle6.putString(cv6.m, str17);
                }
                String str18 = cv6Var.g;
                if (str18 != null) {
                    bundle6.putString(cv6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(cv6.h);
                uri.getClass();
                String string3 = bundle7.getString(cv6.i);
                String string4 = bundle7.getString(cv6.j);
                int i21 = bundle7.getInt(cv6.k, 0);
                int i22 = bundle7.getInt(cv6.l, 0);
                String string5 = bundle7.getString(cv6.m);
                String string6 = bundle7.getString(cv6.n);
                bv6 bv6Var = new bv6();
                bv6Var.a = uri;
                bv6Var.b = hi7.n(string3);
                bv6Var.c = string4;
                bv6Var.d = i21;
                bv6Var.e = i22;
                bv6Var.f = string5;
                bv6Var.g = string6;
                return new cv6(bv6Var);
            case 12:
                String str19 = (String) obj;
                yk1 yk1Var = m27.g;
                yk1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (yk1Var.b(str19.charAt(length))) {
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
                int i23 = uq5.d;
                if (collection instanceof uq5) {
                    return (uq5) collection;
                }
                boolean z = collection instanceof uq5;
                if (z) {
                    hc9 hc9Var = (hc9) ((uq5) collection);
                    tq5 tq5Var = hc9Var.h;
                    if (tq5Var == null) {
                        tq5Var = new tq5(hc9Var, b3);
                        hc9Var.h = tq5Var;
                    }
                    i4 = tq5Var.size();
                } else {
                    i4 = 11;
                }
                sq5 sq5Var = new sq5();
                sq5Var.b = false;
                bt7 bt7Var = new bt7();
                bt7Var.d(i4);
                sq5Var.a = bt7Var;
                if (z) {
                    uq5 uq5Var = (uq5) collection;
                    bt7 bt7Var2 = uq5Var instanceof hc9 ? ((hc9) uq5Var).e : null;
                    if (bt7Var2 != null) {
                        bt7Var.a(Math.max(bt7Var.c, bt7Var2.c));
                        if (bt7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                kze.j(i5, bt7Var2.c);
                                Object obj3 = bt7Var2.a[i5];
                                kze.j(i5, bt7Var2.c);
                                sq5Var.c(bt7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= bt7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        wq5 o = uq5Var.o();
                        bt7 bt7Var3 = sq5Var.a;
                        bt7Var3.a(Math.max(bt7Var3.c, o.size()));
                        for (at7 at7Var : uq5Var.o()) {
                            sq5Var.c(at7Var.a(), at7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        sq5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(sq5Var.a);
                if (sq5Var.a.c == 0) {
                    return hc9.n;
                }
                sq5Var.b = true;
                return new hc9(sq5Var.a);
            case 14:
                return Long.valueOf(((w53) obj).b);
            case 15:
                return Long.valueOf(((w53) obj).c);
            case 16:
                return kq5.q(yve.b(((vv6) obj).q().b, new p41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                np4 np4Var = np4.Z;
                mp4 mp4Var = new mp4();
                if (bundle8 != null) {
                    ClassLoader classLoader = e41.class.getClassLoader();
                    String str20 = ifc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(np4.a0);
                String str21 = np4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                mp4Var.a = string7;
                String string8 = bundle8.getString(np4.b0);
                String str22 = np4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                mp4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(np4.F0);
                if (parcelableArrayList2 == null) {
                    iq5 iq5Var = kq5.b;
                    f3 = bc9.e;
                } else {
                    hq5 p = kq5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(u06.c);
                        String string10 = bundle9.getString(u06.d);
                        string10.getClass();
                        p.c(new u06(string9, string10));
                    }
                    f3 = p.f();
                }
                mp4Var.c = kq5.q(f3);
                String string11 = bundle8.getString(np4.c0);
                String str23 = np4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                mp4Var.d = string11;
                mp4Var.e = bundle8.getInt(np4.d0, np4Var.e);
                mp4Var.f = bundle8.getInt(np4.e0, np4Var.f);
                mp4Var.g = bundle8.getFloat(np4.O0, np4Var.g);
                mp4Var.h = bundle8.getInt(np4.G0, np4Var.h);
                mp4Var.i = bundle8.getInt(np4.f0, np4Var.i);
                mp4Var.j = bundle8.getInt(np4.g0, np4Var.j);
                String string12 = bundle8.getString(np4.h0);
                String str24 = np4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                mp4Var.k = string12;
                String string13 = bundle8.getString(np4.K0);
                String str25 = np4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                mp4Var.m = string13;
                String string14 = bundle8.getString(np4.i0);
                String str26 = np4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                mp4Var.r = hi7.n(string14);
                String string15 = bundle8.getString(np4.j0);
                String str27 = np4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                mp4Var.s = hi7.n(string15);
                mp4Var.t = bundle8.getInt(np4.k0, np4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(np4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(np4.q0, np4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        mp4Var.v = arrayList2;
                        mp4Var.w = (ps3) bundle8.getParcelable(np4.m0);
                        mp4Var.x = bundle8.getLong(np4.n0, np4Var.y);
                        mp4Var.z = bundle8.getInt(np4.o0, np4Var.A);
                        mp4Var.A = bundle8.getInt(np4.p0, np4Var.B);
                        mp4Var.B = bundle8.getInt(np4.N0, np4Var.C);
                        mp4Var.C = bundle8.getInt(np4.I0, np4Var.D);
                        mp4Var.D = bundle8.getInt(np4.J0, np4Var.E);
                        mp4Var.a(f8);
                        mp4Var.F = bundle8.getInt(np4.r0, np4Var.G);
                        mp4Var.G = bundle8.getBoolean(np4.M0, np4Var.H);
                        mp4Var.H = bundle8.getFloat(np4.s0, np4Var.I);
                        mp4Var.I = bundle8.getByteArray(np4.t0);
                        mp4Var.J = bundle8.getInt(np4.u0, np4Var.K);
                        mp4Var.L = bundle8.getInt(np4.H0, np4Var.M);
                        Bundle bundle10 = bundle8.getBundle(np4.v0);
                        if (bundle10 != null) {
                            mp4Var.K = new in2(bundle10.getInt(in2.i, -1), bundle10.getInt(in2.j, -1), bundle10.getInt(in2.k, -1), bundle10.getByteArray(in2.l), bundle10.getInt(in2.m, -1), bundle10.getInt(in2.n, -1));
                        }
                        mp4Var.M = bundle8.getInt(np4.w0, np4Var.N);
                        mp4Var.N = bundle8.getInt(np4.L0, np4Var.O);
                        mp4Var.O = bundle8.getInt(np4.x0, np4Var.P);
                        mp4Var.P = bundle8.getInt(np4.y0, np4Var.Q);
                        mp4Var.Q = bundle8.getInt(np4.z0, np4Var.R);
                        mp4Var.R = bundle8.getInt(np4.A0, np4Var.S);
                        mp4Var.S = bundle8.getInt(np4.B0, np4Var.T);
                        mp4Var.U = bundle8.getInt(np4.D0, np4Var.V);
                        mp4Var.V = bundle8.getInt(np4.E0, np4Var.W);
                        mp4Var.W = bundle8.getInt(np4.C0, np4Var.X);
                        return new np4(mp4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((u4c) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(a5c.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(u4c.f);
                if (parcelableArrayList3 == null) {
                    iq5 iq5Var2 = kq5.b;
                    b = bc9.e;
                } else {
                    b = e41.b(new p41((byte) 17), parcelableArrayList3);
                }
                u4c u4cVar = new u4c(bundle12.getString(u4c.g, ""), (np4[]) b.toArray(new np4[0]));
                int[] intArray = bundle11.getIntArray(a5c.d);
                intArray.getClass();
                return new a5c(u4cVar, ite.a(intArray));
            default:
                f5c f5cVar = (f5c) obj;
                f5cVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(f5c.f, f5cVar.b.c());
                bundle13.putIntArray(f5c.g, f5cVar.d);
                bundle13.putBooleanArray(f5c.h, f5cVar.e);
                bundle13.putBoolean(f5c.i, f5cVar.c);
                return bundle13;
        }
    }
}
