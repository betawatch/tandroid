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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class h51 implements hx4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ h51(byte b) {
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
    @Override // hx4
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
        gj9 g;
        gj9 b;
        byte b2 = 18;
        boolean z = true;
        switch (this.a) {
            case 0:
                return ((xb4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(k63.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(k63.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = parcelableArrayList.get(i5);
                            i5++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i6 = bundle2.getInt(m73.a);
                            int i7 = bundle2.getInt(m73.b);
                            int i8 = bundle2.getInt(m73.c);
                            int i9 = bundle2.getInt(m73.d, -1);
                            Bundle bundle3 = bundle2.getBundle(m73.e);
                            if (i9 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(t1a.c);
                                string.getClass();
                                charSequence2.setSpan(new t1a(string, bundle3.getInt(t1a.d)), i6, i7, i8);
                            } else if (i9 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new dje(bundle3.getInt(dje.d), bundle3.getInt(dje.e), bundle3.getInt(dje.f)), i6, i7, i8);
                            } else if (i9 == 3) {
                                charSequence2.setSpan(new po5(), i6, i7, i8);
                            } else if (i9 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(apf.b);
                                string2.getClass();
                                charSequence2.setSpan(new apf(string2), i6, i7, i8);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(k63.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(k63.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(k63.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(k63.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = k63.y;
                        containsKey = bundle.containsKey(str4);
                        int i10 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = k63.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = k63.A;
                                int i11 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = k63.B;
                                float f3 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = k63.C;
                                int i12 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = k63.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = k63.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = k63.F;
                                        float f4 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = k63.G;
                                        float f5 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = k63.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            z = false;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i13 = i3;
                                        boolean z2 = bundle.getBoolean(k63.I, false) ? false : z;
                                        str3 = k63.J;
                                        if (bundle.containsKey(str3)) {
                                            i10 = bundle.getInt(str3);
                                        }
                                        int i14 = i10;
                                        String str12 = k63.K;
                                        float f6 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = k63.L;
                                        return new k63(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5, z2, i13, i14, f6, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = k63.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = k63.G;
                                float f52 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = k63.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i132 = i3;
                                if (bundle.getBoolean(k63.I, false)) {
                                }
                                str3 = k63.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i142 = i10;
                                String str122 = k63.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = k63.L;
                                return new k63(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f52, z2, i132, i142, f6, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = k63.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = k63.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = k63.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = k63.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = k63.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = k63.G;
                        float f522 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = k63.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1322 = i3;
                        if (bundle.getBoolean(k63.I, false)) {
                        }
                        str3 = k63.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1422 = i10;
                        String str1222 = k63.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = k63.L;
                        return new k63(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f522, z2, i1322, i1422, f6, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = k63.y;
                containsKey = bundle.containsKey(str42);
                int i102 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = k63.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = k63.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = k63.C;
                if (bundle.containsKey(str822)) {
                }
                str = k63.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = k63.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = k63.G;
                float f5222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = k63.H;
                if (bundle.containsKey(str2)) {
                }
                int i13222 = i3;
                if (bundle.getBoolean(k63.I, false)) {
                }
                str3 = k63.J;
                if (bundle.containsKey(str3)) {
                }
                int i14222 = i102;
                String str12222 = k63.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = k63.L;
                return new k63(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5222, z2, i13222, i14222, f6, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((k63) obj).r);
            case 3:
                long j = ((n63) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return fv5.u(Integer.valueOf(((rj2) obj).a));
            case 5:
                b0f b0fVar = (b0f) obj;
                b0fVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = b0f.e;
                gj9 gj9Var = b0fVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(gj9Var.d);
                yr4 listIterator = gj9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((a0f) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new jc3((irb) obj);
            case 7:
                v56 v56Var = (v56) obj;
                return v56Var.a + ": " + v56Var.b;
            case 8:
                ko5 ko5Var = (ko5) obj;
                ko5Var.d();
                return fv5.q(suh.b(ko5Var.c0.b, new h51(b2)));
            case 9:
                smb smbVar = (smb) obj;
                smbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i15 = smbVar.a;
                if (i15 != 0) {
                    bundle5.putInt(smb.d, i15);
                }
                int i16 = smbVar.b;
                if (i16 != 0) {
                    bundle5.putInt(smb.e, i16);
                }
                int i17 = smbVar.c;
                if (i17 != 0) {
                    bundle5.putInt(smb.f, i17);
                }
                return bundle5;
            case 10:
                t07 t07Var = (t07) obj;
                t07Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(t07.h, t07Var.a);
                String str15 = t07Var.b;
                if (str15 != null) {
                    bundle6.putString(t07.i, str15);
                }
                String str16 = t07Var.c;
                if (str16 != null) {
                    bundle6.putString(t07.j, str16);
                }
                int i18 = t07Var.d;
                if (i18 != 0) {
                    bundle6.putInt(t07.k, i18);
                }
                int i19 = t07Var.e;
                if (i19 != 0) {
                    bundle6.putInt(t07.l, i19);
                }
                String str17 = t07Var.f;
                if (str17 != null) {
                    bundle6.putString(t07.m, str17);
                }
                String str18 = t07Var.g;
                if (str18 != null) {
                    bundle6.putString(t07.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(t07.h);
                uri.getClass();
                String string3 = bundle7.getString(t07.i);
                String string4 = bundle7.getString(t07.j);
                int i20 = bundle7.getInt(t07.k, 0);
                int i21 = bundle7.getInt(t07.l, 0);
                String string5 = bundle7.getString(t07.m);
                String string6 = bundle7.getString(t07.n);
                s07 s07Var = new s07();
                s07Var.a = uri;
                s07Var.b = xn7.n(string3);
                s07Var.c = string4;
                s07Var.d = i20;
                s07Var.e = i21;
                s07Var.f = string5;
                s07Var.g = string6;
                return new t07(s07Var);
            case 12:
                String str19 = (String) obj;
                ol1 ol1Var = b87.g;
                ol1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (ol1Var.b(str19.charAt(length))) {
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
                int i22 = pv5.d;
                if (collection instanceof pv5) {
                    return (pv5) collection;
                }
                boolean z3 = collection instanceof pv5;
                int size2 = z3 ? ((ov5) ((mj9) ((pv5) collection)).o()).size() : 11;
                nv5 nv5Var = new nv5();
                nv5Var.b = false;
                p08 p08Var = new p08();
                p08Var.d(size2);
                nv5Var.a = p08Var;
                if (z3) {
                    pv5 pv5Var = (pv5) collection;
                    p08 p08Var2 = pv5Var instanceof mj9 ? ((mj9) pv5Var).e : null;
                    if (p08Var2 != null) {
                        p08Var.a(Math.max(p08Var.c, p08Var2.c));
                        if (p08Var2.c != 0) {
                            i4 = -1;
                            while (i4 >= 0) {
                                wyh.j(i4, p08Var2.c);
                                Object obj3 = p08Var2.a[i4];
                                wyh.j(i4, p08Var2.c);
                                nv5Var.c(p08Var2.b[i4], obj3);
                                i4++;
                                if (i4 >= p08Var2.c) {
                                }
                            }
                        }
                        i4 = -1;
                    } else {
                        rv5 p = pv5Var.p();
                        p08 p08Var3 = nv5Var.a;
                        p08Var3.a(Math.max(p08Var3.c, p.size()));
                        for (o08 o08Var : pv5Var.p()) {
                            nv5Var.c(o08Var.a(), o08Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        nv5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(nv5Var.a);
                if (nv5Var.a.c == 0) {
                    return mj9.n;
                }
                nv5Var.b = true;
                return new mj9(nv5Var.a);
            case 14:
                return Long.valueOf(((n63) obj).b);
            case 15:
                return Long.valueOf(((n63) obj).c);
            case 16:
                return fv5.q(suh.b(((m17) obj).s().b, new h51(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                et4 et4Var = et4.Z;
                dt4 dt4Var = new dt4();
                if (bundle8 != null) {
                    ClassLoader classLoader = w41.class.getClassLoader();
                    String str20 = lbf.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(et4.a0);
                String str21 = et4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                dt4Var.a = string7;
                String string8 = bundle8.getString(et4.b0);
                String str22 = et4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                dt4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(et4.F0);
                if (parcelableArrayList2 == null) {
                    yr4 yr4Var = fv5.b;
                    g = gj9.e;
                } else {
                    dv5 p2 = fv5.p();
                    for (int i23 = 0; i23 < parcelableArrayList2.size(); i23++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i23);
                        bundle9.getClass();
                        String string9 = bundle9.getString(v56.c);
                        String string10 = bundle9.getString(v56.d);
                        string10.getClass();
                        p2.c(new v56(string9, string10));
                    }
                    g = p2.g();
                }
                dt4Var.c = fv5.q(g);
                String string11 = bundle8.getString(et4.c0);
                String str23 = et4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                dt4Var.d = string11;
                dt4Var.e = bundle8.getInt(et4.d0, et4Var.e);
                dt4Var.f = bundle8.getInt(et4.e0, et4Var.f);
                dt4Var.g = bundle8.getFloat(et4.O0, et4Var.g);
                dt4Var.h = bundle8.getInt(et4.G0, et4Var.h);
                dt4Var.i = bundle8.getInt(et4.f0, et4Var.i);
                dt4Var.j = bundle8.getInt(et4.g0, et4Var.j);
                String string12 = bundle8.getString(et4.h0);
                String str24 = et4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                dt4Var.k = string12;
                String string13 = bundle8.getString(et4.K0);
                String str25 = et4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                dt4Var.m = string13;
                String string14 = bundle8.getString(et4.i0);
                String str26 = et4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                dt4Var.r = xn7.n(string14);
                String string15 = bundle8.getString(et4.j0);
                String str27 = et4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                dt4Var.s = xn7.n(string15);
                dt4Var.t = bundle8.getInt(et4.k0, et4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(et4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f7 = bundle8.getFloat(et4.q0, et4Var.F);
                        if (f7 <= 0.0f) {
                            f7 = -1.0f;
                        }
                        dt4Var.v = arrayList2;
                        dt4Var.w = (xu3) bundle8.getParcelable(et4.m0);
                        dt4Var.x = bundle8.getLong(et4.n0, et4Var.y);
                        dt4Var.z = bundle8.getInt(et4.o0, et4Var.A);
                        dt4Var.A = bundle8.getInt(et4.p0, et4Var.B);
                        dt4Var.B = bundle8.getInt(et4.N0, et4Var.C);
                        dt4Var.C = bundle8.getInt(et4.I0, et4Var.D);
                        dt4Var.D = bundle8.getInt(et4.J0, et4Var.E);
                        dt4Var.a(f7);
                        dt4Var.F = bundle8.getInt(et4.r0, et4Var.G);
                        dt4Var.G = bundle8.getBoolean(et4.M0, et4Var.H);
                        dt4Var.H = bundle8.getFloat(et4.s0, et4Var.I);
                        dt4Var.I = bundle8.getByteArray(et4.t0);
                        dt4Var.J = bundle8.getInt(et4.u0, et4Var.K);
                        dt4Var.L = bundle8.getInt(et4.H0, et4Var.M);
                        Bundle bundle10 = bundle8.getBundle(et4.v0);
                        if (bundle10 != null) {
                            dt4Var.K = new xn2(bundle10.getInt(xn2.j, -1), bundle10.getInt(xn2.k, -1), bundle10.getInt(xn2.l, -1), bundle10.getByteArray(xn2.m), bundle10.getInt(xn2.n, -1), bundle10.getInt(xn2.o, -1));
                        }
                        dt4Var.M = bundle8.getInt(et4.w0, et4Var.N);
                        dt4Var.N = bundle8.getInt(et4.L0, et4Var.O);
                        dt4Var.O = bundle8.getInt(et4.x0, et4Var.P);
                        dt4Var.P = bundle8.getInt(et4.y0, et4Var.Q);
                        dt4Var.Q = bundle8.getInt(et4.z0, et4Var.R);
                        dt4Var.R = bundle8.getInt(et4.A0, et4Var.S);
                        dt4Var.S = bundle8.getInt(et4.B0, et4Var.T);
                        dt4Var.U = bundle8.getInt(et4.D0, et4Var.V);
                        dt4Var.V = bundle8.getInt(et4.E0, et4Var.W);
                        dt4Var.W = bundle8.getInt(et4.C0, et4Var.X);
                        return new et4(dt4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((a0f) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(g0f.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(a0f.f);
                if (parcelableArrayList3 == null) {
                    yr4 yr4Var2 = fv5.b;
                    b = gj9.e;
                } else {
                    b = w41.b(new h51((byte) 17), parcelableArrayList3);
                }
                a0f a0fVar = new a0f(bundle12.getString(a0f.g, ""), (et4[]) b.toArray(new et4[0]));
                int[] intArray = bundle11.getIntArray(g0f.d);
                intArray.getClass();
                return new g0f(a0fVar, xsh.a(intArray));
            default:
                k0f k0fVar = (k0f) obj;
                k0fVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(k0f.f, k0fVar.b.c());
                bundle13.putIntArray(k0f.g, k0fVar.d);
                bundle13.putBooleanArray(k0f.h, k0fVar.e);
                bundle13.putBoolean(k0f.i, k0fVar.c);
                return bundle13;
        }
    }
}
