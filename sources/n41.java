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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class n41 implements vu4 {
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
    @Override // vu4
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
        se9 f3;
        se9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((ea4) obj).a().getClass().getSimpleName();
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
                                String string = bundle3.getString(fx9.c);
                                string.getClass();
                                charSequence2.setSpan(new fx9(string, bundle3.getInt(fx9.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new drb(bundle3.getInt(drb.d), bundle3.getInt(drb.e), bundle3.getInt(drb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new ul5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(duc.b);
                                string2.getClass();
                                charSequence2.setSpan(new duc(string2), i7, i8, i9);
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
                return is5.u(Integer.valueOf(((lj2) obj).a));
            case 5:
                r7c r7cVar = (r7c) obj;
                r7cVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = r7c.e;
                se9 se9Var = r7cVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(se9Var.d);
                gs5 listIterator = se9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((q7c) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new dc3((qmb) obj);
            case 7:
                t26 t26Var = (t26) obj;
                return t26Var.a + ": " + t26Var.b;
            case 8:
                pl5 pl5Var = (pl5) obj;
                pl5Var.g();
                return is5.q(jze.b(pl5Var.Z.b, new n41(b2)));
            case 9:
                nib nibVar = (nib) obj;
                nibVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = nibVar.a;
                if (i16 != 0) {
                    bundle5.putInt(nib.d, i16);
                }
                int i17 = nibVar.b;
                if (i17 != 0) {
                    bundle5.putInt(nib.e, i17);
                }
                int i18 = nibVar.c;
                if (i18 != 0) {
                    bundle5.putInt(nib.f, i18);
                }
                return bundle5;
            case 10:
                ax6 ax6Var = (ax6) obj;
                ax6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(ax6.h, ax6Var.a);
                String str15 = ax6Var.b;
                if (str15 != null) {
                    bundle6.putString(ax6.i, str15);
                }
                String str16 = ax6Var.c;
                if (str16 != null) {
                    bundle6.putString(ax6.j, str16);
                }
                int i19 = ax6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(ax6.k, i19);
                }
                int i20 = ax6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(ax6.l, i20);
                }
                String str17 = ax6Var.f;
                if (str17 != null) {
                    bundle6.putString(ax6.m, str17);
                }
                String str18 = ax6Var.g;
                if (str18 != null) {
                    bundle6.putString(ax6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(ax6.h);
                uri.getClass();
                String string3 = bundle7.getString(ax6.i);
                String string4 = bundle7.getString(ax6.j);
                int i21 = bundle7.getInt(ax6.k, 0);
                int i22 = bundle7.getInt(ax6.l, 0);
                String string5 = bundle7.getString(ax6.m);
                String string6 = bundle7.getString(ax6.n);
                zw6 zw6Var = new zw6();
                zw6Var.a = uri;
                zw6Var.b = ik7.n(string3);
                zw6Var.c = string4;
                zw6Var.d = i21;
                zw6Var.e = i22;
                zw6Var.f = string5;
                zw6Var.g = string6;
                return new ax6(zw6Var);
            case 12:
                String str19 = (String) obj;
                zk1 zk1Var = l47.g;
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
                int i23 = ss5.d;
                if (collection instanceof ss5) {
                    return (ss5) collection;
                }
                boolean z = collection instanceof ss5;
                if (z) {
                    ye9 ye9Var = (ye9) ((ss5) collection);
                    rs5 rs5Var = ye9Var.h;
                    if (rs5Var == null) {
                        rs5Var = new rs5(ye9Var, b3);
                        ye9Var.h = rs5Var;
                    }
                    i4 = rs5Var.size();
                } else {
                    i4 = 11;
                }
                qs5 qs5Var = new qs5();
                qs5Var.b = false;
                tv7 tv7Var = new tv7();
                tv7Var.d(i4);
                qs5Var.a = tv7Var;
                if (z) {
                    ss5 ss5Var = (ss5) collection;
                    tv7 tv7Var2 = ss5Var instanceof ye9 ? ((ye9) ss5Var).e : null;
                    if (tv7Var2 != null) {
                        tv7Var.a(Math.max(tv7Var.c, tv7Var2.c));
                        if (tv7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                v2f.j(i5, tv7Var2.c);
                                Object obj3 = tv7Var2.a[i5];
                                v2f.j(i5, tv7Var2.c);
                                qs5Var.c(tv7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= tv7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        us5 o = ss5Var.o();
                        tv7 tv7Var3 = qs5Var.a;
                        tv7Var3.a(Math.max(tv7Var3.c, o.size()));
                        for (sv7 sv7Var : ss5Var.o()) {
                            qs5Var.c(sv7Var.a(), sv7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        qs5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(qs5Var.a);
                if (qs5Var.a.c == 0) {
                    return ye9.n;
                }
                qs5Var.b = true;
                return new ye9(qs5Var.a);
            case 14:
                return Long.valueOf(((o63) obj).b);
            case 15:
                return Long.valueOf(((o63) obj).c);
            case 16:
                return is5.q(jze.b(((tx6) obj).q().b, new n41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                cr4 cr4Var = cr4.Z;
                br4 br4Var = new br4();
                if (bundle8 != null) {
                    ClassLoader classLoader = c41.class.getClassLoader();
                    String str20 = gic.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(cr4.a0);
                String str21 = cr4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                br4Var.a = string7;
                String string8 = bundle8.getString(cr4.b0);
                String str22 = cr4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                br4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(cr4.F0);
                if (parcelableArrayList2 == null) {
                    gs5 gs5Var = is5.b;
                    f3 = se9.e;
                } else {
                    fs5 p = is5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(t26.c);
                        String string10 = bundle9.getString(t26.d);
                        string10.getClass();
                        p.c(new t26(string9, string10));
                    }
                    f3 = p.f();
                }
                br4Var.c = is5.q(f3);
                String string11 = bundle8.getString(cr4.c0);
                String str23 = cr4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                br4Var.d = string11;
                br4Var.e = bundle8.getInt(cr4.d0, cr4Var.e);
                br4Var.f = bundle8.getInt(cr4.e0, cr4Var.f);
                br4Var.g = bundle8.getFloat(cr4.O0, cr4Var.g);
                br4Var.h = bundle8.getInt(cr4.G0, cr4Var.h);
                br4Var.i = bundle8.getInt(cr4.f0, cr4Var.i);
                br4Var.j = bundle8.getInt(cr4.g0, cr4Var.j);
                String string12 = bundle8.getString(cr4.h0);
                String str24 = cr4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                br4Var.k = string12;
                String string13 = bundle8.getString(cr4.K0);
                String str25 = cr4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                br4Var.m = string13;
                String string14 = bundle8.getString(cr4.i0);
                String str26 = cr4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                br4Var.r = ik7.n(string14);
                String string15 = bundle8.getString(cr4.j0);
                String str27 = cr4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                br4Var.s = ik7.n(string15);
                br4Var.t = bundle8.getInt(cr4.k0, cr4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(cr4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(cr4.q0, cr4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        br4Var.v = arrayList2;
                        br4Var.w = (it3) bundle8.getParcelable(cr4.m0);
                        br4Var.x = bundle8.getLong(cr4.n0, cr4Var.y);
                        br4Var.z = bundle8.getInt(cr4.o0, cr4Var.A);
                        br4Var.A = bundle8.getInt(cr4.p0, cr4Var.B);
                        br4Var.B = bundle8.getInt(cr4.N0, cr4Var.C);
                        br4Var.C = bundle8.getInt(cr4.I0, cr4Var.D);
                        br4Var.D = bundle8.getInt(cr4.J0, cr4Var.E);
                        br4Var.a(f8);
                        br4Var.F = bundle8.getInt(cr4.r0, cr4Var.G);
                        br4Var.G = bundle8.getBoolean(cr4.M0, cr4Var.H);
                        br4Var.H = bundle8.getFloat(cr4.s0, cr4Var.I);
                        br4Var.I = bundle8.getByteArray(cr4.t0);
                        br4Var.J = bundle8.getInt(cr4.u0, cr4Var.K);
                        br4Var.L = bundle8.getInt(cr4.H0, cr4Var.M);
                        Bundle bundle10 = bundle8.getBundle(cr4.v0);
                        if (bundle10 != null) {
                            br4Var.K = new sn2(bundle10.getInt(sn2.i, -1), bundle10.getInt(sn2.j, -1), bundle10.getInt(sn2.k, -1), bundle10.getByteArray(sn2.l), bundle10.getInt(sn2.m, -1), bundle10.getInt(sn2.n, -1));
                        }
                        br4Var.M = bundle8.getInt(cr4.w0, cr4Var.N);
                        br4Var.N = bundle8.getInt(cr4.L0, cr4Var.O);
                        br4Var.O = bundle8.getInt(cr4.x0, cr4Var.P);
                        br4Var.P = bundle8.getInt(cr4.y0, cr4Var.Q);
                        br4Var.Q = bundle8.getInt(cr4.z0, cr4Var.R);
                        br4Var.R = bundle8.getInt(cr4.A0, cr4Var.S);
                        br4Var.S = bundle8.getInt(cr4.B0, cr4Var.T);
                        br4Var.U = bundle8.getInt(cr4.D0, cr4Var.V);
                        br4Var.V = bundle8.getInt(cr4.E0, cr4Var.W);
                        br4Var.W = bundle8.getInt(cr4.C0, cr4Var.X);
                        return new cr4(br4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((q7c) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(w7c.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(q7c.f);
                if (parcelableArrayList3 == null) {
                    gs5 gs5Var2 = is5.b;
                    b = se9.e;
                } else {
                    b = c41.b(new n41((byte) 17), parcelableArrayList3);
                }
                q7c q7cVar = new q7c(bundle12.getString(q7c.g, ""), (cr4[]) b.toArray(new cr4[0]));
                int[] intArray = bundle11.getIntArray(w7c.d);
                intArray.getClass();
                return new w7c(q7cVar, twe.a(intArray));
            default:
                b8c b8cVar = (b8c) obj;
                b8cVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(b8c.f, b8cVar.b.c());
                bundle13.putIntArray(b8c.g, b8cVar.d);
                bundle13.putBooleanArray(b8c.h, b8cVar.e);
                bundle13.putBoolean(b8c.i, b8cVar.c);
                return bundle13;
        }
    }
}
