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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class o41 implements fv4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ o41(byte b) {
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
    @Override // fv4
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
        yf9 f3;
        yf9 b;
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
                                String string = bundle3.getString(ny9.c);
                                string.getClass();
                                charSequence2.setSpan(new ny9(string, bundle3.getInt(ny9.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new rsb(bundle3.getInt(rsb.d), bundle3.getInt(rsb.e), bundle3.getInt(rsb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new dm5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(tvc.b);
                                string2.getClass();
                                charSequence2.setSpan(new tvc(string2), i7, i8, i9);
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
                return rs5.u(Integer.valueOf(((lj2) obj).a));
            case 5:
                g9c g9cVar = (g9c) obj;
                g9cVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = g9c.e;
                yf9 yf9Var = g9cVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(yf9Var.d);
                ps5 listIterator = yf9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((f9c) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new dc3((eob) obj);
            case 7:
                e36 e36Var = (e36) obj;
                return e36Var.a + ": " + e36Var.b;
            case 8:
                yl5 yl5Var = (yl5) obj;
                yl5Var.g();
                return rs5.q(a1f.b(yl5Var.Z.b, new o41(b2)));
            case 9:
                bkb bkbVar = (bkb) obj;
                bkbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = bkbVar.a;
                if (i16 != 0) {
                    bundle5.putInt(bkb.d, i16);
                }
                int i17 = bkbVar.b;
                if (i17 != 0) {
                    bundle5.putInt(bkb.e, i17);
                }
                int i18 = bkbVar.c;
                if (i18 != 0) {
                    bundle5.putInt(bkb.f, i18);
                }
                return bundle5;
            case 10:
                mx6 mx6Var = (mx6) obj;
                mx6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(mx6.h, mx6Var.a);
                String str15 = mx6Var.b;
                if (str15 != null) {
                    bundle6.putString(mx6.i, str15);
                }
                String str16 = mx6Var.c;
                if (str16 != null) {
                    bundle6.putString(mx6.j, str16);
                }
                int i19 = mx6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(mx6.k, i19);
                }
                int i20 = mx6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(mx6.l, i20);
                }
                String str17 = mx6Var.f;
                if (str17 != null) {
                    bundle6.putString(mx6.m, str17);
                }
                String str18 = mx6Var.g;
                if (str18 != null) {
                    bundle6.putString(mx6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(mx6.h);
                uri.getClass();
                String string3 = bundle7.getString(mx6.i);
                String string4 = bundle7.getString(mx6.j);
                int i21 = bundle7.getInt(mx6.k, 0);
                int i22 = bundle7.getInt(mx6.l, 0);
                String string5 = bundle7.getString(mx6.m);
                String string6 = bundle7.getString(mx6.n);
                lx6 lx6Var = new lx6();
                lx6Var.a = uri;
                lx6Var.b = uk7.n(string3);
                lx6Var.c = string4;
                lx6Var.d = i21;
                lx6Var.e = i22;
                lx6Var.f = string5;
                lx6Var.g = string6;
                return new mx6(lx6Var);
            case 12:
                String str19 = (String) obj;
                zk1 zk1Var = x47.g;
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
                int i23 = bt5.d;
                if (collection instanceof bt5) {
                    return (bt5) collection;
                }
                boolean z = collection instanceof bt5;
                if (z) {
                    eg9 eg9Var = (eg9) ((bt5) collection);
                    at5 at5Var = eg9Var.h;
                    if (at5Var == null) {
                        at5Var = new at5(eg9Var, b3);
                        eg9Var.h = at5Var;
                    }
                    i4 = at5Var.size();
                } else {
                    i4 = 11;
                }
                zs5 zs5Var = new zs5();
                zs5Var.b = false;
                dx7 dx7Var = new dx7();
                dx7Var.d(i4);
                zs5Var.a = dx7Var;
                if (z) {
                    bt5 bt5Var = (bt5) collection;
                    dx7 dx7Var2 = bt5Var instanceof eg9 ? ((eg9) bt5Var).e : null;
                    if (dx7Var2 != null) {
                        dx7Var.a(Math.max(dx7Var.c, dx7Var2.c));
                        if (dx7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                q4f.j(i5, dx7Var2.c);
                                Object obj3 = dx7Var2.a[i5];
                                q4f.j(i5, dx7Var2.c);
                                zs5Var.c(dx7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= dx7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        dt5 o = bt5Var.o();
                        dx7 dx7Var3 = zs5Var.a;
                        dx7Var3.a(Math.max(dx7Var3.c, o.size()));
                        for (cx7 cx7Var : bt5Var.o()) {
                            zs5Var.c(cx7Var.a(), cx7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        zs5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(zs5Var.a);
                if (zs5Var.a.c == 0) {
                    return eg9.n;
                }
                zs5Var.b = true;
                return new eg9(zs5Var.a);
            case 14:
                return Long.valueOf(((o63) obj).b);
            case 15:
                return Long.valueOf(((o63) obj).c);
            case 16:
                return rs5.q(a1f.b(((gy6) obj).q().b, new o41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                mr4 mr4Var = mr4.Z;
                lr4 lr4Var = new lr4();
                if (bundle8 != null) {
                    ClassLoader classLoader = d41.class.getClassLoader();
                    String str20 = wjc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(mr4.a0);
                String str21 = mr4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                lr4Var.a = string7;
                String string8 = bundle8.getString(mr4.b0);
                String str22 = mr4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                lr4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(mr4.F0);
                if (parcelableArrayList2 == null) {
                    ps5 ps5Var = rs5.b;
                    f3 = yf9.e;
                } else {
                    os5 p = rs5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(e36.c);
                        String string10 = bundle9.getString(e36.d);
                        string10.getClass();
                        p.c(new e36(string9, string10));
                    }
                    f3 = p.f();
                }
                lr4Var.c = rs5.q(f3);
                String string11 = bundle8.getString(mr4.c0);
                String str23 = mr4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                lr4Var.d = string11;
                lr4Var.e = bundle8.getInt(mr4.d0, mr4Var.e);
                lr4Var.f = bundle8.getInt(mr4.e0, mr4Var.f);
                lr4Var.g = bundle8.getFloat(mr4.O0, mr4Var.g);
                lr4Var.h = bundle8.getInt(mr4.G0, mr4Var.h);
                lr4Var.i = bundle8.getInt(mr4.f0, mr4Var.i);
                lr4Var.j = bundle8.getInt(mr4.g0, mr4Var.j);
                String string12 = bundle8.getString(mr4.h0);
                String str24 = mr4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                lr4Var.k = string12;
                String string13 = bundle8.getString(mr4.K0);
                String str25 = mr4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                lr4Var.m = string13;
                String string14 = bundle8.getString(mr4.i0);
                String str26 = mr4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                lr4Var.r = uk7.n(string14);
                String string15 = bundle8.getString(mr4.j0);
                String str27 = mr4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                lr4Var.s = uk7.n(string15);
                lr4Var.t = bundle8.getInt(mr4.k0, mr4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(mr4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(mr4.q0, mr4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        lr4Var.v = arrayList2;
                        lr4Var.w = (kt3) bundle8.getParcelable(mr4.m0);
                        lr4Var.x = bundle8.getLong(mr4.n0, mr4Var.y);
                        lr4Var.z = bundle8.getInt(mr4.o0, mr4Var.A);
                        lr4Var.A = bundle8.getInt(mr4.p0, mr4Var.B);
                        lr4Var.B = bundle8.getInt(mr4.N0, mr4Var.C);
                        lr4Var.C = bundle8.getInt(mr4.I0, mr4Var.D);
                        lr4Var.D = bundle8.getInt(mr4.J0, mr4Var.E);
                        lr4Var.a(f8);
                        lr4Var.F = bundle8.getInt(mr4.r0, mr4Var.G);
                        lr4Var.G = bundle8.getBoolean(mr4.M0, mr4Var.H);
                        lr4Var.H = bundle8.getFloat(mr4.s0, mr4Var.I);
                        lr4Var.I = bundle8.getByteArray(mr4.t0);
                        lr4Var.J = bundle8.getInt(mr4.u0, mr4Var.K);
                        lr4Var.L = bundle8.getInt(mr4.H0, mr4Var.M);
                        Bundle bundle10 = bundle8.getBundle(mr4.v0);
                        if (bundle10 != null) {
                            lr4Var.K = new sn2(bundle10.getInt(sn2.i, -1), bundle10.getInt(sn2.j, -1), bundle10.getInt(sn2.k, -1), bundle10.getByteArray(sn2.l), bundle10.getInt(sn2.m, -1), bundle10.getInt(sn2.n, -1));
                        }
                        lr4Var.M = bundle8.getInt(mr4.w0, mr4Var.N);
                        lr4Var.N = bundle8.getInt(mr4.L0, mr4Var.O);
                        lr4Var.O = bundle8.getInt(mr4.x0, mr4Var.P);
                        lr4Var.P = bundle8.getInt(mr4.y0, mr4Var.Q);
                        lr4Var.Q = bundle8.getInt(mr4.z0, mr4Var.R);
                        lr4Var.R = bundle8.getInt(mr4.A0, mr4Var.S);
                        lr4Var.S = bundle8.getInt(mr4.B0, mr4Var.T);
                        lr4Var.U = bundle8.getInt(mr4.D0, mr4Var.V);
                        lr4Var.V = bundle8.getInt(mr4.E0, mr4Var.W);
                        lr4Var.W = bundle8.getInt(mr4.C0, mr4Var.X);
                        return new mr4(lr4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((f9c) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(l9c.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(f9c.f);
                if (parcelableArrayList3 == null) {
                    ps5 ps5Var2 = rs5.b;
                    b = yf9.e;
                } else {
                    b = d41.b(new o41((byte) 17), parcelableArrayList3);
                }
                f9c f9cVar = new f9c(bundle12.getString(f9c.g, ""), (mr4[]) b.toArray(new mr4[0]));
                int[] intArray = bundle11.getIntArray(l9c.d);
                intArray.getClass();
                return new l9c(f9cVar, kye.a(intArray));
            default:
                q9c q9cVar = (q9c) obj;
                q9cVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(q9c.f, q9cVar.b.c());
                bundle13.putIntArray(q9c.g, q9cVar.d);
                bundle13.putBooleanArray(q9c.h, q9cVar.e);
                bundle13.putBoolean(q9c.i, q9cVar.c);
                return bundle13;
        }
    }
}
