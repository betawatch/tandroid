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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class o41 implements xu4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ o41(byte b) {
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
    @Override // xu4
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
        te9 f3;
        te9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((fa4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(m63.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(m63.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = parcelableArrayList.get(i6);
                            i6++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i7 = bundle2.getInt(o73.a);
                            int i8 = bundle2.getInt(o73.b);
                            int i9 = bundle2.getInt(o73.c);
                            int i10 = bundle2.getInt(o73.d, -1);
                            Bundle bundle3 = bundle2.getBundle(o73.e);
                            if (i10 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(gx9.c);
                                string.getClass();
                                charSequence2.setSpan(new gx9(string, bundle3.getInt(gx9.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new erb(bundle3.getInt(erb.d), bundle3.getInt(erb.e), bundle3.getInt(erb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new wl5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(euc.b);
                                string2.getClass();
                                charSequence2.setSpan(new euc(string2), i7, i8, i9);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(m63.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(m63.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(m63.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(m63.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = m63.y;
                        containsKey = bundle.containsKey(str4);
                        int i11 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = m63.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = m63.A;
                                int i12 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = m63.B;
                                float f4 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = m63.C;
                                int i13 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = m63.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = m63.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = m63.F;
                                        float f5 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = m63.G;
                                        float f6 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = m63.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            b3 = 0;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i14 = i3;
                                        ?? r30 = bundle.getBoolean(m63.I, false) ? 0 : b3;
                                        str3 = m63.J;
                                        if (bundle.containsKey(str3)) {
                                            i11 = bundle.getInt(str3);
                                        }
                                        int i15 = i11;
                                        String str12 = m63.K;
                                        float f7 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = m63.L;
                                        return new m63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6, r30, i14, i15, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = m63.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = m63.G;
                                float f62 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = m63.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i142 = i3;
                                if (bundle.getBoolean(m63.I, false)) {
                                }
                                str3 = m63.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i152 = i11;
                                String str122 = m63.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = m63.L;
                                return new m63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f62, r30, i142, i152, f7, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = m63.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = m63.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = m63.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = m63.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = m63.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = m63.G;
                        float f622 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = m63.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1422 = i3;
                        if (bundle.getBoolean(m63.I, false)) {
                        }
                        str3 = m63.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1522 = i11;
                        String str1222 = m63.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = m63.L;
                        return new m63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f622, r30, i1422, i1522, f7, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = m63.y;
                containsKey = bundle.containsKey(str42);
                int i112 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = m63.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = m63.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = m63.C;
                if (bundle.containsKey(str822)) {
                }
                str = m63.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = m63.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = m63.G;
                float f6222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = m63.H;
                if (bundle.containsKey(str2)) {
                }
                int i14222 = i3;
                if (bundle.getBoolean(m63.I, false)) {
                }
                str3 = m63.J;
                if (bundle.containsKey(str3)) {
                }
                int i15222 = i112;
                String str12222 = m63.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = m63.L;
                return new m63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6222, r30, i14222, i15222, f7, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((m63) obj).r);
            case 3:
                long j = ((p63) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return ks5.u(Integer.valueOf(((mj2) obj).a));
            case 5:
                s7c s7cVar = (s7c) obj;
                s7cVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = s7c.e;
                te9 te9Var = s7cVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(te9Var.d);
                is5 listIterator = te9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((r7c) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new ec3((rmb) obj);
            case 7:
                v26 v26Var = (v26) obj;
                return v26Var.a + ": " + v26Var.b;
            case 8:
                rl5 rl5Var = (rl5) obj;
                rl5Var.g();
                return ks5.q(jze.b(rl5Var.Z.b, new o41(b2)));
            case 9:
                oib oibVar = (oib) obj;
                oibVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = oibVar.a;
                if (i16 != 0) {
                    bundle5.putInt(oib.d, i16);
                }
                int i17 = oibVar.b;
                if (i17 != 0) {
                    bundle5.putInt(oib.e, i17);
                }
                int i18 = oibVar.c;
                if (i18 != 0) {
                    bundle5.putInt(oib.f, i18);
                }
                return bundle5;
            case 10:
                cx6 cx6Var = (cx6) obj;
                cx6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(cx6.h, cx6Var.a);
                String str15 = cx6Var.b;
                if (str15 != null) {
                    bundle6.putString(cx6.i, str15);
                }
                String str16 = cx6Var.c;
                if (str16 != null) {
                    bundle6.putString(cx6.j, str16);
                }
                int i19 = cx6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(cx6.k, i19);
                }
                int i20 = cx6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(cx6.l, i20);
                }
                String str17 = cx6Var.f;
                if (str17 != null) {
                    bundle6.putString(cx6.m, str17);
                }
                String str18 = cx6Var.g;
                if (str18 != null) {
                    bundle6.putString(cx6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(cx6.h);
                uri.getClass();
                String string3 = bundle7.getString(cx6.i);
                String string4 = bundle7.getString(cx6.j);
                int i21 = bundle7.getInt(cx6.k, 0);
                int i22 = bundle7.getInt(cx6.l, 0);
                String string5 = bundle7.getString(cx6.m);
                String string6 = bundle7.getString(cx6.n);
                bx6 bx6Var = new bx6();
                bx6Var.a = uri;
                bx6Var.b = jk7.n(string3);
                bx6Var.c = string4;
                bx6Var.d = i21;
                bx6Var.e = i22;
                bx6Var.f = string5;
                bx6Var.g = string6;
                return new cx6(bx6Var);
            case 12:
                String str19 = (String) obj;
                al1 al1Var = n47.g;
                al1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (al1Var.b(str19.charAt(length))) {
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
                int i23 = us5.d;
                if (collection instanceof us5) {
                    return (us5) collection;
                }
                boolean z = collection instanceof us5;
                if (z) {
                    ze9 ze9Var = (ze9) ((us5) collection);
                    ts5 ts5Var = ze9Var.h;
                    if (ts5Var == null) {
                        ts5Var = new ts5(ze9Var, b3);
                        ze9Var.h = ts5Var;
                    }
                    i4 = ts5Var.size();
                } else {
                    i4 = 11;
                }
                ss5 ss5Var = new ss5();
                ss5Var.b = false;
                uv7 uv7Var = new uv7();
                uv7Var.d(i4);
                ss5Var.a = uv7Var;
                if (z) {
                    us5 us5Var = (us5) collection;
                    uv7 uv7Var2 = us5Var instanceof ze9 ? ((ze9) us5Var).e : null;
                    if (uv7Var2 != null) {
                        uv7Var.a(Math.max(uv7Var.c, uv7Var2.c));
                        if (uv7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                v2f.j(i5, uv7Var2.c);
                                Object obj3 = uv7Var2.a[i5];
                                v2f.j(i5, uv7Var2.c);
                                ss5Var.c(uv7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= uv7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        ws5 o = us5Var.o();
                        uv7 uv7Var3 = ss5Var.a;
                        uv7Var3.a(Math.max(uv7Var3.c, o.size()));
                        for (tv7 tv7Var : us5Var.o()) {
                            ss5Var.c(tv7Var.a(), tv7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ss5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(ss5Var.a);
                if (ss5Var.a.c == 0) {
                    return ze9.n;
                }
                ss5Var.b = true;
                return new ze9(ss5Var.a);
            case 14:
                return Long.valueOf(((p63) obj).b);
            case 15:
                return Long.valueOf(((p63) obj).c);
            case 16:
                return ks5.q(jze.b(((vx6) obj).q().b, new o41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                er4 er4Var = er4.Z;
                dr4 dr4Var = new dr4();
                if (bundle8 != null) {
                    ClassLoader classLoader = d41.class.getClassLoader();
                    String str20 = hic.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(er4.a0);
                String str21 = er4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                dr4Var.a = string7;
                String string8 = bundle8.getString(er4.b0);
                String str22 = er4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                dr4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(er4.F0);
                if (parcelableArrayList2 == null) {
                    is5 is5Var = ks5.b;
                    f3 = te9.e;
                } else {
                    hs5 p = ks5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(v26.c);
                        String string10 = bundle9.getString(v26.d);
                        string10.getClass();
                        p.c(new v26(string9, string10));
                    }
                    f3 = p.f();
                }
                dr4Var.c = ks5.q(f3);
                String string11 = bundle8.getString(er4.c0);
                String str23 = er4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                dr4Var.d = string11;
                dr4Var.e = bundle8.getInt(er4.d0, er4Var.e);
                dr4Var.f = bundle8.getInt(er4.e0, er4Var.f);
                dr4Var.g = bundle8.getFloat(er4.O0, er4Var.g);
                dr4Var.h = bundle8.getInt(er4.G0, er4Var.h);
                dr4Var.i = bundle8.getInt(er4.f0, er4Var.i);
                dr4Var.j = bundle8.getInt(er4.g0, er4Var.j);
                String string12 = bundle8.getString(er4.h0);
                String str24 = er4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                dr4Var.k = string12;
                String string13 = bundle8.getString(er4.K0);
                String str25 = er4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                dr4Var.m = string13;
                String string14 = bundle8.getString(er4.i0);
                String str26 = er4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                dr4Var.r = jk7.n(string14);
                String string15 = bundle8.getString(er4.j0);
                String str27 = er4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                dr4Var.s = jk7.n(string15);
                dr4Var.t = bundle8.getInt(er4.k0, er4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(er4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(er4.q0, er4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        dr4Var.v = arrayList2;
                        dr4Var.w = (jt3) bundle8.getParcelable(er4.m0);
                        dr4Var.x = bundle8.getLong(er4.n0, er4Var.y);
                        dr4Var.z = bundle8.getInt(er4.o0, er4Var.A);
                        dr4Var.A = bundle8.getInt(er4.p0, er4Var.B);
                        dr4Var.B = bundle8.getInt(er4.N0, er4Var.C);
                        dr4Var.C = bundle8.getInt(er4.I0, er4Var.D);
                        dr4Var.D = bundle8.getInt(er4.J0, er4Var.E);
                        dr4Var.a(f8);
                        dr4Var.F = bundle8.getInt(er4.r0, er4Var.G);
                        dr4Var.G = bundle8.getBoolean(er4.M0, er4Var.H);
                        dr4Var.H = bundle8.getFloat(er4.s0, er4Var.I);
                        dr4Var.I = bundle8.getByteArray(er4.t0);
                        dr4Var.J = bundle8.getInt(er4.u0, er4Var.K);
                        dr4Var.L = bundle8.getInt(er4.H0, er4Var.M);
                        Bundle bundle10 = bundle8.getBundle(er4.v0);
                        if (bundle10 != null) {
                            dr4Var.K = new tn2(bundle10.getInt(tn2.i, -1), bundle10.getInt(tn2.j, -1), bundle10.getInt(tn2.k, -1), bundle10.getByteArray(tn2.l), bundle10.getInt(tn2.m, -1), bundle10.getInt(tn2.n, -1));
                        }
                        dr4Var.M = bundle8.getInt(er4.w0, er4Var.N);
                        dr4Var.N = bundle8.getInt(er4.L0, er4Var.O);
                        dr4Var.O = bundle8.getInt(er4.x0, er4Var.P);
                        dr4Var.P = bundle8.getInt(er4.y0, er4Var.Q);
                        dr4Var.Q = bundle8.getInt(er4.z0, er4Var.R);
                        dr4Var.R = bundle8.getInt(er4.A0, er4Var.S);
                        dr4Var.S = bundle8.getInt(er4.B0, er4Var.T);
                        dr4Var.U = bundle8.getInt(er4.D0, er4Var.V);
                        dr4Var.V = bundle8.getInt(er4.E0, er4Var.W);
                        dr4Var.W = bundle8.getInt(er4.C0, er4Var.X);
                        return new er4(dr4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((r7c) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(x7c.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(r7c.f);
                if (parcelableArrayList3 == null) {
                    is5 is5Var2 = ks5.b;
                    b = te9.e;
                } else {
                    b = d41.b(new o41((byte) 17), parcelableArrayList3);
                }
                r7c r7cVar = new r7c(bundle12.getString(r7c.g, ""), (er4[]) b.toArray(new er4[0]));
                int[] intArray = bundle11.getIntArray(x7c.d);
                intArray.getClass();
                return new x7c(r7cVar, twe.a(intArray));
            default:
                c8c c8cVar = (c8c) obj;
                c8cVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(c8c.f, c8cVar.b.c());
                bundle13.putIntArray(c8c.g, c8cVar.d);
                bundle13.putBooleanArray(c8c.h, c8cVar.e);
                bundle13.putBoolean(c8c.i, c8cVar.c);
                return bundle13;
        }
    }
}
