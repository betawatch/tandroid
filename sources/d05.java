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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ d05(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        ah7 ah7Var = (ah7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        g14 g14Var = (g14) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            ah7Var.k4(tL_channels_channelParticipants.users, false);
            ah7Var.d4(tL_channels_channelParticipants.chats, false);
            ah7Var.getMessagesStorage().o1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
            pj7 messagesStorage = ah7Var.getMessagesStorage();
            messagesStorage.a.b(new xi7(messagesStorage, l.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
            ah7Var.q1.add(l);
        }
        ah7Var.p1.remove(l);
        if (g14Var != null) {
            g14Var.a(tLObject instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) tLObject : null);
        }
    }

    private final void b() {
        long j;
        pj7 pj7Var = (pj7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        bm6 bm6Var = (bm6) this.f;
        pj7Var.getMessagesController().k4(arrayList, true);
        pj7Var.getMessagesController().d4(arrayList2, true);
        pj7Var.getMessagesController().h4(arrayList3);
        for (int i = 0; i < bm6Var.m(); i++) {
            long j2 = bm6Var.j(i);
            lj7 lj7Var = (lj7) bm6Var.n(i);
            if (pj7Var.getMessagesController().v2(j2) || pj7Var.u0(8, j2) || pj7Var.getMessagesController().C2(j2)) {
                ah7 messagesController = pj7Var.getMessagesController();
                j = j2;
                pj7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new lg2((Object) messagesStorage, j, (Object) new ee7(messagesController, j), (byte) 5));
            } else {
                j = j2;
            }
            int i2 = lj7Var.a;
            pj7Var.getMessagesController().r3(j, i2, i2, lj7Var.b, false, 0L, lj7Var.c, true, 0);
        }
    }

    private final void c() {
        ((pj7) this.b).X1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (bm6) this.e, (LongSparseIntArray) this.f);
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
        e75 e75Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        tm tmVar;
        tm tmVar2;
        TLRPC.TL_wallPaper tL_wallPaper;
        p pVar;
        c41 d;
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
                l05 l05Var = (l05) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                cy0 cy0Var = l05Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    u31 Q = new c41(cy0Var, l05Var.H0).Q(R.raw.contact_check, 36, qf6.M0(2131746572, null));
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
                    pj7.a0(l05Var.a).m2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    zt2.v(null, 2131743517, new c41(cy0Var, l05Var.H0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, l05Var.H0, l05Var.getContext());
                    alertDialog$Builder.a.S = qf6.M0(2131746568, null);
                    alertDialog$Builder.a.U = qf6.M0(2131746569, null);
                    a10.u(null, 2131747545, alertDialog$Builder, null);
                }
                l05Var.e2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                n65 n65Var = (n65) this.c;
                qd qdVar = (qd) this.d;
                u55 u55Var = (u55) this.e;
                String str3 = (String) this.f;
                try {
                    qdVar.dismiss();
                    if (n65Var != null && !n65Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (e75Var = cVar.c) != null && !e75Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(ygc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, n65Var, null);
                        }
                    }
                    u55Var.a(n65Var, str3);
                    if (n65Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (n65Var != null) {
                        n65Var.close();
                    }
                }
            case 2:
                n65 n65Var2 = (n65) this.b;
                p85 p85Var = (p85) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                v65 v65Var = (v65) this.e;
                l85 l85Var = (l85) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(n65Var2, p85Var.a, p85Var.h, p85Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = t85.h("decrypt challenge", e);
                    bArr = null;
                }
                pl.e3(new ep1(bArr, v65Var, h, l85Var, (byte) 25));
                return;
            case 3:
                t85 t85Var = (t85) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                p85 p85Var2 = (p85) this.d;
                qic qicVar = (qic) this.e;
                n65 n65Var3 = (n65) this.f;
                try {
                    if (!ah7.s1(t85Var.a).a4.edit().putString(t85.k(p85Var2.a.id, p85Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = t85.h("save transfer", e2);
                }
                pl.e3(new yc7((Object) t85Var, str2, (Object) qicVar, (Object) p85Var2, (Object) n65Var3, (Object) sendtransfer, (byte) 13));
                return;
            case 4:
                t85 t85Var2 = (t85) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                qic qicVar2 = (qic) this.d;
                String str4 = (String) this.e;
                p85 p85Var3 = (p85) this.f;
                if (jSONObject == null) {
                    qicVar2.a(str4);
                    return;
                } else {
                    t85Var2.E(p85Var3.a.id, p85Var3.b, jSONObject, qicVar2);
                    return;
                }
            case 5:
                fd5 fd5Var = (fd5) this.b;
                qd qdVar2 = (qd) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                qdVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new c41(fd5Var.E, new w73()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = fd5Var.getContext();
                int i6 = fd5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                stb stbVar = fd5Var.H0;
                me2 me2Var = fd5Var.P2;
                ja1.m0(context, i6, inputGroupCall, str5, stbVar, false, (me2Var == null || (groupCall = me2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 6:
                fd5 fd5Var2 = (fd5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str6 = (String) this.f;
                fd5Var2.getClass();
                e S = LaunchActivity.S();
                if (S != null) {
                    k86 k86Var = new k86(34, fd5Var2.a, new w73(), S.getContext(), S);
                    k86Var.o1(null, arrayList, arrayList2, arrayList3, str6);
                    k86Var.show();
                    return;
                }
                return;
            case 7:
                le5 le5Var = (le5) this.b;
                hd hdVar = (hd) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                y81 y81Var = (y81) this.f;
                le5Var.setVisibility(8);
                hdVar.setVisibility(8);
                windowManager.removeView(le5Var);
                windowManager.removeView(hdVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(y81Var);
                return;
            case 8:
                rq5 rq5Var = (rq5) this.b;
                Drawable drawable = (Drawable) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                String str7 = (String) this.f;
                if (drawable instanceof tm) {
                    tm tmVar3 = (tm) drawable;
                    if (!tmVar3.o0) {
                        int i7 = 0;
                        byte b9 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                tmVar2 = tmVar3;
                                b = b9;
                                b2 = b6;
                                b3 = b8;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = tmVar3.v0;
                                if (animatedFileDrawableStream != null) {
                                    File file = tmVar3.H;
                                    long j = tmVar3.I;
                                    boolean z = tmVar3.J;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    er5 er5Var = animatedFileDrawableStream.d;
                                    b2 = b6;
                                    b3 = b8;
                                    long j2 = tmVar3.N;
                                    int i8 = tmVar3.K;
                                    b = b9;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = tmVar3.v0;
                                    tmVar = new tm(file, false, j, z ? 1 : 0, document, er5Var, document, j2, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b9;
                                    b2 = b6;
                                    b3 = b8;
                                    tmVar = new tm(tmVar3.H, false, tmVar3.I, tmVar3.J ? 1 : 0, tmVar3.p0, null, null, tmVar3.N, tmVar3.K, false);
                                }
                                int[] iArr = tmVar.d;
                                int[] iArr2 = tmVar3.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                                tmVar2 = tmVar;
                            }
                            tm tmVar4 = tmVar2;
                            if (imageReceiver.h0(tmVar2, rq5Var.d, rq5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (tmVar4 == tmVar3) {
                                    b9 = b3;
                                    i7++;
                                    b8 = b3;
                                    b6 = b2;
                                }
                            } else if (tmVar4 != tmVar3) {
                                tmVar4.u();
                            }
                            b9 = b;
                            i7++;
                            b8 = b3;
                            b6 = b2;
                        }
                        if (b9 == 0) {
                            tmVar3.u();
                        }
                        if (str7 == null) {
                            rq5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).h0(drawable, rq5Var.d, ((Integer) rq5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                cr5 cr5Var = (cr5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                cr5Var.a();
                br5 br5Var = cr5Var.c;
                if (br5Var.b != null) {
                    StringBuilder l = a10.l(str8, "@");
                    l.append(br5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).h0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                cr5Var.d.c.o(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                pk5 pk5Var = (pk5) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.C1;
                try {
                    pk5Var.run();
                } catch (Exception e3) {
                    ve4.g(e3, true);
                }
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.F0(rj.K(launchActivity, null, qf6.M0(2131751062, null) + "\n" + tL_error3.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) tLObject3;
                if (tL_wallPaper3.pattern) {
                    String str11 = tL_wallPaper3.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper2.settings;
                    o2d o2dVar = new o2d(str11, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, pl.s1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper2.settings.motion);
                    o2dVar.g = tL_wallPaper3;
                    tL_wallPaper3 = o2dVar;
                }
                mwb mwbVar = new mwb(tL_wallPaper3, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper2.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                mwbVar.H1 = z2;
                mwbVar.G1 = z3;
                mwbVar.p1 = f;
                launchActivity.t0(mwbVar);
                return;
            case 11:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                sl3 sl3Var = (sl3) this.c;
                e eVar = (e) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                String str12 = (String) this.f;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList8 = launchActivity2.D0;
                if (sl3Var == null) {
                    if (eVar instanceof cw1) {
                        ((cw1) eVar).la(user.id, str12, true);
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
                launchActivity2.t0(sl3Var);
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
                            sv7.a().I(R.raw.error, qf6.M0(2131753113, null), qf6.M0(2131753114, null)).j();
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
                        rj.n0(S2, str14, false, true);
                        return;
                    }
                    return;
                }
            case 13:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                qd qdVar3 = (qd) this.d;
                pk5 pk5Var2 = (pk5) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                String str15 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        vtb O0 = wtb.O0(wtb.q0(themeSettings));
                        if (O0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) wallPaper;
                                qe4.H(launchActivity4.P);
                                if (!qe4.L(tL_wallPaper4.document, null, true, true).exists()) {
                                    launchActivity4.V0 = qdVar3;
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
                                pk5Var2.run();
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
                            launchActivity4.V0 = qdVar3;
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
                        pk5Var2.run();
                    } catch (Exception e5) {
                        ve4.g(e5, true);
                    }
                    if (b5 == 1) {
                        launchActivity4.F0(rj.K(launchActivity4, qf6.M0(2131743826, null), qf6.M0(2131743809, null)));
                        return;
                    } else {
                        launchActivity4.F0(rj.K(launchActivity4, qf6.M0(2131743826, null), qf6.M0(2131743810, null)));
                        return;
                    }
                }
                return;
            case 14:
                da6 da6Var = (da6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = da6Var.b;
                LaunchActivity launchActivity5 = da6Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = da6.d();
                        i = 2131747109;
                    } else {
                        d = da6.d();
                        i = 2131747110;
                    }
                    zzb.x(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        caa caaVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        c3b.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new z96(da6Var, (byte) 1), new k46(caaVar, b8));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        ah7.s1(i12).k4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        caa caaVar2 = launchActivity5.Y0;
                        if (caaVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new l46(caaVar2, b8);
                        }
                        da6Var.u(pVar, false);
                    }
                }
                da6Var.c();
                return;
            case 15:
                ((tl6) this.b).v1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                gj6 gj6Var = (gj6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                tl6 tl6Var = gj6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    tl6Var.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) tl6Var).currentAccount;
                    rj.c0(i2, tL_error7, tl6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                ik6 ik6Var = (ik6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                tl6 tl6Var2 = ik6Var.F;
                tl6Var2.y1(false, true);
                ik6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    tl6Var2.J1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        ik6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131751157, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131750639, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131747000, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131748929, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        tl6Var2.J1(0, true, null, true);
                        tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131751978, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        tl6Var2.z1(qf6.M0(2131745782, null), qf6.M0(2131750639, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) tl6Var2).currentAccount;
                            rj.c0(i3, tL_error8, tl6Var2, sendverifyemailcode, ik6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                ik6 ik6Var2 = (ik6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                tl6 tl6Var3 = ik6Var2.F;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && tl6Var3.G == 3) {
                    tl6Var3.finishFragment();
                    tl6Var3.e0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    tl6Var3.q1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            tl6Var3.z1(qf6.M0(2131745782, null), qf6.M0(2131751157, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            tl6Var3.z1(qf6.M0(2131745782, null), qf6.M0(2131751154, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) tl6Var3).currentAccount;
                                rj.c0(i4, tL_error9, tl6Var3, verifyemail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                final bl6 bl6Var = (bl6) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.d;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                tl6 tl6Var4 = bl6Var.w;
                bl6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    tl6Var4.getMessagesController().k4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, tl6Var4, true);
                    pVar2.W0 = true;
                    pVar2.d1 = new qic() { // from class: yk6
                        @Override // qic
                        public final void a(Object obj) {
                            byte b10 = b6;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final bl6 bl6Var2 = bl6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    pl.e3(new Runnable() { // from class: zk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            bl6 bl6Var3 = bl6Var2;
                                            switch (b12) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!bl6Var3.f) {
                                                        bl6Var3.f = true;
                                                        bl6Var3.h = str18;
                                                        bl6Var3.n = str19;
                                                        bl6Var3.r = j3;
                                                        bl6Var3.b.setLoading(true);
                                                        bl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!bl6Var3.f) {
                                                        bl6Var3.f = true;
                                                        bl6Var3.h = str20;
                                                        bl6Var3.n = str21;
                                                        bl6Var3.r = j4;
                                                        bl6Var3.b.setLoading(true);
                                                        bl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    pl.e3(new Runnable() { // from class: zk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            bl6 bl6Var3 = bl6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!bl6Var3.f) {
                                                        bl6Var3.f = true;
                                                        bl6Var3.h = str18;
                                                        bl6Var3.n = str19;
                                                        bl6Var3.r = j3;
                                                        bl6Var3.b.setLoading(true);
                                                        bl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!bl6Var3.f) {
                                                        bl6Var3.f = true;
                                                        bl6Var3.h = str20;
                                                        bl6Var3.n = str21;
                                                        bl6Var3.r = j4;
                                                        bl6Var3.b.setLoading(true);
                                                        bl6Var3.o();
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
                    pVar2.e1 = new qic() { // from class: yk6
                        @Override // qic
                        public final void a(Object obj) {
                            byte b10 = b8;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final bl6 bl6Var2 = bl6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    pl.e3(new Runnable() { // from class: zk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            bl6 bl6Var3 = bl6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!bl6Var3.f) {
                                                        bl6Var3.f = true;
                                                        bl6Var3.h = str18;
                                                        bl6Var3.n = str19;
                                                        bl6Var3.r = j3;
                                                        bl6Var3.b.setLoading(true);
                                                        bl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!bl6Var3.f) {
                                                        bl6Var3.f = true;
                                                        bl6Var3.h = str20;
                                                        bl6Var3.n = str21;
                                                        bl6Var3.r = j4;
                                                        bl6Var3.b.setLoading(true);
                                                        bl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    pl.e3(new Runnable() { // from class: zk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            bl6 bl6Var3 = bl6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!bl6Var3.f) {
                                                        bl6Var3.f = true;
                                                        bl6Var3.h = str18;
                                                        bl6Var3.n = str19;
                                                        bl6Var3.r = j3;
                                                        bl6Var3.b.setLoading(true);
                                                        bl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!bl6Var3.f) {
                                                        bl6Var3.f = true;
                                                        bl6Var3.h = str20;
                                                        bl6Var3.n = str21;
                                                        bl6Var3.r = j4;
                                                        bl6Var3.b.setLoading(true);
                                                        bl6Var3.o();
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
                    pVar2.f1 = new z22(bl6Var, b4);
                    tl6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new c41(tl6Var4.a0, null).H(R.raw.error, qf6.M0(2131743517, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        pl.e3(new xk6(bl6Var, b5));
                        return;
                    }
                    String str18 = tL_error10.text;
                    bl6Var.e = str18;
                    new c41(tl6Var4.a0, null).H(R.raw.error, qf6.a0(null, null, 2131743516, str18));
                    return;
                }
            case 20:
                MediaController mediaController = (MediaController) this.b;
                File file2 = (File) this.c;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.d;
                byte[] bArr2 = (byte[]) this.e;
                dw6 dw6Var = (dw6) this.f;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (file2.exists()) {
                    c = 3;
                    c2 = 4;
                } else {
                    boolean z4 = e21.a;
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
                Float valueOf2 = Float.valueOf(dw6Var.h);
                Float valueOf3 = Float.valueOf(dw6Var.i);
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
                db7 db7Var = (db7) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                ql1 ql1Var = (ql1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                db7Var.E = true;
                if (tL_error11 != null || ql1Var == null) {
                    db7Var.m0();
                    return;
                }
                db7Var.w.o(str19, ql1Var);
                b7b b7bVar = db7Var.r;
                b7bVar.e = ql1Var;
                b7bVar.c = tL_loadAsyncGraph.x;
                db7Var.m0();
                return;
            case 22:
                ah7 ah7Var = (ah7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                bm6 bm6Var = (bm6) this.e;
                bm6 bm6Var2 = (bm6) this.f;
                ah7Var.getMessagesStorage().o1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] d2 = ah7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (d2 != null) {
                            sparseArray.put(tL_updateMessageID.id, d2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        pl.e3(new cd7(ah7Var, sparseArray, b6));
                    }
                }
                Utilities.d.b(new dd7(ah7Var, updates_difference, bm6Var, bm6Var2, (byte) 0));
                return;
            case 23:
                ah7 ah7Var2 = (ah7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                utb utbVar = (utb) this.e;
                vtb vtbVar = (vtb) this.f;
                HashMap hashMap = ah7Var2.K2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, utbVar != null ? utbVar : vtbVar);
                if (utbVar == null) {
                    vtbVar.J = str21;
                    vtbVar.I = str20;
                } else {
                    utbVar.v = str21;
                    utbVar.u = str20;
                }
                ah7Var2.getFileLoader().j0(false, 67108864, str21, true);
                ah7Var2.getFileLoader().j0(false, 16777216, str20, true);
                return;
            case 24:
                a();
                return;
            case 25:
                ah7 ah7Var3 = (ah7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                bm6 bm6Var3 = (bm6) this.d;
                bm6 bm6Var4 = (bm6) this.e;
                bm6 bm6Var5 = (bm6) this.f;
                ah7Var3.k4(tL_messages_messageViews.users, false);
                ah7Var3.d4(tL_messages_messageViews.chats, false);
                ah7Var3.getNotificationCenter().k(78, bm6Var3, bm6Var4, bm6Var5, Boolean.FALSE);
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
                    pl.V3(up7Var.M1, true, 0.5f, true, true);
                    pl.V3(up7Var.N1, false, 0.5f, true, true);
                    rj.c0(up7Var.a, tL_error12, eVar2, tL_contacts_importContacts, new Object[0]);
                    return;
                } else if (!tL_contacts_importedContacts.users.isEmpty()) {
                    ah7.s1(up7Var.a).k4(tL_contacts_importedContacts.users, false);
                    ah7.s1(up7Var.a).J3(tL_contacts_importedContacts.users.get(0), null, eVar2, 1);
                    up7Var.dismiss();
                    return;
                } else {
                    if (eVar2.getParentActivity() != null) {
                        pl.V3(up7Var.M1, true, 0.5f, true, true);
                        pl.V3(up7Var.N1, false, 0.5f, true, true);
                        rj.u(eVar2, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ d05(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    public /* synthetic */ d05(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ d05(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }
}
