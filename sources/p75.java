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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ p75(yl5 yl5Var, ef efVar, TLObject tLObject, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = yl5Var;
        this.e = efVar;
        this.d = tLObject;
        this.f = tLMethod_phone_exportGroupCallInvite;
        this.b = tL_error;
    }

    private final void a() {
        long j;
        et7 et7Var = (et7) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        mv6 mv6Var = (mv6) this.b;
        et7Var.getMessagesController().o4(arrayList, true);
        et7Var.getMessagesController().h4(arrayList2, true);
        et7Var.getMessagesController().l4(arrayList3);
        for (int i = 0; i < mv6Var.m(); i++) {
            long j2 = mv6Var.j(i);
            at7 at7Var = (at7) mv6Var.n(i);
            if (et7Var.getMessagesController().y2(j2) || et7Var.u0(8, j2) || et7Var.getMessagesController().F2(j2)) {
                pq7 messagesController = et7Var.getMessagesController();
                j = j2;
                et7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new ij2((Object) messagesStorage, j, (Object) new tn7(messagesController, j), (byte) 5));
            } else {
                j = j2;
            }
            int i2 = at7Var.a;
            et7Var.getMessagesController().v3(j, i2, i2, at7Var.b, false, 0L, at7Var.c, true, 0);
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
        pf5 pf5Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        ImageReceiver imageReceiver;
        ho hoVar;
        TLRPC.TL_wallPaper tL_wallPaper;
        p pVar;
        d61 d;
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
                u75 u75Var = (u75) this.c;
                l31 l31Var = (l31) this.d;
                ef efVar = (ef) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) this.f;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                tab tabVar = u75Var.C1;
                if (tabVar != null) {
                    tabVar.run();
                }
                l31Var.c(false);
                efVar.dismiss();
                u75Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (updates == null) {
                        d61.b0(T).g0(tL_error, false);
                        return;
                    }
                    w51 I = d61.b0(T).I(R.raw.forward, xo6.M0(2131749545, null), cn.W2(xo6.a0(null, null, 2131749546, u75Var.m1, km3.s(u75Var.n1))));
                    I.u = true;
                    I.j();
                    return;
                }
                return;
            case 1:
                g85 g85Var = (g85) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                zz0 zz0Var = g85Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    w51 Q = new d61(zz0Var, g85Var.K0).Q(R.raw.contact_check, 36, xo6.M0(2131746419, null));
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
                    et7.a0(g85Var.a).p2(userFull, false);
                }
                if (tL_error2 == null || (str = tL_error2.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    ax2.v(null, 2131743325, new d61(zz0Var, g85Var.K0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, g85Var.K0, g85Var.getContext());
                    alertDialog$Builder.a.V = xo6.M0(2131746415, null);
                    alertDialog$Builder.a.X = xo6.M0(2131746416, null);
                    y50.v(null, 2131747393, alertDialog$Builder, null);
                }
                g85Var.h2.O(true);
                return;
            case 2:
                c cVar = (c) this.c;
                ye5 ye5Var = (ye5) this.d;
                ef efVar2 = (ef) this.e;
                ee5 ee5Var = (ee5) this.f;
                String str3 = (String) this.b;
                try {
                    efVar2.dismiss();
                    if (ye5Var != null && !ye5Var.e()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (pf5Var = cVar.c) != null && !pf5Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(hwc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, ye5Var, null);
                        }
                    }
                    ee5Var.a(ye5Var, str3);
                    if (ye5Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (ye5Var != null) {
                        ye5Var.close();
                    }
                }
            case 3:
                ye5 ye5Var2 = (ye5) this.c;
                bh5 bh5Var = (bh5) this.d;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.e;
                je5 je5Var = (je5) this.f;
                xg5 xg5Var = (xg5) this.b;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(ye5Var2, bh5Var.a, bh5Var.h, bh5Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = fh5.h("decrypt challenge", e);
                    bArr = null;
                }
                cn.g3(new dr1(bArr, je5Var, h, xg5Var, (byte) 27));
                return;
            case 4:
                fh5 fh5Var = (fh5) this.c;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) this.d;
                bh5 bh5Var2 = (bh5) this.e;
                kyc kycVar = (kyc) this.f;
                ye5 ye5Var3 = (ye5) this.b;
                try {
                    if (!pq7.v1(fh5Var.a).d4.edit().putString(fh5.k(bh5Var2.a.id, bh5Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(tLMethod_wallet_sendTransfer.data_normal, 2)).put("randomId", tLMethod_wallet_sendTransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = fh5.h("save transfer", e2);
                }
                cn.g3(new gm7((Object) fh5Var, str2, (Object) kycVar, (Object) bh5Var2, (Object) ye5Var3, (Object) tLMethod_wallet_sendTransfer, (byte) 14));
                return;
            case 5:
                fh5 fh5Var2 = (fh5) this.c;
                JSONObject jSONObject = (JSONObject) this.d;
                kyc kycVar2 = (kyc) this.e;
                String str4 = (String) this.f;
                bh5 bh5Var3 = (bh5) this.b;
                if (jSONObject == null) {
                    kycVar2.a(str4);
                    return;
                } else {
                    fh5Var2.E(bh5Var3.a.id, bh5Var3.b, jSONObject, kycVar2);
                    return;
                }
            case 6:
                yl5 yl5Var = (yl5) this.c;
                ef efVar3 = (ef) this.e;
                TLObject tLObject2 = (TLObject) this.d;
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = (TLMethod_phone_exportGroupCallInvite) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                efVar3.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error3 != null) {
                        new d61(yl5Var.H, new bb3()).g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                Context context = yl5Var.getContext();
                int i6 = yl5Var.a;
                TLRPC.InputGroupCall inputGroupCall = tLMethod_phone_exportGroupCallInvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                h8c h8cVar = yl5Var.K0;
                fh2 fh2Var = yl5Var.S2;
                mc1.t0(context, i6, inputGroupCall, str5, h8cVar, false, (fh2Var == null || (groupCall = fh2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 7:
                yl5 yl5Var2 = (yl5) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                String str6 = (String) this.b;
                yl5Var2.getClass();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    rh6 rh6Var = new rh6(34, yl5Var2.a, new bb3(), T2.getContext(), T2);
                    rh6Var.p1(null, arrayList, arrayList2, arrayList3, str6);
                    rh6Var.show();
                    return;
                }
                return;
            case 8:
                dn5 dn5Var = (dn5) this.c;
                me meVar = (me) this.d;
                WindowManager windowManager = (WindowManager) this.e;
                FrameLayout frameLayout = (FrameLayout) this.f;
                db1 db1Var = (db1) this.b;
                dn5Var.setVisibility(8);
                meVar.setVisibility(8);
                windowManager.removeView(dn5Var);
                windowManager.removeView(meVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(db1Var);
                return;
            case 9:
                kz5 kz5Var = (kz5) this.c;
                Drawable drawable = (Drawable) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = (ArrayList) this.f;
                String str7 = (String) this.b;
                if (drawable instanceof ho) {
                    ho hoVar2 = (ho) drawable;
                    if (!hoVar2.r0) {
                        int i7 = 0;
                        byte b8 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver2 = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                hoVar = hoVar2;
                                b = b8;
                                b2 = b5;
                                b3 = b6;
                                imageReceiver = imageReceiver2;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = hoVar2.w0;
                                if (animatedFileDrawableStream != null) {
                                    File file = hoVar2.K;
                                    long j = hoVar2.L;
                                    boolean z = hoVar2.M;
                                    b2 = b5;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    xz5 xz5Var = animatedFileDrawableStream.d;
                                    b3 = b6;
                                    imageReceiver = imageReceiver2;
                                    long j2 = hoVar2.Q;
                                    b = b8;
                                    int i8 = hoVar2.N;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = hoVar2.w0;
                                    hoVar = new ho(file, false, j, z ? 1 : 0, document, xz5Var, document, j2, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b3 : b2);
                                } else {
                                    b = b8;
                                    b2 = b5;
                                    b3 = b6;
                                    imageReceiver = imageReceiver2;
                                    hoVar = new ho(hoVar2.K, false, hoVar2.L, hoVar2.M ? 1 : 0, hoVar2.s0, null, null, hoVar2.Q, hoVar2.N, false);
                                }
                                int[] iArr = hoVar.d;
                                int[] iArr2 = hoVar2.d;
                                iArr[b3] = iArr2[b3];
                                iArr[b2] = iArr2[b2];
                            }
                            if (imageReceiver.g0(hoVar, kz5Var.d, kz5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (hoVar == hoVar2) {
                                    b8 = b2;
                                    i7++;
                                    b5 = b2;
                                    b6 = b3;
                                }
                            } else if (hoVar != hoVar2) {
                                hoVar.u();
                            }
                            b8 = b;
                            i7++;
                            b5 = b2;
                            b6 = b3;
                        }
                        if (b8 == 0) {
                            hoVar2.u();
                        }
                        if (str7 == null) {
                            kz5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).g0(drawable, kz5Var.d, ((Integer) kz5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 10:
                vz5 vz5Var = (vz5) this.c;
                String str8 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.f;
                ArrayList arrayList7 = (ArrayList) this.b;
                vz5Var.a();
                uz5 uz5Var = vz5Var.c;
                if (uz5Var.b != null) {
                    StringBuilder l = y50.l(str8, "@");
                    l.append(uz5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).g0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                vz5Var.d.c.p(str9, bitmapDrawable);
                return;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                ef efVar4 = (ef) this.e;
                pc6 pc6Var = (pc6) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str10 = LaunchActivity.J1;
                if (tLObject3 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject3;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        k8c Q0 = l8c.Q0(l8c.p0(themeSettings));
                        if (Q0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) wallPaper;
                                ok4.I(launchActivity.S);
                                if (!ok4.M(tL_wallPaper2.document, null, true, true).exists()) {
                                    launchActivity.Y0 = efVar4;
                                    launchActivity.X0 = true;
                                    launchActivity.V0 = Q0;
                                    launchActivity.W0 = tL_theme;
                                    launchActivity.U0 = tL_wallPaper2;
                                    launchActivity.T0 = ok4.t(null, tL_wallPaper2.document);
                                    ok4.I(launchActivity.S).a0(tL_wallPaper2.document, tL_wallPaper2, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper2;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                pc6Var.run();
                            } catch (Exception e3) {
                                tk4.g(e3, true);
                            }
                            launchActivity.s0(tL_theme, tL_wallPaper, Q0);
                        } else {
                            b7 = 1;
                        }
                    } else {
                        TLRPC.Document document2 = tL_theme.document;
                        if (document2 != null) {
                            launchActivity.X0 = false;
                            launchActivity.W0 = tL_theme;
                            launchActivity.S0 = ok4.t(null, document2);
                            launchActivity.Y0 = efVar4;
                            ok4.I(launchActivity.S).a0(launchActivity.W0.document, tL_theme, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b7;
                } else if (tL_error4 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        pc6Var.run();
                    } catch (Exception e4) {
                        tk4.g(e4, true);
                    }
                    if (b4 == 1) {
                        launchActivity.G0(el.K(launchActivity, xo6.M0(2131743636, null), xo6.M0(2131743619, null)));
                        return;
                    } else {
                        launchActivity.G0(el.K(launchActivity, xo6.M0(2131743636, null), xo6.M0(2131743620, null)));
                        return;
                    }
                }
                return;
            case 12:
                LaunchActivity launchActivity2 = (LaunchActivity) this.c;
                gq3 gq3Var = (gq3) this.d;
                e eVar = (e) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str11 = (String) this.b;
                String str12 = LaunchActivity.J1;
                ArrayList arrayList8 = launchActivity2.G0;
                if (gq3Var == null) {
                    if (eVar instanceof yx1) {
                        ((yx1) eVar).sa(user.id, str11, true);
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
                launchActivity2.u0(gq3Var);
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
                            t68.a().I(R.raw.error, xo6.M0(2131753083, null), xo6.M0(2131753084, null)).j();
                            return;
                        } else {
                            t68.a().g0(tL_error5, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    t68.b(false, launchActivity3.S, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    t68.b(false, launchActivity3.S, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject4 instanceof TLRPC.TL_urlAuthResultDefault) {
                        el.n0(T3, str13, false, true);
                        return;
                    }
                    return;
                }
            case 14:
                LaunchActivity launchActivity4 = (LaunchActivity) this.c;
                pc6 pc6Var2 = (pc6) this.d;
                TLObject tLObject5 = (TLObject) this.e;
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                String str14 = LaunchActivity.J1;
                try {
                    pc6Var2.run();
                } catch (Exception e5) {
                    tk4.g(e5, true);
                }
                if (!(tLObject5 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity4.G0(el.K(launchActivity4, null, xo6.M0(2131751028, null) + "\n" + tL_error6.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) tLObject5;
                if (tL_wallPaper4.pattern) {
                    String str15 = tL_wallPaper4.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper3.settings;
                    zjd zjdVar = new zjd(str15, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, cn.u1(wallPaperSettings.rotation, false), r0.intensity / 100.0f, tL_wallPaper3.settings.motion);
                    zjdVar.g = tL_wallPaper4;
                    tL_wallPaper4 = zjdVar;
                }
                hbc hbcVar = new hbc(tL_wallPaper4, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper3.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                hbcVar.K1 = z2;
                hbcVar.J1 = z3;
                hbcVar.s1 = f;
                launchActivity4.u0(hbcVar);
                return;
            case 15:
                kj6 kj6Var = (kj6) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.e;
                String str16 = (String) this.f;
                int i12 = kj6Var.b;
                LaunchActivity launchActivity5 = kj6Var.a;
                if (tL_error7 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error7.text)) {
                        d = kj6.d();
                        i = 2131746957;
                    } else {
                        d = kj6.d();
                        i = 2131746958;
                    }
                    xyb.v(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        ena enaVar = launchActivity5.b1;
                        launchActivity5.b1 = null;
                        ygb.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new gj6(kj6Var, b4), new ed6(enaVar, b5));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        pq7.v1(i12).o4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.T());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        ena enaVar2 = launchActivity5.b1;
                        if (enaVar2 != null) {
                            launchActivity5.b1 = null;
                            pVar.d1 = new fd6(enaVar2, b5);
                        }
                        kj6Var.v(pVar, false);
                    }
                }
                kj6Var.c();
                return;
            case 16:
                ((ev6) this.c).L1((TLRPC.TL_error) this.b, (String) this.d, (String) this.e, (String) this.f);
                return;
            case 17:
                ps6 ps6Var = (ps6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                Bundle bundle = (Bundle) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                TLMethod_auth_resendCode tLMethod_auth_resendCode = (TLMethod_auth_resendCode) this.f;
                ev6 ev6Var = ps6Var.d0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    ev6Var.F1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error8 == null || tL_error8.text == null) {
                        return;
                    }
                    i2 = ((e) ev6Var).currentAccount;
                    el.c0(i2, tL_error8, ev6Var, tLMethod_auth_resendCode, new Object[0]);
                    return;
                }
            case 18:
                tt6 tt6Var = (tt6) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                Bundle bundle2 = (Bundle) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.b;
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail = (TLMethod_account_verifyEmail) this.f;
                ev6 ev6Var2 = tt6Var.I;
                if ((tLObject8 instanceof TL_account.TL_emailVerified) && ev6Var2.J == 3) {
                    ev6Var2.finishFragment();
                    ev6Var2.j0.run();
                    return;
                }
                if (tLObject8 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject8;
                    bundle2.putString("email", tL_emailVerifiedLogin.email);
                    ev6Var2.F1(bundle2, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131751123, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            ev6Var2.P1(xo6.M0(2131745629, null), xo6.M0(2131751120, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i3 = ((e) ev6Var2).currentAccount;
                                el.c0(i3, tL_error9, ev6Var2, tLMethod_account_verifyEmail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                tt6 tt6Var2 = (tt6) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                Bundle bundle3 = (Bundle) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.b;
                TLMethod_account_sendVerifyEmailCode tLMethod_account_sendVerifyEmailCode = (TLMethod_account_sendVerifyEmailCode) this.f;
                ev6 ev6Var3 = tt6Var2.I;
                ev6Var3.O1(false, true);
                tt6Var2.r = false;
                if (tLObject9 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    bundle3.putString("emailPattern", sentemailcode.email_pattern);
                    bundle3.putInt("length", sentemailcode.length);
                    ev6Var3.a2(13, true, bundle3, false);
                    return;
                }
                String str17 = tL_error10.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        tt6Var2.n();
                        return;
                    }
                    if (tL_error10.text.contains("EMAIL_NOT_ALLOWED")) {
                        ev6Var3.P1(xo6.M0(2131745629, null), xo6.M0(2131751123, null));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_PASSWORD_FLOOD")) {
                        ev6Var3.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, "FloodWait"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_NUMBER_FLOOD")) {
                        ev6Var3.P1(xo6.M0(2131745629, null), xo6.M0(2131746848, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                        ev6Var3.P1(xo6.M0(2131745629, null), xo6.M0(2131748822, "InvalidCode"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                        ev6Var3.a2(0, true, null, true);
                        ev6Var3.P1(xo6.M0(2131745629, null), xo6.M0(2131751944, "CodeExpired"));
                        return;
                    } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                        ev6Var3.P1(xo6.M0(2131745629, null), xo6.M0(2131750605, "FloodWait"));
                        return;
                    } else {
                        if (tL_error10.code != -1000) {
                            i4 = ((e) ev6Var3).currentAccount;
                            el.c0(i4, tL_error10, ev6Var3, tLMethod_account_sendVerifyEmailCode, tt6Var2.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                ((iu6) this.c).w((String) this.d, (TL_account.inputSimInfo) this.e, (TL_account.inputSimStatus) this.f, (String) this.b, false);
                return;
            case 21:
                final nu6 nu6Var = (nu6) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.e;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.f;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.b;
                ev6 ev6Var4 = nu6Var.w;
                nu6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    ev6Var4.getMessagesController().o4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, ev6Var4, true);
                    pVar2.Z0 = true;
                    pVar2.g1 = new kyc() { // from class: ku6
                        @Override // kyc
                        public final void a(Object obj) {
                            byte b9 = b6;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final nu6 nu6Var2 = nu6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    cn.g3(new Runnable() { // from class: lu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            nu6 nu6Var3 = nu6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!nu6Var3.f) {
                                                        nu6Var3.f = true;
                                                        nu6Var3.h = str18;
                                                        nu6Var3.n = str19;
                                                        nu6Var3.r = j3;
                                                        nu6Var3.b.setLoading(true);
                                                        nu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!nu6Var3.f) {
                                                        nu6Var3.f = true;
                                                        nu6Var3.h = str20;
                                                        nu6Var3.n = str21;
                                                        nu6Var3.r = j4;
                                                        nu6Var3.b.setLoading(true);
                                                        nu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    cn.g3(new Runnable() { // from class: lu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            nu6 nu6Var3 = nu6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!nu6Var3.f) {
                                                        nu6Var3.f = true;
                                                        nu6Var3.h = str18;
                                                        nu6Var3.n = str19;
                                                        nu6Var3.r = j3;
                                                        nu6Var3.b.setLoading(true);
                                                        nu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!nu6Var3.f) {
                                                        nu6Var3.f = true;
                                                        nu6Var3.h = str20;
                                                        nu6Var3.n = str21;
                                                        nu6Var3.r = j4;
                                                        nu6Var3.b.setLoading(true);
                                                        nu6Var3.o();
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
                    pVar2.h1 = new kyc() { // from class: ku6
                        @Override // kyc
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final nu6 nu6Var2 = nu6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    cn.g3(new Runnable() { // from class: lu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            nu6 nu6Var3 = nu6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!nu6Var3.f) {
                                                        nu6Var3.f = true;
                                                        nu6Var3.h = str18;
                                                        nu6Var3.n = str19;
                                                        nu6Var3.r = j3;
                                                        nu6Var3.b.setLoading(true);
                                                        nu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!nu6Var3.f) {
                                                        nu6Var3.f = true;
                                                        nu6Var3.h = str20;
                                                        nu6Var3.n = str21;
                                                        nu6Var3.r = j4;
                                                        nu6Var3.b.setLoading(true);
                                                        nu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    cn.g3(new Runnable() { // from class: lu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            nu6 nu6Var3 = nu6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!nu6Var3.f) {
                                                        nu6Var3.f = true;
                                                        nu6Var3.h = str18;
                                                        nu6Var3.n = str19;
                                                        nu6Var3.r = j3;
                                                        nu6Var3.b.setLoading(true);
                                                        nu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!nu6Var3.f) {
                                                        nu6Var3.f = true;
                                                        nu6Var3.h = str20;
                                                        nu6Var3.n = str21;
                                                        nu6Var3.r = j4;
                                                        nu6Var3.b.setLoading(true);
                                                        nu6Var3.o();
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
                    pVar2.i1 = new c52(nu6Var, (byte) 5);
                    ev6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error11 == null) {
                    new d61(ev6Var4.d0, null).H(R.raw.error, xo6.M0(2131743325, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error11.text)) {
                        cn.g3(new ju6(nu6Var, b4));
                        return;
                    }
                    String str18 = tL_error11.text;
                    nu6Var.e = str18;
                    new d61(ev6Var4.d0, null).H(R.raw.error, xo6.a0(null, null, 2131743324, str18));
                    return;
                }
            case 22:
                qk7 qk7Var = (qk7) this.c;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.b;
                un1 un1Var = (un1) this.d;
                String str19 = (String) this.e;
                TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = (TLMethod_stats_loadAsyncGraph) this.f;
                qk7Var.H = true;
                if (tL_error12 != null || un1Var == null) {
                    qk7Var.t0();
                    return;
                }
                qk7Var.w.p(str19, un1Var);
                ykb ykbVar = qk7Var.r;
                ykbVar.e = un1Var;
                ykbVar.c = tLMethod_stats_loadAsyncGraph.x;
                qk7Var.t0();
                return;
            case 23:
                pq7 pq7Var = (pq7) this.c;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                mv6 mv6Var = (mv6) this.f;
                mv6 mv6Var2 = (mv6) this.b;
                pq7Var.getMessagesStorage().q1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] f2 = pq7Var.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (f2 != null) {
                            sparseArray.put(tL_updateMessageID.id, f2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        cn.g3(new nm7(pq7Var, sparseArray, b6));
                    }
                }
                Utilities.d.b(new om7(pq7Var, updates_difference, mv6Var, mv6Var2, (byte) 0));
                return;
            case 24:
                pq7 pq7Var2 = (pq7) this.c;
                String str20 = (String) this.d;
                String str21 = (String) this.e;
                j8c j8cVar = (j8c) this.f;
                k8c k8cVar = (k8c) this.b;
                HashMap hashMap = pq7Var2.N2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, j8cVar != null ? j8cVar : k8cVar);
                if (j8cVar == null) {
                    k8cVar.M = str21;
                    k8cVar.L = str20;
                } else {
                    j8cVar.v = str21;
                    j8cVar.u = str20;
                }
                pq7Var2.getFileLoader().k0(false, 67108864, str21, true);
                pq7Var2.getFileLoader().k0(false, 16777216, str20, true);
                return;
            case 25:
                pq7 pq7Var3 = (pq7) this.c;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.b;
                Object obj = (TLObject) this.d;
                Long l2 = (Long) this.e;
                f64 f64Var = (f64) this.f;
                if (tL_error13 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                    pq7Var3.o4(tL_channels_channelParticipants.users, false);
                    pq7Var3.h4(tL_channels_channelParticipants.chats, false);
                    pq7Var3.getMessagesStorage().q1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
                    et7 messagesStorage = pq7Var3.getMessagesStorage();
                    messagesStorage.a.b(new ms7(messagesStorage, l2.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
                    pq7Var3.t1.add(l2);
                }
                pq7Var3.s1.remove(l2);
                if (f64Var != null) {
                    f64Var.a(obj instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) obj : null);
                    return;
                }
                return;
            case 26:
                pq7 pq7Var4 = (pq7) this.c;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.d;
                mv6 mv6Var3 = (mv6) this.e;
                mv6 mv6Var4 = (mv6) this.f;
                mv6 mv6Var5 = (mv6) this.b;
                pq7Var4.o4(tL_messages_messageViews.users, false);
                pq7Var4.h4(tL_messages_messageViews.chats, false);
                pq7Var4.getNotificationCenter().k(80, mv6Var3, mv6Var4, mv6Var5, Boolean.FALSE);
                return;
            case 27:
                ((hyc) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
                return;
            case 28:
                a();
                return;
            default:
                ((et7) this.c).Z1(null, (LongSparseIntArray) this.d, (LongSparseIntArray) this.e, (mv6) this.f, (LongSparseIntArray) this.b);
                return;
        }
    }

    public /* synthetic */ p75(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ p75(o6b o6bVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = o6bVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public /* synthetic */ p75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }
}
