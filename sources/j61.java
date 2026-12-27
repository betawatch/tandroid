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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class j61 implements g15 {
    public final /* synthetic */ byte a;

    public /* synthetic */ j61(byte b) {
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
    @Override // g15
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
        tq9 g;
        tq9 b;
        byte b2 = 18;
        boolean z = true;
        switch (this.a) {
            case 0:
                return ((mf4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(f93.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(f93.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = parcelableArrayList.get(i5);
                            i5++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i6 = bundle2.getInt(ha3.a);
                            int i7 = bundle2.getInt(ha3.b);
                            int i8 = bundle2.getInt(ha3.c);
                            int i9 = bundle2.getInt(ha3.d, -1);
                            Bundle bundle3 = bundle2.getBundle(ha3.e);
                            if (i9 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(p9a.c);
                                string.getClass();
                                charSequence2.setSpan(new p9a(string, bundle3.getInt(p9a.d)), i6, i7, i8);
                            } else if (i9 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new vod(bundle3.getInt(vod.d), bundle3.getInt(vod.e), bundle3.getInt(vod.f)), i6, i7, i8);
                            } else if (i9 == 3) {
                                charSequence2.setSpan(new cu5(), i6, i7, i8);
                            } else if (i9 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(tue.b);
                                string2.getClass();
                                charSequence2.setSpan(new tue(string2), i6, i7, i8);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(f93.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(f93.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(f93.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(f93.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = f93.y;
                        containsKey = bundle.containsKey(str4);
                        int i10 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = f93.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = f93.A;
                                int i11 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = f93.B;
                                float f3 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = f93.C;
                                int i12 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = f93.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = f93.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = f93.F;
                                        float f4 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = f93.G;
                                        float f5 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = f93.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            z = false;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i13 = i3;
                                        boolean z2 = bundle.getBoolean(f93.I, false) ? false : z;
                                        str3 = f93.J;
                                        if (bundle.containsKey(str3)) {
                                            i10 = bundle.getInt(str3);
                                        }
                                        int i14 = i10;
                                        String str12 = f93.K;
                                        float f6 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = f93.L;
                                        return new f93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5, z2, i13, i14, f6, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = f93.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = f93.G;
                                float f52 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = f93.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i132 = i3;
                                if (bundle.getBoolean(f93.I, false)) {
                                }
                                str3 = f93.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i142 = i10;
                                String str122 = f93.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = f93.L;
                                return new f93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f52, z2, i132, i142, f6, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = f93.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = f93.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = f93.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = f93.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = f93.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = f93.G;
                        float f522 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = f93.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1322 = i3;
                        if (bundle.getBoolean(f93.I, false)) {
                        }
                        str3 = f93.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1422 = i10;
                        String str1222 = f93.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = f93.L;
                        return new f93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f522, z2, i1322, i1422, f6, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = f93.y;
                containsKey = bundle.containsKey(str42);
                int i102 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = f93.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = f93.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = f93.C;
                if (bundle.containsKey(str822)) {
                }
                str = f93.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = f93.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = f93.G;
                float f5222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = f93.H;
                if (bundle.containsKey(str2)) {
                }
                int i13222 = i3;
                if (bundle.getBoolean(f93.I, false)) {
                }
                str3 = f93.J;
                if (bundle.containsKey(str3)) {
                }
                int i14222 = i102;
                String str12222 = f93.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = f93.L;
                return new f93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5222, z2, i13222, i14222, f6, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((f93) obj).r);
            case 3:
                long j = ((i93) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return t06.u(Integer.valueOf(((em2) obj).a));
            case 5:
                w5e w5eVar = (w5e) obj;
                w5eVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = w5e.e;
                tq9 tq9Var = w5eVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(tq9Var.d);
                vv4 listIterator = tq9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((v5e) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new ff3((y0c) obj);
            case 7:
                sb6 sb6Var = (sb6) obj;
                return sb6Var.a + ": " + sb6Var.b;
            case 8:
                xt5 xt5Var = (xt5) obj;
                xt5Var.b();
                return t06.q(j0h.b(xt5Var.c0.b, new j61(b2)));
            case 9:
                lwb lwbVar = (lwb) obj;
                lwbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i15 = lwbVar.a;
                if (i15 != 0) {
                    bundle5.putInt(lwb.d, i15);
                }
                int i16 = lwbVar.b;
                if (i16 != 0) {
                    bundle5.putInt(lwb.e, i16);
                }
                int i17 = lwbVar.c;
                if (i17 != 0) {
                    bundle5.putInt(lwb.f, i17);
                }
                return bundle5;
            case 10:
                k67 k67Var = (k67) obj;
                k67Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(k67.h, k67Var.a);
                String str15 = k67Var.b;
                if (str15 != null) {
                    bundle6.putString(k67.i, str15);
                }
                String str16 = k67Var.c;
                if (str16 != null) {
                    bundle6.putString(k67.j, str16);
                }
                int i18 = k67Var.d;
                if (i18 != 0) {
                    bundle6.putInt(k67.k, i18);
                }
                int i19 = k67Var.e;
                if (i19 != 0) {
                    bundle6.putInt(k67.l, i19);
                }
                String str17 = k67Var.f;
                if (str17 != null) {
                    bundle6.putString(k67.m, str17);
                }
                String str18 = k67Var.g;
                if (str18 != null) {
                    bundle6.putString(k67.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(k67.h);
                uri.getClass();
                String string3 = bundle7.getString(k67.i);
                String string4 = bundle7.getString(k67.j);
                int i20 = bundle7.getInt(k67.k, 0);
                int i21 = bundle7.getInt(k67.l, 0);
                String string5 = bundle7.getString(k67.m);
                String string6 = bundle7.getString(k67.n);
                j67 j67Var = new j67();
                j67Var.a = uri;
                j67Var.b = vt7.n(string3);
                j67Var.c = string4;
                j67Var.d = i20;
                j67Var.e = i21;
                j67Var.f = string5;
                j67Var.g = string6;
                return new k67(j67Var);
            case 12:
                String str19 = (String) obj;
                ym1 ym1Var = rd7.g;
                ym1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (ym1Var.b(str19.charAt(length))) {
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
                int i22 = d16.d;
                if (collection instanceof d16) {
                    return (d16) collection;
                }
                boolean z3 = collection instanceof d16;
                int size2 = z3 ? ((c16) ((zq9) ((d16) collection)).o()).size() : 11;
                b16 b16Var = new b16();
                b16Var.b = false;
                q68 q68Var = new q68();
                q68Var.d(size2);
                b16Var.a = q68Var;
                if (z3) {
                    d16 d16Var = (d16) collection;
                    q68 q68Var2 = d16Var instanceof zq9 ? ((zq9) d16Var).e : null;
                    if (q68Var2 != null) {
                        q68Var.a(Math.max(q68Var.c, q68Var2.c));
                        if (q68Var2.c != 0) {
                            i4 = -1;
                            while (i4 >= 0) {
                                i4h.j(i4, q68Var2.c);
                                Object obj3 = q68Var2.a[i4];
                                i4h.j(i4, q68Var2.c);
                                b16Var.c(q68Var2.b[i4], obj3);
                                i4++;
                                if (i4 >= q68Var2.c) {
                                }
                            }
                        }
                        i4 = -1;
                    } else {
                        f16 p = d16Var.p();
                        q68 q68Var3 = b16Var.a;
                        q68Var3.a(Math.max(q68Var3.c, p.size()));
                        for (p68 p68Var : d16Var.p()) {
                            b16Var.c(p68Var.a(), p68Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        b16Var.a(it.next());
                    }
                }
                Objects.requireNonNull(b16Var.a);
                if (b16Var.a.c == 0) {
                    return zq9.n;
                }
                b16Var.b = true;
                return new zq9(b16Var.a);
            case 14:
                return Long.valueOf(((i93) obj).b);
            case 15:
                return Long.valueOf(((i93) obj).c);
            case 16:
                return t06.q(j0h.b(((c77) obj).r().b, new j61(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                cx4 cx4Var = cx4.Z;
                bx4 bx4Var = new bx4();
                if (bundle8 != null) {
                    ClassLoader classLoader = y51.class.getClassLoader();
                    String str20 = ghe.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(cx4.a0);
                String str21 = cx4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                bx4Var.a = string7;
                String string8 = bundle8.getString(cx4.b0);
                String str22 = cx4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                bx4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(cx4.F0);
                if (parcelableArrayList2 == null) {
                    vv4 vv4Var = t06.b;
                    g = tq9.e;
                } else {
                    r06 p2 = t06.p();
                    for (int i23 = 0; i23 < parcelableArrayList2.size(); i23++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i23);
                        bundle9.getClass();
                        String string9 = bundle9.getString(sb6.c);
                        String string10 = bundle9.getString(sb6.d);
                        string10.getClass();
                        p2.c(new sb6(string9, string10));
                    }
                    g = p2.g();
                }
                bx4Var.c = t06.q(g);
                String string11 = bundle8.getString(cx4.c0);
                String str23 = cx4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                bx4Var.d = string11;
                bx4Var.e = bundle8.getInt(cx4.d0, cx4Var.e);
                bx4Var.f = bundle8.getInt(cx4.e0, cx4Var.f);
                bx4Var.g = bundle8.getFloat(cx4.O0, cx4Var.g);
                bx4Var.h = bundle8.getInt(cx4.G0, cx4Var.h);
                bx4Var.i = bundle8.getInt(cx4.f0, cx4Var.i);
                bx4Var.j = bundle8.getInt(cx4.g0, cx4Var.j);
                String string12 = bundle8.getString(cx4.h0);
                String str24 = cx4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                bx4Var.k = string12;
                String string13 = bundle8.getString(cx4.K0);
                String str25 = cx4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                bx4Var.m = string13;
                String string14 = bundle8.getString(cx4.i0);
                String str26 = cx4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                bx4Var.r = vt7.n(string14);
                String string15 = bundle8.getString(cx4.j0);
                String str27 = cx4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                bx4Var.s = vt7.n(string15);
                bx4Var.t = bundle8.getInt(cx4.k0, cx4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(cx4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f7 = bundle8.getFloat(cx4.q0, cx4Var.F);
                        if (f7 <= 0.0f) {
                            f7 = -1.0f;
                        }
                        bx4Var.v = arrayList2;
                        bx4Var.w = (xx3) bundle8.getParcelable(cx4.m0);
                        bx4Var.x = bundle8.getLong(cx4.n0, cx4Var.y);
                        bx4Var.z = bundle8.getInt(cx4.o0, cx4Var.A);
                        bx4Var.A = bundle8.getInt(cx4.p0, cx4Var.B);
                        bx4Var.B = bundle8.getInt(cx4.N0, cx4Var.C);
                        bx4Var.C = bundle8.getInt(cx4.I0, cx4Var.D);
                        bx4Var.D = bundle8.getInt(cx4.J0, cx4Var.E);
                        bx4Var.a(f7);
                        bx4Var.F = bundle8.getInt(cx4.r0, cx4Var.G);
                        bx4Var.G = bundle8.getBoolean(cx4.M0, cx4Var.H);
                        bx4Var.H = bundle8.getFloat(cx4.s0, cx4Var.I);
                        bx4Var.I = bundle8.getByteArray(cx4.t0);
                        bx4Var.J = bundle8.getInt(cx4.u0, cx4Var.K);
                        bx4Var.L = bundle8.getInt(cx4.H0, cx4Var.M);
                        Bundle bundle10 = bundle8.getBundle(cx4.v0);
                        if (bundle10 != null) {
                            bx4Var.K = new lq2(bundle10.getInt(lq2.j, -1), bundle10.getInt(lq2.k, -1), bundle10.getInt(lq2.l, -1), bundle10.getByteArray(lq2.m), bundle10.getInt(lq2.n, -1), bundle10.getInt(lq2.o, -1));
                        }
                        bx4Var.M = bundle8.getInt(cx4.w0, cx4Var.N);
                        bx4Var.N = bundle8.getInt(cx4.L0, cx4Var.O);
                        bx4Var.O = bundle8.getInt(cx4.x0, cx4Var.P);
                        bx4Var.P = bundle8.getInt(cx4.y0, cx4Var.Q);
                        bx4Var.Q = bundle8.getInt(cx4.z0, cx4Var.R);
                        bx4Var.R = bundle8.getInt(cx4.A0, cx4Var.S);
                        bx4Var.S = bundle8.getInt(cx4.B0, cx4Var.T);
                        bx4Var.U = bundle8.getInt(cx4.D0, cx4Var.V);
                        bx4Var.V = bundle8.getInt(cx4.E0, cx4Var.W);
                        bx4Var.W = bundle8.getInt(cx4.C0, cx4Var.X);
                        return new cx4(bx4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((v5e) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(b6e.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(v5e.f);
                if (parcelableArrayList3 == null) {
                    vv4 vv4Var2 = t06.b;
                    b = tq9.e;
                } else {
                    b = y51.b(new j61((byte) 17), parcelableArrayList3);
                }
                v5e v5eVar = new v5e(bundle12.getString(v5e.g, ""), (cx4[]) b.toArray(new cx4[0]));
                int[] intArray = bundle11.getIntArray(b6e.d);
                intArray.getClass();
                return new b6e(v5eVar, wxg.a(intArray));
            default:
                f6e f6eVar = (f6e) obj;
                f6eVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(f6e.f, f6eVar.b.c());
                bundle13.putIntArray(f6e.g, f6eVar.d);
                bundle13.putBooleanArray(f6e.h, f6eVar.e);
                bundle13.putBoolean(f6e.i, f6eVar.c);
                return bundle13;
        }
    }
}
