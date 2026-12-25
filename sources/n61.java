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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class n61 implements k15 {
    public final /* synthetic */ byte a;

    public /* synthetic */ n61(byte b) {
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
    @Override // k15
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
        zp9 g;
        zp9 b;
        byte b2 = 18;
        boolean z = true;
        switch (this.a) {
            case 0:
                return ((rf4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(m93.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(m93.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = parcelableArrayList.get(i5);
                            i5++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i6 = bundle2.getInt(oa3.a);
                            int i7 = bundle2.getInt(oa3.b);
                            int i8 = bundle2.getInt(oa3.c);
                            int i9 = bundle2.getInt(oa3.d, -1);
                            Bundle bundle3 = bundle2.getBundle(oa3.e);
                            if (i9 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(w8a.c);
                                string.getClass();
                                charSequence2.setSpan(new w8a(string, bundle3.getInt(w8a.d)), i6, i7, i8);
                            } else if (i9 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new k4c(bundle3.getInt(k4c.d), bundle3.getInt(k4c.e), bundle3.getInt(k4c.f)), i6, i7, i8);
                            } else if (i9 == 3) {
                                charSequence2.setSpan(new hu5(), i6, i7, i8);
                            } else if (i9 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(cad.b);
                                string2.getClass();
                                charSequence2.setSpan(new cad(string2), i6, i7, i8);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(m93.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(m93.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(m93.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(m93.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = m93.y;
                        containsKey = bundle.containsKey(str4);
                        int i10 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = m93.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = m93.A;
                                int i11 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = m93.B;
                                float f3 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = m93.C;
                                int i12 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = m93.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = m93.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = m93.F;
                                        float f4 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = m93.G;
                                        float f5 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = m93.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            z = false;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i13 = i3;
                                        boolean z2 = bundle.getBoolean(m93.I, false) ? false : z;
                                        str3 = m93.J;
                                        if (bundle.containsKey(str3)) {
                                            i10 = bundle.getInt(str3);
                                        }
                                        int i14 = i10;
                                        String str12 = m93.K;
                                        float f6 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = m93.L;
                                        return new m93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5, z2, i13, i14, f6, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = m93.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = m93.G;
                                float f52 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = m93.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i132 = i3;
                                if (bundle.getBoolean(m93.I, false)) {
                                }
                                str3 = m93.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i142 = i10;
                                String str122 = m93.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = m93.L;
                                return new m93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f52, z2, i132, i142, f6, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = m93.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = m93.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = m93.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = m93.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = m93.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = m93.G;
                        float f522 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = m93.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1322 = i3;
                        if (bundle.getBoolean(m93.I, false)) {
                        }
                        str3 = m93.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1422 = i10;
                        String str1222 = m93.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = m93.L;
                        return new m93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f522, z2, i1322, i1422, f6, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = m93.y;
                containsKey = bundle.containsKey(str42);
                int i102 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = m93.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = m93.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = m93.C;
                if (bundle.containsKey(str822)) {
                }
                str = m93.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = m93.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = m93.G;
                float f5222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = m93.H;
                if (bundle.containsKey(str2)) {
                }
                int i13222 = i3;
                if (bundle.getBoolean(m93.I, false)) {
                }
                str3 = m93.J;
                if (bundle.containsKey(str3)) {
                }
                int i14222 = i102;
                String str12222 = m93.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = m93.L;
                return new m93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5222, z2, i13222, i14222, f6, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((m93) obj).r);
            case 3:
                long j = ((p93) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return x06.u(Integer.valueOf(((km2) obj).a));
            case 5:
                ilc ilcVar = (ilc) obj;
                ilcVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = ilc.e;
                zp9 zp9Var = ilcVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(zp9Var.d);
                zv4 listIterator = zp9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((hlc) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new lf3((yzb) obj);
            case 7:
                xb6 xb6Var = (xb6) obj;
                return xb6Var.a + ": " + xb6Var.b;
            case 8:
                cu5 cu5Var = (cu5) obj;
                cu5Var.g();
                return x06.q(uff.b(cu5Var.c0.b, new n61(b2)));
            case 9:
                uvb uvbVar = (uvb) obj;
                uvbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i15 = uvbVar.a;
                if (i15 != 0) {
                    bundle5.putInt(uvb.d, i15);
                }
                int i16 = uvbVar.b;
                if (i16 != 0) {
                    bundle5.putInt(uvb.e, i16);
                }
                int i17 = uvbVar.c;
                if (i17 != 0) {
                    bundle5.putInt(uvb.f, i17);
                }
                return bundle5;
            case 10:
                c67 c67Var = (c67) obj;
                c67Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(c67.h, c67Var.a);
                String str15 = c67Var.b;
                if (str15 != null) {
                    bundle6.putString(c67.i, str15);
                }
                String str16 = c67Var.c;
                if (str16 != null) {
                    bundle6.putString(c67.j, str16);
                }
                int i18 = c67Var.d;
                if (i18 != 0) {
                    bundle6.putInt(c67.k, i18);
                }
                int i19 = c67Var.e;
                if (i19 != 0) {
                    bundle6.putInt(c67.l, i19);
                }
                String str17 = c67Var.f;
                if (str17 != null) {
                    bundle6.putString(c67.m, str17);
                }
                String str18 = c67Var.g;
                if (str18 != null) {
                    bundle6.putString(c67.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(c67.h);
                uri.getClass();
                String string3 = bundle7.getString(c67.i);
                String string4 = bundle7.getString(c67.j);
                int i20 = bundle7.getInt(c67.k, 0);
                int i21 = bundle7.getInt(c67.l, 0);
                String string5 = bundle7.getString(c67.m);
                String string6 = bundle7.getString(c67.n);
                b67 b67Var = new b67();
                b67Var.a = uri;
                b67Var.b = lt7.n(string3);
                b67Var.c = string4;
                b67Var.d = i20;
                b67Var.e = i21;
                b67Var.f = string5;
                b67Var.g = string6;
                return new c67(b67Var);
            case 12:
                String str19 = (String) obj;
                cn1 cn1Var = kd7.g;
                cn1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (cn1Var.b(str19.charAt(length))) {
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
                int i22 = h16.d;
                if (collection instanceof h16) {
                    return (h16) collection;
                }
                boolean z3 = collection instanceof h16;
                int size2 = z3 ? ((g16) ((fq9) ((h16) collection)).o()).size() : 11;
                f16 f16Var = new f16();
                f16Var.b = false;
                h68 h68Var = new h68();
                h68Var.d(size2);
                f16Var.a = h68Var;
                if (z3) {
                    h16 h16Var = (h16) collection;
                    h68 h68Var2 = h16Var instanceof fq9 ? ((fq9) h16Var).e : null;
                    if (h68Var2 != null) {
                        h68Var.a(Math.max(h68Var.c, h68Var2.c));
                        if (h68Var2.c != 0) {
                            i4 = -1;
                            while (i4 >= 0) {
                                tjf.j(i4, h68Var2.c);
                                Object obj3 = h68Var2.a[i4];
                                tjf.j(i4, h68Var2.c);
                                f16Var.c(h68Var2.b[i4], obj3);
                                i4++;
                                if (i4 >= h68Var2.c) {
                                }
                            }
                        }
                        i4 = -1;
                    } else {
                        j16 p = h16Var.p();
                        h68 h68Var3 = f16Var.a;
                        h68Var3.a(Math.max(h68Var3.c, p.size()));
                        for (g68 g68Var : h16Var.p()) {
                            f16Var.c(g68Var.a(), g68Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        f16Var.a(it.next());
                    }
                }
                Objects.requireNonNull(f16Var.a);
                if (f16Var.a.c == 0) {
                    return fq9.n;
                }
                f16Var.b = true;
                return new fq9(f16Var.a);
            case 14:
                return Long.valueOf(((p93) obj).b);
            case 15:
                return Long.valueOf(((p93) obj).c);
            case 16:
                return x06.q(uff.b(((u67) obj).s().b, new n61(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                gx4 gx4Var = gx4.Z;
                fx4 fx4Var = new fx4();
                if (bundle8 != null) {
                    ClassLoader classLoader = c61.class.getClassLoader();
                    String str20 = swc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(gx4.a0);
                String str21 = gx4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                fx4Var.a = string7;
                String string8 = bundle8.getString(gx4.b0);
                String str22 = gx4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                fx4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(gx4.F0);
                if (parcelableArrayList2 == null) {
                    zv4 zv4Var = x06.b;
                    g = zp9.e;
                } else {
                    v06 p2 = x06.p();
                    for (int i23 = 0; i23 < parcelableArrayList2.size(); i23++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i23);
                        bundle9.getClass();
                        String string9 = bundle9.getString(xb6.c);
                        String string10 = bundle9.getString(xb6.d);
                        string10.getClass();
                        p2.c(new xb6(string9, string10));
                    }
                    g = p2.g();
                }
                fx4Var.c = x06.q(g);
                String string11 = bundle8.getString(gx4.c0);
                String str23 = gx4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                fx4Var.d = string11;
                fx4Var.e = bundle8.getInt(gx4.d0, gx4Var.e);
                fx4Var.f = bundle8.getInt(gx4.e0, gx4Var.f);
                fx4Var.g = bundle8.getFloat(gx4.O0, gx4Var.g);
                fx4Var.h = bundle8.getInt(gx4.G0, gx4Var.h);
                fx4Var.i = bundle8.getInt(gx4.f0, gx4Var.i);
                fx4Var.j = bundle8.getInt(gx4.g0, gx4Var.j);
                String string12 = bundle8.getString(gx4.h0);
                String str24 = gx4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                fx4Var.k = string12;
                String string13 = bundle8.getString(gx4.K0);
                String str25 = gx4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                fx4Var.m = string13;
                String string14 = bundle8.getString(gx4.i0);
                String str26 = gx4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                fx4Var.r = lt7.n(string14);
                String string15 = bundle8.getString(gx4.j0);
                String str27 = gx4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                fx4Var.s = lt7.n(string15);
                fx4Var.t = bundle8.getInt(gx4.k0, gx4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(gx4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f7 = bundle8.getFloat(gx4.q0, gx4Var.F);
                        if (f7 <= 0.0f) {
                            f7 = -1.0f;
                        }
                        fx4Var.v = arrayList2;
                        fx4Var.w = (by3) bundle8.getParcelable(gx4.m0);
                        fx4Var.x = bundle8.getLong(gx4.n0, gx4Var.y);
                        fx4Var.z = bundle8.getInt(gx4.o0, gx4Var.A);
                        fx4Var.A = bundle8.getInt(gx4.p0, gx4Var.B);
                        fx4Var.B = bundle8.getInt(gx4.N0, gx4Var.C);
                        fx4Var.C = bundle8.getInt(gx4.I0, gx4Var.D);
                        fx4Var.D = bundle8.getInt(gx4.J0, gx4Var.E);
                        fx4Var.a(f7);
                        fx4Var.F = bundle8.getInt(gx4.r0, gx4Var.G);
                        fx4Var.G = bundle8.getBoolean(gx4.M0, gx4Var.H);
                        fx4Var.H = bundle8.getFloat(gx4.s0, gx4Var.I);
                        fx4Var.I = bundle8.getByteArray(gx4.t0);
                        fx4Var.J = bundle8.getInt(gx4.u0, gx4Var.K);
                        fx4Var.L = bundle8.getInt(gx4.H0, gx4Var.M);
                        Bundle bundle10 = bundle8.getBundle(gx4.v0);
                        if (bundle10 != null) {
                            fx4Var.K = new rq2(bundle10.getInt(rq2.j, -1), bundle10.getInt(rq2.k, -1), bundle10.getInt(rq2.l, -1), bundle10.getByteArray(rq2.m), bundle10.getInt(rq2.n, -1), bundle10.getInt(rq2.o, -1));
                        }
                        fx4Var.M = bundle8.getInt(gx4.w0, gx4Var.N);
                        fx4Var.N = bundle8.getInt(gx4.L0, gx4Var.O);
                        fx4Var.O = bundle8.getInt(gx4.x0, gx4Var.P);
                        fx4Var.P = bundle8.getInt(gx4.y0, gx4Var.Q);
                        fx4Var.Q = bundle8.getInt(gx4.z0, gx4Var.R);
                        fx4Var.R = bundle8.getInt(gx4.A0, gx4Var.S);
                        fx4Var.S = bundle8.getInt(gx4.B0, gx4Var.T);
                        fx4Var.U = bundle8.getInt(gx4.D0, gx4Var.V);
                        fx4Var.V = bundle8.getInt(gx4.E0, gx4Var.W);
                        fx4Var.W = bundle8.getInt(gx4.C0, gx4Var.X);
                        return new gx4(fx4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((hlc) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(nlc.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(hlc.f);
                if (parcelableArrayList3 == null) {
                    zv4 zv4Var2 = x06.b;
                    b = zp9.e;
                } else {
                    b = c61.b(new n61((byte) 17), parcelableArrayList3);
                }
                hlc hlcVar = new hlc(bundle12.getString(hlc.g, ""), (gx4[]) b.toArray(new gx4[0]));
                int[] intArray = bundle11.getIntArray(nlc.d);
                intArray.getClass();
                return new nlc(hlcVar, hdf.a(intArray));
            default:
                slc slcVar = (slc) obj;
                slcVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(slc.f, slcVar.b.c());
                bundle13.putIntArray(slc.g, slcVar.d);
                bundle13.putBooleanArray(slc.h, slcVar.e);
                bundle13.putBoolean(slc.i, slcVar.c);
                return bundle13;
        }
    }
}
