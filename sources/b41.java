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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class b41 implements cu4 {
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
    @Override // cu4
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
        de9 f3;
        de9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((k94) obj).a().getClass().getSimpleName();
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
                                String string = bundle3.getString(qw9.c);
                                string.getClass();
                                charSequence2.setSpan(new qw9(string, bundle3.getInt(qw9.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new lqb(bundle3.getInt(lqb.d), bundle3.getInt(lqb.e), bundle3.getInt(lqb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new al5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(jtc.b);
                                string2.getClass();
                                charSequence2.setSpan(new jtc(string2), i7, i8, i9);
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
                return or5.u(Integer.valueOf(((yi2) obj).a));
            case 5:
                z6c z6cVar = (z6c) obj;
                z6cVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = z6c.e;
                de9 de9Var = z6cVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(de9Var.d);
                mr5 listIterator = de9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((y6c) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new kb3((ylb) obj);
            case 7:
                z16 z16Var = (z16) obj;
                return z16Var.a + ": " + z16Var.b;
            case 8:
                vk5 vk5Var = (vk5) obj;
                vk5Var.g();
                return or5.q(mye.b(vk5Var.Z.b, new b41(b2)));
            case 9:
                vhb vhbVar = (vhb) obj;
                vhbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = vhbVar.a;
                if (i16 != 0) {
                    bundle5.putInt(vhb.d, i16);
                }
                int i17 = vhbVar.b;
                if (i17 != 0) {
                    bundle5.putInt(vhb.e, i17);
                }
                int i18 = vhbVar.c;
                if (i18 != 0) {
                    bundle5.putInt(vhb.f, i18);
                }
                return bundle5;
            case 10:
                hw6 hw6Var = (hw6) obj;
                hw6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(hw6.h, hw6Var.a);
                String str15 = hw6Var.b;
                if (str15 != null) {
                    bundle6.putString(hw6.i, str15);
                }
                String str16 = hw6Var.c;
                if (str16 != null) {
                    bundle6.putString(hw6.j, str16);
                }
                int i19 = hw6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(hw6.k, i19);
                }
                int i20 = hw6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(hw6.l, i20);
                }
                String str17 = hw6Var.f;
                if (str17 != null) {
                    bundle6.putString(hw6.m, str17);
                }
                String str18 = hw6Var.g;
                if (str18 != null) {
                    bundle6.putString(hw6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(hw6.h);
                uri.getClass();
                String string3 = bundle7.getString(hw6.i);
                String string4 = bundle7.getString(hw6.j);
                int i21 = bundle7.getInt(hw6.k, 0);
                int i22 = bundle7.getInt(hw6.l, 0);
                String string5 = bundle7.getString(hw6.m);
                String string6 = bundle7.getString(hw6.n);
                gw6 gw6Var = new gw6();
                gw6Var.a = uri;
                gw6Var.b = pj7.n(string3);
                gw6Var.c = string4;
                gw6Var.d = i21;
                gw6Var.e = i22;
                gw6Var.f = string5;
                gw6Var.g = string6;
                return new hw6(gw6Var);
            case 12:
                String str19 = (String) obj;
                mk1 mk1Var = s37.g;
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
                int i23 = yr5.d;
                if (collection instanceof yr5) {
                    return (yr5) collection;
                }
                boolean z = collection instanceof yr5;
                if (z) {
                    je9 je9Var = (je9) ((yr5) collection);
                    xr5 xr5Var = je9Var.h;
                    if (xr5Var == null) {
                        xr5Var = new xr5(je9Var, b3);
                        je9Var.h = xr5Var;
                    }
                    i4 = xr5Var.size();
                } else {
                    i4 = 11;
                }
                wr5 wr5Var = new wr5();
                wr5Var.b = false;
                ev7 ev7Var = new ev7();
                ev7Var.d(i4);
                wr5Var.a = ev7Var;
                if (z) {
                    yr5 yr5Var = (yr5) collection;
                    ev7 ev7Var2 = yr5Var instanceof je9 ? ((je9) yr5Var).e : null;
                    if (ev7Var2 != null) {
                        ev7Var.a(Math.max(ev7Var.c, ev7Var2.c));
                        if (ev7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                y1f.j(i5, ev7Var2.c);
                                Object obj3 = ev7Var2.a[i5];
                                y1f.j(i5, ev7Var2.c);
                                wr5Var.c(ev7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= ev7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        as5 o = yr5Var.o();
                        ev7 ev7Var3 = wr5Var.a;
                        ev7Var3.a(Math.max(ev7Var3.c, o.size()));
                        for (dv7 dv7Var : yr5Var.o()) {
                            wr5Var.c(dv7Var.a(), dv7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        wr5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(wr5Var.a);
                if (wr5Var.a.c == 0) {
                    return je9.n;
                }
                wr5Var.b = true;
                return new je9(wr5Var.a);
            case 14:
                return Long.valueOf(((v53) obj).b);
            case 15:
                return Long.valueOf(((v53) obj).c);
            case 16:
                return or5.q(mye.b(((bx6) obj).q().b, new b41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                jq4 jq4Var = jq4.Z;
                iq4 iq4Var = new iq4();
                if (bundle8 != null) {
                    ClassLoader classLoader = q31.class.getClassLoader();
                    String str20 = mhc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(jq4.a0);
                String str21 = jq4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                iq4Var.a = string7;
                String string8 = bundle8.getString(jq4.b0);
                String str22 = jq4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                iq4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(jq4.F0);
                if (parcelableArrayList2 == null) {
                    mr5 mr5Var = or5.b;
                    f3 = de9.e;
                } else {
                    lr5 p = or5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(z16.c);
                        String string10 = bundle9.getString(z16.d);
                        string10.getClass();
                        p.c(new z16(string9, string10));
                    }
                    f3 = p.f();
                }
                iq4Var.c = or5.q(f3);
                String string11 = bundle8.getString(jq4.c0);
                String str23 = jq4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                iq4Var.d = string11;
                iq4Var.e = bundle8.getInt(jq4.d0, jq4Var.e);
                iq4Var.f = bundle8.getInt(jq4.e0, jq4Var.f);
                iq4Var.g = bundle8.getFloat(jq4.O0, jq4Var.g);
                iq4Var.h = bundle8.getInt(jq4.G0, jq4Var.h);
                iq4Var.i = bundle8.getInt(jq4.f0, jq4Var.i);
                iq4Var.j = bundle8.getInt(jq4.g0, jq4Var.j);
                String string12 = bundle8.getString(jq4.h0);
                String str24 = jq4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                iq4Var.k = string12;
                String string13 = bundle8.getString(jq4.K0);
                String str25 = jq4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                iq4Var.m = string13;
                String string14 = bundle8.getString(jq4.i0);
                String str26 = jq4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                iq4Var.r = pj7.n(string14);
                String string15 = bundle8.getString(jq4.j0);
                String str27 = jq4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                iq4Var.s = pj7.n(string15);
                iq4Var.t = bundle8.getInt(jq4.k0, jq4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(jq4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(jq4.q0, jq4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        iq4Var.v = arrayList2;
                        iq4Var.w = (os3) bundle8.getParcelable(jq4.m0);
                        iq4Var.x = bundle8.getLong(jq4.n0, jq4Var.y);
                        iq4Var.z = bundle8.getInt(jq4.o0, jq4Var.A);
                        iq4Var.A = bundle8.getInt(jq4.p0, jq4Var.B);
                        iq4Var.B = bundle8.getInt(jq4.N0, jq4Var.C);
                        iq4Var.C = bundle8.getInt(jq4.I0, jq4Var.D);
                        iq4Var.D = bundle8.getInt(jq4.J0, jq4Var.E);
                        iq4Var.a(f8);
                        iq4Var.F = bundle8.getInt(jq4.r0, jq4Var.G);
                        iq4Var.G = bundle8.getBoolean(jq4.M0, jq4Var.H);
                        iq4Var.H = bundle8.getFloat(jq4.s0, jq4Var.I);
                        iq4Var.I = bundle8.getByteArray(jq4.t0);
                        iq4Var.J = bundle8.getInt(jq4.u0, jq4Var.K);
                        iq4Var.L = bundle8.getInt(jq4.H0, jq4Var.M);
                        Bundle bundle10 = bundle8.getBundle(jq4.v0);
                        if (bundle10 != null) {
                            iq4Var.K = new en2(bundle10.getInt(en2.i, -1), bundle10.getInt(en2.j, -1), bundle10.getInt(en2.k, -1), bundle10.getByteArray(en2.l), bundle10.getInt(en2.m, -1), bundle10.getInt(en2.n, -1));
                        }
                        iq4Var.M = bundle8.getInt(jq4.w0, jq4Var.N);
                        iq4Var.N = bundle8.getInt(jq4.L0, jq4Var.O);
                        iq4Var.O = bundle8.getInt(jq4.x0, jq4Var.P);
                        iq4Var.P = bundle8.getInt(jq4.y0, jq4Var.Q);
                        iq4Var.Q = bundle8.getInt(jq4.z0, jq4Var.R);
                        iq4Var.R = bundle8.getInt(jq4.A0, jq4Var.S);
                        iq4Var.S = bundle8.getInt(jq4.B0, jq4Var.T);
                        iq4Var.U = bundle8.getInt(jq4.D0, jq4Var.V);
                        iq4Var.V = bundle8.getInt(jq4.E0, jq4Var.W);
                        iq4Var.W = bundle8.getInt(jq4.C0, jq4Var.X);
                        return new jq4(iq4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((y6c) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(e7c.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(y6c.f);
                if (parcelableArrayList3 == null) {
                    mr5 mr5Var2 = or5.b;
                    b = de9.e;
                } else {
                    b = q31.b(new b41((byte) 17), parcelableArrayList3);
                }
                y6c y6cVar = new y6c(bundle12.getString(y6c.g, ""), (jq4[]) b.toArray(new jq4[0]));
                int[] intArray = bundle11.getIntArray(e7c.d);
                intArray.getClass();
                return new e7c(y6cVar, wve.a(intArray));
            default:
                j7c j7cVar = (j7c) obj;
                j7cVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(j7c.f, j7cVar.b.c());
                bundle13.putIntArray(j7c.g, j7cVar.d);
                bundle13.putBooleanArray(j7c.h, j7cVar.e);
                bundle13.putBoolean(j7c.i, j7cVar.c);
                return bundle13;
        }
    }
}
