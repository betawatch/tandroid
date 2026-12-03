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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ b05(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    private final void a() {
        yg7 yg7Var = (yg7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        f14 f14Var = (f14) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            yg7Var.i4(tL_channels_channelParticipants.users, false);
            yg7Var.b4(tL_channels_channelParticipants.chats, false);
            yg7Var.getMessagesStorage().n1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
            oj7 messagesStorage = yg7Var.getMessagesStorage();
            messagesStorage.a.c(new wi7(messagesStorage, l.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
            yg7Var.o1.add(l);
        }
        yg7Var.n1.remove(l);
        if (f14Var != null) {
            f14Var.a(tLObject instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) tLObject : null);
        }
    }

    private final void b() {
        long j;
        oj7 oj7Var = (oj7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        zl6 zl6Var = (zl6) this.f;
        oj7Var.getMessagesController().i4(arrayList, true);
        oj7Var.getMessagesController().b4(arrayList2, true);
        oj7Var.getMessagesController().f4(arrayList3);
        for (int i = 0; i < zl6Var.m(); i++) {
            long j2 = zl6Var.j(i);
            kj7 kj7Var = (kj7) zl6Var.n(i);
            if (oj7Var.getMessagesController().u2(j2) || oj7Var.u0(8, j2) || oj7Var.getMessagesController().B2(j2)) {
                yg7 messagesController = oj7Var.getMessagesController();
                j = j2;
                oj7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.c(new kg2((Object) messagesStorage, j, (Object) new ae7(messagesController, j), (byte) 5));
            } else {
                j = j2;
            }
            int i2 = kj7Var.a;
            oj7Var.getMessagesController().q3(j, i2, i2, kj7Var.b, false, 0L, kj7Var.c, true, 0);
        }
    }

    private final void c() {
        ((oj7) this.b).W1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (zl6) this.e, (LongSparseIntArray) this.f);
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
        c75 c75Var;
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
                j05 j05Var = (j05) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                by0 by0Var = j05Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    t31 Q = new b41(by0Var, j05Var.H0).Q(R.raw.contact_check, 36, of6.M0(2131746572, null));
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
                    oj7.a0(j05Var.a).l2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    wt2.v(null, 2131743520, new b41(by0Var, j05Var.H0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, j05Var.H0, j05Var.getContext());
                    alertDialog$Builder.a.S = of6.M0(2131746568, null);
                    alertDialog$Builder.a.U = of6.M0(2131746569, null);
                    z00.u(null, 2131747545, alertDialog$Builder, null);
                }
                j05Var.e2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                l65 l65Var = (l65) this.c;
                pd pdVar = (pd) this.d;
                s55 s55Var = (s55) this.e;
                String str3 = (String) this.f;
                try {
                    pdVar.dismiss();
                    if (l65Var != null && !l65Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (c75Var = cVar.c) != null && !c75Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(xgc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, l65Var, null);
                        }
                    }
                    s55Var.a(l65Var, str3);
                    if (l65Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (l65Var != null) {
                        l65Var.close();
                    }
                }
            case 2:
                l65 l65Var2 = (l65) this.b;
                n85 n85Var = (n85) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                t65 t65Var = (t65) this.e;
                j85 j85Var = (j85) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(l65Var2, n85Var.a, n85Var.h, n85Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = r85.h("decrypt challenge", e);
                    bArr = null;
                }
                ol.d3(new cp1(bArr, t65Var, h, j85Var, (byte) 25));
                return;
            case 3:
                r85 r85Var = (r85) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                n85 n85Var2 = (n85) this.d;
                pic picVar = (pic) this.e;
                l65 l65Var3 = (l65) this.f;
                try {
                    if (!yg7.s1(r85Var.a).Y3.edit().putString(r85.k(n85Var2.a.id, n85Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = r85.h("save transfer", e2);
                }
                ol.d3(new bd7((Object) r85Var, str2, (Object) picVar, (Object) n85Var2, (Object) l65Var3, (Object) sendtransfer, (byte) 13));
                return;
            case 4:
                r85 r85Var2 = (r85) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                pic picVar2 = (pic) this.d;
                String str4 = (String) this.e;
                n85 n85Var3 = (n85) this.f;
                if (jSONObject == null) {
                    picVar2.a(str4);
                    return;
                } else {
                    r85Var2.E(n85Var3.a.id, n85Var3.b, jSONObject, picVar2);
                    return;
                }
            case 5:
                dd5 dd5Var = (dd5) this.b;
                pd pdVar2 = (pd) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                pdVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new b41(dd5Var.E, new v73()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = dd5Var.getContext();
                int i6 = dd5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                rtb rtbVar = dd5Var.H0;
                le2 le2Var = dd5Var.P2;
                ia1.m0(context, i6, inputGroupCall, str5, rtbVar, false, (le2Var == null || (groupCall = le2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 6:
                dd5 dd5Var2 = (dd5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str6 = (String) this.f;
                dd5Var2.getClass();
                e S = LaunchActivity.S();
                if (S != null) {
                    i86 i86Var = new i86(34, dd5Var2.a, new v73(), S.getContext(), S);
                    i86Var.o1(null, arrayList, arrayList2, arrayList3, str6);
                    i86Var.show();
                    return;
                }
                return;
            case 7:
                je5 je5Var = (je5) this.b;
                gd gdVar = (gd) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                x81 x81Var = (x81) this.f;
                je5Var.setVisibility(8);
                gdVar.setVisibility(8);
                windowManager.removeView(je5Var);
                windowManager.removeView(gdVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(x81Var);
                return;
            case 8:
                pq5 pq5Var = (pq5) this.b;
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
                                    cr5 cr5Var = animatedFileDrawableStream.d;
                                    b2 = b6;
                                    b3 = b8;
                                    long j2 = smVar3.N;
                                    int i8 = smVar3.K;
                                    b = b9;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = smVar3.v0;
                                    smVar = new sm(file, false, j, z ? 1 : 0, document, cr5Var, document, j2, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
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
                            if (imageReceiver.h0(smVar2, pq5Var.d, pq5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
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
                            pq5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).h0(drawable, pq5Var.d, ((Integer) pq5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                ar5 ar5Var = (ar5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                ar5Var.a();
                zq5 zq5Var = ar5Var.c;
                if (zq5Var.b != null) {
                    StringBuilder l = z00.l(str8, "@");
                    l.append(zq5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).h0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                ar5Var.d.c.o(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                nk5 nk5Var = (nk5) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.C1;
                try {
                    nk5Var.run();
                } catch (Exception e3) {
                    ue4.g(e3, true);
                }
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.F0(qj.K(launchActivity, null, of6.M0(2131751062, null) + "\n" + tL_error3.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) tLObject3;
                if (tL_wallPaper3.pattern) {
                    String str11 = tL_wallPaper3.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper2.settings;
                    n2d n2dVar = new n2d(str11, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, ol.r1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper2.settings.motion);
                    n2dVar.g = tL_wallPaper3;
                    tL_wallPaper3 = n2dVar;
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
                            rv7.a().I(R.raw.error, of6.M0(2131753113, null), of6.M0(2131753114, null)).j();
                            return;
                        } else {
                            rv7.a().g0(tL_error4, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    rv7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    rv7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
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
                nk5 nk5Var2 = (nk5) this.e;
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
                                pe4.H(launchActivity4.P);
                                if (!pe4.L(tL_wallPaper4.document, null, true, true).exists()) {
                                    launchActivity4.V0 = pdVar3;
                                    launchActivity4.U0 = true;
                                    launchActivity4.S0 = O0;
                                    launchActivity4.T0 = tL_theme;
                                    launchActivity4.R0 = tL_wallPaper4;
                                    launchActivity4.Q0 = pe4.s(null, tL_wallPaper4.document);
                                    pe4.H(launchActivity4.P).Z(tL_wallPaper4.document, tL_wallPaper4, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper4;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                nk5Var2.run();
                            } catch (Exception e4) {
                                ue4.g(e4, true);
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
                            launchActivity4.P0 = pe4.s(null, document2);
                            launchActivity4.V0 = pdVar3;
                            pe4.H(launchActivity4.P).Z(launchActivity4.T0.document, tL_theme, 1, 1);
                        }
                        b5 = 1;
                    }
                    b5 = b7;
                } else if (tL_error5 != null) {
                    break;
                }
                if (b5 != 0) {
                    try {
                        nk5Var2.run();
                    } catch (Exception e5) {
                        ue4.g(e5, true);
                    }
                    if (b5 == 1) {
                        launchActivity4.F0(qj.K(launchActivity4, of6.M0(2131743829, null), of6.M0(2131743812, null)));
                        return;
                    } else {
                        launchActivity4.F0(qj.K(launchActivity4, of6.M0(2131743829, null), of6.M0(2131743813, null)));
                        return;
                    }
                }
                return;
            case 14:
                ba6 ba6Var = (ba6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = ba6Var.b;
                LaunchActivity launchActivity5 = ba6Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = ba6.d();
                        i = 2131747109;
                    } else {
                        d = ba6.d();
                        i = 2131747110;
                    }
                    ttb.x(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        baa baaVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        b3b.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new x96(ba6Var, (byte) 1), new i46(baaVar, b8));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        yg7.s1(i12).i4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        baa baaVar2 = launchActivity5.Y0;
                        if (baaVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new j46(baaVar2, b8);
                        }
                        ba6Var.u(pVar, false);
                    }
                }
                ba6Var.c();
                return;
            case 15:
                ((rl6) this.b).v1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                ej6 ej6Var = (ej6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                rl6 rl6Var = ej6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    rl6Var.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) rl6Var).currentAccount;
                    qj.c0(i2, tL_error7, rl6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                gk6 gk6Var = (gk6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                rl6 rl6Var2 = gk6Var.F;
                rl6Var2.y1(false, true);
                gk6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    rl6Var2.J1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        gk6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131751157, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131750639, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131747000, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131748929, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        rl6Var2.J1(0, true, null, true);
                        rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131751978, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        rl6Var2.z1(of6.M0(2131745785, null), of6.M0(2131750639, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) rl6Var2).currentAccount;
                            qj.c0(i3, tL_error8, rl6Var2, sendverifyemailcode, gk6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                gk6 gk6Var2 = (gk6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                rl6 rl6Var3 = gk6Var2.F;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && rl6Var3.G == 3) {
                    rl6Var3.finishFragment();
                    rl6Var3.e0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    rl6Var3.q1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            rl6Var3.z1(of6.M0(2131745785, null), of6.M0(2131751157, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            rl6Var3.z1(of6.M0(2131745785, null), of6.M0(2131751154, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) rl6Var3).currentAccount;
                                qj.c0(i4, tL_error9, rl6Var3, verifyemail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                final zk6 zk6Var = (zk6) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.d;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                rl6 rl6Var4 = zk6Var.w;
                zk6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    rl6Var4.getMessagesController().i4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, rl6Var4, true);
                    pVar2.W0 = true;
                    pVar2.d1 = new pic() { // from class: wk6
                        @Override // pic
                        public final void a(Object obj) {
                            byte b10 = b6;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final zk6 zk6Var2 = zk6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    ol.d3(new Runnable() { // from class: xk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            zk6 zk6Var3 = zk6Var2;
                                            switch (b12) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!zk6Var3.f) {
                                                        zk6Var3.f = true;
                                                        zk6Var3.h = str18;
                                                        zk6Var3.n = str19;
                                                        zk6Var3.r = j3;
                                                        zk6Var3.b.setLoading(true);
                                                        zk6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!zk6Var3.f) {
                                                        zk6Var3.f = true;
                                                        zk6Var3.h = str20;
                                                        zk6Var3.n = str21;
                                                        zk6Var3.r = j4;
                                                        zk6Var3.b.setLoading(true);
                                                        zk6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    ol.d3(new Runnable() { // from class: xk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            zk6 zk6Var3 = zk6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!zk6Var3.f) {
                                                        zk6Var3.f = true;
                                                        zk6Var3.h = str18;
                                                        zk6Var3.n = str19;
                                                        zk6Var3.r = j3;
                                                        zk6Var3.b.setLoading(true);
                                                        zk6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!zk6Var3.f) {
                                                        zk6Var3.f = true;
                                                        zk6Var3.h = str20;
                                                        zk6Var3.n = str21;
                                                        zk6Var3.r = j4;
                                                        zk6Var3.b.setLoading(true);
                                                        zk6Var3.o();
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
                    pVar2.e1 = new pic() { // from class: wk6
                        @Override // pic
                        public final void a(Object obj) {
                            byte b10 = b8;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final zk6 zk6Var2 = zk6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    ol.d3(new Runnable() { // from class: xk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            zk6 zk6Var3 = zk6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!zk6Var3.f) {
                                                        zk6Var3.f = true;
                                                        zk6Var3.h = str18;
                                                        zk6Var3.n = str19;
                                                        zk6Var3.r = j3;
                                                        zk6Var3.b.setLoading(true);
                                                        zk6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!zk6Var3.f) {
                                                        zk6Var3.f = true;
                                                        zk6Var3.h = str20;
                                                        zk6Var3.n = str21;
                                                        zk6Var3.r = j4;
                                                        zk6Var3.b.setLoading(true);
                                                        zk6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    ol.d3(new Runnable() { // from class: xk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            zk6 zk6Var3 = zk6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!zk6Var3.f) {
                                                        zk6Var3.f = true;
                                                        zk6Var3.h = str18;
                                                        zk6Var3.n = str19;
                                                        zk6Var3.r = j3;
                                                        zk6Var3.b.setLoading(true);
                                                        zk6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!zk6Var3.f) {
                                                        zk6Var3.f = true;
                                                        zk6Var3.h = str20;
                                                        zk6Var3.n = str21;
                                                        zk6Var3.r = j4;
                                                        zk6Var3.b.setLoading(true);
                                                        zk6Var3.o();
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
                    pVar2.f1 = new y22(zk6Var, b4);
                    rl6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new b41(rl6Var4.a0, null).H(R.raw.error, of6.M0(2131743520, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        ol.d3(new vk6(zk6Var, b5));
                        return;
                    }
                    String str18 = tL_error10.text;
                    zk6Var.e = str18;
                    new b41(rl6Var4.a0, null).H(R.raw.error, of6.a0(null, null, 2131743519, str18));
                    return;
                }
            case 20:
                MediaController mediaController = (MediaController) this.b;
                File file2 = (File) this.c;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.d;
                byte[] bArr2 = (byte[]) this.e;
                bw6 bw6Var = (bw6) this.f;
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
                    ue4.g(new RuntimeException(sb.toString()), true);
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
                ds7.f(mediaController.i1).k(ds7.o2, new Object[0]);
                ds7 f2 = ds7.f(mediaController.i1);
                Integer valueOf = Integer.valueOf(mediaController.h1);
                String absolutePath = file2.getAbsolutePath();
                Float valueOf2 = Float.valueOf(bw6Var.h);
                Float valueOf3 = Float.valueOf(bw6Var.i);
                Object[] objArr = new Object[6];
                objArr[0] = valueOf;
                objArr[1] = tL_document;
                objArr[2] = absolutePath;
                objArr[c] = Boolean.TRUE;
                objArr[c2] = valueOf2;
                objArr[5] = valueOf3;
                f2.k(ds7.r2, objArr);
                return;
            case 21:
                bb7 bb7Var = (bb7) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                pl1 pl1Var = (pl1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                bb7Var.E = true;
                if (tL_error11 != null || pl1Var == null) {
                    bb7Var.m0();
                    return;
                }
                bb7Var.w.o(str19, pl1Var);
                a7b a7bVar = bb7Var.r;
                a7bVar.e = pl1Var;
                a7bVar.c = tL_loadAsyncGraph.x;
                bb7Var.m0();
                return;
            case 22:
                yg7 yg7Var = (yg7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                zl6 zl6Var = (zl6) this.e;
                zl6 zl6Var2 = (zl6) this.f;
                yg7Var.getMessagesStorage().n1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] c22 = yg7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (c22 != null) {
                            sparseArray.put(tL_updateMessageID.id, c22);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        ol.d3(new pd7(yg7Var, sparseArray, b6));
                    }
                }
                Utilities.d.c(new qd7(yg7Var, updates_difference, zl6Var, zl6Var2, (byte) 0));
                return;
            case 23:
                yg7 yg7Var2 = (yg7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                utb utbVar = (utb) this.e;
                vtb vtbVar = (vtb) this.f;
                HashMap hashMap = yg7Var2.I2;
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
                yg7Var2.getFileLoader().j0(false, 67108864, str21, true);
                yg7Var2.getFileLoader().j0(false, 16777216, str20, true);
                return;
            case 24:
                a();
                return;
            case 25:
                yg7 yg7Var3 = (yg7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                zl6 zl6Var3 = (zl6) this.d;
                zl6 zl6Var4 = (zl6) this.e;
                zl6 zl6Var5 = (zl6) this.f;
                yg7Var3.i4(tL_messages_messageViews.users, false);
                yg7Var3.b4(tL_messages_messageViews.chats, false);
                yg7Var3.getNotificationCenter().k(78, zl6Var3, zl6Var4, zl6Var5, Boolean.FALSE);
                return;
            case 26:
                ((mic) this.b).a((ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f);
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                tp7 tp7Var = (tp7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.f;
                TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.e;
                e eVar2 = tp7Var.B1;
                tp7Var.w1 = false;
                if (tL_contacts_importedContacts == null) {
                    ol.U3(tp7Var.M1, true, 0.5f, true, true);
                    ol.U3(tp7Var.N1, false, 0.5f, true, true);
                    qj.c0(tp7Var.a, tL_error12, eVar2, tL_contacts_importContacts, new Object[0]);
                    return;
                } else if (!tL_contacts_importedContacts.users.isEmpty()) {
                    yg7.s1(tp7Var.a).i4(tL_contacts_importedContacts.users, false);
                    yg7.s1(tp7Var.a).H3(tL_contacts_importedContacts.users.get(0), null, eVar2, 1);
                    tp7Var.dismiss();
                    return;
                } else {
                    if (eVar2.getParentActivity() != null) {
                        ol.U3(tp7Var.M1, true, 0.5f, true, true);
                        ol.U3(tp7Var.N1, false, 0.5f, true, true);
                        qj.u(eVar2, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ b05(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ b05(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }

    public /* synthetic */ b05(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
