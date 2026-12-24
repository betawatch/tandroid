// default package

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Base64;
import android.util.SparseArray;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_account_sendVerifyEmailCode;
import org.telegram.tlgen.TLMethod_account_verifyEmail;
import org.telegram.tlgen.TLMethod_auth_resendCode;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.tlgen.TLMethod_phone_exportGroupCallInvite;
import org.telegram.tlgen.TLMethod_stats_loadAsyncGraph;
import org.telegram.tlgen.TLMethod_wallet_sendTransfer;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.p;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ n25(jg5 jg5Var, de deVar, TLObject tLObject, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = jg5Var;
        this.e = deVar;
        this.d = tLObject;
        this.f = tLMethod_phone_exportGroupCallInvite;
        this.b = tL_error;
    }

    private final void a() {
        long j;
        en7 en7Var = (en7) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        kp6 kp6Var = (kp6) this.b;
        en7Var.getMessagesController().m4(arrayList, true);
        en7Var.getMessagesController().f4(arrayList2, true);
        en7Var.getMessagesController().j4(arrayList3);
        for (int i = 0; i < kp6Var.m(); i++) {
            long j2 = kp6Var.j(i);
            an7 an7Var = (an7) kp6Var.n(i);
            if (en7Var.getMessagesController().w2(j2) || en7Var.u0(8, j2) || en7Var.getMessagesController().D2(j2)) {
                pk7 messagesController = en7Var.getMessagesController();
                j = j2;
                en7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new bh2((Object) messagesStorage, j, (Object) new sh7(messagesController, j), (byte) 5));
            } else {
                j = j2;
            }
            int i2 = an7Var.a;
            en7Var.getMessagesController().t3(j, i2, i2, an7Var.b, false, 0L, an7Var.c, true, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:286:0x0705, code lost:
    
        if ("THEME_FORMAT_INVALID".equals(r0.text) != false) goto L228;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:336:0x08ba  */
    /* JADX WARN: Removed duplicated region for block: B:338:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        y95 y95Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        ImageReceiver imageReceiver;
        fn fnVar;
        TLRPC.TL_wallPaper tL_wallPaper;
        p pVar;
        j41 d;
        int i;
        int i2;
        int i3;
        int i4;
        byte b4 = 2;
        String str2 = null;
        final byte b5 = 1;
        final byte b6 = 0;
        r13 = 0;
        byte b7 = 0;
        switch (this.a) {
            case 0:
                s25 s25Var = (s25) this.c;
                r11 r11Var = (r11) this.d;
                de deVar = (de) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) this.f;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                y2b y2bVar = s25Var.z1;
                if (y2bVar != null) {
                    y2bVar.run();
                }
                r11Var.c(false);
                deVar.dismiss();
                s25Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (updates == null) {
                        j41.b0(T).g0(tL_error, false);
                        return;
                    }
                    b41 I = j41.b0(T).I(R.raw.forward, wi6.M0(2131749578, null), bm.W2(wi6.a0(null, null, 2131749579, s25Var.j1, qi3.s(s25Var.k1))));
                    I.u = true;
                    I.j();
                    return;
                }
                return;
            case 1:
                e35 e35Var = (e35) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                iy0 iy0Var = e35Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    b41 Q = new j41(iy0Var, e35Var.H0).Q(R.raw.contact_check, 36, wi6.M0(2131746450, null));
                    Q.j = 5000;
                    Q.j();
                    return;
                }
                if (userFull != null) {
                    int i5 = userFull.flags2;
                    if (tL_birthday == null) {
                        userFull.flags2 = i5 & (-33);
                    } else {
                        userFull.flags2 = i5 | 32;
                    }
                    userFull.birthday = tL_birthday;
                    en7.a0(e35Var.a).p2(userFull, false);
                }
                if (tL_error2 == null || (str = tL_error2.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    xu2.u(null, 2131743356, new j41(iy0Var, e35Var.H0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e35Var.H0, e35Var.getContext());
                    alertDialog$Builder.a.S = wi6.M0(2131746446, null);
                    alertDialog$Builder.a.U = wi6.M0(2131746447, null);
                    o40.v(null, 2131747424, alertDialog$Builder, null);
                }
                e35Var.e2.O(true);
                return;
            case 2:
                c cVar = (c) this.c;
                j95 j95Var = (j95) this.d;
                de deVar2 = (de) this.e;
                p85 p85Var = (p85) this.f;
                String str3 = (String) this.b;
                try {
                    deVar2.dismiss();
                    if (j95Var != null && !j95Var.e()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (y95Var = cVar.c) != null && !y95Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(znc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, j95Var, null);
                        }
                    }
                    p85Var.a(j95Var, str3);
                    if (j95Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (j95Var != null) {
                        j95Var.close();
                    }
                }
            case 3:
                j95 j95Var2 = (j95) this.c;
                lb5 lb5Var = (lb5) this.d;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.e;
                w85 w85Var = (w85) this.f;
                hb5 hb5Var = (hb5) this.b;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(j95Var2, lb5Var.a, lb5Var.h, lb5Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = pb5.h("decrypt challenge", e);
                    bArr = null;
                }
                bm.g3(new hp1(bArr, w85Var, h, hb5Var, (byte) 27));
                return;
            case 4:
                pb5 pb5Var = (pb5) this.c;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) this.d;
                lb5 lb5Var2 = (lb5) this.e;
                cqc cqcVar = (cqc) this.f;
                j95 j95Var3 = (j95) this.b;
                try {
                    if (!pk7.u1(pb5Var.a).a4.edit().putString(pb5.k(lb5Var2.a.id, lb5Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(tLMethod_wallet_sendTransfer.data_normal, 2)).put("randomId", tLMethod_wallet_sendTransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = pb5.h("save transfer", e2);
                }
                bm.g3(new gg7((Object) pb5Var, str2, (Object) cqcVar, (Object) lb5Var2, (Object) j95Var3, (Object) tLMethod_wallet_sendTransfer, (byte) 14));
                return;
            case 5:
                pb5 pb5Var2 = (pb5) this.c;
                JSONObject jSONObject = (JSONObject) this.d;
                cqc cqcVar2 = (cqc) this.e;
                String str4 = (String) this.f;
                lb5 lb5Var3 = (lb5) this.b;
                if (jSONObject == null) {
                    cqcVar2.a(str4);
                    return;
                } else {
                    pb5Var2.E(lb5Var3.a.id, lb5Var3.b, jSONObject, cqcVar2);
                    return;
                }
            case 6:
                jg5 jg5Var = (jg5) this.c;
                de deVar3 = (de) this.e;
                TLObject tLObject2 = (TLObject) this.d;
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = (TLMethod_phone_exportGroupCallInvite) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                deVar3.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error3 != null) {
                        new j41(jg5Var.E, new m83()).g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                Context context = jg5Var.getContext();
                int i6 = jg5Var.a;
                TLRPC.InputGroupCall inputGroupCall = tLMethod_phone_exportGroupCallInvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                k0c k0cVar = jg5Var.H0;
                ze2 ze2Var = jg5Var.P2;
                ta1.m0(context, i6, inputGroupCall, str5, k0cVar, false, (ze2Var == null || (groupCall = ze2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 7:
                jg5 jg5Var2 = (jg5) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                String str6 = (String) this.b;
                jg5Var2.getClass();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    qb6 qb6Var = new qb6(34, jg5Var2.a, new m83(), T2.getContext(), T2);
                    qb6Var.p1(null, arrayList, arrayList2, arrayList3, str6);
                    qb6Var.show();
                    return;
                }
                return;
            case 8:
                oh5 oh5Var = (oh5) this.c;
                kd kdVar = (kd) this.d;
                WindowManager windowManager = (WindowManager) this.e;
                FrameLayout frameLayout = (FrameLayout) this.f;
                j91 j91Var = (j91) this.b;
                oh5Var.setVisibility(8);
                kdVar.setVisibility(8);
                windowManager.removeView(oh5Var);
                windowManager.removeView(kdVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(j91Var);
                return;
            case 9:
                tt5 tt5Var = (tt5) this.c;
                Drawable drawable = (Drawable) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = (ArrayList) this.f;
                String str7 = (String) this.b;
                if (drawable instanceof fn) {
                    fn fnVar2 = (fn) drawable;
                    if (!fnVar2.o0) {
                        int i7 = 0;
                        byte b8 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver2 = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                fnVar = fnVar2;
                                b = b8;
                                b2 = b5;
                                b3 = b6;
                                imageReceiver = imageReceiver2;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = fnVar2.t0;
                                if (animatedFileDrawableStream != null) {
                                    File file = fnVar2.H;
                                    long j = fnVar2.I;
                                    boolean z = fnVar2.J;
                                    b2 = b5;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    gu5 gu5Var = animatedFileDrawableStream.d;
                                    b3 = b6;
                                    imageReceiver = imageReceiver2;
                                    long j2 = fnVar2.N;
                                    b = b8;
                                    int i8 = fnVar2.K;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = fnVar2.t0;
                                    fnVar = new fn(file, false, j, z ? 1 : 0, document, gu5Var, document, j2, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b3 : b2);
                                } else {
                                    b = b8;
                                    b2 = b5;
                                    b3 = b6;
                                    imageReceiver = imageReceiver2;
                                    fnVar = new fn(fnVar2.H, false, fnVar2.I, fnVar2.J ? 1 : 0, fnVar2.p0, null, null, fnVar2.N, fnVar2.K, false);
                                }
                                int[] iArr = fnVar.d;
                                int[] iArr2 = fnVar2.d;
                                iArr[b3] = iArr2[b3];
                                iArr[b2] = iArr2[b2];
                            }
                            if (imageReceiver.f0(fnVar, tt5Var.d, tt5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (fnVar == fnVar2) {
                                    b8 = b2;
                                    i7++;
                                    b5 = b2;
                                    b6 = b3;
                                }
                            } else if (fnVar != fnVar2) {
                                fnVar.u();
                            }
                            b8 = b;
                            i7++;
                            b5 = b2;
                            b6 = b3;
                        }
                        if (b8 == 0) {
                            fnVar2.u();
                        }
                        if (str7 == null) {
                            tt5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).f0(drawable, tt5Var.d, ((Integer) tt5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 10:
                eu5 eu5Var = (eu5) this.c;
                String str8 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.f;
                ArrayList arrayList7 = (ArrayList) this.b;
                eu5Var.a();
                du5 du5Var = eu5Var.c;
                if (du5Var.b != null) {
                    StringBuilder m = o40.m(str8, "@");
                    m.append(du5Var.b);
                    str8 = m.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).f0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                eu5Var.d.c.o(str9, bitmapDrawable);
                return;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                de deVar4 = (de) this.e;
                n86 n86Var = (n86) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str10 = LaunchActivity.G1;
                if (tLObject3 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject3;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        o0c P0 = p0c.P0(p0c.p0(themeSettings));
                        if (P0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) wallPaper;
                                uf4.I(launchActivity.P);
                                if (!uf4.M(tL_wallPaper2.document, null, true, true).exists()) {
                                    launchActivity.V0 = deVar4;
                                    launchActivity.U0 = true;
                                    launchActivity.S0 = P0;
                                    launchActivity.T0 = tL_theme;
                                    launchActivity.R0 = tL_wallPaper2;
                                    launchActivity.Q0 = uf4.t(null, tL_wallPaper2.document);
                                    uf4.I(launchActivity.P).a0(tL_wallPaper2.document, tL_wallPaper2, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper2;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                n86Var.run();
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            launchActivity.s0(tL_theme, tL_wallPaper, P0);
                        } else {
                            b7 = 1;
                        }
                    } else {
                        TLRPC.Document document2 = tL_theme.document;
                        if (document2 != null) {
                            launchActivity.U0 = false;
                            launchActivity.T0 = tL_theme;
                            launchActivity.P0 = uf4.t(null, document2);
                            launchActivity.V0 = deVar4;
                            uf4.I(launchActivity.P).a0(launchActivity.T0.document, tL_theme, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b7;
                } else if (tL_error4 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        n86Var.run();
                    } catch (Exception e4) {
                        zf4.g(e4, true);
                    }
                    if (b4 == 1) {
                        launchActivity.G0(dk.K(launchActivity, wi6.M0(2131743667, null), wi6.M0(2131743650, null)));
                        return;
                    } else {
                        launchActivity.G0(dk.K(launchActivity, wi6.M0(2131743667, null), wi6.M0(2131743651, null)));
                        return;
                    }
                }
                return;
            case 12:
                LaunchActivity launchActivity2 = (LaunchActivity) this.c;
                om3 om3Var = (om3) this.d;
                e eVar = (e) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str11 = (String) this.b;
                String str12 = LaunchActivity.G1;
                ArrayList arrayList8 = launchActivity2.D0;
                if (om3Var == null) {
                    if (eVar instanceof zv1) {
                        ((zv1) eVar).ka(user.id, str11, true);
                        return;
                    }
                    return;
                }
                if (eVar != null) {
                    eVar.dismissCurrentDialog();
                }
                for (int i11 = 0; i11 < arrayList8.size(); i11++) {
                    if (((Dialog) arrayList8.get(i11)).isShowing()) {
                        ((Dialog) arrayList8.get(i11)).dismiss();
                    }
                }
                arrayList8.clear();
                launchActivity2.u0(om3Var);
                return;
            case 13:
                LaunchActivity launchActivity3 = (LaunchActivity) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.e;
                String str13 = (String) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                e T3 = LaunchActivity.T();
                if (tLObject4 == null) {
                    if (tL_error5 != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error5.text)) {
                            h08.a().I(R.raw.error, wi6.M0(2131753115, null), wi6.M0(2131753116, null)).j();
                            return;
                        } else {
                            h08.a().g0(tL_error5, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    h08.b(false, launchActivity3.P, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    h08.b(false, launchActivity3.P, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject4 instanceof TLRPC.TL_urlAuthResultDefault) {
                        dk.n0(T3, str13, false, true);
                        return;
                    }
                    return;
                }
            case 14:
                LaunchActivity launchActivity4 = (LaunchActivity) this.c;
                n86 n86Var2 = (n86) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                String str14 = LaunchActivity.G1;
                try {
                    n86Var2.run();
                } catch (Exception e5) {
                    zf4.g(e5, true);
                }
                if (!(tLObject5 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity4.G0(dk.K(launchActivity4, null, wi6.M0(2131751061, null) + "\n" + tL_error6.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) tLObject5;
                if (tL_wallPaper4.pattern) {
                    String str15 = tL_wallPaper4.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper3.settings;
                    kad kadVar = new kad(str15, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, bm.u1(wallPaperSettings.rotation, false), r0.intensity / 100.0f, tL_wallPaper3.settings.motion);
                    kadVar.g = tL_wallPaper4;
                    tL_wallPaper4 = kadVar;
                }
                k3c k3cVar = new k3c(tL_wallPaper4, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper3.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                k3cVar.H1 = z2;
                k3cVar.G1 = z3;
                k3cVar.p1 = f;
                launchActivity4.u0(k3cVar);
                return;
            case 15:
                jd6 jd6Var = (jd6) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.e;
                String str16 = (String) this.f;
                int i12 = jd6Var.b;
                LaunchActivity launchActivity5 = jd6Var.a;
                if (tL_error7 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error7.text)) {
                        d = jd6.d();
                        i = 2131746988;
                    } else {
                        d = jd6.d();
                        i = 2131746989;
                    }
                    m0c.x(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        ofa ofaVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        a9b.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new fd6(jd6Var, b4), new c76(ofaVar, b5));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        pk7.u1(i12).m4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.T());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        ofa ofaVar2 = launchActivity5.Y0;
                        if (ofaVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new d76(ofaVar2, b5);
                        }
                        jd6Var.v(pVar, false);
                    }
                }
                jd6Var.c();
                return;
            case 16:
                ((cp6) this.c).E1((TLRPC.TL_error) this.b, (String) this.d, (String) this.e, (String) this.f);
                return;
            case 17:
                nm6 nm6Var = (nm6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                Bundle bundle = (Bundle) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                TLMethod_auth_resendCode tLMethod_auth_resendCode = (TLMethod_auth_resendCode) this.f;
                cp6 cp6Var = nm6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    cp6Var.y1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error8 == null || tL_error8.text == null) {
                        return;
                    }
                    i2 = ((e) cp6Var).currentAccount;
                    dk.c0(i2, tL_error8, cp6Var, tLMethod_auth_resendCode, new Object[0]);
                    return;
                }
            case 18:
                qn6 qn6Var = (qn6) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                Bundle bundle2 = (Bundle) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.b;
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail = (TLMethod_account_verifyEmail) this.f;
                cp6 cp6Var2 = qn6Var.F;
                if ((tLObject8 instanceof TL_account.TL_emailVerified) && cp6Var2.G == 3) {
                    cp6Var2.finishFragment();
                    cp6Var2.g0.run();
                    return;
                }
                if (tLObject8 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject8;
                    bundle2.putString("email", tL_emailVerifiedLogin.email);
                    cp6Var2.y1(bundle2, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751156, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            cp6Var2.I1(wi6.M0(2131745660, null), wi6.M0(2131751153, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i3 = ((e) cp6Var2).currentAccount;
                                dk.c0(i3, tL_error9, cp6Var2, tLMethod_account_verifyEmail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                qn6 qn6Var2 = (qn6) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                Bundle bundle3 = (Bundle) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.b;
                TLMethod_account_sendVerifyEmailCode tLMethod_account_sendVerifyEmailCode = (TLMethod_account_sendVerifyEmailCode) this.f;
                cp6 cp6Var3 = qn6Var2.F;
                cp6Var3.H1(false, true);
                qn6Var2.r = false;
                if (tLObject9 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    bundle3.putString("emailPattern", sentemailcode.email_pattern);
                    bundle3.putInt("length", sentemailcode.length);
                    cp6Var3.T1(13, true, bundle3, false);
                    return;
                }
                String str17 = tL_error10.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        qn6Var2.n();
                        return;
                    }
                    if (tL_error10.text.contains("EMAIL_NOT_ALLOWED")) {
                        cp6Var3.I1(wi6.M0(2131745660, null), wi6.M0(2131751156, null));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_PASSWORD_FLOOD")) {
                        cp6Var3.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, "FloodWait"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_NUMBER_FLOOD")) {
                        cp6Var3.I1(wi6.M0(2131745660, null), wi6.M0(2131746879, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                        cp6Var3.I1(wi6.M0(2131745660, null), wi6.M0(2131748855, "InvalidCode"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                        cp6Var3.T1(0, true, null, true);
                        cp6Var3.I1(wi6.M0(2131745660, null), wi6.M0(2131751977, "CodeExpired"));
                        return;
                    } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                        cp6Var3.I1(wi6.M0(2131745660, null), wi6.M0(2131750638, "FloodWait"));
                        return;
                    } else {
                        if (tL_error10.code != -1000) {
                            i4 = ((e) cp6Var3).currentAccount;
                            dk.c0(i4, tL_error10, cp6Var3, tLMethod_account_sendVerifyEmailCode, qn6Var2.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                ((fo6) this.c).w((String) this.d, (TL_account.inputSimInfo) this.e, (TL_account.inputSimStatus) this.f, (String) this.b, false);
                return;
            case 21:
                final ko6 ko6Var = (ko6) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.e;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.f;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.b;
                cp6 cp6Var4 = ko6Var.w;
                ko6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    cp6Var4.getMessagesController().m4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, cp6Var4, true);
                    pVar2.W0 = true;
                    pVar2.d1 = new cqc() { // from class: ho6
                        @Override // cqc
                        public final void a(Object obj) {
                            byte b9 = b6;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final ko6 ko6Var2 = ko6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    bm.g3(new Runnable() { // from class: io6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            ko6 ko6Var3 = ko6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!ko6Var3.f) {
                                                        ko6Var3.f = true;
                                                        ko6Var3.h = str18;
                                                        ko6Var3.n = str19;
                                                        ko6Var3.r = j3;
                                                        ko6Var3.b.setLoading(true);
                                                        ko6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!ko6Var3.f) {
                                                        ko6Var3.f = true;
                                                        ko6Var3.h = str20;
                                                        ko6Var3.n = str21;
                                                        ko6Var3.r = j4;
                                                        ko6Var3.b.setLoading(true);
                                                        ko6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    bm.g3(new Runnable() { // from class: io6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            ko6 ko6Var3 = ko6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!ko6Var3.f) {
                                                        ko6Var3.f = true;
                                                        ko6Var3.h = str18;
                                                        ko6Var3.n = str19;
                                                        ko6Var3.r = j3;
                                                        ko6Var3.b.setLoading(true);
                                                        ko6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!ko6Var3.f) {
                                                        ko6Var3.f = true;
                                                        ko6Var3.h = str20;
                                                        ko6Var3.n = str21;
                                                        ko6Var3.r = j4;
                                                        ko6Var3.b.setLoading(true);
                                                        ko6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                            }
                        }
                    };
                    pVar2.e1 = new cqc() { // from class: ho6
                        @Override // cqc
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final ko6 ko6Var2 = ko6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    bm.g3(new Runnable() { // from class: io6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            ko6 ko6Var3 = ko6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!ko6Var3.f) {
                                                        ko6Var3.f = true;
                                                        ko6Var3.h = str18;
                                                        ko6Var3.n = str19;
                                                        ko6Var3.r = j3;
                                                        ko6Var3.b.setLoading(true);
                                                        ko6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!ko6Var3.f) {
                                                        ko6Var3.f = true;
                                                        ko6Var3.h = str20;
                                                        ko6Var3.n = str21;
                                                        ko6Var3.r = j4;
                                                        ko6Var3.b.setLoading(true);
                                                        ko6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    bm.g3(new Runnable() { // from class: io6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            ko6 ko6Var3 = ko6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!ko6Var3.f) {
                                                        ko6Var3.f = true;
                                                        ko6Var3.h = str18;
                                                        ko6Var3.n = str19;
                                                        ko6Var3.r = j3;
                                                        ko6Var3.b.setLoading(true);
                                                        ko6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!ko6Var3.f) {
                                                        ko6Var3.f = true;
                                                        ko6Var3.h = str20;
                                                        ko6Var3.n = str21;
                                                        ko6Var3.r = j4;
                                                        ko6Var3.b.setLoading(true);
                                                        ko6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                            }
                        }
                    };
                    pVar2.f1 = new w22(ko6Var, (byte) 5);
                    cp6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error11 == null) {
                    new j41(cp6Var4.a0, null).H(R.raw.error, wi6.M0(2131743356, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error11.text)) {
                        bm.g3(new go6(ko6Var, b4));
                        return;
                    }
                    String str18 = tL_error11.text;
                    ko6Var.e = str18;
                    new j41(cp6Var4.a0, null).H(R.raw.error, wi6.a0(null, null, 2131743355, str18));
                    return;
                }
            case 22:
                pe7 pe7Var = (pe7) this.c;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.b;
                xl1 xl1Var = (xl1) this.d;
                String str19 = (String) this.e;
                TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = (TLMethod_stats_loadAsyncGraph) this.f;
                pe7Var.E = true;
                if (tL_error12 != null || xl1Var == null) {
                    pe7Var.m0();
                    return;
                }
                pe7Var.w.o(str19, xl1Var);
                bdb bdbVar = pe7Var.r;
                bdbVar.e = xl1Var;
                bdbVar.c = tLMethod_stats_loadAsyncGraph.x;
                pe7Var.m0();
                return;
            case 23:
                pk7 pk7Var = (pk7) this.c;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                kp6 kp6Var = (kp6) this.f;
                kp6 kp6Var2 = (kp6) this.b;
                pk7Var.getMessagesStorage().q1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] f2 = pk7Var.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (f2 != null) {
                            sparseArray.put(tL_updateMessageID.id, f2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        bm.g3(new ng7(pk7Var, sparseArray, b6));
                    }
                }
                Utilities.d.b(new og7(pk7Var, updates_difference, kp6Var, kp6Var2, (byte) 0));
                return;
            case 24:
                pk7 pk7Var2 = (pk7) this.c;
                String str20 = (String) this.d;
                String str21 = (String) this.e;
                n0c n0cVar = (n0c) this.f;
                o0c o0cVar = (o0c) this.b;
                HashMap hashMap = pk7Var2.K2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, n0cVar != null ? n0cVar : o0cVar);
                if (n0cVar == null) {
                    o0cVar.J = str21;
                    o0cVar.I = str20;
                } else {
                    n0cVar.v = str21;
                    n0cVar.u = str20;
                }
                pk7Var2.getFileLoader().k0(false, 67108864, str21, true);
                pk7Var2.getFileLoader().k0(false, 16777216, str20, true);
                return;
            case 25:
                pk7 pk7Var3 = (pk7) this.c;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.b;
                Object obj = (TLObject) this.d;
                Long l = (Long) this.e;
                c24 c24Var = (c24) this.f;
                if (tL_error13 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                    pk7Var3.m4(tL_channels_channelParticipants.users, false);
                    pk7Var3.f4(tL_channels_channelParticipants.chats, false);
                    pk7Var3.getMessagesStorage().q1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
                    en7 messagesStorage = pk7Var3.getMessagesStorage();
                    messagesStorage.a.b(new mm7(messagesStorage, l.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
                    pk7Var3.q1.add(l);
                }
                pk7Var3.p1.remove(l);
                if (c24Var != null) {
                    c24Var.a(obj instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) obj : null);
                    return;
                }
                return;
            case 26:
                pk7 pk7Var4 = (pk7) this.c;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.d;
                kp6 kp6Var3 = (kp6) this.e;
                kp6 kp6Var4 = (kp6) this.f;
                kp6 kp6Var5 = (kp6) this.b;
                pk7Var4.m4(tL_messages_messageViews.users, false);
                pk7Var4.f4(tL_messages_messageViews.chats, false);
                pk7Var4.getNotificationCenter().k(80, kp6Var3, kp6Var4, kp6Var5, Boolean.FALSE);
                return;
            case 27:
                ((zpc) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
                return;
            case 28:
                a();
                return;
            default:
                ((en7) this.c).Z1(null, (LongSparseIntArray) this.d, (LongSparseIntArray) this.e, (kp6) this.f, (LongSparseIntArray) this.b);
                return;
        }
    }

    public /* synthetic */ n25(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ n25(uya uyaVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = uyaVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public /* synthetic */ n25(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }
}
