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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class p41 implements xs4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ p41(byte b) {
        this.a = b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:231:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x06ca  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x06ec  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x06fd  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x071e  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x073d  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0750  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x077c  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0772  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0744  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x06f3  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x06d1  */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r2v21, types: [android.text.Spannable, android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    @Override // xs4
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
        da9 g;
        da9 b;
        byte b2 = 18;
        boolean z = true;
        switch (this.a) {
            case 0:
                return ((e84) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(s33.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(s33.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = parcelableArrayList.get(i5);
                            i5++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i6 = bundle2.getInt(s43.a);
                            int i7 = bundle2.getInt(s43.b);
                            int i8 = bundle2.getInt(s43.c);
                            int i9 = bundle2.getInt(s43.d, -1);
                            Bundle bundle3 = bundle2.getBundle(s43.e);
                            if (i9 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(nr9.c);
                                string.getClass();
                                charSequence2.setSpan(new nr9(string, bundle3.getInt(nr9.d)), i6, i7, i8);
                            } else if (i9 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new kse(bundle3.getInt(kse.d), bundle3.getInt(kse.e), bundle3.getInt(kse.f)), i6, i7, i8);
                            } else if (i9 == 3) {
                                charSequence2.setSpan(new nj5(), i6, i7, i8);
                            } else if (i9 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(bxf.b);
                                string2.getClass();
                                charSequence2.setSpan(new bxf(string2), i6, i7, i8);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(s33.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(s33.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(s33.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(s33.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = s33.y;
                        containsKey = bundle.containsKey(str4);
                        int i10 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = s33.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = s33.A;
                                int i11 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = s33.B;
                                float f3 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = s33.C;
                                int i12 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = s33.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = s33.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = s33.F;
                                        float f4 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = s33.G;
                                        float f5 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = s33.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            z = false;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i13 = i3;
                                        boolean z2 = bundle.getBoolean(s33.I, false) ? false : z;
                                        str3 = s33.J;
                                        if (bundle.containsKey(str3)) {
                                            i10 = bundle.getInt(str3);
                                        }
                                        int i14 = i10;
                                        String str12 = s33.K;
                                        float f6 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = s33.L;
                                        return new s33(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5, z2, i13, i14, f6, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = s33.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = s33.G;
                                float f52 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = s33.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i132 = i3;
                                if (bundle.getBoolean(s33.I, false)) {
                                }
                                str3 = s33.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i142 = i10;
                                String str122 = s33.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = s33.L;
                                return new s33(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f52, z2, i132, i142, f6, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = s33.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = s33.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = s33.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = s33.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = s33.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = s33.G;
                        float f522 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = s33.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1322 = i3;
                        if (bundle.getBoolean(s33.I, false)) {
                        }
                        str3 = s33.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1422 = i10;
                        String str1222 = s33.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = s33.L;
                        return new s33(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f522, z2, i1322, i1422, f6, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = s33.y;
                containsKey = bundle.containsKey(str42);
                int i102 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = s33.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = s33.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = s33.C;
                if (bundle.containsKey(str822)) {
                }
                str = s33.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = s33.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = s33.G;
                float f5222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = s33.H;
                if (bundle.containsKey(str2)) {
                }
                int i13222 = i3;
                if (bundle.getBoolean(s33.I, false)) {
                }
                str3 = s33.J;
                if (bundle.containsKey(str3)) {
                }
                int i14222 = i102;
                String str12222 = s33.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = s33.L;
                return new s33(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5222, z2, i13222, i14222, f6, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((s33) obj).r);
            case 3:
                long j = ((v33) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return xp5.u(Integer.valueOf(((jh2) obj).a));
            case 5:
                m8f m8fVar = (m8f) obj;
                m8fVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = m8f.e;
                da9 da9Var = m8fVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(da9Var.d);
                sn4 listIterator = da9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((l8f) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new p93((peb) obj);
            case 7:
                h06 h06Var = (h06) obj;
                return h06Var.a + ": " + h06Var.b;
            case 8:
                ij5 ij5Var = (ij5) obj;
                ij5Var.e();
                return xp5.q(z2i.b(ij5Var.c0.b, new p41(b2)));
            case 9:
                aab aabVar = (aab) obj;
                aabVar.getClass();
                Bundle bundle5 = new Bundle();
                int i15 = aabVar.a;
                if (i15 != 0) {
                    bundle5.putInt(aab.d, i15);
                }
                int i16 = aabVar.b;
                if (i16 != 0) {
                    bundle5.putInt(aab.e, i16);
                }
                int i17 = aabVar.c;
                if (i17 != 0) {
                    bundle5.putInt(aab.f, i17);
                }
                return bundle5;
            case 10:
                ou6 ou6Var = (ou6) obj;
                ou6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(ou6.h, ou6Var.a);
                String str15 = ou6Var.b;
                if (str15 != null) {
                    bundle6.putString(ou6.i, str15);
                }
                String str16 = ou6Var.c;
                if (str16 != null) {
                    bundle6.putString(ou6.j, str16);
                }
                int i18 = ou6Var.d;
                if (i18 != 0) {
                    bundle6.putInt(ou6.k, i18);
                }
                int i19 = ou6Var.e;
                if (i19 != 0) {
                    bundle6.putInt(ou6.l, i19);
                }
                String str17 = ou6Var.f;
                if (str17 != null) {
                    bundle6.putString(ou6.m, str17);
                }
                String str18 = ou6Var.g;
                if (str18 != null) {
                    bundle6.putString(ou6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(ou6.h);
                uri.getClass();
                String string3 = bundle7.getString(ou6.i);
                String string4 = bundle7.getString(ou6.j);
                int i20 = bundle7.getInt(ou6.k, 0);
                int i21 = bundle7.getInt(ou6.l, 0);
                String string5 = bundle7.getString(ou6.m);
                String string6 = bundle7.getString(ou6.n);
                rb2 rb2Var = new rb2();
                rb2Var.d = uri;
                rb2Var.a = ch7.n(string3);
                rb2Var.e = string4;
                rb2Var.b = i20;
                rb2Var.c = i21;
                rb2Var.f = string5;
                rb2Var.h = string6;
                return new ou6(rb2Var);
            case 12:
                String str19 = (String) obj;
                ok1 ok1Var = w17.g;
                ok1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (ok1Var.b(str19.charAt(length))) {
                            length--;
                        } else {
                            z = false;
                        }
                    }
                }
                if (z && !str19.isEmpty()) {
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
                int i22 = hq5.d;
                if (collection instanceof hq5) {
                    return (hq5) collection;
                }
                boolean z3 = collection instanceof hq5;
                int size2 = z3 ? ((gq5) ((ja9) ((hq5) collection)).o()).size() : 11;
                fq5 fq5Var = new fq5();
                fq5Var.b = false;
                st7 st7Var = new st7();
                st7Var.d(size2);
                fq5Var.a = st7Var;
                if (z3) {
                    hq5 hq5Var = (hq5) collection;
                    st7 st7Var2 = hq5Var instanceof ja9 ? ((ja9) hq5Var).e : null;
                    if (st7Var2 != null) {
                        st7Var.a(Math.max(st7Var.c, st7Var2.c));
                        if (st7Var2.c != 0) {
                            i4 = -1;
                            while (i4 >= 0) {
                                d7i.j(i4, st7Var2.c);
                                Object obj3 = st7Var2.a[i4];
                                d7i.j(i4, st7Var2.c);
                                fq5Var.c(st7Var2.b[i4], obj3);
                                i4++;
                                if (i4 >= st7Var2.c) {
                                }
                            }
                        }
                        i4 = -1;
                    } else {
                        jq5 p = hq5Var.p();
                        st7 st7Var3 = fq5Var.a;
                        st7Var3.a(Math.max(st7Var3.c, p.size()));
                        for (rt7 rt7Var : hq5Var.p()) {
                            fq5Var.c(rt7Var.a(), rt7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        fq5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(fq5Var.a);
                if (fq5Var.a.c == 0) {
                    return ja9.n;
                }
                fq5Var.b = true;
                return new ja9(fq5Var.a);
            case 14:
                return Long.valueOf(((v33) obj).b);
            case 15:
                return Long.valueOf(((v33) obj).c);
            case 16:
                return xp5.q(z2i.b(((hv6) obj).r().b, new p41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                wo4 wo4Var = wo4.Z;
                vo4 vo4Var = new vo4();
                if (bundle8 != null) {
                    ClassLoader classLoader = e41.class.getClassLoader();
                    String str20 = ojf.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(wo4.a0);
                String str21 = wo4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                vo4Var.a = string7;
                String string8 = bundle8.getString(wo4.b0);
                String str22 = wo4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                vo4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(wo4.F0);
                if (parcelableArrayList2 == null) {
                    sn4 sn4Var = xp5.b;
                    g = da9.e;
                } else {
                    vp5 p2 = xp5.p();
                    for (int i23 = 0; i23 < parcelableArrayList2.size(); i23++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i23);
                        bundle9.getClass();
                        String string9 = bundle9.getString(h06.c);
                        String string10 = bundle9.getString(h06.d);
                        string10.getClass();
                        p2.c(new h06(string9, string10));
                    }
                    g = p2.g();
                }
                vo4Var.c = xp5.q(g);
                String string11 = bundle8.getString(wo4.c0);
                String str23 = wo4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                vo4Var.d = string11;
                vo4Var.e = bundle8.getInt(wo4.d0, wo4Var.e);
                vo4Var.f = bundle8.getInt(wo4.e0, wo4Var.f);
                vo4Var.g = bundle8.getFloat(wo4.O0, wo4Var.g);
                vo4Var.h = bundle8.getInt(wo4.G0, wo4Var.h);
                vo4Var.i = bundle8.getInt(wo4.f0, wo4Var.i);
                vo4Var.j = bundle8.getInt(wo4.g0, wo4Var.j);
                String string12 = bundle8.getString(wo4.h0);
                String str24 = wo4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                vo4Var.k = string12;
                String string13 = bundle8.getString(wo4.K0);
                String str25 = wo4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                vo4Var.m = string13;
                String string14 = bundle8.getString(wo4.i0);
                String str26 = wo4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                vo4Var.r = ch7.n(string14);
                String string15 = bundle8.getString(wo4.j0);
                String str27 = wo4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                vo4Var.s = ch7.n(string15);
                vo4Var.t = bundle8.getInt(wo4.k0, wo4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(wo4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f7 = bundle8.getFloat(wo4.q0, wo4Var.F);
                        if (f7 <= 0.0f) {
                            f7 = -1.0f;
                        }
                        vo4Var.v = arrayList2;
                        vo4Var.w = (xr3) bundle8.getParcelable(wo4.m0);
                        vo4Var.x = bundle8.getLong(wo4.n0, wo4Var.y);
                        vo4Var.z = bundle8.getInt(wo4.o0, wo4Var.A);
                        vo4Var.A = bundle8.getInt(wo4.p0, wo4Var.B);
                        vo4Var.B = bundle8.getInt(wo4.N0, wo4Var.C);
                        vo4Var.C = bundle8.getInt(wo4.I0, wo4Var.D);
                        vo4Var.D = bundle8.getInt(wo4.J0, wo4Var.E);
                        vo4Var.a(f7);
                        vo4Var.F = bundle8.getInt(wo4.r0, wo4Var.G);
                        vo4Var.G = bundle8.getBoolean(wo4.M0, wo4Var.H);
                        vo4Var.H = bundle8.getFloat(wo4.s0, wo4Var.I);
                        vo4Var.I = bundle8.getByteArray(wo4.t0);
                        vo4Var.J = bundle8.getInt(wo4.u0, wo4Var.K);
                        vo4Var.L = bundle8.getInt(wo4.H0, wo4Var.M);
                        Bundle bundle10 = bundle8.getBundle(wo4.v0);
                        if (bundle10 != null) {
                            vo4Var.K = new nl2(bundle10.getInt(nl2.j, -1), bundle10.getInt(nl2.k, -1), bundle10.getInt(nl2.l, -1), bundle10.getByteArray(nl2.m), bundle10.getInt(nl2.n, -1), bundle10.getInt(nl2.o, -1));
                        }
                        vo4Var.M = bundle8.getInt(wo4.w0, wo4Var.N);
                        vo4Var.N = bundle8.getInt(wo4.L0, wo4Var.O);
                        vo4Var.O = bundle8.getInt(wo4.x0, wo4Var.P);
                        vo4Var.P = bundle8.getInt(wo4.y0, wo4Var.Q);
                        vo4Var.Q = bundle8.getInt(wo4.z0, wo4Var.R);
                        vo4Var.R = bundle8.getInt(wo4.A0, wo4Var.S);
                        vo4Var.S = bundle8.getInt(wo4.B0, wo4Var.T);
                        vo4Var.U = bundle8.getInt(wo4.D0, wo4Var.V);
                        vo4Var.V = bundle8.getInt(wo4.E0, wo4Var.W);
                        vo4Var.W = bundle8.getInt(wo4.C0, wo4Var.X);
                        return new wo4(vo4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((l8f) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(r8f.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(l8f.f);
                if (parcelableArrayList3 == null) {
                    sn4 sn4Var2 = xp5.b;
                    b = da9.e;
                } else {
                    b = e41.b(new p41((byte) 17), parcelableArrayList3);
                }
                l8f l8fVar = new l8f(bundle12.getString(l8f.g, ""), (wo4[]) b.toArray(new wo4[0]));
                int[] intArray = bundle11.getIntArray(r8f.d);
                intArray.getClass();
                return new r8f(l8fVar, k1i.a(intArray));
            default:
                v8f v8fVar = (v8f) obj;
                v8fVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(v8f.f, v8fVar.b.c());
                bundle13.putIntArray(v8f.g, v8fVar.d);
                bundle13.putBooleanArray(v8f.h, v8fVar.e);
                bundle13.putBoolean(v8f.i, v8fVar.c);
                return bundle13;
        }
    }
}
