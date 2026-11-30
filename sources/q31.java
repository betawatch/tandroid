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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class q31 implements gt4 {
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
        yc9 f3;
        yc9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((p84) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(x43.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(x43.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = parcelableArrayList.get(i6);
                            i6++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i7 = bundle2.getInt(z53.a);
                            int i8 = bundle2.getInt(z53.b);
                            int i9 = bundle2.getInt(z53.c);
                            int i10 = bundle2.getInt(z53.d, -1);
                            Bundle bundle3 = bundle2.getBundle(z53.e);
                            if (i10 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(nv9.c);
                                string.getClass();
                                charSequence2.setSpan(new nv9(string, bundle3.getInt(nv9.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new dpb(bundle3.getInt(dpb.d), bundle3.getInt(dpb.e), bundle3.getInt(dpb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new dk5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(esc.b);
                                string2.getClass();
                                charSequence2.setSpan(new esc(string2), i7, i8, i9);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(x43.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(x43.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(x43.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(x43.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = x43.y;
                        containsKey = bundle.containsKey(str4);
                        int i11 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = x43.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = x43.A;
                                int i12 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = x43.B;
                                float f4 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = x43.C;
                                int i13 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = x43.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = x43.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = x43.F;
                                        float f5 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = x43.G;
                                        float f6 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = x43.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            b3 = 0;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i14 = i3;
                                        ?? r30 = bundle.getBoolean(x43.I, false) ? 0 : b3;
                                        str3 = x43.J;
                                        if (bundle.containsKey(str3)) {
                                            i11 = bundle.getInt(str3);
                                        }
                                        int i15 = i11;
                                        String str12 = x43.K;
                                        float f7 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = x43.L;
                                        return new x43(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6, r30, i14, i15, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = x43.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = x43.G;
                                float f62 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = x43.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i142 = i3;
                                if (bundle.getBoolean(x43.I, false)) {
                                }
                                str3 = x43.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i152 = i11;
                                String str122 = x43.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = x43.L;
                                return new x43(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f62, r30, i142, i152, f7, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = x43.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = x43.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = x43.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = x43.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = x43.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = x43.G;
                        float f622 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = x43.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1422 = i3;
                        if (bundle.getBoolean(x43.I, false)) {
                        }
                        str3 = x43.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1522 = i11;
                        String str1222 = x43.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = x43.L;
                        return new x43(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f622, r30, i1422, i1522, f7, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = x43.y;
                containsKey = bundle.containsKey(str42);
                int i112 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = x43.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = x43.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = x43.C;
                if (bundle.containsKey(str822)) {
                }
                str = x43.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = x43.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = x43.G;
                float f6222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = x43.H;
                if (bundle.containsKey(str2)) {
                }
                int i14222 = i3;
                if (bundle.getBoolean(x43.I, false)) {
                }
                str3 = x43.J;
                if (bundle.containsKey(str3)) {
                }
                int i15222 = i112;
                String str12222 = x43.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = x43.L;
                return new x43(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6222, r30, i14222, i15222, f7, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((x43) obj).r);
            case 3:
                long j = ((a53) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return sq5.u(Integer.valueOf(((fi2) obj).a));
            case 5:
                s5c s5cVar = (s5c) obj;
                s5cVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = s5c.e;
                yc9 yc9Var = s5cVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(yc9Var.d);
                qq5 listIterator = yc9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((r5c) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new qa3((skb) obj);
            case 7:
                c16 c16Var = (c16) obj;
                return c16Var.a + ": " + c16Var.b;
            case 8:
                yj5 yj5Var = (yj5) obj;
                yj5Var.g();
                return sq5.q(gxe.b(yj5Var.Z.b, new q31(b2)));
            case 9:
                qgb qgbVar = (qgb) obj;
                qgbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = qgbVar.a;
                if (i16 != 0) {
                    bundle5.putInt(qgb.d, i16);
                }
                int i17 = qgbVar.b;
                if (i17 != 0) {
                    bundle5.putInt(qgb.e, i17);
                }
                int i18 = qgbVar.c;
                if (i18 != 0) {
                    bundle5.putInt(qgb.f, i18);
                }
                return bundle5;
            case 10:
                kv6 kv6Var = (kv6) obj;
                kv6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(kv6.h, kv6Var.a);
                String str15 = kv6Var.b;
                if (str15 != null) {
                    bundle6.putString(kv6.i, str15);
                }
                String str16 = kv6Var.c;
                if (str16 != null) {
                    bundle6.putString(kv6.j, str16);
                }
                int i19 = kv6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(kv6.k, i19);
                }
                int i20 = kv6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(kv6.l, i20);
                }
                String str17 = kv6Var.f;
                if (str17 != null) {
                    bundle6.putString(kv6.m, str17);
                }
                String str18 = kv6Var.g;
                if (str18 != null) {
                    bundle6.putString(kv6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(kv6.h);
                uri.getClass();
                String string3 = bundle7.getString(kv6.i);
                String string4 = bundle7.getString(kv6.j);
                int i21 = bundle7.getInt(kv6.k, 0);
                int i22 = bundle7.getInt(kv6.l, 0);
                String string5 = bundle7.getString(kv6.m);
                String string6 = bundle7.getString(kv6.n);
                jv6 jv6Var = new jv6();
                jv6Var.a = uri;
                jv6Var.b = oi7.n(string3);
                jv6Var.c = string4;
                jv6Var.d = i21;
                jv6Var.e = i22;
                jv6Var.f = string5;
                jv6Var.g = string6;
                return new kv6(jv6Var);
            case 12:
                String str19 = (String) obj;
                ak1 ak1Var = u27.g;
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
                int i23 = cr5.d;
                if (collection instanceof cr5) {
                    return (cr5) collection;
                }
                boolean z = collection instanceof cr5;
                if (z) {
                    ed9 ed9Var = (ed9) ((cr5) collection);
                    br5 br5Var = ed9Var.h;
                    if (br5Var == null) {
                        br5Var = new br5(ed9Var, b3);
                        ed9Var.h = br5Var;
                    }
                    i4 = br5Var.size();
                } else {
                    i4 = 11;
                }
                ar5 ar5Var = new ar5();
                ar5Var.b = false;
                zt7 zt7Var = new zt7();
                zt7Var.d(i4);
                ar5Var.a = zt7Var;
                if (z) {
                    cr5 cr5Var = (cr5) collection;
                    zt7 zt7Var2 = cr5Var instanceof ed9 ? ((ed9) cr5Var).e : null;
                    if (zt7Var2 != null) {
                        zt7Var.a(Math.max(zt7Var.c, zt7Var2.c));
                        if (zt7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                u0f.j(i5, zt7Var2.c);
                                Object obj3 = zt7Var2.a[i5];
                                u0f.j(i5, zt7Var2.c);
                                ar5Var.c(zt7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= zt7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        er5 o = cr5Var.o();
                        zt7 zt7Var3 = ar5Var.a;
                        zt7Var3.a(Math.max(zt7Var3.c, o.size()));
                        for (yt7 yt7Var : cr5Var.o()) {
                            ar5Var.c(yt7Var.a(), yt7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ar5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(ar5Var.a);
                if (ar5Var.a.c == 0) {
                    return ed9.n;
                }
                ar5Var.b = true;
                return new ed9(ar5Var.a);
            case 14:
                return Long.valueOf(((a53) obj).b);
            case 15:
                return Long.valueOf(((a53) obj).c);
            case 16:
                return sq5.q(gxe.b(((ew6) obj).q().b, new q31(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                np4 np4Var = np4.Z;
                mp4 mp4Var = new mp4();
                if (bundle8 != null) {
                    ClassLoader classLoader = f31.class.getClassLoader();
                    String str20 = egc.a;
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
                    qq5 qq5Var = sq5.b;
                    f3 = yc9.e;
                } else {
                    pq5 p = sq5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(c16.c);
                        String string10 = bundle9.getString(c16.d);
                        string10.getClass();
                        p.c(new c16(string9, string10));
                    }
                    f3 = p.f();
                }
                mp4Var.c = sq5.q(f3);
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
                mp4Var.r = oi7.n(string14);
                String string15 = bundle8.getString(np4.j0);
                String str27 = np4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                mp4Var.s = oi7.n(string15);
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
                        mp4Var.w = (ur3) bundle8.getParcelable(np4.m0);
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
                            mp4Var.K = new lm2(bundle10.getInt(lm2.i, -1), bundle10.getInt(lm2.j, -1), bundle10.getInt(lm2.k, -1), bundle10.getByteArray(lm2.l), bundle10.getInt(lm2.m, -1), bundle10.getInt(lm2.n, -1));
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
                return Integer.valueOf(((r5c) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(x5c.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(r5c.f);
                if (parcelableArrayList3 == null) {
                    qq5 qq5Var2 = sq5.b;
                    b = yc9.e;
                } else {
                    b = f31.b(new q31((byte) 17), parcelableArrayList3);
                }
                r5c r5cVar = new r5c(bundle12.getString(r5c.g, ""), (np4[]) b.toArray(new np4[0]));
                int[] intArray = bundle11.getIntArray(x5c.d);
                intArray.getClass();
                return new x5c(r5cVar, que.a(intArray));
            default:
                c6c c6cVar = (c6c) obj;
                c6cVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(c6c.f, c6cVar.b.c());
                bundle13.putIntArray(c6c.g, c6cVar.d);
                bundle13.putBooleanArray(c6c.h, c6cVar.e);
                bundle13.putBoolean(c6c.i, c6cVar.c);
                return bundle13;
        }
    }
}
