// default package

import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class h9b implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ h9b(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d5  */
    @Override // nbf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        int i;
        Class cls;
        ArrayList arrayList;
        int i2;
        SpannableStringBuilder spannableStringBuilder;
        float f;
        int M;
        String str;
        f8f f8fVar;
        byte b = this.a;
        byte b2 = 3;
        String str2 = null;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                i9b i9bVar = (i9b) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = i9bVar.e;
                int i3 = i9bVar.d;
                long j = i9bVar.f;
                int i4 = i9bVar.c;
                if (j != 0) {
                    bv0 g = bv0.g(i4);
                    ArrayList arrayList3 = g.k(j).a[i3];
                    int size = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList3.get(i5);
                        i5++;
                        int i6 = e9b.b;
                        v6f M2 = v6f.M(e9b.class);
                        M2.H = (TL_stars.StarsTransaction) obj4;
                        M2.r = true;
                        arrayList2.add(M2);
                    }
                    if (!g.k(j).e[i3]) {
                        arrayList2.add(v6f.q(arrayList2.size(), 7));
                        arrayList2.add(v6f.q(arrayList2.size(), 7));
                        arrayList2.add(v6f.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    h7b v = h7b.v(i4, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && l95.c(i4)) {
                        if (i9bVar.n == null) {
                            i9bVar.n = new q0f();
                        }
                        i9bVar.r = c.F(i4).A();
                        ArrayList arrayList4 = arrayListArr[i3];
                        q0f q0fVar = i9bVar.n;
                        k95 k95Var = l95.b[i4];
                        String A = c.F(i4).A();
                        HashSet hashSet = q0fVar.a;
                        HashSet hashSet2 = q0fVar.a;
                        HashMap hashMap = q0fVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (A != null && !A.isEmpty()) {
                            hashSet2.add(A);
                        }
                        hashMap.clear();
                        q0fVar.b(4, new ArrayList(hashSet2));
                        if (k95Var == null || k95Var.g != null) {
                            cls = e9b.class;
                        } else {
                            cls = e9b.class;
                            if (System.currentTimeMillis() - k95Var.e <= 600000 && i3 != 1) {
                                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                                wallettransaction.id = "earnings:" + k95Var.b;
                                wallettransaction.pending = true;
                                wallettransaction.amount = k95Var.c;
                                wallettransaction.date = k95Var.d;
                                wallettransaction.peer = new n0f(A);
                                arrayList2.add(p0f.i(wallettransaction, q0fVar));
                            }
                        }
                        HashSet e = l95.e(i4);
                        int size2 = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            int i8 = i7 + 1;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) arrayList4.get(i7);
                            String str3 = starsTransaction.id;
                            if (str3 == null || ((!e.contains(str3) && (k95Var == null || !starsTransaction.id.equals(k95Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList4;
                                i2 = i3;
                                int i9 = e9b.b;
                                v6f M3 = v6f.M(cls);
                                M3.H = starsTransaction;
                                M3.r = false;
                                arrayList2.add(M3);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder("earnings:");
                                sb.append((k95Var == null || !starsTransaction.id.equals(k95Var.g)) ? starsTransaction.id : k95Var.b);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = starsTransaction.pending && !starsTransaction.failed;
                                wallettransaction2.failed = starsTransaction.failed;
                                arrayList = arrayList4;
                                i2 = i3;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new n0f(A);
                                arrayList2.add(p0f.i(wallettransaction2, q0fVar));
                            }
                            i3 = i2;
                            i7 = i8;
                            arrayList4 = arrayList;
                        }
                        i = i3;
                    } else {
                        i = i3;
                        ArrayList arrayList5 = arrayListArr[i];
                        int size3 = arrayList5.size();
                        int i10 = 0;
                        while (i10 < size3) {
                            Object obj5 = arrayList5.get(i10);
                            i10++;
                            int i11 = e9b.b;
                            v6f M4 = v6f.M(e9b.class);
                            M4.H = (TL_stars.StarsTransaction) obj5;
                            M4.r = false;
                            arrayList2.add(M4);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(v6f.q(arrayList2.size(), 7));
                        arrayList2.add(v6f.q(arrayList2.size(), 7));
                        arrayList2.add(v6f.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                meb mebVar = (meb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                mebVar.p1.setText(charSequence);
                tce tceVar = new tce();
                tceVar.stickerset = zz6.c0(mebVar.L1.set);
                tceVar.title = charSequence.toString();
                ConnectionsManager.getInstance(t9f.w0).sendRequest(tceVar, new ii1((ubf) obj2, b2));
                break;
            case 2:
                uib uibVar = (uib) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (uibVar.b2 || uibVar.a2 != null) {
                    d5d d5dVar = uibVar.a2;
                    pib pibVar = new pib(uibVar, (byte) 0);
                    int i12 = sib.b;
                    v6f M5 = v6f.M(sib.class);
                    M5.H = d5dVar;
                    M5.E = pibVar;
                    arrayList6.add(M5);
                }
                arrayList6.add(v6f.k(uibVar.S1));
                arrayList6.add(v6f.D(1, null));
                v6f i13 = v6f.i(2, fj6.M0(2131744053, null));
                i13.N(uibVar.g2);
                arrayList6.add(i13);
                if (uibVar.g2) {
                    arrayList6.add(v6f.k(uibVar.T1));
                }
                arrayList6.add(v6f.D(3, null));
                arrayList6.add(v6f.k(uibVar.U1));
                break;
            case 3:
                rlb rlbVar = (rlb) obj3;
                Float f2 = (Float) obj2;
                long duration = rlbVar.b1.getDuration() < 100 ? rlbVar.O1.h0 : rlbVar.b1.getDuration();
                float floatValue = ((f2.floatValue() / 0.96f) * 0.04f) + f2.floatValue();
                fib fibVar = rlbVar.O1;
                float f3 = fibVar.a0;
                float f4 = fibVar.Z;
                float f5 = (f3 - f4) * floatValue;
                float f6 = duration;
                long j2 = (long) (f5 * f6);
                hlb hlbVar = rlbVar.b1;
                long j3 = (long) ((f4 * f6) + j2);
                rlbVar.Q1 = j3;
                hlbVar.m(j3);
                wkb wkbVar = rlbVar.z1;
                if (wkbVar != null) {
                    wkbVar.setCoverTime(rlbVar.Q1);
                }
                fib fibVar2 = rlbVar.O1;
                if (fibVar2 != null && fibVar2.g) {
                    fibVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((npb) obj3).h0((ArrayList) obj, (f8f) obj2);
                break;
            case 5:
                ((wfe) obj3).L0((ArrayList) obj, (f8f) obj2);
                break;
            case 6:
                vfe vfeVar = (vfe) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(v6f.k(vfeVar.S1));
                arrayList7.add(v6f.k(vfeVar.T1));
                break;
            case 7:
                ((jqe) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((cre) obj3).h0((ArrayList) obj, (f8f) obj2);
                break;
            case 9:
                pre preVar = (pre) obj3;
                z65 z65Var = preVar.I;
                Bitmap bitmap = (Bitmap) obj2;
                preVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                preVar.w = paint;
                Bitmap bitmap2 = preVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                preVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                nm.i(colorMatrix, yle.I.o() ? 0.05f : 0.25f);
                nm.h(colorMatrix, yle.I.o() ? -0.02f : -0.04f);
                preVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                preVar.x = new Matrix();
                z65Var.b(bitmap);
                vm0.d(z65Var, preVar.b);
                preVar.J.d();
                break;
            case 10:
                h2f h2fVar = (h2f) obj3;
                String str4 = (String) obj;
                Boolean bool = (Boolean) obj2;
                sn8 sn8Var = h2fVar.x1;
                g2f g2fVar = h2fVar.G1;
                if (str4 != null) {
                    h2fVar.N1 = false;
                    h2fVar.y1.setText(h2fVar.M0(str4));
                    h2fVar.S0();
                    g2fVar.D(sn8Var);
                    break;
                } else if (!h2fVar.L) {
                    if (h2fVar.N1) {
                        h2fVar.dismiss();
                        ex7.e().k(ex7.Y4, 1, fj6.M0(bool.booleanValue() ? 2131743362 : 2131743361, null));
                        break;
                    } else {
                        mob.w(null, bool.booleanValue() ? 2131743362 : 2131743361, new v41((FrameLayout) h2fVar.b, h2fVar.K0), null);
                        a2f a2fVar = h2fVar.v1.f;
                        String str5 = h2fVar.u1;
                        h2fVar.t1 = str5;
                        a2fVar.setText(h2f.H0(str5, null, null));
                        h2fVar.S0();
                        g2fVar.D(sn8Var);
                        break;
                    }
                }
                break;
            case 11:
                ((i8f) obj3).h0((ArrayList) obj, (f8f) obj2);
                break;
            case 12:
                r8f r8fVar = (r8f) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                q8f q8fVar = r8fVar.U1;
                q8f q8fVar2 = r8fVar.T1;
                if (q8fVar2 != null) {
                    ArrayList arrayList9 = q8fVar2.b;
                    if (!arrayList9.isEmpty()) {
                        arrayList8.add(v6f.u(-2, fj6.M0(2131749257, null)));
                        int size4 = arrayList9.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj6 = arrayList9.get(i14);
                            i14++;
                            arrayList8.add(p45.j((voc) obj6, false, false));
                        }
                    }
                    if (!q8fVar2.e) {
                        for (int i15 = 0; i15 < 3; i15++) {
                            v6f q = v6f.q(10 + i15, 35);
                            q.v = 1;
                            arrayList8.add(q);
                        }
                        break;
                    } else {
                        ArrayList arrayList10 = q8fVar.b;
                        if (!arrayList10.isEmpty()) {
                            arrayList8.add(v6f.u(-3, fj6.M0(2131749258, null)));
                            int size5 = arrayList10.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj7 = arrayList10.get(i16);
                                i16++;
                                arrayList8.add(p45.j((voc) obj7, false, false));
                            }
                        }
                        if (!q8fVar.e) {
                            for (int i17 = 0; i17 < 3; i17++) {
                                v6f q2 = v6f.q(20 + i17, 35);
                                q2.v = 1;
                                arrayList8.add(q2);
                            }
                            break;
                        } else if (arrayList9.isEmpty() && arrayList10.isEmpty()) {
                            arrayList8.add(v6f.g(fj6.M0(2131749878, null)));
                            break;
                        }
                    }
                }
                break;
            case 13:
                xaf xafVar = (xaf) obj3;
                ArrayList arrayList11 = (ArrayList) obj;
                ch9 ch9Var = xafVar.m1;
                ((f8f) obj2).J = true;
                waf wafVar = xafVar.R1;
                if (wafVar != null) {
                    arrayList11.add(v6f.F(nm.M(8.0f) + a.getCurrentActionBarHeight()));
                    int i18 = wafVar.b;
                    ArrayList arrayList12 = wafVar.i;
                    dbd dbdVar = wafVar.e;
                    k2d f7 = t9f.h(i18).f();
                    String r = faf.r(f7);
                    String M0 = fj6.M0(2131750397, null);
                    long j4 = wafVar.j;
                    ArrayList arrayList13 = arrayList12;
                    arrayList11.add(vaf.i(f7, r, M0, j4 == f7.id));
                    k2d k2dVar = wafVar.k;
                    if (k2dVar != null) {
                        arrayList11.add(vaf.i(k2dVar, faf.r(k2dVar), null, true));
                    }
                    boolean z2 = dbdVar.is_assigned_to_my_wallet;
                    if (!z2) {
                        String A2 = c.F(i18).A();
                        if (A2 == null) {
                            A2 = dbdVar.owner_address;
                        }
                        if (A2 != null && A2.length() >= 20) {
                            spannableStringBuilder = a45.X0(yle.u0(yle.s6, wafVar.f), A2);
                            arrayList11.add(vaf.i(null, fj6.M0(2131750396, null), spannableStringBuilder, z2));
                            yaf.a(wafVar, arrayList11, 2131750723, wafVar.g, "Subscribers");
                            yaf.a(wafVar, arrayList11, 2131750697, wafVar.h, "Members");
                            float f8 = 14.0f;
                            if (!arrayList13.isEmpty()) {
                                arrayList11.add(v6f.F(nm.M(14.0f)));
                                arrayList11.add(v6f.v(fj6.M0(2131750724, null)));
                                long e2 = zaf.e(i18, wafVar.d);
                                int size6 = arrayList13.size();
                                int i19 = 0;
                                while (i19 < size6) {
                                    ArrayList arrayList14 = arrayList13;
                                    Object obj8 = arrayList14.get(i19);
                                    int i20 = i19 + 1;
                                    k2d k2dVar2 = (k2d) obj8;
                                    float f9 = f8;
                                    arrayList11.add(vaf.i(k2dVar2, faf.r(k2dVar2), fj6.M0(k2dVar2.id == e2 ? 2131750423 : 2131750398, str2), j4 == k2dVar2.id));
                                    f8 = f9;
                                    i19 = i20;
                                    arrayList13 = arrayList14;
                                    str2 = null;
                                }
                            }
                            float f10 = f8;
                            arrayList11.add(v6f.F(nm.M(f10)));
                            int i21 = 0;
                            for (int i22 = 1; i22 < arrayList11.size(); i22++) {
                                v6f v6fVar = (v6f) arrayList11.get(i22);
                                if (v6fVar.J(vaf.class)) {
                                    f = 56.0f;
                                } else if (v6fVar.a == 28) {
                                    M = nm.M(f10);
                                    i21 += M;
                                } else {
                                    f = 40.0f;
                                }
                                M = nm.M(f);
                                i21 += M;
                            }
                            arrayList11.add(v6f.F(Math.max(0, nm.M(2.0f) + (((((ch9Var.getMeasuredHeight() <= 0 ? ch9Var.getMeasuredHeight() : nm.q.y) - ch9Var.getPaddingBottom()) - nm.m) - (nm.M(8.0f) + a.getCurrentActionBarHeight())) - i21))));
                            break;
                        }
                    }
                    spannableStringBuilder = null;
                    arrayList11.add(vaf.i(null, fj6.M0(2131750396, null), spannableStringBuilder, z2));
                    yaf.a(wafVar, arrayList11, 2131750723, wafVar.g, "Subscribers");
                    yaf.a(wafVar, arrayList11, 2131750697, wafVar.h, "Members");
                    float f82 = 14.0f;
                    if (!arrayList13.isEmpty()) {
                    }
                    float f102 = f82;
                    arrayList11.add(v6f.F(nm.M(f102)));
                    int i212 = 0;
                    while (i22 < arrayList11.size()) {
                    }
                    arrayList11.add(v6f.F(Math.max(0, nm.M(2.0f) + (((((ch9Var.getMeasuredHeight() <= 0 ? ch9Var.getMeasuredHeight() : nm.q.y) - ch9Var.getPaddingBottom()) - nm.m) - (nm.M(8.0f) + a.getCurrentActionBarHeight())) - i212))));
                }
                break;
            case 14:
                lqf lqfVar = (lqf) obj3;
                vjc vjcVar = (vjc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (vjcVar != null && !TextUtils.isEmpty(vjcVar.url)) {
                    lqfVar.a(null);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        f21.u(T.getContext(), vjcVar.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    lqfVar.a(str);
                    break;
                }
                break;
            case 15:
                wrf wrfVar = (wrf) obj3;
                j6d j6dVar = (j6d) obj;
                if (j6dVar != null) {
                    wrfVar.d1 = true;
                    wrfVar.e1 = j6dVar.has_password;
                    xa xaVar = wrfVar.a;
                    if (xaVar != null && (f8fVar = xaVar.j3) != null) {
                        f8fVar.O(true);
                        break;
                    }
                }
                break;
            case 16:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (tkd) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                ((pvf) obj3).h = false;
                break;
        }
    }
}
