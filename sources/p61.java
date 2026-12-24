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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class p61 implements m15 {
    public final /* synthetic */ byte a;

    public /* synthetic */ p61(byte b) {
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
    @Override // m15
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
        zq9 g;
        zq9 b;
        byte b2 = 18;
        boolean z = true;
        switch (this.a) {
            case 0:
                return ((tf4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(o93.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(o93.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = parcelableArrayList.get(i5);
                            i5++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i6 = bundle2.getInt(qa3.a);
                            int i7 = bundle2.getInt(qa3.b);
                            int i8 = bundle2.getInt(qa3.c);
                            int i9 = bundle2.getInt(qa3.d, -1);
                            Bundle bundle3 = bundle2.getBundle(qa3.e);
                            if (i9 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(w9a.c);
                                string.getClass();
                                charSequence2.setSpan(new w9a(string, bundle3.getInt(w9a.d)), i6, i7, i8);
                            } else if (i9 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new q5c(bundle3.getInt(q5c.d), bundle3.getInt(q5c.e), bundle3.getInt(q5c.f)), i6, i7, i8);
                            } else if (i9 == 3) {
                                charSequence2.setSpan(new lu5(), i6, i7, i8);
                            } else if (i9 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(mbd.b);
                                string2.getClass();
                                charSequence2.setSpan(new mbd(string2), i6, i7, i8);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(o93.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(o93.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(o93.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(o93.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = o93.y;
                        containsKey = bundle.containsKey(str4);
                        int i10 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = o93.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = o93.A;
                                int i11 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = o93.B;
                                float f3 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = o93.C;
                                int i12 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = o93.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = o93.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = o93.F;
                                        float f4 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = o93.G;
                                        float f5 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = o93.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            z = false;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i13 = i3;
                                        boolean z2 = bundle.getBoolean(o93.I, false) ? false : z;
                                        str3 = o93.J;
                                        if (bundle.containsKey(str3)) {
                                            i10 = bundle.getInt(str3);
                                        }
                                        int i14 = i10;
                                        String str12 = o93.K;
                                        float f6 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = o93.L;
                                        return new o93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5, z2, i13, i14, f6, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = o93.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = o93.G;
                                float f52 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = o93.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i132 = i3;
                                if (bundle.getBoolean(o93.I, false)) {
                                }
                                str3 = o93.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i142 = i10;
                                String str122 = o93.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = o93.L;
                                return new o93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f52, z2, i132, i142, f6, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = o93.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = o93.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = o93.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = o93.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = o93.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = o93.G;
                        float f522 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = o93.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1322 = i3;
                        if (bundle.getBoolean(o93.I, false)) {
                        }
                        str3 = o93.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1422 = i10;
                        String str1222 = o93.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = o93.L;
                        return new o93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f522, z2, i1322, i1422, f6, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = o93.y;
                containsKey = bundle.containsKey(str42);
                int i102 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = o93.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = o93.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = o93.C;
                if (bundle.containsKey(str822)) {
                }
                str = o93.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = o93.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = o93.G;
                float f5222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = o93.H;
                if (bundle.containsKey(str2)) {
                }
                int i13222 = i3;
                if (bundle.getBoolean(o93.I, false)) {
                }
                str3 = o93.J;
                if (bundle.containsKey(str3)) {
                }
                int i14222 = i102;
                String str12222 = o93.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = o93.L;
                return new o93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5222, z2, i13222, i14222, f6, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((o93) obj).r);
            case 3:
                long j = ((r93) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return b16.u(Integer.valueOf(((mm2) obj).a));
            case 5:
                smc smcVar = (smc) obj;
                smcVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = smc.e;
                zq9 zq9Var = smcVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(zq9Var.d);
                bw4 listIterator = zq9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((rmc) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new nf3((f1c) obj);
            case 7:
                ac6 ac6Var = (ac6) obj;
                return ac6Var.a + ": " + ac6Var.b;
            case 8:
                gu5 gu5Var = (gu5) obj;
                gu5Var.g();
                return b16.q(chf.b(gu5Var.c0.b, new p61(b2)));
            case 9:
                swb swbVar = (swb) obj;
                swbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i15 = swbVar.a;
                if (i15 != 0) {
                    bundle5.putInt(swb.d, i15);
                }
                int i16 = swbVar.b;
                if (i16 != 0) {
                    bundle5.putInt(swb.e, i16);
                }
                int i17 = swbVar.c;
                if (i17 != 0) {
                    bundle5.putInt(swb.f, i17);
                }
                return bundle5;
            case 10:
                r67 r67Var = (r67) obj;
                r67Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(r67.h, r67Var.a);
                String str15 = r67Var.b;
                if (str15 != null) {
                    bundle6.putString(r67.i, str15);
                }
                String str16 = r67Var.c;
                if (str16 != null) {
                    bundle6.putString(r67.j, str16);
                }
                int i18 = r67Var.d;
                if (i18 != 0) {
                    bundle6.putInt(r67.k, i18);
                }
                int i19 = r67Var.e;
                if (i19 != 0) {
                    bundle6.putInt(r67.l, i19);
                }
                String str17 = r67Var.f;
                if (str17 != null) {
                    bundle6.putString(r67.m, str17);
                }
                String str18 = r67Var.g;
                if (str18 != null) {
                    bundle6.putString(r67.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(r67.h);
                uri.getClass();
                String string3 = bundle7.getString(r67.i);
                String string4 = bundle7.getString(r67.j);
                int i20 = bundle7.getInt(r67.k, 0);
                int i21 = bundle7.getInt(r67.l, 0);
                String string5 = bundle7.getString(r67.m);
                String string6 = bundle7.getString(r67.n);
                q67 q67Var = new q67();
                q67Var.a = uri;
                q67Var.b = zt7.n(string3);
                q67Var.c = string4;
                q67Var.d = i20;
                q67Var.e = i21;
                q67Var.f = string5;
                q67Var.g = string6;
                return new r67(q67Var);
            case 12:
                String str19 = (String) obj;
                en1 en1Var = zd7.g;
                en1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (en1Var.b(str19.charAt(length))) {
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
                int i22 = l16.d;
                if (collection instanceof l16) {
                    return (l16) collection;
                }
                boolean z3 = collection instanceof l16;
                int size2 = z3 ? ((k16) ((fr9) ((l16) collection)).o()).size() : 11;
                j16 j16Var = new j16();
                j16Var.b = false;
                v68 v68Var = new v68();
                v68Var.d(size2);
                j16Var.a = v68Var;
                if (z3) {
                    l16 l16Var = (l16) collection;
                    v68 v68Var2 = l16Var instanceof fr9 ? ((fr9) l16Var).e : null;
                    if (v68Var2 != null) {
                        v68Var.a(Math.max(v68Var.c, v68Var2.c));
                        if (v68Var2.c != 0) {
                            i4 = -1;
                            while (i4 >= 0) {
                                alf.j(i4, v68Var2.c);
                                Object obj3 = v68Var2.a[i4];
                                alf.j(i4, v68Var2.c);
                                j16Var.c(v68Var2.b[i4], obj3);
                                i4++;
                                if (i4 >= v68Var2.c) {
                                }
                            }
                        }
                        i4 = -1;
                    } else {
                        n16 p = l16Var.p();
                        v68 v68Var3 = j16Var.a;
                        v68Var3.a(Math.max(v68Var3.c, p.size()));
                        for (u68 u68Var : l16Var.p()) {
                            j16Var.c(u68Var.a(), u68Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        j16Var.a(it.next());
                    }
                }
                Objects.requireNonNull(j16Var.a);
                if (j16Var.a.c == 0) {
                    return fr9.n;
                }
                j16Var.b = true;
                return new fr9(j16Var.a);
            case 14:
                return Long.valueOf(((r93) obj).b);
            case 15:
                return Long.valueOf(((r93) obj).c);
            case 16:
                return b16.q(chf.b(((j77) obj).s().b, new p61(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                ix4 ix4Var = ix4.Z;
                hx4 hx4Var = new hx4();
                if (bundle8 != null) {
                    ClassLoader classLoader = e61.class.getClassLoader();
                    String str20 = ayc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(ix4.a0);
                String str21 = ix4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                hx4Var.a = string7;
                String string8 = bundle8.getString(ix4.b0);
                String str22 = ix4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                hx4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(ix4.F0);
                if (parcelableArrayList2 == null) {
                    bw4 bw4Var = b16.b;
                    g = zq9.e;
                } else {
                    z06 p2 = b16.p();
                    for (int i23 = 0; i23 < parcelableArrayList2.size(); i23++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i23);
                        bundle9.getClass();
                        String string9 = bundle9.getString(ac6.c);
                        String string10 = bundle9.getString(ac6.d);
                        string10.getClass();
                        p2.c(new ac6(string9, string10));
                    }
                    g = p2.g();
                }
                hx4Var.c = b16.q(g);
                String string11 = bundle8.getString(ix4.c0);
                String str23 = ix4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                hx4Var.d = string11;
                hx4Var.e = bundle8.getInt(ix4.d0, ix4Var.e);
                hx4Var.f = bundle8.getInt(ix4.e0, ix4Var.f);
                hx4Var.g = bundle8.getFloat(ix4.O0, ix4Var.g);
                hx4Var.h = bundle8.getInt(ix4.G0, ix4Var.h);
                hx4Var.i = bundle8.getInt(ix4.f0, ix4Var.i);
                hx4Var.j = bundle8.getInt(ix4.g0, ix4Var.j);
                String string12 = bundle8.getString(ix4.h0);
                String str24 = ix4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                hx4Var.k = string12;
                String string13 = bundle8.getString(ix4.K0);
                String str25 = ix4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                hx4Var.m = string13;
                String string14 = bundle8.getString(ix4.i0);
                String str26 = ix4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                hx4Var.r = zt7.n(string14);
                String string15 = bundle8.getString(ix4.j0);
                String str27 = ix4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                hx4Var.s = zt7.n(string15);
                hx4Var.t = bundle8.getInt(ix4.k0, ix4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(ix4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f7 = bundle8.getFloat(ix4.q0, ix4Var.F);
                        if (f7 <= 0.0f) {
                            f7 = -1.0f;
                        }
                        hx4Var.v = arrayList2;
                        hx4Var.w = (dy3) bundle8.getParcelable(ix4.m0);
                        hx4Var.x = bundle8.getLong(ix4.n0, ix4Var.y);
                        hx4Var.z = bundle8.getInt(ix4.o0, ix4Var.A);
                        hx4Var.A = bundle8.getInt(ix4.p0, ix4Var.B);
                        hx4Var.B = bundle8.getInt(ix4.N0, ix4Var.C);
                        hx4Var.C = bundle8.getInt(ix4.I0, ix4Var.D);
                        hx4Var.D = bundle8.getInt(ix4.J0, ix4Var.E);
                        hx4Var.a(f7);
                        hx4Var.F = bundle8.getInt(ix4.r0, ix4Var.G);
                        hx4Var.G = bundle8.getBoolean(ix4.M0, ix4Var.H);
                        hx4Var.H = bundle8.getFloat(ix4.s0, ix4Var.I);
                        hx4Var.I = bundle8.getByteArray(ix4.t0);
                        hx4Var.J = bundle8.getInt(ix4.u0, ix4Var.K);
                        hx4Var.L = bundle8.getInt(ix4.H0, ix4Var.M);
                        Bundle bundle10 = bundle8.getBundle(ix4.v0);
                        if (bundle10 != null) {
                            hx4Var.K = new tq2(bundle10.getInt(tq2.j, -1), bundle10.getInt(tq2.k, -1), bundle10.getInt(tq2.l, -1), bundle10.getByteArray(tq2.m), bundle10.getInt(tq2.n, -1), bundle10.getInt(tq2.o, -1));
                        }
                        hx4Var.M = bundle8.getInt(ix4.w0, ix4Var.N);
                        hx4Var.N = bundle8.getInt(ix4.L0, ix4Var.O);
                        hx4Var.O = bundle8.getInt(ix4.x0, ix4Var.P);
                        hx4Var.P = bundle8.getInt(ix4.y0, ix4Var.Q);
                        hx4Var.Q = bundle8.getInt(ix4.z0, ix4Var.R);
                        hx4Var.R = bundle8.getInt(ix4.A0, ix4Var.S);
                        hx4Var.S = bundle8.getInt(ix4.B0, ix4Var.T);
                        hx4Var.U = bundle8.getInt(ix4.D0, ix4Var.V);
                        hx4Var.V = bundle8.getInt(ix4.E0, ix4Var.W);
                        hx4Var.W = bundle8.getInt(ix4.C0, ix4Var.X);
                        return new ix4(hx4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((rmc) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(xmc.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(rmc.f);
                if (parcelableArrayList3 == null) {
                    bw4 bw4Var2 = b16.b;
                    b = zq9.e;
                } else {
                    b = e61.b(new p61((byte) 17), parcelableArrayList3);
                }
                rmc rmcVar = new rmc(bundle12.getString(rmc.g, ""), (ix4[]) b.toArray(new ix4[0]));
                int[] intArray = bundle11.getIntArray(xmc.d);
                intArray.getClass();
                return new xmc(rmcVar, oef.a(intArray));
            default:
                bnc bncVar = (bnc) obj;
                bncVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(bnc.f, bncVar.b.c());
                bundle13.putIntArray(bnc.g, bncVar.d);
                bundle13.putBooleanArray(bnc.h, bncVar.e);
                bundle13.putBoolean(bnc.i, bncVar.c);
                return bundle13;
        }
    }
}
