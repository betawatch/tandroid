// default package

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Base64;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stats;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.p;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ly4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ly4(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    private final void a() {
        ef7 ef7Var = (ef7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        oz3 oz3Var = (oz3) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            ef7Var.j4(tL_channels_channelParticipants.users, false);
            ef7Var.c4(tL_channels_channelParticipants.chats, false);
            ef7Var.getMessagesStorage().n1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
            uh7 messagesStorage = ef7Var.getMessagesStorage();
            messagesStorage.a.c(new dh7(messagesStorage, l.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
            ef7Var.o1.add(l);
        }
        ef7Var.n1.remove(l);
        if (oz3Var != null) {
            oz3Var.a(tLObject instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) tLObject : null);
        }
    }

    private final void b() {
        long j;
        uh7 uh7Var = (uh7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        ik6 ik6Var = (ik6) this.f;
        uh7Var.getMessagesController().j4(arrayList, true);
        uh7Var.getMessagesController().c4(arrayList2, true);
        uh7Var.getMessagesController().g4(arrayList3);
        for (int i = 0; i < ik6Var.m(); i++) {
            long j2 = ik6Var.j(i);
            qh7 qh7Var = (qh7) ik6Var.n(i);
            if (uh7Var.getMessagesController().v2(j2) || uh7Var.u0(8, j2) || uh7Var.getMessagesController().C2(j2)) {
                ef7 messagesController = uh7Var.getMessagesController();
                j = j2;
                uh7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.c(new ef2((Object) messagesStorage, j, (Object) new hc7(messagesController, j), (byte) 5));
            } else {
                j = j2;
            }
            int i2 = qh7Var.a;
            uh7Var.getMessagesController().r3(j, i2, i2, qh7Var.b, false, 0L, qh7Var.c, true, 0);
        }
    }

    private final void c() {
        ((uh7) this.b).W1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (ik6) this.e, (LongSparseIntArray) this.f);
    }

    /* JADX WARN: Code restructure failed: missing block: B:241:0x064e, code lost:
    
        if ("THEME_FORMAT_INVALID".equals(r0.text) != false) goto L195;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0975  */
    /* JADX WARN: Removed duplicated region for block: B:353:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        l55 l55Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        lm lmVar;
        lm lmVar2;
        TLRPC.TL_wallPaper tL_wallPaper;
        p pVar;
        e31 d;
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        char c2;
        byte b4 = 5;
        byte b5 = 2;
        String str2 = null;
        final byte b6 = 0;
        r14 = 0;
        byte b7 = 0;
        final byte b8 = 1;
        switch (this.a) {
            case 0:
                ty4 ty4Var = (ty4) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                ex0 ex0Var = ty4Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    w21 Q = new e31(ex0Var, ty4Var.J0).Q(R.raw.contact_check, 36, xd6.M0(2131746577, null));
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
                    uh7.a0(ty4Var.a).l2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    ls2.u(null, 2131743526, new e31(ex0Var, ty4Var.J0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, ty4Var.J0, ty4Var.getContext());
                    alertDialog$Builder.a.S = xd6.M0(2131746573, null);
                    alertDialog$Builder.a.U = xd6.M0(2131746574, null);
                    b00.u(null, 2131747550, alertDialog$Builder, null);
                }
                ty4Var.i2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                u45 u45Var = (u45) this.c;
                id idVar = (id) this.d;
                b45 b45Var = (b45) this.e;
                String str3 = (String) this.f;
                try {
                    idVar.dismiss();
                    if (u45Var != null && !u45Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (l55Var = cVar.c) != null && !l55Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(wec.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, u45Var, null);
                        }
                    }
                    b45Var.a(u45Var, str3);
                    if (u45Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (u45Var != null) {
                        u45Var.close();
                    }
                }
            case 2:
                u45 u45Var2 = (u45) this.b;
                w65 w65Var = (w65) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                c55 c55Var = (c55) this.e;
                s65 s65Var = (s65) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(u45Var2, w65Var.a, w65Var.h, w65Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = a75.h("decrypt challenge", e);
                    bArr = null;
                }
                hl.d3(new co1(bArr, c55Var, h, s65Var, (byte) 25));
                return;
            case 3:
                a75 a75Var = (a75) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                w65 w65Var2 = (w65) this.d;
                ngc ngcVar = (ngc) this.e;
                u45 u45Var3 = (u45) this.f;
                try {
                    if (!ef7.s1(a75Var.a).Y3.edit().putString(a75.k(w65Var2.a.id, w65Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = a75.h("save transfer", e2);
                }
                hl.d3(new ib7((Object) a75Var, str2, (Object) ngcVar, (Object) w65Var2, (Object) u45Var3, (Object) sendtransfer, (byte) 13));
                return;
            case 4:
                a75 a75Var2 = (a75) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                ngc ngcVar2 = (ngc) this.d;
                String str4 = (String) this.e;
                w65 w65Var3 = (w65) this.f;
                if (jSONObject == null) {
                    ngcVar2.a(str4);
                    return;
                } else {
                    a75Var2.E(w65Var3.a.id, w65Var3.b, jSONObject, ngcVar2);
                    return;
                }
            case 5:
                lb5 lb5Var = (lb5) this.b;
                id idVar2 = (id) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                idVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new e31(lb5Var.F, new i63()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = lb5Var.getContext();
                int i6 = lb5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                trb trbVar = lb5Var.J0;
                ed2 ed2Var = lb5Var.T2;
                k91.l0(context, i6, inputGroupCall, str5, trbVar, false, (ed2Var == null || (groupCall = ed2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 6:
                lb5 lb5Var2 = (lb5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str6 = (String) this.f;
                lb5Var2.getClass();
                e S = LaunchActivity.S();
                if (S != null) {
                    s66 s66Var = new s66(34, lb5Var2.a, new i63(), S.getContext(), S);
                    s66Var.u1(null, arrayList, arrayList2, arrayList3, str6);
                    s66Var.show();
                    return;
                }
                return;
            case 7:
                rc5 rc5Var = (rc5) this.b;
                zc zcVar = (zc) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                a81 a81Var = (a81) this.f;
                rc5Var.setVisibility(8);
                zcVar.setVisibility(8);
                windowManager.removeView(rc5Var);
                windowManager.removeView(zcVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(a81Var);
                return;
            case 8:
                zo5 zo5Var = (zo5) this.b;
                Drawable drawable = (Drawable) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                String str7 = (String) this.f;
                if (drawable instanceof lm) {
                    lm lmVar3 = (lm) drawable;
                    if (!lmVar3.o0) {
                        int i7 = 0;
                        byte b9 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                lmVar2 = lmVar3;
                                b = b9;
                                b2 = b6;
                                b3 = b8;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = lmVar3.v0;
                                if (animatedFileDrawableStream != null) {
                                    File file = lmVar3.H;
                                    long j = lmVar3.I;
                                    boolean z = lmVar3.J;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    mp5 mp5Var = animatedFileDrawableStream.d;
                                    b2 = b6;
                                    b3 = b8;
                                    long j2 = lmVar3.N;
                                    int i8 = lmVar3.K;
                                    b = b9;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = lmVar3.v0;
                                    lmVar = new lm(file, false, j, z ? 1 : 0, document, mp5Var, document, j2, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b9;
                                    b2 = b6;
                                    b3 = b8;
                                    lmVar = new lm(lmVar3.H, false, lmVar3.I, lmVar3.J ? 1 : 0, lmVar3.p0, null, null, lmVar3.N, lmVar3.K, false);
                                }
                                int[] iArr = lmVar.d;
                                int[] iArr2 = lmVar3.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                                lmVar2 = lmVar;
                            }
                            lm lmVar4 = lmVar2;
                            if (imageReceiver.h0(lmVar2, zo5Var.d, zo5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (lmVar4 == lmVar3) {
                                    b9 = b3;
                                    i7++;
                                    b8 = b3;
                                    b6 = b2;
                                }
                            } else if (lmVar4 != lmVar3) {
                                lmVar4.u();
                            }
                            b9 = b;
                            i7++;
                            b8 = b3;
                            b6 = b2;
                        }
                        if (b9 == 0) {
                            lmVar3.u();
                        }
                        if (str7 == null) {
                            zo5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).h0(drawable, zo5Var.d, ((Integer) zo5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                kp5 kp5Var = (kp5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                kp5Var.a();
                jp5 jp5Var = kp5Var.c;
                if (jp5Var.b != null) {
                    StringBuilder l = b00.l(str8, "@");
                    l.append(jp5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).h0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                kp5Var.d.c.l(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                qi5 qi5Var = (qi5) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.C1;
                try {
                    qi5Var.run();
                } catch (Exception e3) {
                    ed4.g(e3, true);
                }
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.F0(jj.K(launchActivity, null, xd6.M0(2131751062, null) + "\n" + tL_error3.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) tLObject3;
                if (tL_wallPaper3.pattern) {
                    String str11 = tL_wallPaper3.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper2.settings;
                    l0d l0dVar = new l0d(str11, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, hl.r1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper2.settings.motion);
                    l0dVar.g = tL_wallPaper3;
                    tL_wallPaper3 = l0dVar;
                }
                nub nubVar = new nub(tL_wallPaper3, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper2.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                nubVar.H1 = z2;
                nubVar.G1 = z3;
                nubVar.p1 = f;
                launchActivity.t0(nubVar);
                return;
            case 11:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                gk3 gk3Var = (gk3) this.c;
                e eVar = (e) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                String str12 = (String) this.f;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList8 = launchActivity2.D0;
                if (gk3Var == null) {
                    if (eVar instanceof cv1) {
                        ((cv1) eVar).ka(user.id, str12, true);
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
                launchActivity2.t0(gk3Var);
                return;
            case 12:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str14 = (String) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                e S2 = LaunchActivity.S();
                if (tLObject4 == null) {
                    if (tL_error4 != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error4.text)) {
                            xt7.a().I(R.raw.error, xd6.M0(2131753113, null), xd6.M0(2131753114, null)).j();
                            return;
                        } else {
                            xt7.a().g0(tL_error4, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    xt7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    xt7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject4 instanceof TLRPC.TL_urlAuthResultDefault) {
                        jj.n0(S2, str14, false, true);
                        return;
                    }
                    return;
                }
            case 13:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                id idVar3 = (id) this.d;
                qi5 qi5Var2 = (qi5) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                String str15 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        wrb O0 = xrb.O0(xrb.q0(themeSettings));
                        if (O0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) wallPaper;
                                zc4.H(launchActivity4.P);
                                if (!zc4.K(tL_wallPaper4.document, null, true, true).exists()) {
                                    launchActivity4.V0 = idVar3;
                                    launchActivity4.U0 = true;
                                    launchActivity4.S0 = O0;
                                    launchActivity4.T0 = tL_theme;
                                    launchActivity4.R0 = tL_wallPaper4;
                                    launchActivity4.Q0 = zc4.s(null, tL_wallPaper4.document);
                                    zc4.H(launchActivity4.P).Y(tL_wallPaper4.document, tL_wallPaper4, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper4;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                qi5Var2.run();
                            } catch (Exception e4) {
                                ed4.g(e4, true);
                            }
                            launchActivity4.r0(tL_theme, tL_wallPaper, O0);
                        } else {
                            b7 = 1;
                        }
                    } else {
                        TLRPC.Document document2 = tL_theme.document;
                        if (document2 != null) {
                            launchActivity4.U0 = false;
                            launchActivity4.T0 = tL_theme;
                            launchActivity4.P0 = zc4.s(null, document2);
                            launchActivity4.V0 = idVar3;
                            zc4.H(launchActivity4.P).Y(launchActivity4.T0.document, tL_theme, 1, 1);
                        }
                        b5 = 1;
                    }
                    b5 = b7;
                } else if (tL_error5 != null) {
                    break;
                }
                if (b5 != 0) {
                    try {
                        qi5Var2.run();
                    } catch (Exception e5) {
                        ed4.g(e5, true);
                    }
                    if (b5 == 1) {
                        launchActivity4.F0(jj.K(launchActivity4, xd6.M0(2131743835, null), xd6.M0(2131743818, null)));
                        return;
                    } else {
                        launchActivity4.F0(jj.K(launchActivity4, xd6.M0(2131743835, null), xd6.M0(2131743819, null)));
                        return;
                    }
                }
                return;
            case 14:
                k86 k86Var = (k86) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = k86Var.b;
                LaunchActivity launchActivity5 = k86Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = k86.d();
                        i = 2131747114;
                    } else {
                        d = k86.d();
                        i = 2131747115;
                    }
                    irb.y(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        j8a j8aVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        e1b.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new g86(k86Var, (byte) 1), new r26(j8aVar, b8));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        ef7.s1(i12).j4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        j8a j8aVar2 = launchActivity5.Y0;
                        if (j8aVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new s26(j8aVar2, b8);
                        }
                        k86Var.u(pVar, false);
                    }
                }
                k86Var.c();
                return;
            case 15:
                ((ak6) this.b).u1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                nh6 nh6Var = (nh6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                ak6 ak6Var = nh6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    ak6Var.p1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) ak6Var).currentAccount;
                    jj.c0(i2, tL_error7, ak6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                pi6 pi6Var = (pi6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                ak6 ak6Var2 = pi6Var.F;
                ak6Var2.x1(false, true);
                pi6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    ak6Var2.I1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        pi6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131751157, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131747005, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131748929, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        ak6Var2.I1(0, true, null, true);
                        ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131751978, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        ak6Var2.y1(xd6.M0(2131745790, null), xd6.M0(2131750639, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) ak6Var2).currentAccount;
                            jj.c0(i3, tL_error8, ak6Var2, sendverifyemailcode, pi6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                pi6 pi6Var2 = (pi6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                ak6 ak6Var3 = pi6Var2.F;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && ak6Var3.G == 3) {
                    ak6Var3.finishFragment();
                    ak6Var3.e0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    ak6Var3.p1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            ak6Var3.y1(xd6.M0(2131745790, null), xd6.M0(2131751157, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            ak6Var3.y1(xd6.M0(2131745790, null), xd6.M0(2131751154, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) ak6Var3).currentAccount;
                                jj.c0(i4, tL_error9, ak6Var3, verifyemail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                final jj6 jj6Var = (jj6) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.d;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                ak6 ak6Var4 = jj6Var.w;
                jj6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    ak6Var4.getMessagesController().j4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, ak6Var4, true);
                    pVar2.W0 = true;
                    pVar2.d1 = new ngc() { // from class: fj6
                        @Override // ngc
                        public final void a(Object obj) {
                            byte b10 = b6;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final jj6 jj6Var2 = jj6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    hl.d3(new Runnable() { // from class: gj6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            jj6 jj6Var3 = jj6Var2;
                                            switch (b12) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!jj6Var3.f) {
                                                        jj6Var3.f = true;
                                                        jj6Var3.h = str18;
                                                        jj6Var3.n = str19;
                                                        jj6Var3.r = j3;
                                                        jj6Var3.b.setLoading(true);
                                                        jj6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!jj6Var3.f) {
                                                        jj6Var3.f = true;
                                                        jj6Var3.h = str20;
                                                        jj6Var3.n = str21;
                                                        jj6Var3.r = j4;
                                                        jj6Var3.b.setLoading(true);
                                                        jj6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    hl.d3(new Runnable() { // from class: gj6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            jj6 jj6Var3 = jj6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!jj6Var3.f) {
                                                        jj6Var3.f = true;
                                                        jj6Var3.h = str18;
                                                        jj6Var3.n = str19;
                                                        jj6Var3.r = j3;
                                                        jj6Var3.b.setLoading(true);
                                                        jj6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!jj6Var3.f) {
                                                        jj6Var3.f = true;
                                                        jj6Var3.h = str20;
                                                        jj6Var3.n = str21;
                                                        jj6Var3.r = j4;
                                                        jj6Var3.b.setLoading(true);
                                                        jj6Var3.o();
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
                    pVar2.e1 = new ngc() { // from class: fj6
                        @Override // ngc
                        public final void a(Object obj) {
                            byte b10 = b8;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final jj6 jj6Var2 = jj6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    hl.d3(new Runnable() { // from class: gj6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            jj6 jj6Var3 = jj6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!jj6Var3.f) {
                                                        jj6Var3.f = true;
                                                        jj6Var3.h = str18;
                                                        jj6Var3.n = str19;
                                                        jj6Var3.r = j3;
                                                        jj6Var3.b.setLoading(true);
                                                        jj6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!jj6Var3.f) {
                                                        jj6Var3.f = true;
                                                        jj6Var3.h = str20;
                                                        jj6Var3.n = str21;
                                                        jj6Var3.r = j4;
                                                        jj6Var3.b.setLoading(true);
                                                        jj6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    hl.d3(new Runnable() { // from class: gj6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            jj6 jj6Var3 = jj6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!jj6Var3.f) {
                                                        jj6Var3.f = true;
                                                        jj6Var3.h = str18;
                                                        jj6Var3.n = str19;
                                                        jj6Var3.r = j3;
                                                        jj6Var3.b.setLoading(true);
                                                        jj6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!jj6Var3.f) {
                                                        jj6Var3.f = true;
                                                        jj6Var3.h = str20;
                                                        jj6Var3.n = str21;
                                                        jj6Var3.r = j4;
                                                        jj6Var3.b.setLoading(true);
                                                        jj6Var3.o();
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
                    pVar2.f1 = new u12(jj6Var, b4);
                    ak6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new e31(ak6Var4.a0, null).H(R.raw.error, xd6.M0(2131743526, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        hl.d3(new ej6(jj6Var, b5));
                        return;
                    }
                    String str18 = tL_error10.text;
                    jj6Var.e = str18;
                    new e31(ak6Var4.a0, null).H(R.raw.error, xd6.a0(null, null, 2131743525, str18));
                    return;
                }
            case 20:
                MediaController mediaController = (MediaController) this.b;
                File file2 = (File) this.c;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.d;
                byte[] bArr2 = (byte[]) this.e;
                lu6 lu6Var = (lu6) this.f;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (file2.exists()) {
                    c = 3;
                    c2 = 4;
                } else {
                    boolean z4 = g11.a;
                    StringBuilder sb = new StringBuilder("file not found :( recordTimeCount ");
                    c = 3;
                    c2 = 4;
                    sb.append(mediaController.l1);
                    sb.append(" writedFrames");
                    sb.append(mediaController.m1);
                    ed4.g(new RuntimeException(sb.toString()), true);
                }
                tL_document.date = ConnectionsManager.getInstance(mediaController.i1).getCurrentTime();
                tL_document.size = (int) file2.length();
                TLRPC.TL_documentAttributeAudio tL_documentAttributeAudio = new TLRPC.TL_documentAttributeAudio();
                tL_documentAttributeAudio.voice = true;
                if (bArr2 == null) {
                    short[] sArr = mediaController.v1;
                    bArr2 = mediaController.getWaveform2(sArr, sArr.length);
                }
                tL_documentAttributeAudio.waveform = bArr2;
                if (bArr2 != null) {
                    tL_documentAttributeAudio.flags |= 4;
                }
                tL_documentAttributeAudio.duration = mediaController.l1 / 1000.0d;
                tL_document.attributes.clear();
                tL_document.attributes.add(tL_documentAttributeAudio);
                lq7.f(mediaController.i1).k(lq7.o2, new Object[0]);
                lq7 f2 = lq7.f(mediaController.i1);
                Integer valueOf = Integer.valueOf(mediaController.h1);
                String absolutePath = file2.getAbsolutePath();
                Float valueOf2 = Float.valueOf(lu6Var.h);
                Float valueOf3 = Float.valueOf(lu6Var.i);
                Object[] objArr = new Object[6];
                objArr[0] = valueOf;
                objArr[1] = tL_document;
                objArr[2] = absolutePath;
                objArr[c] = Boolean.TRUE;
                objArr[c2] = valueOf2;
                objArr[5] = valueOf3;
                f2.k(lq7.r2, objArr);
                return;
            case 21:
                i97 i97Var = (i97) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                qk1 qk1Var = (qk1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                i97Var.E = true;
                if (tL_error11 != null || qk1Var == null) {
                    i97Var.l0();
                    return;
                }
                i97Var.w.l(str19, qk1Var);
                c5b c5bVar = i97Var.r;
                c5bVar.e = qk1Var;
                c5bVar.c = tL_loadAsyncGraph.x;
                i97Var.l0();
                return;
            case 22:
                ef7 ef7Var = (ef7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                ik6 ik6Var = (ik6) this.e;
                ik6 ik6Var2 = (ik6) this.f;
                ef7Var.getMessagesStorage().n1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] c22 = ef7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (c22 != null) {
                            sparseArray.put(tL_updateMessageID.id, c22);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        hl.d3(new wb7(ef7Var, sparseArray, b6));
                    }
                }
                Utilities.d.c(new xb7(ef7Var, updates_difference, ik6Var, ik6Var2, (byte) 0));
                return;
            case 23:
                ef7 ef7Var2 = (ef7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                vrb vrbVar = (vrb) this.e;
                wrb wrbVar = (wrb) this.f;
                HashMap hashMap = ef7Var2.I2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, vrbVar != null ? vrbVar : wrbVar);
                if (vrbVar == null) {
                    wrbVar.J = str21;
                    wrbVar.I = str20;
                } else {
                    vrbVar.v = str21;
                    vrbVar.u = str20;
                }
                ef7Var2.getFileLoader().i0(false, 67108864, str21, true);
                ef7Var2.getFileLoader().i0(false, 16777216, str20, true);
                return;
            case 24:
                a();
                return;
            case 25:
                ef7 ef7Var3 = (ef7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                ik6 ik6Var3 = (ik6) this.d;
                ik6 ik6Var4 = (ik6) this.e;
                ik6 ik6Var5 = (ik6) this.f;
                ef7Var3.j4(tL_messages_messageViews.users, false);
                ef7Var3.c4(tL_messages_messageViews.chats, false);
                ef7Var3.getNotificationCenter().k(78, ik6Var3, ik6Var4, ik6Var5, Boolean.FALSE);
                return;
            case 26:
                ((kgc) this.b).a((ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f);
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                eo7 eo7Var = (eo7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.f;
                TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.e;
                e eVar2 = eo7Var.F1;
                eo7Var.A1 = false;
                if (tL_contacts_importedContacts == null) {
                    hl.U3(eo7Var.Q1, true, 0.5f, true, true);
                    hl.U3(eo7Var.R1, false, 0.5f, true, true);
                    jj.c0(eo7Var.a, tL_error12, eVar2, tL_contacts_importContacts, new Object[0]);
                    return;
                } else if (!tL_contacts_importedContacts.users.isEmpty()) {
                    ef7.s1(eo7Var.a).j4(tL_contacts_importedContacts.users, false);
                    ef7.s1(eo7Var.a).I3(tL_contacts_importedContacts.users.get(0), null, eVar2, 1);
                    eo7Var.dismiss();
                    return;
                } else {
                    if (eVar2.getParentActivity() != null) {
                        hl.U3(eo7Var.Q1, true, 0.5f, true, true);
                        hl.U3(eo7Var.R1, false, 0.5f, true, true);
                        jj.u(eVar2, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ ly4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ ly4(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }

    public /* synthetic */ ly4(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
