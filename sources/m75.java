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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class m75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ m75(ul5 ul5Var, ef efVar, TLObject tLObject, TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = ul5Var;
        this.e = efVar;
        this.d = tLObject;
        this.f = tLMethod_phone_exportGroupCallInvite;
        this.b = tL_error;
    }

    private final void a() {
        long j;
        qs7 qs7Var = (qs7) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        ArrayList arrayList3 = (ArrayList) this.f;
        jv6 jv6Var = (jv6) this.b;
        qs7Var.getMessagesController().p4(arrayList, true);
        qs7Var.getMessagesController().i4(arrayList2, true);
        qs7Var.getMessagesController().m4(arrayList3);
        for (int i = 0; i < jv6Var.m(); i++) {
            long j2 = jv6Var.j(i);
            ms7 ms7Var = (ms7) jv6Var.n(i);
            if (qs7Var.getMessagesController().z2(j2) || qs7Var.u0(8, j2) || qs7Var.getMessagesController().G2(j2)) {
                cq7 messagesController = qs7Var.getMessagesController();
                j = j2;
                qs7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new gj2((Object) messagesStorage, j, (Object) new en7(messagesController, j), (byte) 5));
            } else {
                j = j2;
            }
            int i2 = ms7Var.a;
            qs7Var.getMessagesController().w3(j, i2, i2, ms7Var.b, false, 0L, ms7Var.c, true, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:227:0x05a1, code lost:
    
        if ("THEME_FORMAT_INVALID".equals(r0.text) != false) goto L183;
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
        lf5 lf5Var;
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
        b61 d;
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
                r75 r75Var = (r75) this.c;
                j31 j31Var = (j31) this.d;
                ef efVar = (ef) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) this.f;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                u9b u9bVar = r75Var.C1;
                if (u9bVar != null) {
                    u9bVar.run();
                }
                j31Var.c(false);
                efVar.dismiss();
                r75Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (updates == null) {
                        b61.b0(T).g0(tL_error, false);
                        return;
                    }
                    u51 I = b61.b0(T).I(R.raw.forward, uo6.M0(2131749548, null), cn.W2(uo6.a0(null, null, 2131749549, r75Var.m1, im3.s(r75Var.n1))));
                    I.u = true;
                    I.j();
                    return;
                }
                return;
            case 1:
                e85 e85Var = (e85) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                yz0 yz0Var = e85Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    u51 Q = new b61(yz0Var, e85Var.K0).Q(R.raw.contact_check, 36, uo6.M0(2131746422, null));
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
                    qs7.a0(e85Var.a).p2(userFull, false);
                }
                if (tL_error2 == null || (str = tL_error2.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    yw2.v(null, 2131743328, new b61(yz0Var, e85Var.K0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, e85Var.K0, e85Var.getContext());
                    alertDialog$Builder.a.V = uo6.M0(2131746418, null);
                    alertDialog$Builder.a.X = uo6.M0(2131746419, null);
                    y50.v(null, 2131747396, alertDialog$Builder, null);
                }
                e85Var.h2.O(true);
                return;
            case 2:
                c cVar = (c) this.c;
                ue5 ue5Var = (ue5) this.d;
                ef efVar2 = (ef) this.e;
                ae5 ae5Var = (ae5) this.f;
                String str3 = (String) this.b;
                try {
                    efVar2.dismiss();
                    if (ue5Var != null && !ue5Var.e()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (lf5Var = cVar.c) != null && !lf5Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(yuc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, ue5Var, null);
                        }
                    }
                    ae5Var.a(ue5Var, str3);
                    if (ue5Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (ue5Var != null) {
                        ue5Var.close();
                    }
                }
            case 3:
                ue5 ue5Var2 = (ue5) this.c;
                xg5 xg5Var = (xg5) this.d;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.e;
                fe5 fe5Var = (fe5) this.f;
                tg5 tg5Var = (tg5) this.b;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(ue5Var2, xg5Var.a, xg5Var.h, xg5Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = bh5.h("decrypt challenge", e);
                    bArr = null;
                }
                cn.g3(new br1(bArr, fe5Var, h, tg5Var, (byte) 27));
                return;
            case 4:
                bh5 bh5Var = (bh5) this.c;
                TLMethod_wallet_sendTransfer tLMethod_wallet_sendTransfer = (TLMethod_wallet_sendTransfer) this.d;
                xg5 xg5Var2 = (xg5) this.e;
                cxc cxcVar = (cxc) this.f;
                ue5 ue5Var3 = (ue5) this.b;
                try {
                    if (!cq7.w1(bh5Var.a).d4.edit().putString(bh5.k(xg5Var2.a.id, xg5Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(tLMethod_wallet_sendTransfer.data_normal, 2)).put("randomId", tLMethod_wallet_sendTransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = bh5.h("save transfer", e2);
                }
                cn.g3(new ol7((Object) bh5Var, str2, (Object) cxcVar, (Object) xg5Var2, (Object) ue5Var3, (Object) tLMethod_wallet_sendTransfer, (byte) 14));
                return;
            case 5:
                bh5 bh5Var2 = (bh5) this.c;
                JSONObject jSONObject = (JSONObject) this.d;
                cxc cxcVar2 = (cxc) this.e;
                String str4 = (String) this.f;
                xg5 xg5Var3 = (xg5) this.b;
                if (jSONObject == null) {
                    cxcVar2.a(str4);
                    return;
                } else {
                    bh5Var2.E(xg5Var3.a.id, xg5Var3.b, jSONObject, cxcVar2);
                    return;
                }
            case 6:
                ul5 ul5Var = (ul5) this.c;
                ef efVar3 = (ef) this.e;
                TLObject tLObject2 = (TLObject) this.d;
                TLMethod_phone_exportGroupCallInvite tLMethod_phone_exportGroupCallInvite = (TLMethod_phone_exportGroupCallInvite) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                efVar3.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error3 != null) {
                        new b61(ul5Var.H, new za3()).g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                Context context = ul5Var.getContext();
                int i6 = ul5Var.a;
                TLRPC.InputGroupCall inputGroupCall = tLMethod_phone_exportGroupCallInvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                z6c z6cVar = ul5Var.K0;
                dh2 dh2Var = ul5Var.S2;
                kc1.t0(context, i6, inputGroupCall, str5, z6cVar, false, (dh2Var == null || (groupCall = dh2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 7:
                ul5 ul5Var2 = (ul5) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                String str6 = (String) this.b;
                ul5Var2.getClass();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    ph6 ph6Var = new ph6(34, ul5Var2.a, new za3(), T2.getContext(), T2);
                    ph6Var.p1(null, arrayList, arrayList2, arrayList3, str6);
                    ph6Var.show();
                    return;
                }
                return;
            case 8:
                zm5 zm5Var = (zm5) this.c;
                me meVar = (me) this.d;
                WindowManager windowManager = (WindowManager) this.e;
                FrameLayout frameLayout = (FrameLayout) this.f;
                bb1 bb1Var = (bb1) this.b;
                zm5Var.setVisibility(8);
                meVar.setVisibility(8);
                windowManager.removeView(zm5Var);
                windowManager.removeView(meVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(bb1Var);
                return;
            case 9:
                gz5 gz5Var = (gz5) this.c;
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
                                    tz5 tz5Var = animatedFileDrawableStream.d;
                                    b3 = b6;
                                    imageReceiver = imageReceiver2;
                                    long j2 = hoVar2.Q;
                                    b = b8;
                                    int i8 = hoVar2.N;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = hoVar2.w0;
                                    hoVar = new ho(file, false, j, z ? 1 : 0, document, tz5Var, document, j2, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b3 : b2);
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
                            if (imageReceiver.g0(hoVar, gz5Var.d, gz5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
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
                            gz5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).g0(drawable, gz5Var.d, ((Integer) gz5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 10:
                rz5 rz5Var = (rz5) this.c;
                String str8 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.f;
                ArrayList arrayList7 = (ArrayList) this.b;
                rz5Var.a();
                qz5 qz5Var = rz5Var.c;
                if (qz5Var.b != null) {
                    StringBuilder l = y50.l(str8, "@");
                    l.append(qz5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).g0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                rz5Var.d.c.p(str9, bitmapDrawable);
                return;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                mc6 mc6Var = (mc6) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str10 = LaunchActivity.I1;
                try {
                    mc6Var.run();
                } catch (Exception e3) {
                    rk4.g(e3, true);
                }
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.G0(el.K(launchActivity, null, uo6.M0(2131751028, null) + "\n" + tL_error4.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) tLObject3;
                if (tL_wallPaper3.pattern) {
                    String str11 = tL_wallPaper3.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper2.settings;
                    qid qidVar = new qid(str11, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, cn.u1(wallPaperSettings.rotation, false), r0.intensity / 100.0f, tL_wallPaper2.settings.motion);
                    qidVar.g = tL_wallPaper3;
                    tL_wallPaper3 = qidVar;
                }
                y9c y9cVar = new y9c(tL_wallPaper3, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper2.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                y9cVar.K1 = z2;
                y9cVar.J1 = z3;
                y9cVar.s1 = f;
                launchActivity.u0(y9cVar);
                return;
            case 12:
                LaunchActivity launchActivity2 = (LaunchActivity) this.c;
                eq3 eq3Var = (eq3) this.d;
                e eVar = (e) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str12 = (String) this.b;
                String str13 = LaunchActivity.I1;
                ArrayList arrayList8 = launchActivity2.G0;
                if (eq3Var == null) {
                    if (eVar instanceof wx1) {
                        ((wx1) eVar).ta(user.id, str12, true);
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
                launchActivity2.u0(eq3Var);
                return;
            case 13:
                LaunchActivity launchActivity3 = (LaunchActivity) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = (TLMethod_messages_requestUrlAuth) this.e;
                String str14 = (String) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                e T3 = LaunchActivity.T();
                if (tLObject4 == null) {
                    if (tL_error5 != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error5.text)) {
                            f68.a().I(R.raw.error, uo6.M0(2131753083, null), uo6.M0(2131753084, null)).j();
                            return;
                        } else {
                            f68.a().g0(tL_error5, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    f68.b(false, launchActivity3.S, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    f68.b(false, launchActivity3.S, tLMethod_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject4 instanceof TLRPC.TL_urlAuthResultDefault) {
                        el.n0(T3, str14, false, true);
                        return;
                    }
                    return;
                }
            case 14:
                LaunchActivity launchActivity4 = (LaunchActivity) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                ef efVar4 = (ef) this.e;
                mc6 mc6Var2 = (mc6) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                String str15 = LaunchActivity.I1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        c7c Q0 = d7c.Q0(d7c.p0(themeSettings));
                        if (Q0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) wallPaper;
                                mk4.I(launchActivity4.S);
                                if (!mk4.M(tL_wallPaper4.document, null, true, true).exists()) {
                                    launchActivity4.Y0 = efVar4;
                                    launchActivity4.X0 = true;
                                    launchActivity4.V0 = Q0;
                                    launchActivity4.W0 = tL_theme;
                                    launchActivity4.U0 = tL_wallPaper4;
                                    launchActivity4.T0 = mk4.t(null, tL_wallPaper4.document);
                                    mk4.I(launchActivity4.S).a0(tL_wallPaper4.document, tL_wallPaper4, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper4;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                mc6Var2.run();
                            } catch (Exception e4) {
                                rk4.g(e4, true);
                            }
                            launchActivity4.s0(tL_theme, tL_wallPaper, Q0);
                        } else {
                            b7 = 1;
                        }
                    } else {
                        TLRPC.Document document2 = tL_theme.document;
                        if (document2 != null) {
                            launchActivity4.X0 = false;
                            launchActivity4.W0 = tL_theme;
                            launchActivity4.S0 = mk4.t(null, document2);
                            launchActivity4.Y0 = efVar4;
                            mk4.I(launchActivity4.S).a0(launchActivity4.W0.document, tL_theme, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b7;
                } else if (tL_error6 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        mc6Var2.run();
                    } catch (Exception e5) {
                        rk4.g(e5, true);
                    }
                    if (b4 == 1) {
                        launchActivity4.G0(el.K(launchActivity4, uo6.M0(2131743639, null), uo6.M0(2131743622, null)));
                        return;
                    } else {
                        launchActivity4.G0(el.K(launchActivity4, uo6.M0(2131743639, null), uo6.M0(2131743623, null)));
                        return;
                    }
                }
                return;
            case 15:
                ij6 ij6Var = (ij6) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.e;
                String str16 = (String) this.f;
                int i12 = ij6Var.b;
                LaunchActivity launchActivity5 = ij6Var.a;
                if (tL_error7 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error7.text)) {
                        d = ij6.d();
                        i = 2131746960;
                    } else {
                        d = ij6.d();
                        i = 2131746961;
                    }
                    bxb.v(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        ema emaVar = launchActivity5.b1;
                        launchActivity5.b1 = null;
                        zfb.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new ej6(ij6Var, b4), new md6(emaVar, b5));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        cq7.w1(i12).p4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.T());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        ema emaVar2 = launchActivity5.b1;
                        if (emaVar2 != null) {
                            launchActivity5.b1 = null;
                            pVar.d1 = new nd6(emaVar2, b5);
                        }
                        ij6Var.v(pVar, false);
                    }
                }
                ij6Var.c();
                return;
            case 16:
                ((bv6) this.c).L1((TLRPC.TL_error) this.b, (String) this.d, (String) this.e, (String) this.f);
                return;
            case 17:
                ns6 ns6Var = (ns6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                Bundle bundle = (Bundle) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                TLMethod_auth_resendCode tLMethod_auth_resendCode = (TLMethod_auth_resendCode) this.f;
                bv6 bv6Var = ns6Var.d0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    bv6Var.F1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error8 == null || tL_error8.text == null) {
                        return;
                    }
                    i2 = ((e) bv6Var).currentAccount;
                    el.c0(i2, tL_error8, bv6Var, tLMethod_auth_resendCode, new Object[0]);
                    return;
                }
            case 18:
                qt6 qt6Var = (qt6) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                Bundle bundle2 = (Bundle) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.b;
                TLMethod_account_verifyEmail tLMethod_account_verifyEmail = (TLMethod_account_verifyEmail) this.f;
                bv6 bv6Var2 = qt6Var.I;
                if ((tLObject8 instanceof TL_account.TL_emailVerified) && bv6Var2.J == 3) {
                    bv6Var2.finishFragment();
                    bv6Var2.j0.run();
                    return;
                }
                if (tLObject8 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject8;
                    bundle2.putString("email", tL_emailVerifiedLogin.email);
                    bv6Var2.F1(bundle2, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131751123, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            bv6Var2.P1(uo6.M0(2131745632, null), uo6.M0(2131751120, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i3 = ((e) bv6Var2).currentAccount;
                                el.c0(i3, tL_error9, bv6Var2, tLMethod_account_verifyEmail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                qt6 qt6Var2 = (qt6) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                Bundle bundle3 = (Bundle) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.b;
                TLMethod_account_sendVerifyEmailCode tLMethod_account_sendVerifyEmailCode = (TLMethod_account_sendVerifyEmailCode) this.f;
                bv6 bv6Var3 = qt6Var2.I;
                bv6Var3.O1(false, true);
                qt6Var2.r = false;
                if (tLObject9 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject9;
                    bundle3.putString("emailPattern", sentemailcode.email_pattern);
                    bundle3.putInt("length", sentemailcode.length);
                    bv6Var3.a2(13, true, bundle3, false);
                    return;
                }
                String str17 = tL_error10.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        qt6Var2.n();
                        return;
                    }
                    if (tL_error10.text.contains("EMAIL_NOT_ALLOWED")) {
                        bv6Var3.P1(uo6.M0(2131745632, null), uo6.M0(2131751123, null));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_PASSWORD_FLOOD")) {
                        bv6Var3.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, "FloodWait"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_NUMBER_FLOOD")) {
                        bv6Var3.P1(uo6.M0(2131745632, null), uo6.M0(2131746851, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                        bv6Var3.P1(uo6.M0(2131745632, null), uo6.M0(2131748825, "InvalidCode"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                        bv6Var3.a2(0, true, null, true);
                        bv6Var3.P1(uo6.M0(2131745632, null), uo6.M0(2131751944, "CodeExpired"));
                        return;
                    } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                        bv6Var3.P1(uo6.M0(2131745632, null), uo6.M0(2131750605, "FloodWait"));
                        return;
                    } else {
                        if (tL_error10.code != -1000) {
                            i4 = ((e) bv6Var3).currentAccount;
                            el.c0(i4, tL_error10, bv6Var3, tLMethod_account_sendVerifyEmailCode, qt6Var2.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                ((fu6) this.c).w((String) this.d, (TL_account.inputSimInfo) this.e, (TL_account.inputSimStatus) this.f, (String) this.b, false);
                return;
            case 21:
                final ku6 ku6Var = (ku6) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.e;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.f;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.b;
                bv6 bv6Var4 = ku6Var.w;
                ku6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    bv6Var4.getMessagesController().p4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, bv6Var4, true);
                    pVar2.Z0 = true;
                    pVar2.g1 = new cxc() { // from class: hu6
                        @Override // cxc
                        public final void a(Object obj) {
                            byte b9 = b6;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final ku6 ku6Var2 = ku6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    cn.g3(new Runnable() { // from class: iu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            ku6 ku6Var3 = ku6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!ku6Var3.f) {
                                                        ku6Var3.f = true;
                                                        ku6Var3.h = str18;
                                                        ku6Var3.n = str19;
                                                        ku6Var3.r = j3;
                                                        ku6Var3.b.setLoading(true);
                                                        ku6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!ku6Var3.f) {
                                                        ku6Var3.f = true;
                                                        ku6Var3.h = str20;
                                                        ku6Var3.n = str21;
                                                        ku6Var3.r = j4;
                                                        ku6Var3.b.setLoading(true);
                                                        ku6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    cn.g3(new Runnable() { // from class: iu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            ku6 ku6Var3 = ku6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!ku6Var3.f) {
                                                        ku6Var3.f = true;
                                                        ku6Var3.h = str18;
                                                        ku6Var3.n = str19;
                                                        ku6Var3.r = j3;
                                                        ku6Var3.b.setLoading(true);
                                                        ku6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!ku6Var3.f) {
                                                        ku6Var3.f = true;
                                                        ku6Var3.h = str20;
                                                        ku6Var3.n = str21;
                                                        ku6Var3.r = j4;
                                                        ku6Var3.b.setLoading(true);
                                                        ku6Var3.o();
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
                    pVar2.h1 = new cxc() { // from class: hu6
                        @Override // cxc
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final ku6 ku6Var2 = ku6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    cn.g3(new Runnable() { // from class: iu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            ku6 ku6Var3 = ku6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!ku6Var3.f) {
                                                        ku6Var3.f = true;
                                                        ku6Var3.h = str18;
                                                        ku6Var3.n = str19;
                                                        ku6Var3.r = j3;
                                                        ku6Var3.b.setLoading(true);
                                                        ku6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!ku6Var3.f) {
                                                        ku6Var3.f = true;
                                                        ku6Var3.h = str20;
                                                        ku6Var3.n = str21;
                                                        ku6Var3.r = j4;
                                                        ku6Var3.b.setLoading(true);
                                                        ku6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    cn.g3(new Runnable() { // from class: iu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            ku6 ku6Var3 = ku6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!ku6Var3.f) {
                                                        ku6Var3.f = true;
                                                        ku6Var3.h = str18;
                                                        ku6Var3.n = str19;
                                                        ku6Var3.r = j3;
                                                        ku6Var3.b.setLoading(true);
                                                        ku6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!ku6Var3.f) {
                                                        ku6Var3.f = true;
                                                        ku6Var3.h = str20;
                                                        ku6Var3.n = str21;
                                                        ku6Var3.r = j4;
                                                        ku6Var3.b.setLoading(true);
                                                        ku6Var3.o();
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
                    pVar2.i1 = new a52(ku6Var, (byte) 5);
                    bv6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error11 == null) {
                    new b61(bv6Var4.d0, null).H(R.raw.error, uo6.M0(2131743328, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error11.text)) {
                        cn.g3(new gu6(ku6Var, b4));
                        return;
                    }
                    String str18 = tL_error11.text;
                    ku6Var.e = str18;
                    new b61(bv6Var4.d0, null).H(R.raw.error, uo6.a0(null, null, 2131743327, str18));
                    return;
                }
            case 22:
                bk7 bk7Var = (bk7) this.c;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.b;
                sn1 sn1Var = (sn1) this.d;
                String str19 = (String) this.e;
                TLMethod_stats_loadAsyncGraph tLMethod_stats_loadAsyncGraph = (TLMethod_stats_loadAsyncGraph) this.f;
                bk7Var.H = true;
                if (tL_error12 != null || sn1Var == null) {
                    bk7Var.t0();
                    return;
                }
                bk7Var.w.p(str19, sn1Var);
                zjb zjbVar = bk7Var.r;
                zjbVar.e = sn1Var;
                zjbVar.c = tLMethod_stats_loadAsyncGraph.x;
                bk7Var.t0();
                return;
            case 23:
                cq7 cq7Var = (cq7) this.c;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                jv6 jv6Var = (jv6) this.f;
                jv6 jv6Var2 = (jv6) this.b;
                cq7Var.getMessagesStorage().q1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] f2 = cq7Var.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (f2 != null) {
                            sparseArray.put(tL_updateMessageID.id, f2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        cn.g3(new wl7(cq7Var, sparseArray, b6));
                    }
                }
                Utilities.d.b(new xl7(cq7Var, updates_difference, jv6Var, jv6Var2, (byte) 0));
                return;
            case 24:
                cq7 cq7Var2 = (cq7) this.c;
                String str20 = (String) this.d;
                String str21 = (String) this.e;
                b7c b7cVar = (b7c) this.f;
                c7c c7cVar = (c7c) this.b;
                HashMap hashMap = cq7Var2.N2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, b7cVar != null ? b7cVar : c7cVar);
                if (b7cVar == null) {
                    c7cVar.M = str21;
                    c7cVar.L = str20;
                } else {
                    b7cVar.v = str21;
                    b7cVar.u = str20;
                }
                cq7Var2.getFileLoader().k0(false, 67108864, str21, true);
                cq7Var2.getFileLoader().k0(false, 16777216, str20, true);
                return;
            case 25:
                cq7 cq7Var3 = (cq7) this.c;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.b;
                Object obj = (TLObject) this.d;
                Long l2 = (Long) this.e;
                d64 d64Var = (d64) this.f;
                if (tL_error13 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                    cq7Var3.p4(tL_channels_channelParticipants.users, false);
                    cq7Var3.i4(tL_channels_channelParticipants.chats, false);
                    cq7Var3.getMessagesStorage().q1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
                    qs7 messagesStorage = cq7Var3.getMessagesStorage();
                    messagesStorage.a.b(new yr7(messagesStorage, l2.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
                    cq7Var3.t1.add(l2);
                }
                cq7Var3.s1.remove(l2);
                if (d64Var != null) {
                    d64Var.a(obj instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) obj : null);
                    return;
                }
                return;
            case 26:
                cq7 cq7Var4 = (cq7) this.c;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.d;
                jv6 jv6Var3 = (jv6) this.e;
                jv6 jv6Var4 = (jv6) this.f;
                jv6 jv6Var5 = (jv6) this.b;
                cq7Var4.p4(tL_messages_messageViews.users, false);
                cq7Var4.i4(tL_messages_messageViews.chats, false);
                cq7Var4.getNotificationCenter().k(80, jv6Var3, jv6Var4, jv6Var5, Boolean.FALSE);
                return;
            case 27:
                ((zwc) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
                return;
            case 28:
                a();
                return;
            default:
                ((qs7) this.c).Z1(null, (LongSparseIntArray) this.d, (LongSparseIntArray) this.e, (jv6) this.f, (LongSparseIntArray) this.b);
                return;
        }
    }

    public /* synthetic */ m75(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }

    public /* synthetic */ m75(p5b p5bVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = p5bVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public /* synthetic */ m75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }
}
