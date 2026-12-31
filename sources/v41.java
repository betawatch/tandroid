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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class v41 implements ru4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ v41(byte b) {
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
    @Override // ru4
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
        wd9 g;
        wd9 b;
        byte b2 = 18;
        boolean z = true;
        switch (this.a) {
            case 0:
                return ((w94) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(v43.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(v43.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = parcelableArrayList.get(i5);
                            i5++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i6 = bundle2.getInt(w53.a);
                            int i7 = bundle2.getInt(w53.b);
                            int i8 = bundle2.getInt(w53.c);
                            int i9 = bundle2.getInt(w53.d, -1);
                            Bundle bundle3 = bundle2.getBundle(w53.e);
                            if (i9 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(vv9.c);
                                string.getClass();
                                charSequence2.setSpan(new vv9(string, bundle3.getInt(vv9.d)), i6, i7, i8);
                            } else if (i9 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new fse(bundle3.getInt(fse.d), bundle3.getInt(fse.e), bundle3.getInt(fse.f)), i6, i7, i8);
                            } else if (i9 == 3) {
                                charSequence2.setSpan(new ll5(), i6, i7, i8);
                            } else if (i9 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(dxf.b);
                                string2.getClass();
                                charSequence2.setSpan(new dxf(string2), i6, i7, i8);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(v43.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(v43.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(v43.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(v43.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = v43.y;
                        containsKey = bundle.containsKey(str4);
                        int i10 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = v43.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = v43.A;
                                int i11 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = v43.B;
                                float f3 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = v43.C;
                                int i12 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = v43.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = v43.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = v43.F;
                                        float f4 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = v43.G;
                                        float f5 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = v43.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            z = false;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i13 = i3;
                                        boolean z2 = bundle.getBoolean(v43.I, false) ? false : z;
                                        str3 = v43.J;
                                        if (bundle.containsKey(str3)) {
                                            i10 = bundle.getInt(str3);
                                        }
                                        int i14 = i10;
                                        String str12 = v43.K;
                                        float f6 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = v43.L;
                                        return new v43(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5, z2, i13, i14, f6, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = v43.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = v43.G;
                                float f52 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = v43.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i132 = i3;
                                if (bundle.getBoolean(v43.I, false)) {
                                }
                                str3 = v43.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i142 = i10;
                                String str122 = v43.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = v43.L;
                                return new v43(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f52, z2, i132, i142, f6, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = v43.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = v43.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = v43.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = v43.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = v43.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = v43.G;
                        float f522 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = v43.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1322 = i3;
                        if (bundle.getBoolean(v43.I, false)) {
                        }
                        str3 = v43.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1422 = i10;
                        String str1222 = v43.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = v43.L;
                        return new v43(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f522, z2, i1322, i1422, f6, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = v43.y;
                containsKey = bundle.containsKey(str42);
                int i102 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = v43.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = v43.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = v43.C;
                if (bundle.containsKey(str822)) {
                }
                str = v43.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = v43.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = v43.G;
                float f5222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = v43.H;
                if (bundle.containsKey(str2)) {
                }
                int i13222 = i3;
                if (bundle.getBoolean(v43.I, false)) {
                }
                str3 = v43.J;
                if (bundle.containsKey(str3)) {
                }
                int i14222 = i102;
                String str12222 = v43.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = v43.L;
                return new v43(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5222, z2, i13222, i14222, f6, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((v43) obj).r);
            case 3:
                long j = ((y43) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return vr5.u(Integer.valueOf(((fi2) obj).a));
            case 5:
                j8f j8fVar = (j8f) obj;
                j8fVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = j8f.e;
                wd9 wd9Var = j8fVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(wd9Var.d);
                mp4 listIterator = wd9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((i8f) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new ua3((xjb) obj);
            case 7:
                k26 k26Var = (k26) obj;
                return k26Var.a + ": " + k26Var.b;
            case 8:
                gl5 gl5Var = (gl5) obj;
                gl5Var.c();
                return vr5.q(w2i.b(gl5Var.c0.b, new v41(b2)));
            case 9:
                jfb jfbVar = (jfb) obj;
                jfbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i15 = jfbVar.a;
                if (i15 != 0) {
                    bundle5.putInt(jfb.d, i15);
                }
                int i16 = jfbVar.b;
                if (i16 != 0) {
                    bundle5.putInt(jfb.e, i16);
                }
                int i17 = jfbVar.c;
                if (i17 != 0) {
                    bundle5.putInt(jfb.f, i17);
                }
                return bundle5;
            case 10:
                vw6 vw6Var = (vw6) obj;
                vw6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(vw6.h, vw6Var.a);
                String str15 = vw6Var.b;
                if (str15 != null) {
                    bundle6.putString(vw6.i, str15);
                }
                String str16 = vw6Var.c;
                if (str16 != null) {
                    bundle6.putString(vw6.j, str16);
                }
                int i18 = vw6Var.d;
                if (i18 != 0) {
                    bundle6.putInt(vw6.k, i18);
                }
                int i19 = vw6Var.e;
                if (i19 != 0) {
                    bundle6.putInt(vw6.l, i19);
                }
                String str17 = vw6Var.f;
                if (str17 != null) {
                    bundle6.putString(vw6.m, str17);
                }
                String str18 = vw6Var.g;
                if (str18 != null) {
                    bundle6.putString(vw6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(vw6.h);
                uri.getClass();
                String string3 = bundle7.getString(vw6.i);
                String string4 = bundle7.getString(vw6.j);
                int i20 = bundle7.getInt(vw6.k, 0);
                int i21 = bundle7.getInt(vw6.l, 0);
                String string5 = bundle7.getString(vw6.m);
                String string6 = bundle7.getString(vw6.n);
                lc2 lc2Var = new lc2();
                lc2Var.d = uri;
                lc2Var.a = rj7.n(string3);
                lc2Var.e = string4;
                lc2Var.b = i20;
                lc2Var.c = i21;
                lc2Var.f = string5;
                lc2Var.g = string6;
                return new vw6(lc2Var);
            case 12:
                String str19 = (String) obj;
                vk1 vk1Var = e47.g;
                vk1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (vk1Var.b(str19.charAt(length))) {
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
                int i22 = fs5.d;
                if (collection instanceof fs5) {
                    return (fs5) collection;
                }
                boolean z3 = collection instanceof fs5;
                int size2 = z3 ? ((es5) ((ce9) ((fs5) collection)).o()).size() : 11;
                ds5 ds5Var = new ds5();
                ds5Var.b = false;
                iw7 iw7Var = new iw7();
                iw7Var.d(size2);
                ds5Var.a = iw7Var;
                if (z3) {
                    fs5 fs5Var = (fs5) collection;
                    iw7 iw7Var2 = fs5Var instanceof ce9 ? ((ce9) fs5Var).e : null;
                    if (iw7Var2 != null) {
                        iw7Var.a(Math.max(iw7Var.c, iw7Var2.c));
                        if (iw7Var2.c != 0) {
                            i4 = -1;
                            while (i4 >= 0) {
                                a7i.j(i4, iw7Var2.c);
                                Object obj3 = iw7Var2.a[i4];
                                a7i.j(i4, iw7Var2.c);
                                ds5Var.c(iw7Var2.b[i4], obj3);
                                i4++;
                                if (i4 >= iw7Var2.c) {
                                }
                            }
                        }
                        i4 = -1;
                    } else {
                        hs5 p = fs5Var.p();
                        iw7 iw7Var3 = ds5Var.a;
                        iw7Var3.a(Math.max(iw7Var3.c, p.size()));
                        for (hw7 hw7Var : fs5Var.p()) {
                            ds5Var.c(hw7Var.a(), hw7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        ds5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(ds5Var.a);
                if (ds5Var.a.c == 0) {
                    return ce9.n;
                }
                ds5Var.b = true;
                return new ce9(ds5Var.a);
            case 14:
                return Long.valueOf(((y43) obj).b);
            case 15:
                return Long.valueOf(((y43) obj).c);
            case 16:
                return vr5.q(w2i.b(((px6) obj).s().b, new v41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                qq4 qq4Var = qq4.Z;
                pq4 pq4Var = new pq4();
                if (bundle8 != null) {
                    ClassLoader classLoader = k41.class.getClassLoader();
                    String str20 = pjf.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(qq4.a0);
                String str21 = qq4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                pq4Var.a = string7;
                String string8 = bundle8.getString(qq4.b0);
                String str22 = qq4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                pq4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(qq4.F0);
                if (parcelableArrayList2 == null) {
                    mp4 mp4Var = vr5.b;
                    g = wd9.e;
                } else {
                    tr5 p2 = vr5.p();
                    for (int i23 = 0; i23 < parcelableArrayList2.size(); i23++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i23);
                        bundle9.getClass();
                        String string9 = bundle9.getString(k26.c);
                        String string10 = bundle9.getString(k26.d);
                        string10.getClass();
                        p2.c(new k26(string9, string10));
                    }
                    g = p2.g();
                }
                pq4Var.c = vr5.q(g);
                String string11 = bundle8.getString(qq4.c0);
                String str23 = qq4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                pq4Var.d = string11;
                pq4Var.e = bundle8.getInt(qq4.d0, qq4Var.e);
                pq4Var.f = bundle8.getInt(qq4.e0, qq4Var.f);
                pq4Var.g = bundle8.getFloat(qq4.O0, qq4Var.g);
                pq4Var.h = bundle8.getInt(qq4.G0, qq4Var.h);
                pq4Var.i = bundle8.getInt(qq4.f0, qq4Var.i);
                pq4Var.j = bundle8.getInt(qq4.g0, qq4Var.j);
                String string12 = bundle8.getString(qq4.h0);
                String str24 = qq4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                pq4Var.k = string12;
                String string13 = bundle8.getString(qq4.K0);
                String str25 = qq4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                pq4Var.m = string13;
                String string14 = bundle8.getString(qq4.i0);
                String str26 = qq4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                pq4Var.r = rj7.n(string14);
                String string15 = bundle8.getString(qq4.j0);
                String str27 = qq4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                pq4Var.s = rj7.n(string15);
                pq4Var.t = bundle8.getInt(qq4.k0, qq4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(qq4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f7 = bundle8.getFloat(qq4.q0, qq4Var.F);
                        if (f7 <= 0.0f) {
                            f7 = -1.0f;
                        }
                        pq4Var.v = arrayList2;
                        pq4Var.w = (ht3) bundle8.getParcelable(qq4.m0);
                        pq4Var.x = bundle8.getLong(qq4.n0, qq4Var.y);
                        pq4Var.z = bundle8.getInt(qq4.o0, qq4Var.A);
                        pq4Var.A = bundle8.getInt(qq4.p0, qq4Var.B);
                        pq4Var.B = bundle8.getInt(qq4.N0, qq4Var.C);
                        pq4Var.C = bundle8.getInt(qq4.I0, qq4Var.D);
                        pq4Var.D = bundle8.getInt(qq4.J0, qq4Var.E);
                        pq4Var.a(f7);
                        pq4Var.F = bundle8.getInt(qq4.r0, qq4Var.G);
                        pq4Var.G = bundle8.getBoolean(qq4.M0, qq4Var.H);
                        pq4Var.H = bundle8.getFloat(qq4.s0, qq4Var.I);
                        pq4Var.I = bundle8.getByteArray(qq4.t0);
                        pq4Var.J = bundle8.getInt(qq4.u0, qq4Var.K);
                        pq4Var.L = bundle8.getInt(qq4.H0, qq4Var.M);
                        Bundle bundle10 = bundle8.getBundle(qq4.v0);
                        if (bundle10 != null) {
                            pq4Var.K = new jm2(bundle10.getInt(jm2.j, -1), bundle10.getInt(jm2.k, -1), bundle10.getInt(jm2.l, -1), bundle10.getByteArray(jm2.m), bundle10.getInt(jm2.n, -1), bundle10.getInt(jm2.o, -1));
                        }
                        pq4Var.M = bundle8.getInt(qq4.w0, qq4Var.N);
                        pq4Var.N = bundle8.getInt(qq4.L0, qq4Var.O);
                        pq4Var.O = bundle8.getInt(qq4.x0, qq4Var.P);
                        pq4Var.P = bundle8.getInt(qq4.y0, qq4Var.Q);
                        pq4Var.Q = bundle8.getInt(qq4.z0, qq4Var.R);
                        pq4Var.R = bundle8.getInt(qq4.A0, qq4Var.S);
                        pq4Var.S = bundle8.getInt(qq4.B0, qq4Var.T);
                        pq4Var.U = bundle8.getInt(qq4.D0, qq4Var.V);
                        pq4Var.V = bundle8.getInt(qq4.E0, qq4Var.W);
                        pq4Var.W = bundle8.getInt(qq4.C0, qq4Var.X);
                        return new qq4(pq4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((i8f) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(o8f.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(i8f.f);
                if (parcelableArrayList3 == null) {
                    mp4 mp4Var2 = vr5.b;
                    b = wd9.e;
                } else {
                    b = k41.b(new v41((byte) 17), parcelableArrayList3);
                }
                i8f i8fVar = new i8f(bundle12.getString(i8f.g, ""), (qq4[]) b.toArray(new qq4[0]));
                int[] intArray = bundle11.getIntArray(o8f.d);
                intArray.getClass();
                return new o8f(i8fVar, h1i.a(intArray));
            default:
                s8f s8fVar = (s8f) obj;
                s8fVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(s8f.f, s8fVar.b.c());
                bundle13.putIntArray(s8f.g, s8fVar.d);
                bundle13.putBooleanArray(s8f.h, s8fVar.e);
                bundle13.putBoolean(s8f.i, s8fVar.c);
                return bundle13;
        }
    }
}
