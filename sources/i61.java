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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class i61 implements f15 {
    public final /* synthetic */ byte a;

    public /* synthetic */ i61(byte b) {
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
    @Override // f15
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
        up9 g;
        up9 b;
        byte b2 = 18;
        boolean z = true;
        switch (this.a) {
            case 0:
                return ((lf4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(e93.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(e93.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = parcelableArrayList.get(i5);
                            i5++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i6 = bundle2.getInt(ga3.a);
                            int i7 = bundle2.getInt(ga3.b);
                            int i8 = bundle2.getInt(ga3.c);
                            int i9 = bundle2.getInt(ga3.d, -1);
                            Bundle bundle3 = bundle2.getBundle(ga3.e);
                            if (i9 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(q8a.c);
                                string.getClass();
                                charSequence2.setSpan(new q8a(string, bundle3.getInt(q8a.d)), i6, i7, i8);
                            } else if (i9 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new mnd(bundle3.getInt(mnd.d), bundle3.getInt(mnd.e), bundle3.getInt(mnd.f)), i6, i7, i8);
                            } else if (i9 == 3) {
                                charSequence2.setSpan(new au5(), i6, i7, i8);
                            } else if (i9 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(fte.b);
                                string2.getClass();
                                charSequence2.setSpan(new fte(string2), i6, i7, i8);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(e93.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(e93.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(e93.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(e93.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = e93.y;
                        containsKey = bundle.containsKey(str4);
                        int i10 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = e93.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = e93.A;
                                int i11 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = e93.B;
                                float f3 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = e93.C;
                                int i12 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = e93.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = e93.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = e93.F;
                                        float f4 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = e93.G;
                                        float f5 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = e93.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            z = false;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i13 = i3;
                                        boolean z2 = bundle.getBoolean(e93.I, false) ? false : z;
                                        str3 = e93.J;
                                        if (bundle.containsKey(str3)) {
                                            i10 = bundle.getInt(str3);
                                        }
                                        int i14 = i10;
                                        String str12 = e93.K;
                                        float f6 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = e93.L;
                                        return new e93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5, z2, i13, i14, f6, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = e93.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = e93.G;
                                float f52 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = e93.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i132 = i3;
                                if (bundle.getBoolean(e93.I, false)) {
                                }
                                str3 = e93.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i142 = i10;
                                String str122 = e93.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = e93.L;
                                return new e93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f52, z2, i132, i142, f6, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = e93.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = e93.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = e93.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = e93.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = e93.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = e93.G;
                        float f522 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = e93.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1322 = i3;
                        if (bundle.getBoolean(e93.I, false)) {
                        }
                        str3 = e93.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1422 = i10;
                        String str1222 = e93.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = e93.L;
                        return new e93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f522, z2, i1322, i1422, f6, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = e93.y;
                containsKey = bundle.containsKey(str42);
                int i102 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = e93.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = e93.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = e93.C;
                if (bundle.containsKey(str822)) {
                }
                str = e93.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = e93.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = e93.G;
                float f5222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = e93.H;
                if (bundle.containsKey(str2)) {
                }
                int i13222 = i3;
                if (bundle.getBoolean(e93.I, false)) {
                }
                str3 = e93.J;
                if (bundle.containsKey(str3)) {
                }
                int i14222 = i102;
                String str12222 = e93.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = e93.L;
                return new e93(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5222, z2, i13222, i14222, f6, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((e93) obj).r);
            case 3:
                long j = ((h93) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return r06.u(Integer.valueOf(((dm2) obj).a));
            case 5:
                j4e j4eVar = (j4e) obj;
                j4eVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = j4e.e;
                up9 up9Var = j4eVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(up9Var.d);
                uv4 listIterator = up9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((i4e) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new ef3((rzb) obj);
            case 7:
                qb6 qb6Var = (qb6) obj;
                return qb6Var.a + ": " + qb6Var.b;
            case 8:
                vt5 vt5Var = (vt5) obj;
                vt5Var.b();
                return r06.q(wyg.b(vt5Var.c0.b, new i61(b2)));
            case 9:
                nvb nvbVar = (nvb) obj;
                nvbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i15 = nvbVar.a;
                if (i15 != 0) {
                    bundle5.putInt(nvb.d, i15);
                }
                int i16 = nvbVar.b;
                if (i16 != 0) {
                    bundle5.putInt(nvb.e, i16);
                }
                int i17 = nvbVar.c;
                if (i17 != 0) {
                    bundle5.putInt(nvb.f, i17);
                }
                return bundle5;
            case 10:
                w57 w57Var = (w57) obj;
                w57Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(w57.h, w57Var.a);
                String str15 = w57Var.b;
                if (str15 != null) {
                    bundle6.putString(w57.i, str15);
                }
                String str16 = w57Var.c;
                if (str16 != null) {
                    bundle6.putString(w57.j, str16);
                }
                int i18 = w57Var.d;
                if (i18 != 0) {
                    bundle6.putInt(w57.k, i18);
                }
                int i19 = w57Var.e;
                if (i19 != 0) {
                    bundle6.putInt(w57.l, i19);
                }
                String str17 = w57Var.f;
                if (str17 != null) {
                    bundle6.putString(w57.m, str17);
                }
                String str18 = w57Var.g;
                if (str18 != null) {
                    bundle6.putString(w57.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(w57.h);
                uri.getClass();
                String string3 = bundle7.getString(w57.i);
                String string4 = bundle7.getString(w57.j);
                int i20 = bundle7.getInt(w57.k, 0);
                int i21 = bundle7.getInt(w57.l, 0);
                String string5 = bundle7.getString(w57.m);
                String string6 = bundle7.getString(w57.n);
                v57 v57Var = new v57();
                v57Var.a = uri;
                v57Var.b = ht7.n(string3);
                v57Var.c = string4;
                v57Var.d = i20;
                v57Var.e = i21;
                v57Var.f = string5;
                v57Var.g = string6;
                return new w57(v57Var);
            case 12:
                String str19 = (String) obj;
                xm1 xm1Var = dd7.g;
                xm1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (xm1Var.b(str19.charAt(length))) {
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
                int i22 = b16.d;
                if (collection instanceof b16) {
                    return (b16) collection;
                }
                boolean z3 = collection instanceof b16;
                int size2 = z3 ? ((a16) ((aq9) ((b16) collection)).o()).size() : 11;
                z06 z06Var = new z06();
                z06Var.b = false;
                c68 c68Var = new c68();
                c68Var.d(size2);
                z06Var.a = c68Var;
                if (z3) {
                    b16 b16Var = (b16) collection;
                    c68 c68Var2 = b16Var instanceof aq9 ? ((aq9) b16Var).e : null;
                    if (c68Var2 != null) {
                        c68Var.a(Math.max(c68Var.c, c68Var2.c));
                        if (c68Var2.c != 0) {
                            i4 = -1;
                            while (i4 >= 0) {
                                v2h.j(i4, c68Var2.c);
                                Object obj3 = c68Var2.a[i4];
                                v2h.j(i4, c68Var2.c);
                                z06Var.c(c68Var2.b[i4], obj3);
                                i4++;
                                if (i4 >= c68Var2.c) {
                                }
                            }
                        }
                        i4 = -1;
                    } else {
                        d16 p = b16Var.p();
                        c68 c68Var3 = z06Var.a;
                        c68Var3.a(Math.max(c68Var3.c, p.size()));
                        for (b68 b68Var : b16Var.p()) {
                            z06Var.c(b68Var.a(), b68Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        z06Var.a(it.next());
                    }
                }
                Objects.requireNonNull(z06Var.a);
                if (z06Var.a.c == 0) {
                    return aq9.n;
                }
                z06Var.b = true;
                return new aq9(z06Var.a);
            case 14:
                return Long.valueOf(((h93) obj).b);
            case 15:
                return Long.valueOf(((h93) obj).c);
            case 16:
                return r06.q(wyg.b(((o67) obj).r().b, new i61(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                bx4 bx4Var = bx4.Z;
                ax4 ax4Var = new ax4();
                if (bundle8 != null) {
                    ClassLoader classLoader = x51.class.getClassLoader();
                    String str20 = ufe.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(bx4.a0);
                String str21 = bx4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                ax4Var.a = string7;
                String string8 = bundle8.getString(bx4.b0);
                String str22 = bx4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                ax4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(bx4.F0);
                if (parcelableArrayList2 == null) {
                    uv4 uv4Var = r06.b;
                    g = up9.e;
                } else {
                    p06 p2 = r06.p();
                    for (int i23 = 0; i23 < parcelableArrayList2.size(); i23++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i23);
                        bundle9.getClass();
                        String string9 = bundle9.getString(qb6.c);
                        String string10 = bundle9.getString(qb6.d);
                        string10.getClass();
                        p2.c(new qb6(string9, string10));
                    }
                    g = p2.g();
                }
                ax4Var.c = r06.q(g);
                String string11 = bundle8.getString(bx4.c0);
                String str23 = bx4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                ax4Var.d = string11;
                ax4Var.e = bundle8.getInt(bx4.d0, bx4Var.e);
                ax4Var.f = bundle8.getInt(bx4.e0, bx4Var.f);
                ax4Var.g = bundle8.getFloat(bx4.O0, bx4Var.g);
                ax4Var.h = bundle8.getInt(bx4.G0, bx4Var.h);
                ax4Var.i = bundle8.getInt(bx4.f0, bx4Var.i);
                ax4Var.j = bundle8.getInt(bx4.g0, bx4Var.j);
                String string12 = bundle8.getString(bx4.h0);
                String str24 = bx4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                ax4Var.k = string12;
                String string13 = bundle8.getString(bx4.K0);
                String str25 = bx4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                ax4Var.m = string13;
                String string14 = bundle8.getString(bx4.i0);
                String str26 = bx4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                ax4Var.r = ht7.n(string14);
                String string15 = bundle8.getString(bx4.j0);
                String str27 = bx4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                ax4Var.s = ht7.n(string15);
                ax4Var.t = bundle8.getInt(bx4.k0, bx4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(bx4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f7 = bundle8.getFloat(bx4.q0, bx4Var.F);
                        if (f7 <= 0.0f) {
                            f7 = -1.0f;
                        }
                        ax4Var.v = arrayList2;
                        ax4Var.w = (wx3) bundle8.getParcelable(bx4.m0);
                        ax4Var.x = bundle8.getLong(bx4.n0, bx4Var.y);
                        ax4Var.z = bundle8.getInt(bx4.o0, bx4Var.A);
                        ax4Var.A = bundle8.getInt(bx4.p0, bx4Var.B);
                        ax4Var.B = bundle8.getInt(bx4.N0, bx4Var.C);
                        ax4Var.C = bundle8.getInt(bx4.I0, bx4Var.D);
                        ax4Var.D = bundle8.getInt(bx4.J0, bx4Var.E);
                        ax4Var.a(f7);
                        ax4Var.F = bundle8.getInt(bx4.r0, bx4Var.G);
                        ax4Var.G = bundle8.getBoolean(bx4.M0, bx4Var.H);
                        ax4Var.H = bundle8.getFloat(bx4.s0, bx4Var.I);
                        ax4Var.I = bundle8.getByteArray(bx4.t0);
                        ax4Var.J = bundle8.getInt(bx4.u0, bx4Var.K);
                        ax4Var.L = bundle8.getInt(bx4.H0, bx4Var.M);
                        Bundle bundle10 = bundle8.getBundle(bx4.v0);
                        if (bundle10 != null) {
                            ax4Var.K = new kq2(bundle10.getInt(kq2.j, -1), bundle10.getInt(kq2.k, -1), bundle10.getInt(kq2.l, -1), bundle10.getByteArray(kq2.m), bundle10.getInt(kq2.n, -1), bundle10.getInt(kq2.o, -1));
                        }
                        ax4Var.M = bundle8.getInt(bx4.w0, bx4Var.N);
                        ax4Var.N = bundle8.getInt(bx4.L0, bx4Var.O);
                        ax4Var.O = bundle8.getInt(bx4.x0, bx4Var.P);
                        ax4Var.P = bundle8.getInt(bx4.y0, bx4Var.Q);
                        ax4Var.Q = bundle8.getInt(bx4.z0, bx4Var.R);
                        ax4Var.R = bundle8.getInt(bx4.A0, bx4Var.S);
                        ax4Var.S = bundle8.getInt(bx4.B0, bx4Var.T);
                        ax4Var.U = bundle8.getInt(bx4.D0, bx4Var.V);
                        ax4Var.V = bundle8.getInt(bx4.E0, bx4Var.W);
                        ax4Var.W = bundle8.getInt(bx4.C0, bx4Var.X);
                        return new bx4(ax4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((i4e) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(o4e.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(i4e.f);
                if (parcelableArrayList3 == null) {
                    uv4 uv4Var2 = r06.b;
                    b = up9.e;
                } else {
                    b = x51.b(new i61((byte) 17), parcelableArrayList3);
                }
                i4e i4eVar = new i4e(bundle12.getString(i4e.g, ""), (bx4[]) b.toArray(new bx4[0]));
                int[] intArray = bundle11.getIntArray(o4e.d);
                intArray.getClass();
                return new o4e(i4eVar, lwg.a(intArray));
            default:
                t4e t4eVar = (t4e) obj;
                t4eVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(t4e.f, t4eVar.b.c());
                bundle13.putIntArray(t4e.g, t4eVar.d);
                bundle13.putBooleanArray(t4e.h, t4eVar.e);
                bundle13.putBoolean(t4e.i, t4eVar.c);
                return bundle13;
        }
    }
}
