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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class my4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ my4(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    private final void a() {
        ye7 ye7Var = (ye7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        h04 h04Var = (h04) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            ye7Var.k4(tL_channels_channelParticipants.users, false);
            ye7Var.d4(tL_channels_channelParticipants.chats, false);
            ye7Var.getMessagesStorage().n1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
            nh7 messagesStorage = ye7Var.getMessagesStorage();
            messagesStorage.a.c(new wg7(messagesStorage, l.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
            ye7Var.o1.add(l);
        }
        ye7Var.n1.remove(l);
        if (h04Var != null) {
            h04Var.a(tLObject instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) tLObject : null);
        }
    }

    private final void b() {
        long j;
        nh7 nh7Var = (nh7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        zj6 zj6Var = (zj6) this.f;
        nh7Var.getMessagesController().k4(arrayList, true);
        nh7Var.getMessagesController().d4(arrayList2, true);
        nh7Var.getMessagesController().h4(arrayList3);
        for (int i = 0; i < zj6Var.m(); i++) {
            long j2 = zj6Var.j(i);
            jh7 jh7Var = (jh7) zj6Var.n(i);
            if (nh7Var.getMessagesController().w2(j2) || nh7Var.u0(8, j2) || nh7Var.getMessagesController().D2(j2)) {
                ye7 messagesController = nh7Var.getMessagesController();
                j = j2;
                nh7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.c(new ag2((Object) messagesStorage, j, (Object) new cc7(messagesController, j), (byte) 5));
            } else {
                j = j2;
            }
            int i2 = jh7Var.a;
            nh7Var.getMessagesController().s3(j, i2, i2, jh7Var.b, false, 0L, jh7Var.c, true, 0);
        }
    }

    private final void c() {
        ((nh7) this.b).W1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (zj6) this.e, (LongSparseIntArray) this.f);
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
        d55 d55Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        ln lnVar;
        ln lnVar2;
        TLRPC.TL_wallPaper tL_wallPaper;
        p pVar;
        d41 d;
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
                uy4 uy4Var = (uy4) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                dy0 dy0Var = uy4Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    v31 Q = new d41(dy0Var, uy4Var.J0).Q(R.raw.contact_check, 36, nd6.M0(2131746553, null));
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
                    nh7.a0(uy4Var.a).l2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    ht2.v(null, 2131743502, new d41(dy0Var, uy4Var.J0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, uy4Var.J0, uy4Var.getContext());
                    alertDialog$Builder.a.S = nd6.M0(2131746549, null);
                    alertDialog$Builder.a.U = nd6.M0(2131746550, null);
                    b10.u(null, 2131747526, alertDialog$Builder, null);
                }
                uy4Var.i2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                v45 v45Var = (v45) this.c;
                ie ieVar = (ie) this.d;
                b45 b45Var = (b45) this.e;
                String str3 = (String) this.f;
                try {
                    ieVar.dismiss();
                    if (v45Var != null && !v45Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (d55Var = cVar.c) != null && !d55Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(aec.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, v45Var, null);
                        }
                    }
                    b45Var.a(v45Var, str3);
                    if (v45Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (v45Var != null) {
                        v45Var.close();
                    }
                }
            case 2:
                v45 v45Var2 = (v45) this.b;
                o65 o65Var = (o65) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                i45 i45Var = (i45) this.e;
                k65 k65Var = (k65) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(v45Var2, o65Var.a, o65Var.h, o65Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = s65.h("decrypt challenge", e);
                    bArr = null;
                }
                hm.c3(new bp1(bArr, i45Var, h, k65Var, (byte) 25));
                return;
            case 3:
                s65 s65Var = (s65) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                o65 o65Var2 = (o65) this.d;
                rfc rfcVar = (rfc) this.e;
                v45 v45Var3 = (v45) this.f;
                try {
                    if (!ye7.t1(s65Var.a).Y3.edit().putString(s65.k(o65Var2.a.id, o65Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = s65.h("save transfer", e2);
                }
                hm.c3(new cb7((Object) s65Var, str2, (Object) rfcVar, (Object) o65Var2, (Object) v45Var3, (Object) sendtransfer, (byte) 11));
                return;
            case 4:
                s65 s65Var2 = (s65) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                rfc rfcVar2 = (rfc) this.d;
                String str4 = (String) this.e;
                o65 o65Var3 = (o65) this.f;
                if (jSONObject == null) {
                    rfcVar2.a(str4);
                    return;
                } else {
                    s65Var2.E(o65Var3.a.id, o65Var3.b, jSONObject, rfcVar2);
                    return;
                }
            case 5:
                db5 db5Var = (db5) this.b;
                ie ieVar2 = (ie) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                ieVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new d41(db5Var.F, new e73()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = db5Var.getContext();
                int i6 = db5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                wqb wqbVar = db5Var.J0;
                be2 be2Var = db5Var.T2;
                ka1.m0(context, i6, inputGroupCall, str5, wqbVar, false, (be2Var == null || (groupCall = be2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 6:
                db5 db5Var2 = (db5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str6 = (String) this.f;
                db5Var2.getClass();
                e S = LaunchActivity.S();
                if (S != null) {
                    j66 j66Var = new j66(34, db5Var2.a, new e73(), S.getContext(), S);
                    j66Var.u1(null, arrayList, arrayList2, arrayList3, str6);
                    j66Var.show();
                    return;
                }
                return;
            case 7:
                kc5 kc5Var = (kc5) this.b;
                zd zdVar = (zd) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                a91 a91Var = (a91) this.f;
                kc5Var.setVisibility(8);
                zdVar.setVisibility(8);
                windowManager.removeView(kc5Var);
                windowManager.removeView(zdVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(a91Var);
                return;
            case 8:
                ro5 ro5Var = (ro5) this.b;
                Drawable drawable = (Drawable) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                String str7 = (String) this.f;
                if (drawable instanceof ln) {
                    ln lnVar3 = (ln) drawable;
                    if (!lnVar3.o0) {
                        int i7 = 0;
                        byte b9 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                lnVar2 = lnVar3;
                                b = b9;
                                b2 = b6;
                                b3 = b8;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = lnVar3.v0;
                                if (animatedFileDrawableStream != null) {
                                    File file = lnVar3.H;
                                    long j = lnVar3.I;
                                    boolean z = lnVar3.J;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    ep5 ep5Var = animatedFileDrawableStream.d;
                                    b2 = b6;
                                    b3 = b8;
                                    long j2 = lnVar3.N;
                                    int i8 = lnVar3.K;
                                    b = b9;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = lnVar3.v0;
                                    lnVar = new ln(file, false, j, z ? 1 : 0, document, ep5Var, document, j2, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b9;
                                    b2 = b6;
                                    b3 = b8;
                                    lnVar = new ln(lnVar3.H, false, lnVar3.I, lnVar3.J ? 1 : 0, lnVar3.p0, null, null, lnVar3.N, lnVar3.K, false);
                                }
                                int[] iArr = lnVar.d;
                                int[] iArr2 = lnVar3.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                                lnVar2 = lnVar;
                            }
                            ln lnVar4 = lnVar2;
                            if (imageReceiver.h0(lnVar2, ro5Var.d, ro5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (lnVar4 == lnVar3) {
                                    b9 = b3;
                                    i7++;
                                    b8 = b3;
                                    b6 = b2;
                                }
                            } else if (lnVar4 != lnVar3) {
                                lnVar4.u();
                            }
                            b9 = b;
                            i7++;
                            b8 = b3;
                            b6 = b2;
                        }
                        if (b9 == 0) {
                            lnVar3.u();
                        }
                        if (str7 == null) {
                            ro5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).h0(drawable, ro5Var.d, ((Integer) ro5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                cp5 cp5Var = (cp5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                cp5Var.a();
                bp5 bp5Var = cp5Var.c;
                if (bp5Var.b != null) {
                    StringBuilder l = b10.l(str8, "@");
                    l.append(bp5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).h0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                cp5Var.d.c.l(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                hi5 hi5Var = (hi5) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.C1;
                try {
                    hi5Var.run();
                } catch (Exception e3) {
                    fd4.g(e3, true);
                }
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.F0(jk.K(launchActivity, null, nd6.M0(2131751038, null) + "\n" + tL_error3.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) tLObject3;
                if (tL_wallPaper3.pattern) {
                    String str11 = tL_wallPaper3.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper2.settings;
                    ezc ezcVar = new ezc(str11, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, hm.q1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper2.settings.motion);
                    ezcVar.g = tL_wallPaper3;
                    tL_wallPaper3 = ezcVar;
                }
                stb stbVar = new stb(tL_wallPaper3, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper2.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                stbVar.H1 = z2;
                stbVar.G1 = z3;
                stbVar.p1 = f;
                launchActivity.t0(stbVar);
                return;
            case 11:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                bl3 bl3Var = (bl3) this.c;
                e eVar = (e) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                String str12 = (String) this.f;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList8 = launchActivity2.D0;
                if (bl3Var == null) {
                    if (eVar instanceof zv1) {
                        ((zv1) eVar).ma(user.id, str12, true);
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
                launchActivity2.t0(bl3Var);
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
                            zs7.a().I(R.raw.error, nd6.M0(2131753089, null), nd6.M0(2131753090, null)).j();
                            return;
                        } else {
                            zs7.a().g0(tL_error4, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    zs7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    zs7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject4 instanceof TLRPC.TL_urlAuthResultDefault) {
                        jk.n0(S2, str14, false, true);
                        return;
                    }
                    return;
                }
            case 13:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                ie ieVar3 = (ie) this.d;
                hi5 hi5Var2 = (hi5) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                String str15 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        arb O0 = brb.O0(brb.q0(themeSettings));
                        if (O0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) wallPaper;
                                ad4.G(launchActivity4.P);
                                if (!ad4.J(tL_wallPaper4.document, null, true, true).exists()) {
                                    launchActivity4.V0 = ieVar3;
                                    launchActivity4.U0 = true;
                                    launchActivity4.S0 = O0;
                                    launchActivity4.T0 = tL_theme;
                                    launchActivity4.R0 = tL_wallPaper4;
                                    launchActivity4.Q0 = ad4.r(null, tL_wallPaper4.document);
                                    ad4.G(launchActivity4.P).X(tL_wallPaper4.document, tL_wallPaper4, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper4;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                hi5Var2.run();
                            } catch (Exception e4) {
                                fd4.g(e4, true);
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
                            launchActivity4.P0 = ad4.r(null, document2);
                            launchActivity4.V0 = ieVar3;
                            ad4.G(launchActivity4.P).X(launchActivity4.T0.document, tL_theme, 1, 1);
                        }
                        b5 = 1;
                    }
                    b5 = b7;
                } else if (tL_error5 != null) {
                    break;
                }
                if (b5 != 0) {
                    try {
                        hi5Var2.run();
                    } catch (Exception e5) {
                        fd4.g(e5, true);
                    }
                    if (b5 == 1) {
                        launchActivity4.F0(jk.K(launchActivity4, nd6.M0(2131743811, null), nd6.M0(2131743794, null)));
                        return;
                    } else {
                        launchActivity4.F0(jk.K(launchActivity4, nd6.M0(2131743811, null), nd6.M0(2131743795, null)));
                        return;
                    }
                }
                return;
            case 14:
                c86 c86Var = (c86) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = c86Var.b;
                LaunchActivity launchActivity5 = c86Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = c86.d();
                        i = 2131747090;
                    } else {
                        d = c86.d();
                        i = 2131747091;
                    }
                    yqb.x(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        j7a j7aVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        e0b.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new x76(c86Var, (byte) 1), new j26(j7aVar, b8));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        ye7.t1(i12).k4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        j7a j7aVar2 = launchActivity5.Y0;
                        if (j7aVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new k26(j7aVar2, b8);
                        }
                        c86Var.u(pVar, false);
                    }
                }
                c86Var.c();
                return;
            case 15:
                ((rj6) this.b).v1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                dh6 dh6Var = (dh6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                rj6 rj6Var = dh6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    rj6Var.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) rj6Var).currentAccount;
                    jk.c0(i2, tL_error7, rj6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                gi6 gi6Var = (gi6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                rj6 rj6Var2 = gi6Var.F;
                rj6Var2.y1(false, true);
                gi6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    rj6Var2.J1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        gi6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131751133, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131746981, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131748905, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        rj6Var2.J1(0, true, null, true);
                        rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131751954, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        rj6Var2.z1(nd6.M0(2131745766, null), nd6.M0(2131750615, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) rj6Var2).currentAccount;
                            jk.c0(i3, tL_error8, rj6Var2, sendverifyemailcode, gi6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                gi6 gi6Var2 = (gi6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                rj6 rj6Var3 = gi6Var2.F;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && rj6Var3.G == 3) {
                    rj6Var3.finishFragment();
                    rj6Var3.e0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    rj6Var3.q1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            rj6Var3.z1(nd6.M0(2131745766, null), nd6.M0(2131751133, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            rj6Var3.z1(nd6.M0(2131745766, null), nd6.M0(2131751130, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) rj6Var3).currentAccount;
                                jk.c0(i4, tL_error9, rj6Var3, verifyemail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                final bj6 bj6Var = (bj6) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.d;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                rj6 rj6Var4 = bj6Var.w;
                bj6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    rj6Var4.getMessagesController().k4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, rj6Var4, true);
                    pVar2.W0 = true;
                    pVar2.d1 = new rfc() { // from class: xi6
                        @Override // rfc
                        public final void a(Object obj) {
                            byte b10 = b6;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final bj6 bj6Var2 = bj6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    hm.c3(new Runnable() { // from class: yi6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            bj6 bj6Var3 = bj6Var2;
                                            switch (b12) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!bj6Var3.f) {
                                                        bj6Var3.f = true;
                                                        bj6Var3.h = str18;
                                                        bj6Var3.n = str19;
                                                        bj6Var3.r = j3;
                                                        bj6Var3.b.setLoading(true);
                                                        bj6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!bj6Var3.f) {
                                                        bj6Var3.f = true;
                                                        bj6Var3.h = str20;
                                                        bj6Var3.n = str21;
                                                        bj6Var3.r = j4;
                                                        bj6Var3.b.setLoading(true);
                                                        bj6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    hm.c3(new Runnable() { // from class: yi6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            bj6 bj6Var3 = bj6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!bj6Var3.f) {
                                                        bj6Var3.f = true;
                                                        bj6Var3.h = str18;
                                                        bj6Var3.n = str19;
                                                        bj6Var3.r = j3;
                                                        bj6Var3.b.setLoading(true);
                                                        bj6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!bj6Var3.f) {
                                                        bj6Var3.f = true;
                                                        bj6Var3.h = str20;
                                                        bj6Var3.n = str21;
                                                        bj6Var3.r = j4;
                                                        bj6Var3.b.setLoading(true);
                                                        bj6Var3.o();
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
                    pVar2.e1 = new rfc() { // from class: xi6
                        @Override // rfc
                        public final void a(Object obj) {
                            byte b10 = b8;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final bj6 bj6Var2 = bj6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    hm.c3(new Runnable() { // from class: yi6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            bj6 bj6Var3 = bj6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!bj6Var3.f) {
                                                        bj6Var3.f = true;
                                                        bj6Var3.h = str18;
                                                        bj6Var3.n = str19;
                                                        bj6Var3.r = j3;
                                                        bj6Var3.b.setLoading(true);
                                                        bj6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!bj6Var3.f) {
                                                        bj6Var3.f = true;
                                                        bj6Var3.h = str20;
                                                        bj6Var3.n = str21;
                                                        bj6Var3.r = j4;
                                                        bj6Var3.b.setLoading(true);
                                                        bj6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    hm.c3(new Runnable() { // from class: yi6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            bj6 bj6Var3 = bj6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!bj6Var3.f) {
                                                        bj6Var3.f = true;
                                                        bj6Var3.h = str18;
                                                        bj6Var3.n = str19;
                                                        bj6Var3.r = j3;
                                                        bj6Var3.b.setLoading(true);
                                                        bj6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!bj6Var3.f) {
                                                        bj6Var3.f = true;
                                                        bj6Var3.h = str20;
                                                        bj6Var3.n = str21;
                                                        bj6Var3.r = j4;
                                                        bj6Var3.b.setLoading(true);
                                                        bj6Var3.o();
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
                    pVar2.f1 = new q22(bj6Var, b4);
                    rj6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new d41(rj6Var4.a0, null).H(R.raw.error, nd6.M0(2131743502, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        hm.c3(new wi6(bj6Var, b5));
                        return;
                    }
                    String str18 = tL_error10.text;
                    bj6Var.e = str18;
                    new d41(rj6Var4.a0, null).H(R.raw.error, nd6.a0(null, null, 2131743501, str18));
                    return;
                }
            case 20:
                MediaController mediaController = (MediaController) this.b;
                File file2 = (File) this.c;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.d;
                byte[] bArr2 = (byte[]) this.e;
                du6 du6Var = (du6) this.f;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (file2.exists()) {
                    c = 3;
                    c2 = 4;
                } else {
                    boolean z4 = f21.a;
                    StringBuilder sb = new StringBuilder("file not found :( recordTimeCount ");
                    c = 3;
                    c2 = 4;
                    sb.append(mediaController.l1);
                    sb.append(" writedFrames");
                    sb.append(mediaController.m1);
                    fd4.g(new RuntimeException(sb.toString()), true);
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
                op7.f(mediaController.i1).k(op7.o2, new Object[0]);
                op7 f2 = op7.f(mediaController.i1);
                Integer valueOf = Integer.valueOf(mediaController.h1);
                String absolutePath = file2.getAbsolutePath();
                Float valueOf2 = Float.valueOf(du6Var.h);
                Float valueOf3 = Float.valueOf(du6Var.i);
                Object[] objArr = new Object[6];
                objArr[0] = valueOf;
                objArr[1] = tL_document;
                objArr[2] = absolutePath;
                objArr[c] = Boolean.TRUE;
                objArr[c2] = valueOf2;
                objArr[5] = valueOf3;
                f2.k(op7.r2, objArr);
                return;
            case 21:
                a97 a97Var = (a97) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                ol1 ol1Var = (ol1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                a97Var.E = true;
                if (tL_error11 != null || ol1Var == null) {
                    a97Var.m0();
                    return;
                }
                a97Var.w.l(str19, ol1Var);
                c4b c4bVar = a97Var.r;
                c4bVar.e = ol1Var;
                c4bVar.c = tL_loadAsyncGraph.x;
                a97Var.m0();
                return;
            case 22:
                ye7 ye7Var = (ye7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                zj6 zj6Var = (zj6) this.e;
                zj6 zj6Var2 = (zj6) this.f;
                ye7Var.getMessagesStorage().n1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] c22 = ye7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (c22 != null) {
                            sparseArray.put(tL_updateMessageID.id, c22);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        hm.c3(new qb7(ye7Var, sparseArray, b6));
                    }
                }
                Utilities.d.c(new rb7(ye7Var, updates_difference, zj6Var, zj6Var2, (byte) 0));
                return;
            case 23:
                ye7 ye7Var2 = (ye7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                zqb zqbVar = (zqb) this.e;
                arb arbVar = (arb) this.f;
                HashMap hashMap = ye7Var2.I2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, zqbVar != null ? zqbVar : arbVar);
                if (zqbVar == null) {
                    arbVar.J = str21;
                    arbVar.I = str20;
                } else {
                    zqbVar.v = str21;
                    zqbVar.u = str20;
                }
                ye7Var2.getFileLoader().h0(false, 67108864, str21, true);
                ye7Var2.getFileLoader().h0(false, 16777216, str20, true);
                return;
            case 24:
                a();
                return;
            case 25:
                ye7 ye7Var3 = (ye7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                zj6 zj6Var3 = (zj6) this.d;
                zj6 zj6Var4 = (zj6) this.e;
                zj6 zj6Var5 = (zj6) this.f;
                ye7Var3.k4(tL_messages_messageViews.users, false);
                ye7Var3.d4(tL_messages_messageViews.chats, false);
                ye7Var3.getNotificationCenter().k(78, zj6Var3, zj6Var4, zj6Var5, Boolean.FALSE);
                return;
            case 26:
                ((ofc) this.b).a((ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f);
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                xn7 xn7Var = (xn7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.f;
                TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.e;
                e eVar2 = xn7Var.F1;
                xn7Var.A1 = false;
                if (tL_contacts_importedContacts == null) {
                    hm.T3(xn7Var.Q1, true, 0.5f, true, true);
                    hm.T3(xn7Var.R1, false, 0.5f, true, true);
                    jk.c0(xn7Var.a, tL_error12, eVar2, tL_contacts_importContacts, new Object[0]);
                    return;
                } else if (!tL_contacts_importedContacts.users.isEmpty()) {
                    ye7.t1(xn7Var.a).k4(tL_contacts_importedContacts.users, false);
                    ye7.t1(xn7Var.a).J3(tL_contacts_importedContacts.users.get(0), null, eVar2, 1);
                    xn7Var.dismiss();
                    return;
                } else {
                    if (eVar2.getParentActivity() != null) {
                        hm.T3(xn7Var.Q1, true, 0.5f, true, true);
                        hm.T3(xn7Var.R1, false, 0.5f, true, true);
                        jk.u(eVar2, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ my4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ my4(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }

    public /* synthetic */ my4(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
