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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class p51 implements h05 {
    public final /* synthetic */ byte a;

    public /* synthetic */ p51(byte b) {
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
    @Override // h05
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
        hp9 g;
        hp9 b;
        byte b2 = 18;
        boolean z = true;
        switch (this.a) {
            case 0:
                return ((pe4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(k83.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(k83.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = parcelableArrayList.get(i5);
                            i5++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i6 = bundle2.getInt(m93.a);
                            int i7 = bundle2.getInt(m93.b);
                            int i8 = bundle2.getInt(m93.c);
                            int i9 = bundle2.getInt(m93.d, -1);
                            Bundle bundle3 = bundle2.getBundle(m93.e);
                            if (i9 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(i8a.c);
                                string.getClass();
                                charSequence2.setSpan(new i8a(string, bundle3.getInt(i8a.d)), i6, i7, i8);
                            } else if (i9 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new p3c(bundle3.getInt(p3c.d), bundle3.getInt(p3c.e), bundle3.getInt(p3c.f)), i6, i7, i8);
                            } else if (i9 == 3) {
                                charSequence2.setSpan(new et5(), i6, i7, i8);
                            } else if (i9 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(a9d.b);
                                string2.getClass();
                                charSequence2.setSpan(new a9d(string2), i6, i7, i8);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(k83.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(k83.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(k83.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(k83.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = k83.y;
                        containsKey = bundle.containsKey(str4);
                        int i10 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = k83.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = k83.A;
                                int i11 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = k83.B;
                                float f3 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = k83.C;
                                int i12 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = k83.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = k83.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = k83.F;
                                        float f4 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = k83.G;
                                        float f5 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = k83.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            z = false;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i13 = i3;
                                        boolean z2 = bundle.getBoolean(k83.I, false) ? false : z;
                                        str3 = k83.J;
                                        if (bundle.containsKey(str3)) {
                                            i10 = bundle.getInt(str3);
                                        }
                                        int i14 = i10;
                                        String str12 = k83.K;
                                        float f6 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = k83.L;
                                        return new k83(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5, z2, i13, i14, f6, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = k83.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = k83.G;
                                float f52 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = k83.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i132 = i3;
                                if (bundle.getBoolean(k83.I, false)) {
                                }
                                str3 = k83.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i142 = i10;
                                String str122 = k83.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = k83.L;
                                return new k83(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f52, z2, i132, i142, f6, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = k83.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = k83.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = k83.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = k83.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = k83.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = k83.G;
                        float f522 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = k83.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1322 = i3;
                        if (bundle.getBoolean(k83.I, false)) {
                        }
                        str3 = k83.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1422 = i10;
                        String str1222 = k83.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = k83.L;
                        return new k83(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f522, z2, i1322, i1422, f6, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = k83.y;
                containsKey = bundle.containsKey(str42);
                int i102 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = k83.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = k83.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = k83.C;
                if (bundle.containsKey(str822)) {
                }
                str = k83.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = k83.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = k83.G;
                float f5222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = k83.H;
                if (bundle.containsKey(str2)) {
                }
                int i13222 = i3;
                if (bundle.getBoolean(k83.I, false)) {
                }
                str3 = k83.J;
                if (bundle.containsKey(str3)) {
                }
                int i14222 = i102;
                String str12222 = k83.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = k83.L;
                return new k83(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5222, z2, i13222, i14222, f6, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((k83) obj).r);
            case 3:
                long j = ((n83) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return uz5.u(Integer.valueOf(((jl2) obj).a));
            case 5:
                okc okcVar = (okc) obj;
                okcVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = okc.e;
                hp9 hp9Var = okcVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(hp9Var.d);
                xu4 listIterator = hp9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((nkc) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new je3((dzb) obj);
            case 7:
                sa6 sa6Var = (sa6) obj;
                return sa6Var.a + ": " + sa6Var.b;
            case 8:
                zs5 zs5Var = (zs5) obj;
                zs5Var.b();
                return uz5.q(pef.b(zs5Var.c0.b, new p51(b2)));
            case 9:
                rub rubVar = (rub) obj;
                rubVar.getClass();
                Bundle bundle5 = new Bundle();
                int i15 = rubVar.a;
                if (i15 != 0) {
                    bundle5.putInt(rub.d, i15);
                }
                int i16 = rubVar.b;
                if (i16 != 0) {
                    bundle5.putInt(rub.e, i16);
                }
                int i17 = rubVar.c;
                if (i17 != 0) {
                    bundle5.putInt(rub.f, i17);
                }
                return bundle5;
            case 10:
                f57 f57Var = (f57) obj;
                f57Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(f57.h, f57Var.a);
                String str15 = f57Var.b;
                if (str15 != null) {
                    bundle6.putString(f57.i, str15);
                }
                String str16 = f57Var.c;
                if (str16 != null) {
                    bundle6.putString(f57.j, str16);
                }
                int i18 = f57Var.d;
                if (i18 != 0) {
                    bundle6.putInt(f57.k, i18);
                }
                int i19 = f57Var.e;
                if (i19 != 0) {
                    bundle6.putInt(f57.l, i19);
                }
                String str17 = f57Var.f;
                if (str17 != null) {
                    bundle6.putString(f57.m, str17);
                }
                String str18 = f57Var.g;
                if (str18 != null) {
                    bundle6.putString(f57.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(f57.h);
                uri.getClass();
                String string3 = bundle7.getString(f57.i);
                String string4 = bundle7.getString(f57.j);
                int i20 = bundle7.getInt(f57.k, 0);
                int i21 = bundle7.getInt(f57.l, 0);
                String string5 = bundle7.getString(f57.m);
                String string6 = bundle7.getString(f57.n);
                e57 e57Var = new e57();
                e57Var.a = uri;
                e57Var.b = ns7.n(string3);
                e57Var.c = string4;
                e57Var.d = i20;
                e57Var.e = i21;
                e57Var.f = string5;
                e57Var.g = string6;
                return new f57(e57Var);
            case 12:
                String str19 = (String) obj;
                gm1 gm1Var = mc7.g;
                gm1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (gm1Var.b(str19.charAt(length))) {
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
                int i22 = e06.d;
                if (collection instanceof e06) {
                    return (e06) collection;
                }
                boolean z3 = collection instanceof e06;
                int size2 = z3 ? ((d06) ((np9) ((e06) collection)).o()).size() : 11;
                c06 c06Var = new c06();
                c06Var.b = false;
                g58 g58Var = new g58();
                g58Var.d(size2);
                c06Var.a = g58Var;
                if (z3) {
                    e06 e06Var = (e06) collection;
                    g58 g58Var2 = e06Var instanceof np9 ? ((np9) e06Var).e : null;
                    if (g58Var2 != null) {
                        g58Var.a(Math.max(g58Var.c, g58Var2.c));
                        if (g58Var2.c != 0) {
                            i4 = -1;
                            while (i4 >= 0) {
                                nif.j(i4, g58Var2.c);
                                Object obj3 = g58Var2.a[i4];
                                nif.j(i4, g58Var2.c);
                                c06Var.c(g58Var2.b[i4], obj3);
                                i4++;
                                if (i4 >= g58Var2.c) {
                                }
                            }
                        }
                        i4 = -1;
                    } else {
                        g06 p = e06Var.p();
                        g58 g58Var3 = c06Var.a;
                        g58Var3.a(Math.max(g58Var3.c, p.size()));
                        for (f58 f58Var : e06Var.p()) {
                            c06Var.c(f58Var.a(), f58Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        c06Var.a(it.next());
                    }
                }
                Objects.requireNonNull(c06Var.a);
                if (c06Var.a.c == 0) {
                    return np9.n;
                }
                c06Var.b = true;
                return new np9(c06Var.a);
            case 14:
                return Long.valueOf(((n83) obj).b);
            case 15:
                return Long.valueOf(((n83) obj).c);
            case 16:
                return uz5.q(pef.b(((x57) obj).t().b, new p51(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                ew4 ew4Var = ew4.Z;
                dw4 dw4Var = new dw4();
                if (bundle8 != null) {
                    ClassLoader classLoader = e51.class.getClassLoader();
                    String str20 = ovc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(ew4.a0);
                String str21 = ew4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                dw4Var.a = string7;
                String string8 = bundle8.getString(ew4.b0);
                String str22 = ew4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                dw4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(ew4.F0);
                if (parcelableArrayList2 == null) {
                    xu4 xu4Var = uz5.b;
                    g = hp9.e;
                } else {
                    sz5 p2 = uz5.p();
                    for (int i23 = 0; i23 < parcelableArrayList2.size(); i23++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i23);
                        bundle9.getClass();
                        String string9 = bundle9.getString(sa6.c);
                        String string10 = bundle9.getString(sa6.d);
                        string10.getClass();
                        p2.c(new sa6(string9, string10));
                    }
                    g = p2.g();
                }
                dw4Var.c = uz5.q(g);
                String string11 = bundle8.getString(ew4.c0);
                String str23 = ew4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                dw4Var.d = string11;
                dw4Var.e = bundle8.getInt(ew4.d0, ew4Var.e);
                dw4Var.f = bundle8.getInt(ew4.e0, ew4Var.f);
                dw4Var.g = bundle8.getFloat(ew4.O0, ew4Var.g);
                dw4Var.h = bundle8.getInt(ew4.G0, ew4Var.h);
                dw4Var.i = bundle8.getInt(ew4.f0, ew4Var.i);
                dw4Var.j = bundle8.getInt(ew4.g0, ew4Var.j);
                String string12 = bundle8.getString(ew4.h0);
                String str24 = ew4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                dw4Var.k = string12;
                String string13 = bundle8.getString(ew4.K0);
                String str25 = ew4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                dw4Var.m = string13;
                String string14 = bundle8.getString(ew4.i0);
                String str26 = ew4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                dw4Var.r = ns7.n(string14);
                String string15 = bundle8.getString(ew4.j0);
                String str27 = ew4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                dw4Var.s = ns7.n(string15);
                dw4Var.t = bundle8.getInt(ew4.k0, ew4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(ew4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f7 = bundle8.getFloat(ew4.q0, ew4Var.F);
                        if (f7 <= 0.0f) {
                            f7 = -1.0f;
                        }
                        dw4Var.v = arrayList2;
                        dw4Var.w = (vw3) bundle8.getParcelable(ew4.m0);
                        dw4Var.x = bundle8.getLong(ew4.n0, ew4Var.y);
                        dw4Var.z = bundle8.getInt(ew4.o0, ew4Var.A);
                        dw4Var.A = bundle8.getInt(ew4.p0, ew4Var.B);
                        dw4Var.B = bundle8.getInt(ew4.N0, ew4Var.C);
                        dw4Var.C = bundle8.getInt(ew4.I0, ew4Var.D);
                        dw4Var.D = bundle8.getInt(ew4.J0, ew4Var.E);
                        dw4Var.a(f7);
                        dw4Var.F = bundle8.getInt(ew4.r0, ew4Var.G);
                        dw4Var.G = bundle8.getBoolean(ew4.M0, ew4Var.H);
                        dw4Var.H = bundle8.getFloat(ew4.s0, ew4Var.I);
                        dw4Var.I = bundle8.getByteArray(ew4.t0);
                        dw4Var.J = bundle8.getInt(ew4.u0, ew4Var.K);
                        dw4Var.L = bundle8.getInt(ew4.H0, ew4Var.M);
                        Bundle bundle10 = bundle8.getBundle(ew4.v0);
                        if (bundle10 != null) {
                            dw4Var.K = new rp2(bundle10.getInt(rp2.j, -1), bundle10.getInt(rp2.k, -1), bundle10.getInt(rp2.l, -1), bundle10.getByteArray(rp2.m), bundle10.getInt(rp2.n, -1), bundle10.getInt(rp2.o, -1));
                        }
                        dw4Var.M = bundle8.getInt(ew4.w0, ew4Var.N);
                        dw4Var.N = bundle8.getInt(ew4.L0, ew4Var.O);
                        dw4Var.O = bundle8.getInt(ew4.x0, ew4Var.P);
                        dw4Var.P = bundle8.getInt(ew4.y0, ew4Var.Q);
                        dw4Var.Q = bundle8.getInt(ew4.z0, ew4Var.R);
                        dw4Var.R = bundle8.getInt(ew4.A0, ew4Var.S);
                        dw4Var.S = bundle8.getInt(ew4.B0, ew4Var.T);
                        dw4Var.U = bundle8.getInt(ew4.D0, ew4Var.V);
                        dw4Var.V = bundle8.getInt(ew4.E0, ew4Var.W);
                        dw4Var.W = bundle8.getInt(ew4.C0, ew4Var.X);
                        return new ew4(dw4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((nkc) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(tkc.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(nkc.f);
                if (parcelableArrayList3 == null) {
                    xu4 xu4Var2 = uz5.b;
                    b = hp9.e;
                } else {
                    b = e51.b(new p51((byte) 17), parcelableArrayList3);
                }
                nkc nkcVar = new nkc(bundle12.getString(nkc.g, ""), (ew4[]) b.toArray(new ew4[0]));
                int[] intArray = bundle11.getIntArray(tkc.d);
                intArray.getClass();
                return new tkc(nkcVar, bcf.a(intArray));
            default:
                xkc xkcVar = (xkc) obj;
                xkcVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(xkc.f, xkcVar.b.c());
                bundle13.putIntArray(xkc.g, xkcVar.d);
                bundle13.putBooleanArray(xkc.h, xkcVar.e);
                bundle13.putBoolean(xkc.i, xkcVar.c);
                return bundle13;
        }
    }
}
