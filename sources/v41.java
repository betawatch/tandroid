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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class v41 implements kw4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ v41(byte b) {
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
    @Override // kw4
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
        gk9 f3;
        gk9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((za4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(c73.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(c73.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = parcelableArrayList.get(i6);
                            i6++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i7 = bundle2.getInt(e83.a);
                            int i8 = bundle2.getInt(e83.b);
                            int i9 = bundle2.getInt(e83.c);
                            int i10 = bundle2.getInt(e83.d, -1);
                            Bundle bundle3 = bundle2.getBundle(e83.e);
                            if (i10 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(p2a.c);
                                string.getClass();
                                charSequence2.setSpan(new p2a(string, bundle3.getInt(p2a.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new uxb(bundle3.getInt(uxb.d), bundle3.getInt(uxb.e), bundle3.getInt(uxb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new xo5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(y1d.b);
                                string2.getClass();
                                charSequence2.setSpan(new y1d(string2), i7, i8, i9);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(c73.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(c73.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(c73.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(c73.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = c73.y;
                        containsKey = bundle.containsKey(str4);
                        int i11 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = c73.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = c73.A;
                                int i12 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = c73.B;
                                float f4 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = c73.C;
                                int i13 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = c73.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = c73.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = c73.F;
                                        float f5 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = c73.G;
                                        float f6 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = c73.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            b3 = 0;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i14 = i3;
                                        ?? r30 = bundle.getBoolean(c73.I, false) ? 0 : b3;
                                        str3 = c73.J;
                                        if (bundle.containsKey(str3)) {
                                            i11 = bundle.getInt(str3);
                                        }
                                        int i15 = i11;
                                        String str12 = c73.K;
                                        float f7 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = c73.L;
                                        return new c73(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6, r30, i14, i15, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = c73.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = c73.G;
                                float f62 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = c73.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i142 = i3;
                                if (bundle.getBoolean(c73.I, false)) {
                                }
                                str3 = c73.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i152 = i11;
                                String str122 = c73.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = c73.L;
                                return new c73(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f62, r30, i142, i152, f7, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = c73.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = c73.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = c73.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = c73.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = c73.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = c73.G;
                        float f622 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = c73.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1422 = i3;
                        if (bundle.getBoolean(c73.I, false)) {
                        }
                        str3 = c73.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1522 = i11;
                        String str1222 = c73.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = c73.L;
                        return new c73(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f622, r30, i1422, i1522, f7, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = c73.y;
                containsKey = bundle.containsKey(str42);
                int i112 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = c73.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = c73.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = c73.C;
                if (bundle.containsKey(str822)) {
                }
                str = c73.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = c73.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = c73.G;
                float f6222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = c73.H;
                if (bundle.containsKey(str2)) {
                }
                int i14222 = i3;
                if (bundle.getBoolean(c73.I, false)) {
                }
                str3 = c73.J;
                if (bundle.containsKey(str3)) {
                }
                int i15222 = i112;
                String str12222 = c73.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = c73.L;
                return new c73(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6222, r30, i14222, i15222, f7, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((c73) obj).r);
            case 3:
                long j = ((f73) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return lv5.u(Integer.valueOf(((gk2) obj).a));
            case 5:
                tec tecVar = (tec) obj;
                tecVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = tec.e;
                gk9 gk9Var = tecVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(gk9Var.d);
                jv5 listIterator = gk9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((sec) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new uc3((itb) obj);
            case 7:
                z56 z56Var = (z56) obj;
                return z56Var.a + ": " + z56Var.b;
            case 8:
                so5 so5Var = (so5) obj;
                so5Var.f();
                return lv5.q(e7f.b(so5Var.Z.b, new v41(b2)));
            case 9:
                xob xobVar = (xob) obj;
                xobVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = xobVar.a;
                if (i16 != 0) {
                    bundle5.putInt(xob.d, i16);
                }
                int i17 = xobVar.b;
                if (i17 != 0) {
                    bundle5.putInt(xob.e, i17);
                }
                int i18 = xobVar.c;
                if (i18 != 0) {
                    bundle5.putInt(xob.f, i18);
                }
                return bundle5;
            case 10:
                o07 o07Var = (o07) obj;
                o07Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(o07.h, o07Var.a);
                String str15 = o07Var.b;
                if (str15 != null) {
                    bundle6.putString(o07.i, str15);
                }
                String str16 = o07Var.c;
                if (str16 != null) {
                    bundle6.putString(o07.j, str16);
                }
                int i19 = o07Var.d;
                if (i19 != 0) {
                    bundle6.putInt(o07.k, i19);
                }
                int i20 = o07Var.e;
                if (i20 != 0) {
                    bundle6.putInt(o07.l, i20);
                }
                String str17 = o07Var.f;
                if (str17 != null) {
                    bundle6.putString(o07.m, str17);
                }
                String str18 = o07Var.g;
                if (str18 != null) {
                    bundle6.putString(o07.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(o07.h);
                uri.getClass();
                String string3 = bundle7.getString(o07.i);
                String string4 = bundle7.getString(o07.j);
                int i21 = bundle7.getInt(o07.k, 0);
                int i22 = bundle7.getInt(o07.l, 0);
                String string5 = bundle7.getString(o07.m);
                String string6 = bundle7.getString(o07.n);
                n07 n07Var = new n07();
                n07Var.a = uri;
                n07Var.b = yn7.n(string3);
                n07Var.c = string4;
                n07Var.d = i21;
                n07Var.e = i22;
                n07Var.f = string5;
                n07Var.g = string6;
                return new o07(n07Var);
            case 12:
                String str19 = (String) obj;
                hl1 hl1Var = z77.g;
                hl1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (hl1Var.b(str19.charAt(length))) {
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
                int i23 = vv5.d;
                if (collection instanceof vv5) {
                    return (vv5) collection;
                }
                boolean z = collection instanceof vv5;
                if (z) {
                    mk9 mk9Var = (mk9) ((vv5) collection);
                    uv5 uv5Var = mk9Var.h;
                    if (uv5Var == null) {
                        uv5Var = new uv5(mk9Var, b3);
                        mk9Var.h = uv5Var;
                    }
                    i4 = uv5Var.size();
                } else {
                    i4 = 11;
                }
                tv5 tv5Var = new tv5();
                tv5Var.b = false;
                j08 j08Var = new j08();
                j08Var.d(i4);
                tv5Var.a = j08Var;
                if (z) {
                    vv5 vv5Var = (vv5) collection;
                    j08 j08Var2 = vv5Var instanceof mk9 ? ((mk9) vv5Var).e : null;
                    if (j08Var2 != null) {
                        j08Var.a(Math.max(j08Var.c, j08Var2.c));
                        if (j08Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                uaf.j(i5, j08Var2.c);
                                Object obj3 = j08Var2.a[i5];
                                uaf.j(i5, j08Var2.c);
                                tv5Var.c(j08Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= j08Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        xv5 o = vv5Var.o();
                        j08 j08Var3 = tv5Var.a;
                        j08Var3.a(Math.max(j08Var3.c, o.size()));
                        for (i08 i08Var : vv5Var.o()) {
                            tv5Var.c(i08Var.a(), i08Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        tv5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(tv5Var.a);
                if (tv5Var.a.c == 0) {
                    return mk9.n;
                }
                tv5Var.b = true;
                return new mk9(tv5Var.a);
            case 14:
                return Long.valueOf(((f73) obj).b);
            case 15:
                return Long.valueOf(((f73) obj).c);
            case 16:
                return lv5.q(e7f.b(((h17) obj).s().b, new v41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                is4 is4Var = is4.Z;
                hs4 hs4Var = new hs4();
                if (bundle8 != null) {
                    ClassLoader classLoader = k41.class.getClassLoader();
                    String str20 = spc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(is4.a0);
                String str21 = is4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                hs4Var.a = string7;
                String string8 = bundle8.getString(is4.b0);
                String str22 = is4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                hs4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(is4.F0);
                if (parcelableArrayList2 == null) {
                    jv5 jv5Var = lv5.b;
                    f3 = gk9.e;
                } else {
                    iv5 p = lv5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(z56.c);
                        String string10 = bundle9.getString(z56.d);
                        string10.getClass();
                        p.c(new z56(string9, string10));
                    }
                    f3 = p.f();
                }
                hs4Var.c = lv5.q(f3);
                String string11 = bundle8.getString(is4.c0);
                String str23 = is4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                hs4Var.d = string11;
                hs4Var.e = bundle8.getInt(is4.d0, is4Var.e);
                hs4Var.f = bundle8.getInt(is4.e0, is4Var.f);
                hs4Var.g = bundle8.getFloat(is4.O0, is4Var.g);
                hs4Var.h = bundle8.getInt(is4.G0, is4Var.h);
                hs4Var.i = bundle8.getInt(is4.f0, is4Var.i);
                hs4Var.j = bundle8.getInt(is4.g0, is4Var.j);
                String string12 = bundle8.getString(is4.h0);
                String str24 = is4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                hs4Var.k = string12;
                String string13 = bundle8.getString(is4.K0);
                String str25 = is4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                hs4Var.m = string13;
                String string14 = bundle8.getString(is4.i0);
                String str26 = is4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                hs4Var.r = yn7.n(string14);
                String string15 = bundle8.getString(is4.j0);
                String str27 = is4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                hs4Var.s = yn7.n(string15);
                hs4Var.t = bundle8.getInt(is4.k0, is4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(is4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(is4.q0, is4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        hs4Var.v = arrayList2;
                        hs4Var.w = (iu3) bundle8.getParcelable(is4.m0);
                        hs4Var.x = bundle8.getLong(is4.n0, is4Var.y);
                        hs4Var.z = bundle8.getInt(is4.o0, is4Var.A);
                        hs4Var.A = bundle8.getInt(is4.p0, is4Var.B);
                        hs4Var.B = bundle8.getInt(is4.N0, is4Var.C);
                        hs4Var.C = bundle8.getInt(is4.I0, is4Var.D);
                        hs4Var.D = bundle8.getInt(is4.J0, is4Var.E);
                        hs4Var.a(f8);
                        hs4Var.F = bundle8.getInt(is4.r0, is4Var.G);
                        hs4Var.G = bundle8.getBoolean(is4.M0, is4Var.H);
                        hs4Var.H = bundle8.getFloat(is4.s0, is4Var.I);
                        hs4Var.I = bundle8.getByteArray(is4.t0);
                        hs4Var.J = bundle8.getInt(is4.u0, is4Var.K);
                        hs4Var.L = bundle8.getInt(is4.H0, is4Var.M);
                        Bundle bundle10 = bundle8.getBundle(is4.v0);
                        if (bundle10 != null) {
                            hs4Var.K = new lo2(bundle10.getInt(lo2.i, -1), bundle10.getInt(lo2.j, -1), bundle10.getInt(lo2.k, -1), bundle10.getByteArray(lo2.l), bundle10.getInt(lo2.m, -1), bundle10.getInt(lo2.n, -1));
                        }
                        hs4Var.M = bundle8.getInt(is4.w0, is4Var.N);
                        hs4Var.N = bundle8.getInt(is4.L0, is4Var.O);
                        hs4Var.O = bundle8.getInt(is4.x0, is4Var.P);
                        hs4Var.P = bundle8.getInt(is4.y0, is4Var.Q);
                        hs4Var.Q = bundle8.getInt(is4.z0, is4Var.R);
                        hs4Var.R = bundle8.getInt(is4.A0, is4Var.S);
                        hs4Var.S = bundle8.getInt(is4.B0, is4Var.T);
                        hs4Var.U = bundle8.getInt(is4.D0, is4Var.V);
                        hs4Var.V = bundle8.getInt(is4.E0, is4Var.W);
                        hs4Var.W = bundle8.getInt(is4.C0, is4Var.X);
                        return new is4(hs4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((sec) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(yec.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(sec.f);
                if (parcelableArrayList3 == null) {
                    jv5 jv5Var2 = lv5.b;
                    b = gk9.e;
                } else {
                    b = k41.b(new v41((byte) 17), parcelableArrayList3);
                }
                sec secVar = new sec(bundle12.getString(sec.g, ""), (is4[]) b.toArray(new is4[0]));
                int[] intArray = bundle11.getIntArray(yec.d);
                intArray.getClass();
                return new yec(secVar, o4f.a(intArray));
            default:
                cfc cfcVar = (cfc) obj;
                cfcVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(cfc.f, cfcVar.b.c());
                bundle13.putIntArray(cfc.g, cfcVar.d);
                bundle13.putBooleanArray(cfc.h, cfcVar.e);
                bundle13.putBoolean(cfc.i, cfcVar.c);
                return bundle13;
        }
    }
}
