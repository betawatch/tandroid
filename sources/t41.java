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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class t41 implements kv4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ t41(byte b) {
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
    @Override // kv4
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
        ig9 f3;
        ig9 b;
        byte b2 = 18;
        byte b3 = 1;
        switch (this.a) {
            case 0:
                return ((ia4) obj).a().getClass().getSimpleName();
            case 1:
                Bundle bundle = (Bundle) obj;
                ?? charSequence2 = bundle.getCharSequence(p63.s);
                if (charSequence2 != 0) {
                    ArrayList parcelableArrayList = bundle.getParcelableArrayList(p63.t);
                    if (parcelableArrayList != null) {
                        charSequence2 = SpannableString.valueOf(charSequence2);
                        int size = parcelableArrayList.size();
                        int i6 = 0;
                        while (i6 < size) {
                            Object obj2 = parcelableArrayList.get(i6);
                            i6++;
                            Bundle bundle2 = (Bundle) obj2;
                            int i7 = bundle2.getInt(r73.a);
                            int i8 = bundle2.getInt(r73.b);
                            int i9 = bundle2.getInt(r73.c);
                            int i10 = bundle2.getInt(r73.d, -1);
                            Bundle bundle3 = bundle2.getBundle(r73.e);
                            if (i10 == 1) {
                                bundle3.getClass();
                                String string = bundle3.getString(yy9.c);
                                string.getClass();
                                charSequence2.setSpan(new yy9(string, bundle3.getInt(yy9.d)), i7, i8, i9);
                            } else if (i10 == 2) {
                                bundle3.getClass();
                                charSequence2.setSpan(new ysb(bundle3.getInt(ysb.d), bundle3.getInt(ysb.e), bundle3.getInt(ysb.f)), i7, i8, i9);
                            } else if (i10 == 3) {
                                charSequence2.setSpan(new jm5(), i7, i8, i9);
                            } else if (i10 == 4) {
                                bundle3.getClass();
                                String string2 = bundle3.getString(awc.b);
                                string2.getClass();
                                charSequence2.setSpan(new awc(string2), i7, i8, i9);
                            }
                        }
                    }
                } else {
                    charSequence2 = 0;
                }
                Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(p63.u);
                Layout.Alignment alignment2 = alignment != null ? alignment : null;
                Layout.Alignment alignment3 = (Layout.Alignment) bundle.getSerializable(p63.v);
                Layout.Alignment alignment4 = alignment3 != null ? alignment3 : null;
                Bitmap bitmap2 = (Bitmap) bundle.getParcelable(p63.w);
                if (bitmap2 == null) {
                    byte[] byteArray = bundle.getByteArray(p63.x);
                    if (byteArray == null) {
                        charSequence = charSequence2;
                        bitmap = null;
                        String str4 = p63.y;
                        containsKey = bundle.containsKey(str4);
                        int i11 = TLObject.FLAG_31;
                        if (containsKey) {
                            String str5 = p63.z;
                            if (bundle.containsKey(str5)) {
                                f = bundle.getFloat(str4);
                                i = bundle.getInt(str5);
                                String str6 = p63.A;
                                int i12 = bundle.containsKey(str6) ? bundle.getInt(str6) : Integer.MIN_VALUE;
                                String str7 = p63.B;
                                float f4 = bundle.containsKey(str7) ? bundle.getFloat(str7) : -3.4028235E38f;
                                String str8 = p63.C;
                                int i13 = bundle.containsKey(str8) ? bundle.getInt(str8) : Integer.MIN_VALUE;
                                str = p63.E;
                                if (bundle.containsKey(str)) {
                                    String str9 = p63.D;
                                    if (bundle.containsKey(str9)) {
                                        f2 = bundle.getFloat(str);
                                        i2 = bundle.getInt(str9);
                                        String str10 = p63.F;
                                        float f5 = !bundle.containsKey(str10) ? bundle.getFloat(str10) : -3.4028235E38f;
                                        String str11 = p63.G;
                                        float f6 = bundle.containsKey(str11) ? bundle.getFloat(str11) : -3.4028235E38f;
                                        str2 = p63.H;
                                        if (bundle.containsKey(str2)) {
                                            i3 = -16777216;
                                            b3 = 0;
                                        } else {
                                            i3 = bundle.getInt(str2);
                                        }
                                        int i14 = i3;
                                        ?? r30 = bundle.getBoolean(p63.I, false) ? 0 : b3;
                                        str3 = p63.J;
                                        if (bundle.containsKey(str3)) {
                                            i11 = bundle.getInt(str3);
                                        }
                                        int i15 = i11;
                                        String str12 = p63.K;
                                        float f7 = !bundle.containsKey(str12) ? bundle.getFloat(str12) : 0.0f;
                                        String str13 = p63.L;
                                        return new p63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6, r30, i14, i15, f7, bundle.containsKey(str13) ? bundle.getInt(str13) : 0);
                                    }
                                }
                                f2 = -3.4028235E38f;
                                i2 = Integer.MIN_VALUE;
                                String str102 = p63.F;
                                if (!bundle.containsKey(str102)) {
                                }
                                String str112 = p63.G;
                                float f62 = bundle.containsKey(str112) ? bundle.getFloat(str112) : -3.4028235E38f;
                                str2 = p63.H;
                                if (bundle.containsKey(str2)) {
                                }
                                int i142 = i3;
                                if (bundle.getBoolean(p63.I, false)) {
                                }
                                str3 = p63.J;
                                if (bundle.containsKey(str3)) {
                                }
                                int i152 = i11;
                                String str122 = p63.K;
                                if (!bundle.containsKey(str122)) {
                                }
                                String str132 = p63.L;
                                return new p63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f62, r30, i142, i152, f7, bundle.containsKey(str132) ? bundle.getInt(str132) : 0);
                            }
                        }
                        f = -3.4028235E38f;
                        i = Integer.MIN_VALUE;
                        String str62 = p63.A;
                        if (bundle.containsKey(str62)) {
                        }
                        String str72 = p63.B;
                        if (bundle.containsKey(str72)) {
                        }
                        String str82 = p63.C;
                        if (bundle.containsKey(str82)) {
                        }
                        str = p63.E;
                        if (bundle.containsKey(str)) {
                        }
                        f2 = -3.4028235E38f;
                        i2 = Integer.MIN_VALUE;
                        String str1022 = p63.F;
                        if (!bundle.containsKey(str1022)) {
                        }
                        String str1122 = p63.G;
                        float f622 = bundle.containsKey(str1122) ? bundle.getFloat(str1122) : -3.4028235E38f;
                        str2 = p63.H;
                        if (bundle.containsKey(str2)) {
                        }
                        int i1422 = i3;
                        if (bundle.getBoolean(p63.I, false)) {
                        }
                        str3 = p63.J;
                        if (bundle.containsKey(str3)) {
                        }
                        int i1522 = i11;
                        String str1222 = p63.K;
                        if (!bundle.containsKey(str1222)) {
                        }
                        String str1322 = p63.L;
                        return new p63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f622, r30, i1422, i1522, f7, bundle.containsKey(str1322) ? bundle.getInt(str1322) : 0);
                    }
                    bitmap2 = BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length);
                }
                bitmap = bitmap2;
                charSequence = null;
                String str42 = p63.y;
                containsKey = bundle.containsKey(str42);
                int i112 = TLObject.FLAG_31;
                if (containsKey) {
                }
                f = -3.4028235E38f;
                i = Integer.MIN_VALUE;
                String str622 = p63.A;
                if (bundle.containsKey(str622)) {
                }
                String str722 = p63.B;
                if (bundle.containsKey(str722)) {
                }
                String str822 = p63.C;
                if (bundle.containsKey(str822)) {
                }
                str = p63.E;
                if (bundle.containsKey(str)) {
                }
                f2 = -3.4028235E38f;
                i2 = Integer.MIN_VALUE;
                String str10222 = p63.F;
                if (!bundle.containsKey(str10222)) {
                }
                String str11222 = p63.G;
                float f6222 = bundle.containsKey(str11222) ? bundle.getFloat(str11222) : -3.4028235E38f;
                str2 = p63.H;
                if (bundle.containsKey(str2)) {
                }
                int i14222 = i3;
                if (bundle.getBoolean(p63.I, false)) {
                }
                str3 = p63.J;
                if (bundle.containsKey(str3)) {
                }
                int i15222 = i112;
                String str12222 = p63.K;
                if (!bundle.containsKey(str12222)) {
                }
                String str13222 = p63.L;
                return new p63(charSequence, alignment2, alignment4, bitmap, f, i, i12, f4, i13, i2, f2, f5, f6222, r30, i14222, i15222, f7, bundle.containsKey(str13222) ? bundle.getInt(str13222) : 0);
            case 2:
                return Integer.valueOf(((p63) obj).r);
            case 3:
                long j = ((s63) obj).b;
                if (j == -9223372036854775807L) {
                    j = 0;
                }
                return Long.valueOf(j);
            case 4:
                return ys5.u(Integer.valueOf(((qj2) obj).a));
            case 5:
                m9c m9cVar = (m9c) obj;
                m9cVar.getClass();
                Bundle bundle4 = new Bundle();
                String str14 = m9c.e;
                ig9 ig9Var = m9cVar.b;
                ArrayList<? extends Parcelable> arrayList = new ArrayList<>(ig9Var.d);
                ws5 listIterator = ig9Var.listIterator(0);
                while (listIterator.hasNext()) {
                    arrayList.add(((l9c) listIterator.next()).c());
                }
                bundle4.putParcelableArrayList(str14, arrayList);
                return bundle4;
            case 6:
                return new ic3((mob) obj);
            case 7:
                j36 j36Var = (j36) obj;
                return j36Var.a + ": " + j36Var.b;
            case 8:
                em5 em5Var = (em5) obj;
                em5Var.f();
                return ys5.q(e1f.b(em5Var.Z.b, new t41(b2)));
            case 9:
                kkb kkbVar = (kkb) obj;
                kkbVar.getClass();
                Bundle bundle5 = new Bundle();
                int i16 = kkbVar.a;
                if (i16 != 0) {
                    bundle5.putInt(kkb.d, i16);
                }
                int i17 = kkbVar.b;
                if (i17 != 0) {
                    bundle5.putInt(kkb.e, i17);
                }
                int i18 = kkbVar.c;
                if (i18 != 0) {
                    bundle5.putInt(kkb.f, i18);
                }
                return bundle5;
            case 10:
                sx6 sx6Var = (sx6) obj;
                sx6Var.getClass();
                Bundle bundle6 = new Bundle();
                bundle6.putParcelable(sx6.h, sx6Var.a);
                String str15 = sx6Var.b;
                if (str15 != null) {
                    bundle6.putString(sx6.i, str15);
                }
                String str16 = sx6Var.c;
                if (str16 != null) {
                    bundle6.putString(sx6.j, str16);
                }
                int i19 = sx6Var.d;
                if (i19 != 0) {
                    bundle6.putInt(sx6.k, i19);
                }
                int i20 = sx6Var.e;
                if (i20 != 0) {
                    bundle6.putInt(sx6.l, i20);
                }
                String str17 = sx6Var.f;
                if (str17 != null) {
                    bundle6.putString(sx6.m, str17);
                }
                String str18 = sx6Var.g;
                if (str18 != null) {
                    bundle6.putString(sx6.n, str18);
                }
                return bundle6;
            case 11:
                Bundle bundle7 = (Bundle) obj;
                Uri uri = (Uri) bundle7.getParcelable(sx6.h);
                uri.getClass();
                String string3 = bundle7.getString(sx6.i);
                String string4 = bundle7.getString(sx6.j);
                int i21 = bundle7.getInt(sx6.k, 0);
                int i22 = bundle7.getInt(sx6.l, 0);
                String string5 = bundle7.getString(sx6.m);
                String string6 = bundle7.getString(sx6.n);
                rx6 rx6Var = new rx6();
                rx6Var.a = uri;
                rx6Var.b = al7.n(string3);
                rx6Var.c = string4;
                rx6Var.d = i21;
                rx6Var.e = i22;
                rx6Var.f = string5;
                rx6Var.g = string6;
                return new sx6(rx6Var);
            case 12:
                String str19 = (String) obj;
                fl1 fl1Var = d57.g;
                fl1Var.getClass();
                int length = str19.length() - 1;
                while (true) {
                    if (length >= 0) {
                        if (fl1Var.b(str19.charAt(length))) {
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
                int i23 = it5.d;
                if (collection instanceof it5) {
                    return (it5) collection;
                }
                boolean z = collection instanceof it5;
                if (z) {
                    og9 og9Var = (og9) ((it5) collection);
                    ht5 ht5Var = og9Var.h;
                    if (ht5Var == null) {
                        ht5Var = new ht5(og9Var, b3);
                        og9Var.h = ht5Var;
                    }
                    i4 = ht5Var.size();
                } else {
                    i4 = 11;
                }
                gt5 gt5Var = new gt5();
                gt5Var.b = false;
                kx7 kx7Var = new kx7();
                kx7Var.d(i4);
                gt5Var.a = kx7Var;
                if (z) {
                    it5 it5Var = (it5) collection;
                    kx7 kx7Var2 = it5Var instanceof og9 ? ((og9) it5Var).e : null;
                    if (kx7Var2 != null) {
                        kx7Var.a(Math.max(kx7Var.c, kx7Var2.c));
                        if (kx7Var2.c != 0) {
                            i5 = -1;
                            while (i5 >= 0) {
                                u4f.j(i5, kx7Var2.c);
                                Object obj3 = kx7Var2.a[i5];
                                u4f.j(i5, kx7Var2.c);
                                gt5Var.c(kx7Var2.b[i5], obj3);
                                i5++;
                                if (i5 >= kx7Var2.c) {
                                }
                            }
                        }
                        i5 = -1;
                    } else {
                        kt5 o = it5Var.o();
                        kx7 kx7Var3 = gt5Var.a;
                        kx7Var3.a(Math.max(kx7Var3.c, o.size()));
                        for (jx7 jx7Var : it5Var.o()) {
                            gt5Var.c(jx7Var.a(), jx7Var.a);
                        }
                    }
                } else {
                    Iterator it = collection.iterator();
                    while (it.hasNext()) {
                        gt5Var.a(it.next());
                    }
                }
                Objects.requireNonNull(gt5Var.a);
                if (gt5Var.a.c == 0) {
                    return og9.n;
                }
                gt5Var.b = true;
                return new og9(gt5Var.a);
            case 14:
                return Long.valueOf(((s63) obj).b);
            case 15:
                return Long.valueOf(((s63) obj).c);
            case 16:
                return ys5.q(e1f.b(((ly6) obj).p().b, new t41(b2)));
            case 17:
                Bundle bundle8 = (Bundle) obj;
                or4 or4Var = or4.Z;
                nr4 nr4Var = new nr4();
                if (bundle8 != null) {
                    ClassLoader classLoader = i41.class.getClassLoader();
                    String str20 = dkc.a;
                    bundle8.setClassLoader(classLoader);
                }
                String string7 = bundle8.getString(or4.a0);
                String str21 = or4Var.a;
                if (string7 == null) {
                    string7 = str21;
                }
                nr4Var.a = string7;
                String string8 = bundle8.getString(or4.b0);
                String str22 = or4Var.b;
                if (string8 == null) {
                    string8 = str22;
                }
                nr4Var.b = string8;
                ArrayList parcelableArrayList2 = bundle8.getParcelableArrayList(or4.F0);
                if (parcelableArrayList2 == null) {
                    ws5 ws5Var = ys5.b;
                    f3 = ig9.e;
                } else {
                    vs5 p = ys5.p();
                    for (int i24 = 0; i24 < parcelableArrayList2.size(); i24++) {
                        Bundle bundle9 = (Bundle) parcelableArrayList2.get(i24);
                        bundle9.getClass();
                        String string9 = bundle9.getString(j36.c);
                        String string10 = bundle9.getString(j36.d);
                        string10.getClass();
                        p.c(new j36(string9, string10));
                    }
                    f3 = p.f();
                }
                nr4Var.c = ys5.q(f3);
                String string11 = bundle8.getString(or4.c0);
                String str23 = or4Var.d;
                if (string11 == null) {
                    string11 = str23;
                }
                nr4Var.d = string11;
                nr4Var.e = bundle8.getInt(or4.d0, or4Var.e);
                nr4Var.f = bundle8.getInt(or4.e0, or4Var.f);
                nr4Var.g = bundle8.getFloat(or4.O0, or4Var.g);
                nr4Var.h = bundle8.getInt(or4.G0, or4Var.h);
                nr4Var.i = bundle8.getInt(or4.f0, or4Var.i);
                nr4Var.j = bundle8.getInt(or4.g0, or4Var.j);
                String string12 = bundle8.getString(or4.h0);
                String str24 = or4Var.l;
                if (string12 == null) {
                    string12 = str24;
                }
                nr4Var.k = string12;
                String string13 = bundle8.getString(or4.K0);
                String str25 = or4Var.n;
                if (string13 == null) {
                    string13 = str25;
                }
                nr4Var.m = string13;
                String string14 = bundle8.getString(or4.i0);
                String str26 = or4Var.s;
                if (string14 == null) {
                    string14 = str26;
                }
                nr4Var.r = al7.n(string14);
                String string15 = bundle8.getString(or4.j0);
                String str27 = or4Var.t;
                if (string15 == null) {
                    string15 = str27;
                }
                nr4Var.s = al7.n(string15);
                nr4Var.t = bundle8.getInt(or4.k0, or4Var.u);
                ArrayList arrayList2 = new ArrayList();
                while (true) {
                    byte[] byteArray2 = bundle8.getByteArray(or4.l0 + "_" + Integer.toString(r6, 36));
                    if (byteArray2 == null) {
                        float f8 = bundle8.getFloat(or4.q0, or4Var.F);
                        if (f8 <= 0.0f) {
                            f8 = -1.0f;
                        }
                        nr4Var.v = arrayList2;
                        nr4Var.w = (ot3) bundle8.getParcelable(or4.m0);
                        nr4Var.x = bundle8.getLong(or4.n0, or4Var.y);
                        nr4Var.z = bundle8.getInt(or4.o0, or4Var.A);
                        nr4Var.A = bundle8.getInt(or4.p0, or4Var.B);
                        nr4Var.B = bundle8.getInt(or4.N0, or4Var.C);
                        nr4Var.C = bundle8.getInt(or4.I0, or4Var.D);
                        nr4Var.D = bundle8.getInt(or4.J0, or4Var.E);
                        nr4Var.a(f8);
                        nr4Var.F = bundle8.getInt(or4.r0, or4Var.G);
                        nr4Var.G = bundle8.getBoolean(or4.M0, or4Var.H);
                        nr4Var.H = bundle8.getFloat(or4.s0, or4Var.I);
                        nr4Var.I = bundle8.getByteArray(or4.t0);
                        nr4Var.J = bundle8.getInt(or4.u0, or4Var.K);
                        nr4Var.L = bundle8.getInt(or4.H0, or4Var.M);
                        Bundle bundle10 = bundle8.getBundle(or4.v0);
                        if (bundle10 != null) {
                            nr4Var.K = new wn2(bundle10.getInt(wn2.i, -1), bundle10.getInt(wn2.j, -1), bundle10.getInt(wn2.k, -1), bundle10.getByteArray(wn2.l), bundle10.getInt(wn2.m, -1), bundle10.getInt(wn2.n, -1));
                        }
                        nr4Var.M = bundle8.getInt(or4.w0, or4Var.N);
                        nr4Var.N = bundle8.getInt(or4.L0, or4Var.O);
                        nr4Var.O = bundle8.getInt(or4.x0, or4Var.P);
                        nr4Var.P = bundle8.getInt(or4.y0, or4Var.Q);
                        nr4Var.Q = bundle8.getInt(or4.z0, or4Var.R);
                        nr4Var.R = bundle8.getInt(or4.A0, or4Var.S);
                        nr4Var.S = bundle8.getInt(or4.B0, or4Var.T);
                        nr4Var.U = bundle8.getInt(or4.D0, or4Var.V);
                        nr4Var.V = bundle8.getInt(or4.E0, or4Var.W);
                        nr4Var.W = bundle8.getInt(or4.C0, or4Var.X);
                        return new or4(nr4Var);
                    }
                    arrayList2.add(byteArray2);
                    r6++;
                }
            case 18:
                return Integer.valueOf(((l9c) obj).c);
            case 19:
                Bundle bundle11 = (Bundle) obj;
                Bundle bundle12 = bundle11.getBundle(r9c.c);
                bundle12.getClass();
                ArrayList parcelableArrayList3 = bundle12.getParcelableArrayList(l9c.f);
                if (parcelableArrayList3 == null) {
                    ws5 ws5Var2 = ys5.b;
                    b = ig9.e;
                } else {
                    b = i41.b(new t41((byte) 17), parcelableArrayList3);
                }
                l9c l9cVar = new l9c(bundle12.getString(l9c.g, ""), (or4[]) b.toArray(new or4[0]));
                int[] intArray = bundle11.getIntArray(r9c.d);
                intArray.getClass();
                return new r9c(l9cVar, oye.a(intArray));
            default:
                w9c w9cVar = (w9c) obj;
                w9cVar.getClass();
                Bundle bundle13 = new Bundle();
                bundle13.putBundle(w9c.f, w9cVar.b.c());
                bundle13.putIntArray(w9c.g, w9cVar.d);
                bundle13.putBooleanArray(w9c.h, w9cVar.e);
                bundle13.putBoolean(w9c.i, w9cVar.c);
                return bundle13;
        }
    }
}
