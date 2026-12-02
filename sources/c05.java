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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ c05(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    private final void a() {
        zg7 zg7Var = (zg7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        f14 f14Var = (f14) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            zg7Var.i4(tL_channels_channelParticipants.users, false);
            zg7Var.b4(tL_channels_channelParticipants.chats, false);
            zg7Var.getMessagesStorage().n1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
            pj7 messagesStorage = zg7Var.getMessagesStorage();
            messagesStorage.a.c(new xi7(messagesStorage, l.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
            zg7Var.o1.add(l);
        }
        zg7Var.n1.remove(l);
        if (f14Var != null) {
            f14Var.a(tLObject instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) tLObject : null);
        }
    }

    private final void b() {
        long j;
        pj7 pj7Var = (pj7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        am6 am6Var = (am6) this.f;
        pj7Var.getMessagesController().i4(arrayList, true);
        pj7Var.getMessagesController().b4(arrayList2, true);
        pj7Var.getMessagesController().f4(arrayList3);
        for (int i = 0; i < am6Var.m(); i++) {
            long j2 = am6Var.j(i);
            lj7 lj7Var = (lj7) am6Var.n(i);
            if (pj7Var.getMessagesController().u2(j2) || pj7Var.u0(8, j2) || pj7Var.getMessagesController().B2(j2)) {
                zg7 messagesController = pj7Var.getMessagesController();
                j = j2;
                pj7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.c(new kg2((Object) messagesStorage, j, (Object) new be7(messagesController, j), (byte) 5));
            } else {
                j = j2;
            }
            int i2 = lj7Var.a;
            pj7Var.getMessagesController().q3(j, i2, i2, lj7Var.b, false, 0L, lj7Var.c, true, 0);
        }
    }

    private final void c() {
        ((pj7) this.b).W1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (am6) this.e, (LongSparseIntArray) this.f);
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
        d75 d75Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        sm smVar;
        sm smVar2;
        TLRPC.TL_wallPaper tL_wallPaper;
        p pVar;
        b41 d;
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
                k05 k05Var = (k05) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                by0 by0Var = k05Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    t31 Q = new b41(by0Var, k05Var.H0).Q(R.raw.contact_check, 36, pf6.M0(2131746572, null));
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
                    pj7.a0(k05Var.a).l2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    wt2.v(null, 2131743520, new b41(by0Var, k05Var.H0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k05Var.H0, k05Var.getContext());
                    alertDialog$Builder.a.S = pf6.M0(2131746568, null);
                    alertDialog$Builder.a.U = pf6.M0(2131746569, null);
                    z00.u(null, 2131747545, alertDialog$Builder, null);
                }
                k05Var.e2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                m65 m65Var = (m65) this.c;
                pd pdVar = (pd) this.d;
                t55 t55Var = (t55) this.e;
                String str3 = (String) this.f;
                try {
                    pdVar.dismiss();
                    if (m65Var != null && !m65Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (d75Var = cVar.c) != null && !d75Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(ygc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, m65Var, null);
                        }
                    }
                    t55Var.a(m65Var, str3);
                    if (m65Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (m65Var != null) {
                        m65Var.close();
                    }
                }
            case 2:
                m65 m65Var2 = (m65) this.b;
                o85 o85Var = (o85) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                u65 u65Var = (u65) this.e;
                k85 k85Var = (k85) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(m65Var2, o85Var.a, o85Var.h, o85Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = s85.h("decrypt challenge", e);
                    bArr = null;
                }
                ol.d3(new cp1(bArr, u65Var, h, k85Var, (byte) 25));
                return;
            case 3:
                s85 s85Var = (s85) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                o85 o85Var2 = (o85) this.d;
                qic qicVar = (qic) this.e;
                m65 m65Var3 = (m65) this.f;
                try {
                    if (!zg7.s1(s85Var.a).Y3.edit().putString(s85.k(o85Var2.a.id, o85Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = s85.h("save transfer", e2);
                }
                ol.d3(new cd7((Object) s85Var, str2, (Object) qicVar, (Object) o85Var2, (Object) m65Var3, (Object) sendtransfer, (byte) 13));
                return;
            case 4:
                s85 s85Var2 = (s85) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                qic qicVar2 = (qic) this.d;
                String str4 = (String) this.e;
                o85 o85Var3 = (o85) this.f;
                if (jSONObject == null) {
                    qicVar2.a(str4);
                    return;
                } else {
                    s85Var2.E(o85Var3.a.id, o85Var3.b, jSONObject, qicVar2);
                    return;
                }
            case 5:
                ed5 ed5Var = (ed5) this.b;
                pd pdVar2 = (pd) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                pdVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new b41(ed5Var.E, new v73()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = ed5Var.getContext();
                int i6 = ed5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                stb stbVar = ed5Var.H0;
                le2 le2Var = ed5Var.P2;
                ia1.m0(context, i6, inputGroupCall, str5, stbVar, false, (le2Var == null || (groupCall = le2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 6:
                ed5 ed5Var2 = (ed5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str6 = (String) this.f;
                ed5Var2.getClass();
                e S = LaunchActivity.S();
                if (S != null) {
                    j86 j86Var = new j86(34, ed5Var2.a, new v73(), S.getContext(), S);
                    j86Var.o1(null, arrayList, arrayList2, arrayList3, str6);
                    j86Var.show();
                    return;
                }
                return;
            case 7:
                ke5 ke5Var = (ke5) this.b;
                gd gdVar = (gd) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                x81 x81Var = (x81) this.f;
                ke5Var.setVisibility(8);
                gdVar.setVisibility(8);
                windowManager.removeView(ke5Var);
                windowManager.removeView(gdVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(x81Var);
                return;
            case 8:
                qq5 qq5Var = (qq5) this.b;
                Drawable drawable = (Drawable) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                String str7 = (String) this.f;
                if (drawable instanceof sm) {
                    sm smVar3 = (sm) drawable;
                    if (!smVar3.o0) {
                        int i7 = 0;
                        byte b9 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                smVar2 = smVar3;
                                b = b9;
                                b2 = b6;
                                b3 = b8;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = smVar3.v0;
                                if (animatedFileDrawableStream != null) {
                                    File file = smVar3.H;
                                    long j = smVar3.I;
                                    boolean z = smVar3.J;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    dr5 dr5Var = animatedFileDrawableStream.d;
                                    b2 = b6;
                                    b3 = b8;
                                    long j2 = smVar3.N;
                                    int i8 = smVar3.K;
                                    b = b9;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = smVar3.v0;
                                    smVar = new sm(file, false, j, z ? 1 : 0, document, dr5Var, document, j2, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b9;
                                    b2 = b6;
                                    b3 = b8;
                                    smVar = new sm(smVar3.H, false, smVar3.I, smVar3.J ? 1 : 0, smVar3.p0, null, null, smVar3.N, smVar3.K, false);
                                }
                                int[] iArr = smVar.d;
                                int[] iArr2 = smVar3.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                                smVar2 = smVar;
                            }
                            sm smVar4 = smVar2;
                            if (imageReceiver.h0(smVar2, qq5Var.d, qq5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (smVar4 == smVar3) {
                                    b9 = b3;
                                    i7++;
                                    b8 = b3;
                                    b6 = b2;
                                }
                            } else if (smVar4 != smVar3) {
                                smVar4.u();
                            }
                            b9 = b;
                            i7++;
                            b8 = b3;
                            b6 = b2;
                        }
                        if (b9 == 0) {
                            smVar3.u();
                        }
                        if (str7 == null) {
                            qq5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).h0(drawable, qq5Var.d, ((Integer) qq5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                br5 br5Var = (br5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                br5Var.a();
                ar5 ar5Var = br5Var.c;
                if (ar5Var.b != null) {
                    StringBuilder l = z00.l(str8, "@");
                    l.append(ar5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).h0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                br5Var.d.c.o(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                ok5 ok5Var = (ok5) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.C1;
                try {
                    ok5Var.run();
                } catch (Exception e3) {
                    ve4.g(e3, true);
                }
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.F0(qj.K(launchActivity, null, pf6.M0(2131751062, null) + "\n" + tL_error3.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) tLObject3;
                if (tL_wallPaper3.pattern) {
                    String str11 = tL_wallPaper3.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper2.settings;
                    o2d o2dVar = new o2d(str11, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, ol.r1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper2.settings.motion);
                    o2dVar.g = tL_wallPaper3;
                    tL_wallPaper3 = o2dVar;
                }
                nwb nwbVar = new nwb(tL_wallPaper3, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper2.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                nwbVar.H1 = z2;
                nwbVar.G1 = z3;
                nwbVar.p1 = f;
                launchActivity.t0(nwbVar);
                return;
            case 11:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                rl3 rl3Var = (rl3) this.c;
                e eVar = (e) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                String str12 = (String) this.f;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList8 = launchActivity2.D0;
                if (rl3Var == null) {
                    if (eVar instanceof bw1) {
                        ((bw1) eVar).la(user.id, str12, true);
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
                launchActivity2.t0(rl3Var);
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
                            sv7.a().I(R.raw.error, pf6.M0(2131753113, null), pf6.M0(2131753114, null)).j();
                            return;
                        } else {
                            sv7.a().g0(tL_error4, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    sv7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    sv7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject4 instanceof TLRPC.TL_urlAuthResultDefault) {
                        qj.n0(S2, str14, false, true);
                        return;
                    }
                    return;
                }
            case 13:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                pd pdVar3 = (pd) this.d;
                ok5 ok5Var2 = (ok5) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                String str15 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        wtb O0 = xtb.O0(xtb.q0(themeSettings));
                        if (O0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) wallPaper;
                                qe4.H(launchActivity4.P);
                                if (!qe4.L(tL_wallPaper4.document, null, true, true).exists()) {
                                    launchActivity4.V0 = pdVar3;
                                    launchActivity4.U0 = true;
                                    launchActivity4.S0 = O0;
                                    launchActivity4.T0 = tL_theme;
                                    launchActivity4.R0 = tL_wallPaper4;
                                    launchActivity4.Q0 = qe4.s(null, tL_wallPaper4.document);
                                    qe4.H(launchActivity4.P).Z(tL_wallPaper4.document, tL_wallPaper4, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper4;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                ok5Var2.run();
                            } catch (Exception e4) {
                                ve4.g(e4, true);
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
                            launchActivity4.P0 = qe4.s(null, document2);
                            launchActivity4.V0 = pdVar3;
                            qe4.H(launchActivity4.P).Z(launchActivity4.T0.document, tL_theme, 1, 1);
                        }
                        b5 = 1;
                    }
                    b5 = b7;
                } else if (tL_error5 != null) {
                    break;
                }
                if (b5 != 0) {
                    try {
                        ok5Var2.run();
                    } catch (Exception e5) {
                        ve4.g(e5, true);
                    }
                    if (b5 == 1) {
                        launchActivity4.F0(qj.K(launchActivity4, pf6.M0(2131743829, null), pf6.M0(2131743812, null)));
                        return;
                    } else {
                        launchActivity4.F0(qj.K(launchActivity4, pf6.M0(2131743829, null), pf6.M0(2131743813, null)));
                        return;
                    }
                }
                return;
            case 14:
                ca6 ca6Var = (ca6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = ca6Var.b;
                LaunchActivity launchActivity5 = ca6Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = ca6.d();
                        i = 2131747109;
                    } else {
                        d = ca6.d();
                        i = 2131747110;
                    }
                    utb.x(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        caa caaVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        c3b.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new y96(ca6Var, (byte) 1), new j46(caaVar, b8));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        zg7.s1(i12).i4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        caa caaVar2 = launchActivity5.Y0;
                        if (caaVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new k46(caaVar2, b8);
                        }
                        ca6Var.u(pVar, false);
                    }
                }
                ca6Var.c();
                return;
            case 15:
                ((sl6) this.b).v1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                fj6 fj6Var = (fj6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                sl6 sl6Var = fj6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    sl6Var.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) sl6Var).currentAccount;
                    qj.c0(i2, tL_error7, sl6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                hk6 hk6Var = (hk6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                sl6 sl6Var2 = hk6Var.F;
                sl6Var2.y1(false, true);
                hk6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    sl6Var2.J1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        hk6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131751157, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131747000, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131748929, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        sl6Var2.J1(0, true, null, true);
                        sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131751978, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        sl6Var2.z1(pf6.M0(2131745785, null), pf6.M0(2131750639, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) sl6Var2).currentAccount;
                            qj.c0(i3, tL_error8, sl6Var2, sendverifyemailcode, hk6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                hk6 hk6Var2 = (hk6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                sl6 sl6Var3 = hk6Var2.F;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && sl6Var3.G == 3) {
                    sl6Var3.finishFragment();
                    sl6Var3.e0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    sl6Var3.q1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            sl6Var3.z1(pf6.M0(2131745785, null), pf6.M0(2131751157, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            sl6Var3.z1(pf6.M0(2131745785, null), pf6.M0(2131751154, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) sl6Var3).currentAccount;
                                qj.c0(i4, tL_error9, sl6Var3, verifyemail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                final al6 al6Var = (al6) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.d;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                sl6 sl6Var4 = al6Var.w;
                al6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    sl6Var4.getMessagesController().i4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, sl6Var4, true);
                    pVar2.W0 = true;
                    pVar2.d1 = new qic() { // from class: xk6
                        @Override // qic
                        public final void a(Object obj) {
                            byte b10 = b6;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final al6 al6Var2 = al6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    ol.d3(new Runnable() { // from class: yk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            al6 al6Var3 = al6Var2;
                                            switch (b12) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!al6Var3.f) {
                                                        al6Var3.f = true;
                                                        al6Var3.h = str18;
                                                        al6Var3.n = str19;
                                                        al6Var3.r = j3;
                                                        al6Var3.b.setLoading(true);
                                                        al6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!al6Var3.f) {
                                                        al6Var3.f = true;
                                                        al6Var3.h = str20;
                                                        al6Var3.n = str21;
                                                        al6Var3.r = j4;
                                                        al6Var3.b.setLoading(true);
                                                        al6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    ol.d3(new Runnable() { // from class: yk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            al6 al6Var3 = al6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!al6Var3.f) {
                                                        al6Var3.f = true;
                                                        al6Var3.h = str18;
                                                        al6Var3.n = str19;
                                                        al6Var3.r = j3;
                                                        al6Var3.b.setLoading(true);
                                                        al6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!al6Var3.f) {
                                                        al6Var3.f = true;
                                                        al6Var3.h = str20;
                                                        al6Var3.n = str21;
                                                        al6Var3.r = j4;
                                                        al6Var3.b.setLoading(true);
                                                        al6Var3.o();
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
                    pVar2.e1 = new qic() { // from class: xk6
                        @Override // qic
                        public final void a(Object obj) {
                            byte b10 = b8;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final al6 al6Var2 = al6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    ol.d3(new Runnable() { // from class: yk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            al6 al6Var3 = al6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!al6Var3.f) {
                                                        al6Var3.f = true;
                                                        al6Var3.h = str18;
                                                        al6Var3.n = str19;
                                                        al6Var3.r = j3;
                                                        al6Var3.b.setLoading(true);
                                                        al6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!al6Var3.f) {
                                                        al6Var3.f = true;
                                                        al6Var3.h = str20;
                                                        al6Var3.n = str21;
                                                        al6Var3.r = j4;
                                                        al6Var3.b.setLoading(true);
                                                        al6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    ol.d3(new Runnable() { // from class: yk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            al6 al6Var3 = al6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!al6Var3.f) {
                                                        al6Var3.f = true;
                                                        al6Var3.h = str18;
                                                        al6Var3.n = str19;
                                                        al6Var3.r = j3;
                                                        al6Var3.b.setLoading(true);
                                                        al6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!al6Var3.f) {
                                                        al6Var3.f = true;
                                                        al6Var3.h = str20;
                                                        al6Var3.n = str21;
                                                        al6Var3.r = j4;
                                                        al6Var3.b.setLoading(true);
                                                        al6Var3.o();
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
                    pVar2.f1 = new y22(al6Var, b4);
                    sl6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new b41(sl6Var4.a0, null).H(R.raw.error, pf6.M0(2131743520, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        ol.d3(new wk6(al6Var, b5));
                        return;
                    }
                    String str18 = tL_error10.text;
                    al6Var.e = str18;
                    new b41(sl6Var4.a0, null).H(R.raw.error, pf6.a0(null, null, 2131743519, str18));
                    return;
                }
            case 20:
                MediaController mediaController = (MediaController) this.b;
                File file2 = (File) this.c;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.d;
                byte[] bArr2 = (byte[]) this.e;
                cw6 cw6Var = (cw6) this.f;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (file2.exists()) {
                    c = 3;
                    c2 = 4;
                } else {
                    boolean z4 = d21.a;
                    StringBuilder sb = new StringBuilder("file not found :( recordTimeCount ");
                    c = 3;
                    c2 = 4;
                    sb.append(mediaController.l1);
                    sb.append(" writedFrames");
                    sb.append(mediaController.m1);
                    ve4.g(new RuntimeException(sb.toString()), true);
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
                es7.f(mediaController.i1).k(es7.o2, new Object[0]);
                es7 f2 = es7.f(mediaController.i1);
                Integer valueOf = Integer.valueOf(mediaController.h1);
                String absolutePath = file2.getAbsolutePath();
                Float valueOf2 = Float.valueOf(cw6Var.h);
                Float valueOf3 = Float.valueOf(cw6Var.i);
                Object[] objArr = new Object[6];
                objArr[0] = valueOf;
                objArr[1] = tL_document;
                objArr[2] = absolutePath;
                objArr[c] = Boolean.TRUE;
                objArr[c2] = valueOf2;
                objArr[5] = valueOf3;
                f2.k(es7.r2, objArr);
                return;
            case 21:
                cb7 cb7Var = (cb7) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                pl1 pl1Var = (pl1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                cb7Var.E = true;
                if (tL_error11 != null || pl1Var == null) {
                    cb7Var.m0();
                    return;
                }
                cb7Var.w.o(str19, pl1Var);
                b7b b7bVar = cb7Var.r;
                b7bVar.e = pl1Var;
                b7bVar.c = tL_loadAsyncGraph.x;
                cb7Var.m0();
                return;
            case 22:
                zg7 zg7Var = (zg7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                am6 am6Var = (am6) this.e;
                am6 am6Var2 = (am6) this.f;
                zg7Var.getMessagesStorage().n1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] c22 = zg7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (c22 != null) {
                            sparseArray.put(tL_updateMessageID.id, c22);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        ol.d3(new qd7(zg7Var, sparseArray, b6));
                    }
                }
                Utilities.d.c(new rd7(zg7Var, updates_difference, am6Var, am6Var2, (byte) 0));
                return;
            case 23:
                zg7 zg7Var2 = (zg7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                vtb vtbVar = (vtb) this.e;
                wtb wtbVar = (wtb) this.f;
                HashMap hashMap = zg7Var2.I2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, vtbVar != null ? vtbVar : wtbVar);
                if (vtbVar == null) {
                    wtbVar.J = str21;
                    wtbVar.I = str20;
                } else {
                    vtbVar.v = str21;
                    vtbVar.u = str20;
                }
                zg7Var2.getFileLoader().j0(false, 67108864, str21, true);
                zg7Var2.getFileLoader().j0(false, 16777216, str20, true);
                return;
            case 24:
                a();
                return;
            case 25:
                zg7 zg7Var3 = (zg7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                am6 am6Var3 = (am6) this.d;
                am6 am6Var4 = (am6) this.e;
                am6 am6Var5 = (am6) this.f;
                zg7Var3.i4(tL_messages_messageViews.users, false);
                zg7Var3.b4(tL_messages_messageViews.chats, false);
                zg7Var3.getNotificationCenter().k(78, am6Var3, am6Var4, am6Var5, Boolean.FALSE);
                return;
            case 26:
                ((nic) this.b).a((ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f);
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                up7 up7Var = (up7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.f;
                TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.e;
                e eVar2 = up7Var.B1;
                up7Var.w1 = false;
                if (tL_contacts_importedContacts == null) {
                    ol.U3(up7Var.M1, true, 0.5f, true, true);
                    ol.U3(up7Var.N1, false, 0.5f, true, true);
                    qj.c0(up7Var.a, tL_error12, eVar2, tL_contacts_importContacts, new Object[0]);
                    return;
                } else if (!tL_contacts_importedContacts.users.isEmpty()) {
                    zg7.s1(up7Var.a).i4(tL_contacts_importedContacts.users, false);
                    zg7.s1(up7Var.a).H3(tL_contacts_importedContacts.users.get(0), null, eVar2, 1);
                    up7Var.dismiss();
                    return;
                } else {
                    if (eVar2.getParentActivity() != null) {
                        ol.U3(up7Var.M1, true, 0.5f, true, true);
                        ol.U3(up7Var.N1, false, 0.5f, true, true);
                        qj.u(eVar2, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ c05(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ c05(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }

    public /* synthetic */ c05(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
