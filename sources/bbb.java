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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_stickers_renameStickerSet;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bbb implements vpc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ bbb(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d5  */
    @Override // vpc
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
        jmc jmcVar;
        String str;
        byte b = this.a;
        byte b2 = 3;
        String str2 = null;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                cbb cbbVar = (cbb) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = cbbVar.e;
                int i3 = cbbVar.d;
                long j = cbbVar.f;
                int i4 = cbbVar.c;
                if (j != 0) {
                    pu0 g = pu0.g(i4);
                    ArrayList arrayList3 = g.k(j).a[i3];
                    int size = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList3.get(i5);
                        i5++;
                        int i6 = yab.b;
                        ykc M2 = ykc.M(yab.class);
                        M2.H = (TL_stars.StarsTransaction) obj4;
                        M2.r = true;
                        arrayList2.add(M2);
                    }
                    if (!g.k(j).e[i3]) {
                        arrayList2.add(ykc.q(arrayList2.size(), 7));
                        arrayList2.add(ykc.q(arrayList2.size(), 7));
                        arrayList2.add(ykc.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    a9b v = a9b.v(i4, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && f85.c(i4)) {
                        if (cbbVar.n == null) {
                            cbbVar.n = new ifc();
                        }
                        cbbVar.r = c.F(i4).A();
                        ArrayList arrayList4 = arrayListArr[i3];
                        ifc ifcVar = cbbVar.n;
                        e85 e85Var = f85.b[i4];
                        String A = c.F(i4).A();
                        HashSet hashSet = ifcVar.a;
                        HashSet hashSet2 = ifcVar.a;
                        HashMap hashMap = ifcVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (A != null && !A.isEmpty()) {
                            hashSet2.add(A);
                        }
                        hashMap.clear();
                        ifcVar.b(4, new ArrayList(hashSet2));
                        if (e85Var == null || e85Var.g != null) {
                            cls = yab.class;
                        } else {
                            cls = yab.class;
                            if (System.currentTimeMillis() - e85Var.e <= 600000 && i3 != 1) {
                                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                                wallettransaction.id = "earnings:" + e85Var.b;
                                wallettransaction.pending = true;
                                wallettransaction.amount = e85Var.c;
                                wallettransaction.date = e85Var.d;
                                wallettransaction.peer = new ffc(A);
                                arrayList2.add(hfc.i(wallettransaction, ifcVar));
                            }
                        }
                        HashSet e = f85.e(i4);
                        int size2 = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            int i8 = i7 + 1;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) arrayList4.get(i7);
                            String str3 = starsTransaction.id;
                            if (str3 == null || ((!e.contains(str3) && (e85Var == null || !starsTransaction.id.equals(e85Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList4;
                                i2 = i3;
                                int i9 = yab.b;
                                ykc M3 = ykc.M(cls);
                                M3.H = starsTransaction;
                                M3.r = false;
                                arrayList2.add(M3);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder("earnings:");
                                sb.append((e85Var == null || !starsTransaction.id.equals(e85Var.g)) ? starsTransaction.id : e85Var.b);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = starsTransaction.pending && !starsTransaction.failed;
                                wallettransaction2.failed = starsTransaction.failed;
                                arrayList = arrayList4;
                                i2 = i3;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new ffc(A);
                                arrayList2.add(hfc.i(wallettransaction2, ifcVar));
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
                            int i11 = yab.b;
                            ykc M4 = ykc.M(yab.class);
                            M4.H = (TL_stars.StarsTransaction) obj5;
                            M4.r = false;
                            arrayList2.add(M4);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(ykc.q(arrayList2.size(), 7));
                        arrayList2.add(ykc.q(arrayList2.size(), 7));
                        arrayList2.add(ykc.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                ngb ngbVar = (ngb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                ngbVar.m1.setText(charSequence);
                TLMethod_stickers_renameStickerSet tLMethod_stickers_renameStickerSet = new TLMethod_stickers_renameStickerSet();
                tLMethod_stickers_renameStickerSet.stickerset = uz6.c0(ngbVar.I1.set);
                tLMethod_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(znc.t0).sendRequest(tLMethod_stickers_renameStickerSet, new di1((cqc) obj2, b2));
                break;
            case 2:
                vkb vkbVar = (vkb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (vkbVar.Y1 || vkbVar.X1 != null) {
                    TLRPC.WebPage webPage = vkbVar.X1;
                    qkb qkbVar = new qkb(vkbVar, (byte) 0);
                    int i12 = tkb.b;
                    ykc M5 = ykc.M(tkb.class);
                    M5.H = webPage;
                    M5.E = qkbVar;
                    arrayList6.add(M5);
                }
                arrayList6.add(ykc.k(vkbVar.P1));
                arrayList6.add(ykc.D(1, null));
                ykc i13 = ykc.i(2, wi6.M0(2131744115, null));
                i13.N(vkbVar.d2);
                arrayList6.add(i13);
                if (vkbVar.d2) {
                    arrayList6.add(ykc.k(vkbVar.Q1));
                }
                arrayList6.add(ykc.D(3, null));
                arrayList6.add(ykc.k(vkbVar.R1));
                break;
            case 3:
                xnb xnbVar = (xnb) obj3;
                Float f2 = (Float) obj2;
                long duration = xnbVar.Y0.getDuration() < 100 ? xnbVar.L1.h0 : xnbVar.Y0.getDuration();
                float floatValue = ((f2.floatValue() / 0.96f) * 0.04f) + f2.floatValue();
                hkb hkbVar = xnbVar.L1;
                float f3 = hkbVar.a0;
                float f4 = hkbVar.Z;
                float f5 = (f3 - f4) * floatValue;
                float f6 = duration;
                long j2 = (long) (f5 * f6);
                nnb nnbVar = xnbVar.Y0;
                long j3 = (long) ((f4 * f6) + j2);
                xnbVar.N1 = j3;
                nnbVar.m(j3);
                bnb bnbVar = xnbVar.w1;
                if (bnbVar != null) {
                    bnbVar.setCoverTime(xnbVar.N1);
                }
                hkb hkbVar2 = xnbVar.L1;
                if (hkbVar2 != null && hkbVar2.g) {
                    hkbVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((orb) obj3).Z((ArrayList) obj, (jmc) obj2);
                break;
            case 5:
                ((hub) obj3).E0((ArrayList) obj, (jmc) obj2);
                break;
            case 6:
                gub gubVar = (gub) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(ykc.k(gubVar.P1));
                arrayList7.add(ykc.k(gubVar.Q1));
                break;
            case 7:
                ((e5c) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((x5c) obj3).Z((ArrayList) obj, (jmc) obj2);
                break;
            case 9:
                m6c m6cVar = (m6c) obj3;
                t55 t55Var = m6cVar.F;
                Bitmap bitmap = (Bitmap) obj2;
                m6cVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                m6cVar.w = paint;
                Bitmap bitmap2 = m6cVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                m6cVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                bm.i(colorMatrix, p0c.I.o() ? 0.05f : 0.25f);
                bm.h(colorMatrix, p0c.I.o() ? -0.02f : -0.04f);
                m6cVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                m6cVar.x = new Matrix();
                t55Var.b(bitmap);
                dm0.d(t55Var, m6cVar.b);
                m6cVar.G.d();
                break;
            case 10:
                qgc qgcVar = (qgc) obj3;
                String str4 = (String) obj;
                Boolean bool = (Boolean) obj2;
                agc agcVar = qgcVar.u1;
                pgc pgcVar = qgcVar.D1;
                if (str4 != null) {
                    qgcVar.K1 = false;
                    qgcVar.v1.setText(qgcVar.J0(str4));
                    pgcVar.D(agcVar);
                    break;
                } else if (!qgcVar.I) {
                    if (qgcVar.K1) {
                        qgcVar.dismiss();
                        xw7.e().k(xw7.X4, 1, wi6.M0(bool.booleanValue() ? 2131743424 : 2131743423, null));
                        break;
                    } else {
                        m0c.x(null, bool.booleanValue() ? 2131743424 : 2131743423, new j41((FrameLayout) qgcVar.b, qgcVar.H0), null);
                        lgc lgcVar = qgcVar.s1.e;
                        String str5 = qgcVar.r1;
                        qgcVar.q1 = str5;
                        lgcVar.setText(qgc.G0(str5, null, null));
                        pgcVar.D(agcVar);
                        break;
                    }
                }
                break;
            case 11:
                ((lmc) obj3).Z((ArrayList) obj, (jmc) obj2);
                break;
            case 12:
                wmc wmcVar = (wmc) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                vmc vmcVar = wmcVar.R1;
                vmc vmcVar2 = wmcVar.Q1;
                if (vmcVar2 != null) {
                    ArrayList arrayList9 = vmcVar2.b;
                    if (!arrayList9.isEmpty()) {
                        arrayList8.add(ykc.u(-2, wi6.M0(2131749287, null)));
                        int size4 = arrayList9.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj6 = arrayList9.get(i14);
                            i14++;
                            arrayList8.add(t35.j((TL_stars.SavedStarGift) obj6, false, false));
                        }
                    }
                    if (!vmcVar2.e) {
                        for (int i15 = 0; i15 < 3; i15++) {
                            ykc q = ykc.q(10 + i15, 35);
                            q.v = 1;
                            arrayList8.add(q);
                        }
                        break;
                    } else {
                        ArrayList arrayList10 = vmcVar.b;
                        if (!arrayList10.isEmpty()) {
                            arrayList8.add(ykc.u(-3, wi6.M0(2131749288, null)));
                            int size5 = arrayList10.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj7 = arrayList10.get(i16);
                                i16++;
                                arrayList8.add(t35.j((TL_stars.SavedStarGift) obj7, false, false));
                            }
                        }
                        if (!vmcVar.e) {
                            for (int i17 = 0; i17 < 3; i17++) {
                                ykc q2 = ykc.q(20 + i17, 35);
                                q2.v = 1;
                                arrayList8.add(q2);
                            }
                            break;
                        } else if (arrayList9.isEmpty() && arrayList10.isEmpty()) {
                            arrayList8.add(ykc.g(wi6.M0(2131749912, null)));
                            break;
                        }
                    }
                }
                break;
            case 13:
                dpc dpcVar = (dpc) obj3;
                ArrayList arrayList11 = (ArrayList) obj;
                bi9 bi9Var = dpcVar.j1;
                ((jmc) obj2).G = true;
                cpc cpcVar = dpcVar.O1;
                if (cpcVar != null) {
                    arrayList11.add(ykc.F(bm.M(8.0f) + a.getCurrentActionBarHeight()));
                    int i18 = cpcVar.b;
                    ArrayList arrayList12 = cpcVar.i;
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = cpcVar.e;
                    TLRPC.User f7 = znc.h(i18).f();
                    String r = moc.r(f7);
                    String M0 = wi6.M0(2131750431, null);
                    long j4 = cpcVar.j;
                    ArrayList arrayList13 = arrayList12;
                    arrayList11.add(bpc.i(f7, r, M0, j4 == f7.id));
                    TLRPC.User user = cpcVar.k;
                    if (user != null) {
                        arrayList11.add(bpc.i(user, moc.r(user), null, true));
                    }
                    boolean z2 = tL_collectibleInfo.is_assigned_to_my_wallet;
                    if (!z2) {
                        String A2 = c.F(i18).A();
                        if (A2 == null) {
                            A2 = tL_collectibleInfo.owner_address;
                        }
                        if (A2 != null && A2.length() >= 20) {
                            spannableStringBuilder = e35.X0(p0c.u0(p0c.s6, cpcVar.f), A2);
                            arrayList11.add(bpc.i(null, wi6.M0(2131750430, null), spannableStringBuilder, z2));
                            epc.a(cpcVar, arrayList11, 2131750756, cpcVar.g, "Subscribers");
                            epc.a(cpcVar, arrayList11, 2131750730, cpcVar.h, "Members");
                            float f8 = 14.0f;
                            if (!arrayList13.isEmpty()) {
                                arrayList11.add(ykc.F(bm.M(14.0f)));
                                arrayList11.add(ykc.v(wi6.M0(2131750757, null)));
                                long e2 = fpc.e(i18, cpcVar.d);
                                int size6 = arrayList13.size();
                                int i19 = 0;
                                while (i19 < size6) {
                                    ArrayList arrayList14 = arrayList13;
                                    Object obj8 = arrayList14.get(i19);
                                    int i20 = i19 + 1;
                                    TLRPC.User user2 = (TLRPC.User) obj8;
                                    float f9 = f8;
                                    arrayList11.add(bpc.i(user2, moc.r(user2), wi6.M0(user2.id == e2 ? 2131750456 : 2131750432, str2), j4 == user2.id));
                                    f8 = f9;
                                    i19 = i20;
                                    arrayList13 = arrayList14;
                                    str2 = null;
                                }
                            }
                            float f10 = f8;
                            arrayList11.add(ykc.F(bm.M(f10)));
                            int i21 = 0;
                            for (int i22 = 1; i22 < arrayList11.size(); i22++) {
                                ykc ykcVar = (ykc) arrayList11.get(i22);
                                if (ykcVar.J(bpc.class)) {
                                    f = 56.0f;
                                } else if (ykcVar.a == 28) {
                                    M = bm.M(f10);
                                    i21 += M;
                                } else {
                                    f = 40.0f;
                                }
                                M = bm.M(f);
                                i21 += M;
                            }
                            arrayList11.add(ykc.F(Math.max(0, bm.M(2.0f) + (((((bi9Var.getMeasuredHeight() <= 0 ? bi9Var.getMeasuredHeight() : bm.q.y) - bi9Var.getPaddingBottom()) - bm.m) - (bm.M(8.0f) + a.getCurrentActionBarHeight())) - i21))));
                            break;
                        }
                    }
                    spannableStringBuilder = null;
                    arrayList11.add(bpc.i(null, wi6.M0(2131750430, null), spannableStringBuilder, z2));
                    epc.a(cpcVar, arrayList11, 2131750756, cpcVar.g, "Subscribers");
                    epc.a(cpcVar, arrayList11, 2131750730, cpcVar.h, "Members");
                    float f82 = 14.0f;
                    if (!arrayList13.isEmpty()) {
                    }
                    float f102 = f82;
                    arrayList11.add(ykc.F(bm.M(f102)));
                    int i212 = 0;
                    while (i22 < arrayList11.size()) {
                    }
                    arrayList11.add(ykc.F(Math.max(0, bm.M(2.0f) + (((((bi9Var.getMeasuredHeight() <= 0 ? bi9Var.getMeasuredHeight() : bm.q.y) - bi9Var.getPaddingBottom()) - bm.m) - (bm.M(8.0f) + a.getCurrentActionBarHeight())) - i212))));
                }
                break;
            case 14:
                s4d s4dVar = (s4d) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    s4dVar.a1 = true;
                    s4dVar.b1 = password.has_password;
                    za zaVar = s4dVar.a;
                    if (zaVar != null && (jmcVar = zaVar.g3) != null) {
                        jmcVar.O(true);
                        break;
                    }
                }
                break;
            case 15:
                h3d h3dVar = (h3d) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    h3dVar.a(null);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        s11.u(T.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    h3dVar.a(str);
                    break;
                }
                break;
            case 16:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                ((m8d) obj3).h = false;
                break;
        }
    }
}
