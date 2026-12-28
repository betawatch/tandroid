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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class g51 implements gx4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ g51(byte b) {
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
    @Override // gx4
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
        oh9 g;
        oh9 b;
        byte b2 = 18;
        boolean z = true;
        switch (this.a) {
            case 0:
                return ((wb4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(j63.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(j63.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj2 = parcelableArrayList.get(i5);
                            i5++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i6 = bundle2.getInt(l73.a);
                            int i7 = bundle2.getInt(l73.b);
                            int i8 = bundle2.getInt(l73.c);
                            int i9 = bundle2.getInt(l73.d, -1);
                            Bundle bundle3 = bundle2.getBundle(l73.e);
                            if (i9 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(a0a.c);
                                string.getClass();
                                charSequence2.setSpan(new a0a(string, bundle3.getInt(a0a.d)), i6, i7, i8);
                            } else if (i9 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new hge(bundle3.getInt(hge.d), bundle3.getInt(hge.e), bundle3.getInt(hge.f)), i6, i7, i8);
                            } else if (i9 == 3) {
                                charSequence2.setSpan(new no5(), i6, i7, i8);
                            } else if (i9 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(glf.b);
                                string2.getClass();
                                charSequence2.setSpan(new glf(string2), i6, i7, i8);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(j63.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(j63.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(j63.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(j63.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = j63.y;
                        containsKey = bundle.containsKey(str4);
                        int i10 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = j63.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = j63.A;
                                int i11 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = j63.B;
                                float f3 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = j63.C;
                                int i12 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = j63.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = j63.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = j63.F;
                                        float f4 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = j63.G;
                                        float f5 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = j63.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            z = false;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i13 = i3;
                                        boolean z2 = bundle.getBoolean(j63.I, false) ? false : z;
                                        str3 = j63.J;
                                        if (bundle.containsKey(str3)) {
                                            i10 = bundle.getInt(str3);
                                        }
                                        int i14 = i10;
                                        String str12 = j63.K;
                                        float f6 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = j63.L;
                                        return new j63(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5, z2, i13, i14, f6, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = j63.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = j63.G;
                                float f52 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = j63.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i132 = i3;
                                if (bundle.getBoolean(j63.I, false)) {
                                }
                                str3 = j63.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i142 = i10;
                                String str122 = j63.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = j63.L;
                                return new j63(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f52, z2, i132, i142, f6, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = j63.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = j63.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = j63.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = j63.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = j63.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = j63.G;
                        float f522 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = j63.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1322 = i3;
                        if (bundle.getBoolean(j63.I, false)) {
                        }
                        str3 = j63.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1422 = i10;
                        String str1222 = j63.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = j63.L;
                        return new j63(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f522, z2, i1322, i1422, f6, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = j63.y;
                containsKey = bundle.containsKey(str42);
                int i102 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = j63.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = j63.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = j63.C;
                if (bundle.containsKey(str822)) {
                }
                str = j63.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = j63.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = j63.G;
                float f5222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = j63.H;
                if (bundle.containsKey(str2)) {
                }
                int i13222 = i3;
                if (bundle.getBoolean(j63.I, false)) {
                }
                str3 = j63.J;
                if (bundle.containsKey(str3)) {
                }
                int i14222 = i102;
                String str12222 = j63.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = j63.L;
                return new j63(charSequence, alignment2, alignment4, bitmap, f, i, i11, f3, i12, i2, f2, f4, f5222, z2, i13222, i14222, f6, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((j63) obj).r);
            case 3:
                long j = ((m63) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return dv5.u(Integer.valueOf(((qj2) obj).a));
            case 5:
                xwe xweVar = (xwe) obj;
                xweVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = xwe.e;
                oh9 oh9Var = xweVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(oh9Var.d);
                xr4 listIterator = oh9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((wwe) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new ic3((apb) obj);
            case 7:
                u56 u56Var = (u56) obj;
                return u56Var.a + ": " + u56Var.b;
            case 8:
                io5 io5Var = (io5) obj;
                io5Var.d();
                return dv5.q(zqh.b(io5Var.c0.b, new g51(b2)));
            case 9:
                xkb xkbVar = (xkb) obj;
                xkbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i15 = xkbVar.a;
                if (i15 != 0) {
                    bundle5.putInt(xkb.d, i15);
                }
                int i16 = xkbVar.b;
                if (i16 != 0) {
                    bundle5.putInt(xkb.e, i16);
                }
                int i17 = xkbVar.c;
                if (i17 != 0) {
                    bundle5.putInt(xkb.f, i17);
                }
                return bundle5;
            case 10:
                mz6 mz6Var = (mz6) obj;
                mz6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(mz6.h, mz6Var.a);
                String str15 = mz6Var.b;
                if (str15 != null) {
                    bundle6.putString(mz6.i, str15);
                }
                String str16 = mz6Var.c;
                if (str16 != null) {
                    bundle6.putString(mz6.j, str16);
                }
                int i18 = mz6Var.d;
                if (i18 != 0) {
                    bundle6.putInt(mz6.k, i18);
                }
                int i19 = mz6Var.e;
                if (i19 != 0) {
                    bundle6.putInt(mz6.l, i19);
                }
                String str17 = mz6Var.f;
                if (str17 != null) {
                    bundle6.putString(mz6.m, str17);
                }
                String str18 = mz6Var.g;
                if (str18 != null) {
                    bundle6.putString(mz6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(mz6.h);
                uri.getClass();
                String string3 = bundle7.getString(mz6.i);
                String string4 = bundle7.getString(mz6.j);
                int i20 = bundle7.getInt(mz6.k, 0);
                int i21 = bundle7.getInt(mz6.l, 0);
                String string5 = bundle7.getString(mz6.m);
                String string6 = bundle7.getString(mz6.n);
                lz6 lz6Var = new lz6();
                lz6Var.a = uri;
                lz6Var.b = sm7.n(string3);
                lz6Var.c = string4;
                lz6Var.d = i20;
                lz6Var.e = i21;
                lz6Var.f = string5;
                lz6Var.g = string6;
                return new mz6(lz6Var);
            case 12:
                String str19 = (String) obj;
                nl1 nl1Var = u67.g;
                nl1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (nl1Var.b(str19.charAt(length))) {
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
                int i22 = nv5.d;
                if (collection instanceof nv5) {
                    return (nv5) collection;
                }
                boolean z3 = collection instanceof nv5;
                int size2 = z3 ? ((mv5) ((uh9) ((nv5) collection)).o()).size() : 11;
                lv5 lv5Var = new lv5();
                lv5Var.b = false;
                jz7 jz7Var = new jz7();
                jz7Var.d(size2);
                lv5Var.a = jz7Var;
                if (z3) {
                    nv5 nv5Var = (nv5) collection;
                    jz7 jz7Var2 = nv5Var instanceof uh9 ? ((uh9) nv5Var).e : null;
                    if (jz7Var2 != null) {
                        jz7Var.a(Math.max(jz7Var.c, jz7Var2.c));
                        if (jz7Var2.c != 0) {
                            i4 = -1;
                            while (i4 >= 0) {
                                evh.j(i4, jz7Var2.c);
                                Object obj3 = jz7Var2.a[i4];
                                evh.j(i4, jz7Var2.c);
                                lv5Var.c(jz7Var2.b[i4], obj3);
                                i4++;
                                if (i4 >= jz7Var2.c) {
                                }
                            }
                        }
                        i4 = -1;
                    } else {
                        pv5 p = nv5Var.p();
                        jz7 jz7Var3 = lv5Var.a;
                        jz7Var3.a(Math.max(jz7Var3.c, p.size()));
                        for (iz7 iz7Var : nv5Var.p()) {
                            lv5Var.c(iz7Var.a(), iz7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        lv5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(lv5Var.a);
                if (lv5Var.a.c == 0) {
                    return uh9.n;
                }
                lv5Var.b = true;
                return new uh9(lv5Var.a);
            case 14:
                return Long.valueOf(((m63) obj).b);
            case 15:
                return Long.valueOf(((m63) obj).c);
            case 16:
                return dv5.q(zqh.b(((f07) obj).s().b, new g51(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                dt4 dt4Var = dt4.Z;
                ct4 ct4Var = new ct4();
                if (bundle8 != null) {
                    ClassLoader classLoader = v41.class.getClassLoader();
                    String str20 = t7f.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(dt4.a0);
                String str21 = dt4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                ct4Var.a = string7;
                String string8 = bundle8.getString(dt4.b0);
                String str22 = dt4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                ct4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(dt4.F0);
                if (parcelableArrayList2 == null) {
                    xr4 xr4Var = dv5.b;
                    g = oh9.e;
                } else {
                    bv5 p2 = dv5.p();
                    for (int i23 = 0; i23 < parcelableArrayList2.size(); i23++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i23);
                        bundle9.getClass();
                        String string9 = bundle9.getString(u56.c);
                        String string10 = bundle9.getString(u56.d);
                        string10.getClass();
                        p2.c(new u56(string9, string10));
                    }
                    g = p2.g();
                }
                ct4Var.c = dv5.q(g);
                String string11 = bundle8.getString(dt4.c0);
                String str23 = dt4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                ct4Var.d = string11;
                ct4Var.e = bundle8.getInt(dt4.d0, dt4Var.e);
                ct4Var.f = bundle8.getInt(dt4.e0, dt4Var.f);
                ct4Var.g = bundle8.getFloat(dt4.O0, dt4Var.g);
                ct4Var.h = bundle8.getInt(dt4.G0, dt4Var.h);
                ct4Var.i = bundle8.getInt(dt4.f0, dt4Var.i);
                ct4Var.j = bundle8.getInt(dt4.g0, dt4Var.j);
                String string12 = bundle8.getString(dt4.h0);
                String str24 = dt4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                ct4Var.k = string12;
                String string13 = bundle8.getString(dt4.K0);
                String str25 = dt4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                ct4Var.m = string13;
                String string14 = bundle8.getString(dt4.i0);
                String str26 = dt4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                ct4Var.r = sm7.n(string14);
                String string15 = bundle8.getString(dt4.j0);
                String str27 = dt4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                ct4Var.s = sm7.n(string15);
                ct4Var.t = bundle8.getInt(dt4.k0, dt4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(dt4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f7 = bundle8.getFloat(dt4.q0, dt4Var.F);
                        if (f7 <= 0.0f) {
                            f7 = -1.0f;
                        }
                        ct4Var.v = arrayList2;
                        ct4Var.w = (wu3) bundle8.getParcelable(dt4.m0);
                        ct4Var.x = bundle8.getLong(dt4.n0, dt4Var.y);
                        ct4Var.z = bundle8.getInt(dt4.o0, dt4Var.A);
                        ct4Var.A = bundle8.getInt(dt4.p0, dt4Var.B);
                        ct4Var.B = bundle8.getInt(dt4.N0, dt4Var.C);
                        ct4Var.C = bundle8.getInt(dt4.I0, dt4Var.D);
                        ct4Var.D = bundle8.getInt(dt4.J0, dt4Var.E);
                        ct4Var.a(f7);
                        ct4Var.F = bundle8.getInt(dt4.r0, dt4Var.G);
                        ct4Var.G = bundle8.getBoolean(dt4.M0, dt4Var.H);
                        ct4Var.H = bundle8.getFloat(dt4.s0, dt4Var.I);
                        ct4Var.I = bundle8.getByteArray(dt4.t0);
                        ct4Var.J = bundle8.getInt(dt4.u0, dt4Var.K);
                        ct4Var.L = bundle8.getInt(dt4.H0, dt4Var.M);
                        Bundle bundle10 = bundle8.getBundle(dt4.v0);
                        if (bundle10 != null) {
                            ct4Var.K = new wn2(bundle10.getInt(wn2.j, -1), bundle10.getInt(wn2.k, -1), bundle10.getInt(wn2.l, -1), bundle10.getByteArray(wn2.m), bundle10.getInt(wn2.n, -1), bundle10.getInt(wn2.o, -1));
                        }
                        ct4Var.M = bundle8.getInt(dt4.w0, dt4Var.N);
                        ct4Var.N = bundle8.getInt(dt4.L0, dt4Var.O);
                        ct4Var.O = bundle8.getInt(dt4.x0, dt4Var.P);
                        ct4Var.P = bundle8.getInt(dt4.y0, dt4Var.Q);
                        ct4Var.Q = bundle8.getInt(dt4.z0, dt4Var.R);
                        ct4Var.R = bundle8.getInt(dt4.A0, dt4Var.S);
                        ct4Var.S = bundle8.getInt(dt4.B0, dt4Var.T);
                        ct4Var.U = bundle8.getInt(dt4.D0, dt4Var.V);
                        ct4Var.V = bundle8.getInt(dt4.E0, dt4Var.W);
                        ct4Var.W = bundle8.getInt(dt4.C0, dt4Var.X);
                        return new dt4(ct4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((wwe) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(cxe.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(wwe.f);
                if (parcelableArrayList3 == null) {
                    xr4 xr4Var2 = dv5.b;
                    b = oh9.e;
                } else {
                    b = v41.b(new g51((byte) 17), parcelableArrayList3);
                }
                wwe wweVar = new wwe(bundle12.getString(wwe.g, ""), (dt4[]) b.toArray(new dt4[0]));
                int[] intArray = bundle11.getIntArray(cxe.d);
                intArray.getClass();
                return new cxe(wweVar, eph.a(intArray));
            default:
                hxe hxeVar = (hxe) obj;
                hxeVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(hxe.f, hxeVar.b.c());
                bundle13.putIntArray(hxe.g, hxeVar.d);
                bundle13.putBooleanArray(hxe.h, hxeVar.e);
                bundle13.putBoolean(hxe.i, hxeVar.c);
                return bundle13;
        }
    }
}
