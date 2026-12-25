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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class aib implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ aib(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01d5  */
    @Override // vwc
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
        jtc jtcVar;
        byte b = this.a;
        byte b2 = 3;
        String str2 = null;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                bib bibVar = (bib) obj3;
                ArrayList arrayList2 = (ArrayList) obj;
                boolean z = bibVar.e;
                int i3 = bibVar.d;
                long j = bibVar.f;
                int i4 = bibVar.c;
                if (j != 0) {
                    fw0 g = fw0.g(i4);
                    ArrayList arrayList3 = g.k(j).a[i3];
                    int size = arrayList3.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj4 = arrayList3.get(i5);
                        i5++;
                        int i6 = xhb.b;
                        yrc M2 = yrc.M(xhb.class);
                        M2.H = (TL_stars.StarsTransaction) obj4;
                        M2.r = true;
                        arrayList2.add(M2);
                    }
                    if (!g.k(j).e[i3]) {
                        arrayList2.add(yrc.q(arrayList2.size(), 7));
                        arrayList2.add(yrc.q(arrayList2.size(), 7));
                        arrayList2.add(yrc.q(arrayList2.size(), 7));
                        break;
                    }
                } else {
                    zfb v = zfb.v(i4, z);
                    ArrayList[] arrayListArr = v.q;
                    if (z && qd5.c(i4)) {
                        if (bibVar.n == null) {
                            bibVar.n = new zlc();
                        }
                        bibVar.r = c.F(i4).A();
                        ArrayList arrayList4 = arrayListArr[i3];
                        zlc zlcVar = bibVar.n;
                        pd5 pd5Var = qd5.b[i4];
                        String A = c.F(i4).A();
                        HashSet hashSet = zlcVar.a;
                        HashSet hashSet2 = zlcVar.a;
                        HashMap hashMap = zlcVar.b;
                        hashSet.clear();
                        hashMap.clear();
                        if (A != null && !A.isEmpty()) {
                            hashSet2.add(A);
                        }
                        hashMap.clear();
                        zlcVar.b(4, new ArrayList(hashSet2));
                        if (pd5Var == null || pd5Var.g != null) {
                            cls = xhb.class;
                        } else {
                            cls = xhb.class;
                            if (System.currentTimeMillis() - pd5Var.e <= 600000 && i3 != 1) {
                                TL_wallet.walletTransaction wallettransaction = new TL_wallet.walletTransaction();
                                wallettransaction.id = "earnings:" + pd5Var.b;
                                wallettransaction.pending = true;
                                wallettransaction.amount = pd5Var.c;
                                wallettransaction.date = pd5Var.d;
                                wallettransaction.peer = new wlc(A);
                                arrayList2.add(ylc.i(wallettransaction, zlcVar));
                            }
                        }
                        HashSet e = qd5.e(i4);
                        int size2 = arrayList4.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            int i8 = i7 + 1;
                            TL_stars.StarsTransaction starsTransaction = (TL_stars.StarsTransaction) arrayList4.get(i7);
                            String str3 = starsTransaction.id;
                            if (str3 == null || ((!e.contains(str3) && (pd5Var == null || !starsTransaction.id.equals(pd5Var.g))) || starsTransaction.amount == null)) {
                                arrayList = arrayList4;
                                i2 = i3;
                                int i9 = xhb.b;
                                yrc M3 = yrc.M(cls);
                                M3.H = starsTransaction;
                                M3.r = false;
                                arrayList2.add(M3);
                            } else {
                                TL_wallet.walletTransaction wallettransaction2 = new TL_wallet.walletTransaction();
                                StringBuilder sb = new StringBuilder("earnings:");
                                sb.append((pd5Var == null || !starsTransaction.id.equals(pd5Var.g)) ? starsTransaction.id : pd5Var.b);
                                wallettransaction2.id = sb.toString();
                                wallettransaction2.pending = starsTransaction.pending && !starsTransaction.failed;
                                wallettransaction2.failed = starsTransaction.failed;
                                arrayList = arrayList4;
                                i2 = i3;
                                wallettransaction2.amount = Math.abs(starsTransaction.amount.amount);
                                wallettransaction2.date = starsTransaction.date;
                                wallettransaction2.peer = new wlc(A);
                                arrayList2.add(ylc.i(wallettransaction2, zlcVar));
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
                            int i11 = xhb.b;
                            yrc M4 = yrc.M(xhb.class);
                            M4.H = (TL_stars.StarsTransaction) obj5;
                            M4.r = false;
                            arrayList2.add(M4);
                        }
                    }
                    if (!v.u[i]) {
                        arrayList2.add(yrc.q(arrayList2.size(), 7));
                        arrayList2.add(yrc.q(arrayList2.size(), 7));
                        arrayList2.add(yrc.q(arrayList2.size(), 7));
                        break;
                    }
                }
                break;
            case 1:
                jnb jnbVar = (jnb) obj3;
                CharSequence charSequence = (CharSequence) obj;
                jnbVar.p1.setText(charSequence);
                TLMethod_stickers_renameStickerSet tLMethod_stickers_renameStickerSet = new TLMethod_stickers_renameStickerSet();
                tLMethod_stickers_renameStickerSet.stickerset = i57.c0(jnbVar.L1.set);
                tLMethod_stickers_renameStickerSet.title = charSequence.toString();
                ConnectionsManager.getInstance(yuc.w0).sendRequest(tLMethod_stickers_renameStickerSet, new wj1((cxc) obj2, b2));
                break;
            case 2:
                srb srbVar = (srb) obj3;
                ArrayList arrayList6 = (ArrayList) obj;
                if (srbVar.b2 || srbVar.a2 != null) {
                    TLRPC.WebPage webPage = srbVar.a2;
                    nrb nrbVar = new nrb(srbVar, (byte) 0);
                    int i12 = qrb.b;
                    yrc M5 = yrc.M(qrb.class);
                    M5.H = webPage;
                    M5.E = nrbVar;
                    arrayList6.add(M5);
                }
                arrayList6.add(yrc.k(srbVar.S1));
                arrayList6.add(yrc.D(1, null));
                yrc i13 = yrc.i(2, uo6.M0(2131744087, null));
                i13.N(srbVar.g2);
                arrayList6.add(i13);
                if (srbVar.g2) {
                    arrayList6.add(yrc.k(srbVar.T1));
                }
                arrayList6.add(yrc.D(3, null));
                arrayList6.add(yrc.k(srbVar.U1));
                break;
            case 3:
                uub uubVar = (uub) obj3;
                Float f2 = (Float) obj2;
                long duration = uubVar.b1.getDuration() < 100 ? uubVar.O1.h0 : uubVar.b1.getDuration();
                float floatValue = ((f2.floatValue() / 0.96f) * 0.04f) + f2.floatValue();
                crb crbVar = uubVar.O1;
                float f3 = crbVar.a0;
                float f4 = crbVar.Z;
                float f5 = (f3 - f4) * floatValue;
                float f6 = duration;
                long j2 = (long) (f5 * f6);
                jub jubVar = uubVar.b1;
                long j3 = (long) ((f4 * f6) + j2);
                uubVar.Q1 = j3;
                jubVar.m(j3);
                ytb ytbVar = uubVar.z1;
                if (ytbVar != null) {
                    ytbVar.setCoverTime(uubVar.Q1);
                }
                crb crbVar2 = uubVar.O1;
                if (crbVar2 != null && crbVar2.g) {
                    crbVar2.j = true;
                    break;
                }
                break;
            case 4:
                ((dyb) obj3).g0((ArrayList) obj, (jtc) obj2);
                break;
            case 5:
                ((x0c) obj3).L0((ArrayList) obj, (jtc) obj2);
                break;
            case 6:
                w0c w0cVar = (w0c) obj3;
                ArrayList arrayList7 = (ArrayList) obj;
                arrayList7.add(yrc.k(w0cVar.S1));
                arrayList7.add(yrc.k(w0cVar.T1));
                break;
            case 7:
                ((rbc) obj3).b((short[]) obj, ((Integer) obj2).intValue());
                break;
            case 8:
                ((lcc) obj3).g0((ArrayList) obj, (jtc) obj2);
                break;
            case 9:
                adc adcVar = (adc) obj3;
                eb5 eb5Var = adcVar.I;
                Bitmap bitmap = (Bitmap) obj2;
                adcVar.r = (Bitmap) obj;
                Paint paint = new Paint(1);
                adcVar.w = paint;
                Bitmap bitmap2 = adcVar.r;
                Shader.TileMode tileMode = Shader.TileMode.CLAMP;
                BitmapShader bitmapShader = new BitmapShader(bitmap2, tileMode, tileMode);
                adcVar.s = bitmapShader;
                paint.setShader(bitmapShader);
                ColorMatrix colorMatrix = new ColorMatrix();
                cn.i(colorMatrix, d7c.I.o() ? 0.05f : 0.25f);
                cn.h(colorMatrix, d7c.I.o() ? -0.02f : -0.04f);
                adcVar.w.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
                adcVar.x = new Matrix();
                eb5Var.b(bitmap);
                un0.d(eb5Var, adcVar.b);
                adcVar.J.d();
                break;
            case 10:
                onc oncVar = (onc) obj3;
                String str4 = (String) obj;
                Boolean bool = (Boolean) obj2;
                ymc ymcVar = oncVar.x1;
                nnc nncVar = oncVar.G1;
                if (str4 != null) {
                    oncVar.N1 = false;
                    oncVar.y1.setText(oncVar.J0(str4));
                    nncVar.D(ymcVar);
                    break;
                } else if (!oncVar.L) {
                    if (oncVar.N1) {
                        oncVar.dismiss();
                        v28.e().k(v28.Y4, 1, uo6.M0(bool.booleanValue() ? 2131743396 : 2131743395, null));
                        break;
                    } else {
                        bxb.v(null, bool.booleanValue() ? 2131743396 : 2131743395, new b61((FrameLayout) oncVar.b, oncVar.K0), null);
                        jnc jncVar = oncVar.v1.e;
                        String str5 = oncVar.u1;
                        oncVar.t1 = str5;
                        jncVar.setText(onc.G0(str5, null, null));
                        nncVar.D(ymcVar);
                        break;
                    }
                }
                break;
            case 11:
                ((ltc) obj3).g0((ArrayList) obj, (jtc) obj2);
                break;
            case 12:
                vtc vtcVar = (vtc) obj3;
                ArrayList arrayList8 = (ArrayList) obj;
                utc utcVar = vtcVar.U1;
                utc utcVar2 = vtcVar.T1;
                if (utcVar2 != null) {
                    ArrayList arrayList9 = utcVar2.b;
                    if (!arrayList9.isEmpty()) {
                        arrayList8.add(yrc.u(-2, uo6.M0(2131749257, null)));
                        int size4 = arrayList9.size();
                        int i14 = 0;
                        while (i14 < size4) {
                            Object obj6 = arrayList9.get(i14);
                            i14++;
                            arrayList8.add(t85.j((TL_stars.SavedStarGift) obj6, false, false));
                        }
                    }
                    if (!utcVar2.e) {
                        for (int i15 = 0; i15 < 3; i15++) {
                            yrc q = yrc.q(10 + i15, 35);
                            q.v = 1;
                            arrayList8.add(q);
                        }
                        break;
                    } else {
                        ArrayList arrayList10 = utcVar.b;
                        if (!arrayList10.isEmpty()) {
                            arrayList8.add(yrc.u(-3, uo6.M0(2131749258, null)));
                            int size5 = arrayList10.size();
                            int i16 = 0;
                            while (i16 < size5) {
                                Object obj7 = arrayList10.get(i16);
                                i16++;
                                arrayList8.add(t85.j((TL_stars.SavedStarGift) obj7, false, false));
                            }
                        }
                        if (!utcVar.e) {
                            for (int i17 = 0; i17 < 3; i17++) {
                                yrc q2 = yrc.q(20 + i17, 35);
                                q2.v = 1;
                                arrayList8.add(q2);
                            }
                            break;
                        } else if (arrayList9.isEmpty() && arrayList10.isEmpty()) {
                            arrayList8.add(yrc.g(uo6.M0(2131749878, null)));
                            break;
                        }
                    }
                }
                break;
            case 13:
                ewc ewcVar = (ewc) obj3;
                ArrayList arrayList11 = (ArrayList) obj;
                un9 un9Var = ewcVar.m1;
                ((jtc) obj2).J = true;
                dwc dwcVar = ewcVar.R1;
                if (dwcVar != null) {
                    arrayList11.add(yrc.F(cn.M(8.0f) + a.getCurrentActionBarHeight()));
                    int i18 = dwcVar.b;
                    ArrayList arrayList12 = dwcVar.i;
                    TL_fragment.TL_collectibleInfo tL_collectibleInfo = dwcVar.e;
                    TLRPC.User f7 = yuc.h(i18).f();
                    String r = lvc.r(f7);
                    String M0 = uo6.M0(2131750397, null);
                    long j4 = dwcVar.j;
                    ArrayList arrayList13 = arrayList12;
                    arrayList11.add(cwc.i(f7, r, M0, j4 == f7.id));
                    TLRPC.User user = dwcVar.k;
                    if (user != null) {
                        arrayList11.add(cwc.i(user, lvc.r(user), null, true));
                    }
                    boolean z2 = tL_collectibleInfo.is_assigned_to_my_wallet;
                    if (!z2) {
                        String A2 = c.F(i18).A();
                        if (A2 == null) {
                            A2 = tL_collectibleInfo.owner_address;
                        }
                        if (A2 != null && A2.length() >= 20) {
                            spannableStringBuilder = e85.X0(d7c.u0(d7c.s6, dwcVar.f), A2);
                            arrayList11.add(cwc.i(null, uo6.M0(2131750396, null), spannableStringBuilder, z2));
                            fwc.a(dwcVar, arrayList11, 2131750723, dwcVar.g, "Subscribers");
                            fwc.a(dwcVar, arrayList11, 2131750697, dwcVar.h, "Members");
                            float f8 = 14.0f;
                            if (!arrayList13.isEmpty()) {
                                arrayList11.add(yrc.F(cn.M(14.0f)));
                                arrayList11.add(yrc.v(uo6.M0(2131750724, null)));
                                long e2 = gwc.e(i18, dwcVar.d);
                                int size6 = arrayList13.size();
                                int i19 = 0;
                                while (i19 < size6) {
                                    ArrayList arrayList14 = arrayList13;
                                    Object obj8 = arrayList14.get(i19);
                                    int i20 = i19 + 1;
                                    TLRPC.User user2 = (TLRPC.User) obj8;
                                    float f9 = f8;
                                    arrayList11.add(cwc.i(user2, lvc.r(user2), uo6.M0(user2.id == e2 ? 2131750423 : 2131750398, str2), j4 == user2.id));
                                    f8 = f9;
                                    i19 = i20;
                                    arrayList13 = arrayList14;
                                    str2 = null;
                                }
                            }
                            float f10 = f8;
                            arrayList11.add(yrc.F(cn.M(f10)));
                            int i21 = 0;
                            for (int i22 = 1; i22 < arrayList11.size(); i22++) {
                                yrc yrcVar = (yrc) arrayList11.get(i22);
                                if (yrcVar.J(cwc.class)) {
                                    f = 56.0f;
                                } else if (yrcVar.a == 28) {
                                    M = cn.M(f10);
                                    i21 += M;
                                } else {
                                    f = 40.0f;
                                }
                                M = cn.M(f);
                                i21 += M;
                            }
                            arrayList11.add(yrc.F(Math.max(0, cn.M(2.0f) + (((((un9Var.getMeasuredHeight() <= 0 ? un9Var.getMeasuredHeight() : cn.q.y) - un9Var.getPaddingBottom()) - cn.m) - (cn.M(8.0f) + a.getCurrentActionBarHeight())) - i21))));
                            break;
                        }
                    }
                    spannableStringBuilder = null;
                    arrayList11.add(cwc.i(null, uo6.M0(2131750396, null), spannableStringBuilder, z2));
                    fwc.a(dwcVar, arrayList11, 2131750723, dwcVar.g, "Subscribers");
                    fwc.a(dwcVar, arrayList11, 2131750697, dwcVar.h, "Members");
                    float f82 = 14.0f;
                    if (!arrayList13.isEmpty()) {
                    }
                    float f102 = f82;
                    arrayList11.add(yrc.F(cn.M(f102)));
                    int i212 = 0;
                    while (i22 < arrayList11.size()) {
                    }
                    arrayList11.add(yrc.F(Math.max(0, cn.M(2.0f) + (((((un9Var.getMeasuredHeight() <= 0 ? un9Var.getMeasuredHeight() : cn.q.y) - un9Var.getPaddingBottom()) - cn.m) - (cn.M(8.0f) + a.getCurrentActionBarHeight())) - i212))));
                }
                break;
            case 14:
                nbd nbdVar = (nbd) obj3;
                TL_toncenter.onrampSession onrampsession = (TL_toncenter.onrampSession) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (onrampsession != null && !TextUtils.isEmpty(onrampsession.url)) {
                    nbdVar.a(null);
                    e T = LaunchActivity.T();
                    if (T != null) {
                        k31.u(T.getContext(), onrampsession.url);
                        break;
                    }
                } else {
                    if (tL_error == null || (str = tL_error.text) == null) {
                        str = "NO_SESSION";
                    }
                    nbdVar.a(str);
                    break;
                }
                break;
            case 15:
                ycd ycdVar = (ycd) obj3;
                TL_account.Password password = (TL_account.Password) obj;
                if (password != null) {
                    ycdVar.d1 = true;
                    ycdVar.e1 = password.has_password;
                    za zaVar = ycdVar.a;
                    if (zaVar != null && (jtcVar = zaVar.j3) != null) {
                        jtcVar.O(true);
                        break;
                    }
                }
                break;
            case 16:
                WalletEngine2.HttpTransport.lambda$execute$0((org.telegram.ui.Wallet.e) obj3, (TL_toncenter.apiResponse) obj, (TLRPC.TL_error) obj2);
                break;
            default:
                ((tgd) obj3).h = false;
                break;
        }
    }
}
