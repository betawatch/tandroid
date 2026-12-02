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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class n41 implements wu4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ n41(byte b) {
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
    @Override // wu4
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
                ?? charSequence2 = bundle.getCharSequence(l63.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(l63.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = parcelableArrayList.get(i6);
                            i6++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i7 = bundle2.getInt(n73.a);
                            int i8 = bundle2.getInt(n73.b);
                            int i9 = bundle2.getInt(n73.c);
                            int i10 = bundle2.getInt(n73.d, -1);
                            Bundle bundle3 = bundle2.getBundle(n73.e);
                            if (i10 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(gx9.c);
                                string.getClass();
                                charSequence2.setSpan(new gx9(string, bundle3.getInt(gx9.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new erb(bundle3.getInt(erb.d), bundle3.getInt(erb.e), bundle3.getInt(erb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new vl5(), i7, i8, i9);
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
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(l63.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(l63.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(l63.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(l63.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = l63.y;
                        containsKey = bundle.containsKey(str4);
                        int i11 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = l63.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = l63.A;
                                int i12 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = l63.B;
                                float f4 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = l63.C;
                                int i13 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = l63.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = l63.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = l63.F;
                                        float f5 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = l63.G;
                                        float f6 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = l63.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            b3 = 0;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i14 = i3;
                                        ?? r30 = bundle.getBoolean(l63.I, false) ? 0 : b3;
                                        str3 = l63.J;
                                        if (bundle.containsKey(str3)) {
                                            i11 = bundle.getInt(str3);
                                        }
                                        int i15 = i11;
                                        String str12 = l63.K;
                                        float f7 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = l63.L;
                                        return new l63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6, r30, i14, i15, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = l63.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = l63.G;
                                float f62 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = l63.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i142 = i3;
                                if (bundle.getBoolean(l63.I, false)) {
                                }
                                str3 = l63.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i152 = i11;
                                String str122 = l63.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = l63.L;
                                return new l63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f62, r30, i142, i152, f7, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = l63.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = l63.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = l63.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = l63.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = l63.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = l63.G;
                        float f622 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = l63.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1422 = i3;
                        if (bundle.getBoolean(l63.I, false)) {
                        }
                        str3 = l63.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1522 = i11;
                        String str1222 = l63.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = l63.L;
                        return new l63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f622, r30, i1422, i1522, f7, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = l63.y;
                containsKey = bundle.containsKey(str42);
                int i112 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = l63.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = l63.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = l63.C;
                if (bundle.containsKey(str822)) {
                }
                str = l63.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = l63.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = l63.G;
                float f6222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = l63.H;
                if (bundle.containsKey(str2)) {
                }
                int i14222 = i3;
                if (bundle.getBoolean(l63.I, false)) {
                }
                str3 = l63.J;
                if (bundle.containsKey(str3)) {
                }
                int i15222 = i112;
                String str12222 = l63.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = l63.L;
                return new l63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6222, r30, i14222, i15222, f7, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((l63) obj).r);
            case 3:
                long j = ((o63) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return js5.u(Integer.valueOf(((lj2) obj).a));
            case 5:
                s7c s7cVar = (s7c) obj;
                s7cVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = s7c.e;
                te9 te9Var = s7cVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(te9Var.d);
                hs5 listIterator = te9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((r7c) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new dc3((rmb) obj);
            case 7:
                u26 u26Var = (u26) obj;
                return u26Var.a + ": " + u26Var.b;
            case 8:
                ql5 ql5Var = (ql5) obj;
                ql5Var.g();
                return js5.q(kze.b(ql5Var.Z.b, new n41(b2)));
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
                bx6 bx6Var = (bx6) obj;
                bx6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(bx6.h, bx6Var.a);
                String str15 = bx6Var.b;
                if (str15 != null) {
                    bundle6.putString(bx6.i, str15);
                }
                String str16 = bx6Var.c;
                if (str16 != null) {
                    bundle6.putString(bx6.j, str16);
                }
                int i19 = bx6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(bx6.k, i19);
                }
                int i20 = bx6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(bx6.l, i20);
                }
                String str17 = bx6Var.f;
                if (str17 != null) {
                    bundle6.putString(bx6.m, str17);
                }
                String str18 = bx6Var.g;
                if (str18 != null) {
                    bundle6.putString(bx6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(bx6.h);
                uri.getClass();
                String string3 = bundle7.getString(bx6.i);
                String string4 = bundle7.getString(bx6.j);
                int i21 = bundle7.getInt(bx6.k, 0);
                int i22 = bundle7.getInt(bx6.l, 0);
                String string5 = bundle7.getString(bx6.m);
                String string6 = bundle7.getString(bx6.n);
                ax6 ax6Var = new ax6();
                ax6Var.a = uri;
                ax6Var.b = jk7.n(string3);
                ax6Var.c = string4;
                ax6Var.d = i21;
                ax6Var.e = i22;
                ax6Var.f = string5;
                ax6Var.g = string6;
                return new bx6(ax6Var);
            case 12:
                String str19 = (String) obj;
                zk1 zk1Var = m47.g;
                zk1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (zk1Var.b(str19.charAt(length))) {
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
                int i23 = ts5.d;
                if (collection instanceof ts5) {
                    return (ts5) collection;
                }
                boolean z = collection instanceof ts5;
                if (z) {
                    ze9 ze9Var = (ze9) ((ts5) collection);
                    ss5 ss5Var = ze9Var.h;
                    if (ss5Var == null) {
                        ss5Var = new ss5(ze9Var, b3);
                        ze9Var.h = ss5Var;
                    }
                    i4 = ss5Var.size();
                } else {
                    i4 = 11;
                }
                rs5 rs5Var = new rs5();
                rs5Var.b = false;
                uv7 uv7Var = new uv7();
                uv7Var.d(i4);
                rs5Var.a = uv7Var;
                if (z) {
                    ts5 ts5Var = (ts5) collection;
                    uv7 uv7Var2 = ts5Var instanceof ze9 ? ((ze9) ts5Var).e : null;
                    if (uv7Var2 != null) {
                        uv7Var.a(Math.max(uv7Var.c, uv7Var2.c));
                        if (uv7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                w2f.j(i5, uv7Var2.c);
                                Object obj3 = uv7Var2.a[i5];
                                w2f.j(i5, uv7Var2.c);
                                rs5Var.c(uv7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= uv7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        vs5 o = ts5Var.o();
                        uv7 uv7Var3 = rs5Var.a;
                        uv7Var3.a(Math.max(uv7Var3.c, o.size()));
                        for (tv7 tv7Var : ts5Var.o()) {
                            rs5Var.c(tv7Var.a(), tv7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        rs5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(rs5Var.a);
                if (rs5Var.a.c == 0) {
                    return ze9.n;
                }
                rs5Var.b = true;
                return new ze9(rs5Var.a);
            case 14:
                return Long.valueOf(((o63) obj).b);
            case 15:
                return Long.valueOf(((o63) obj).c);
            case 16:
                return js5.q(kze.b(((ux6) obj).q().b, new n41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                dr4 dr4Var = dr4.Z;
                cr4 cr4Var = new cr4();
                if (bundle8 != null) {
                    ClassLoader classLoader = c41.class.getClassLoader();
                    String str20 = hic.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(dr4.a0);
                String str21 = dr4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                cr4Var.a = string7;
                String string8 = bundle8.getString(dr4.b0);
                String str22 = dr4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                cr4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(dr4.F0);
                if (parcelableArrayList2 == null) {
                    hs5 hs5Var = js5.b;
                    f3 = te9.e;
                } else {
                    gs5 p = js5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(u26.c);
                        String string10 = bundle9.getString(u26.d);
                        string10.getClass();
                        p.c(new u26(string9, string10));
                    }
                    f3 = p.f();
                }
                cr4Var.c = js5.q(f3);
                String string11 = bundle8.getString(dr4.c0);
                String str23 = dr4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                cr4Var.d = string11;
                cr4Var.e = bundle8.getInt(dr4.d0, dr4Var.e);
                cr4Var.f = bundle8.getInt(dr4.e0, dr4Var.f);
                cr4Var.g = bundle8.getFloat(dr4.O0, dr4Var.g);
                cr4Var.h = bundle8.getInt(dr4.G0, dr4Var.h);
                cr4Var.i = bundle8.getInt(dr4.f0, dr4Var.i);
                cr4Var.j = bundle8.getInt(dr4.g0, dr4Var.j);
                String string12 = bundle8.getString(dr4.h0);
                String str24 = dr4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                cr4Var.k = string12;
                String string13 = bundle8.getString(dr4.K0);
                String str25 = dr4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                cr4Var.m = string13;
                String string14 = bundle8.getString(dr4.i0);
                String str26 = dr4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                cr4Var.r = jk7.n(string14);
                String string15 = bundle8.getString(dr4.j0);
                String str27 = dr4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                cr4Var.s = jk7.n(string15);
                cr4Var.t = bundle8.getInt(dr4.k0, dr4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(dr4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(dr4.q0, dr4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        cr4Var.v = arrayList2;
                        cr4Var.w = (it3) bundle8.getParcelable(dr4.m0);
                        cr4Var.x = bundle8.getLong(dr4.n0, dr4Var.y);
                        cr4Var.z = bundle8.getInt(dr4.o0, dr4Var.A);
                        cr4Var.A = bundle8.getInt(dr4.p0, dr4Var.B);
                        cr4Var.B = bundle8.getInt(dr4.N0, dr4Var.C);
                        cr4Var.C = bundle8.getInt(dr4.I0, dr4Var.D);
                        cr4Var.D = bundle8.getInt(dr4.J0, dr4Var.E);
                        cr4Var.a(f8);
                        cr4Var.F = bundle8.getInt(dr4.r0, dr4Var.G);
                        cr4Var.G = bundle8.getBoolean(dr4.M0, dr4Var.H);
                        cr4Var.H = bundle8.getFloat(dr4.s0, dr4Var.I);
                        cr4Var.I = bundle8.getByteArray(dr4.t0);
                        cr4Var.J = bundle8.getInt(dr4.u0, dr4Var.K);
                        cr4Var.L = bundle8.getInt(dr4.H0, dr4Var.M);
                        Bundle bundle10 = bundle8.getBundle(dr4.v0);
                        if (bundle10 != null) {
                            cr4Var.K = new sn2(bundle10.getInt(sn2.i, -1), bundle10.getInt(sn2.j, -1), bundle10.getInt(sn2.k, -1), bundle10.getByteArray(sn2.l), bundle10.getInt(sn2.m, -1), bundle10.getInt(sn2.n, -1));
                        }
                        cr4Var.M = bundle8.getInt(dr4.w0, dr4Var.N);
                        cr4Var.N = bundle8.getInt(dr4.L0, dr4Var.O);
                        cr4Var.O = bundle8.getInt(dr4.x0, dr4Var.P);
                        cr4Var.P = bundle8.getInt(dr4.y0, dr4Var.Q);
                        cr4Var.Q = bundle8.getInt(dr4.z0, dr4Var.R);
                        cr4Var.R = bundle8.getInt(dr4.A0, dr4Var.S);
                        cr4Var.S = bundle8.getInt(dr4.B0, dr4Var.T);
                        cr4Var.U = bundle8.getInt(dr4.D0, dr4Var.V);
                        cr4Var.V = bundle8.getInt(dr4.E0, dr4Var.W);
                        cr4Var.W = bundle8.getInt(dr4.C0, dr4Var.X);
                        return new dr4(cr4Var);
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
                    hs5 hs5Var2 = js5.b;
                    b = te9.e;
                } else {
                    b = c41.b(new n41((byte) 17), parcelableArrayList3);
                }
                r7c r7cVar = new r7c(bundle12.getString(r7c.g, ""), (dr4[]) b.toArray(new dr4[0]));
                int[] intArray = bundle11.getIntArray(x7c.d);
                intArray.getClass();
                return new x7c(r7cVar, uwe.a(intArray));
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
