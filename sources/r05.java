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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class r05 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ r05(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        qh7 qh7Var = (qh7) this.b;
        TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        qm6 qm6Var = (qm6) this.e;
        qm6 qm6Var2 = (qm6) this.f;
        byte b = 0;
        qh7Var.getMessagesStorage().o1(updates_difference.users, updates_difference.chats, true, false);
        if (!arrayList.isEmpty()) {
            SparseArray sparseArray = new SparseArray();
            for (int i = 0; i < arrayList.size(); i++) {
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList.get(i);
                long[] d2 = qh7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    sparseArray.put(tL_updateMessageID.id, d2);
                }
            }
            if (sparseArray.size() != 0) {
                ul.e3(new he7(qh7Var, sparseArray, b));
            }
        }
        Utilities.d.b(new ie7(qh7Var, updates_difference, qm6Var, qm6Var2, (byte) 0));
    }

    private final void b() {
        long j;
        gk7 gk7Var = (gk7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        qm6 qm6Var = (qm6) this.f;
        gk7Var.getMessagesController().k4(arrayList, true);
        gk7Var.getMessagesController().d4(arrayList2, true);
        gk7Var.getMessagesController().h4(arrayList3);
        for (int i = 0; i < qm6Var.m(); i++) {
            long j2 = qm6Var.j(i);
            ck7 ck7Var = (ck7) qm6Var.n(i);
            if (gk7Var.getMessagesController().v2(j2) || gk7Var.u0(8, j2) || gk7Var.getMessagesController().C2(j2)) {
                qh7 messagesController = gk7Var.getMessagesController();
                j = j2;
                gk7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new pg2((Object) messagesStorage, j, (Object) new ue7(messagesController, j), (byte) 5));
            } else {
                j = j2;
            }
            int i2 = ck7Var.a;
            gk7Var.getMessagesController().r3(j, i2, i2, ck7Var.b, false, 0L, ck7Var.c, true, 0);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:235:0x0650, code lost:
    
        if ("THEME_FORMAT_INVALID".equals(r0.text) != false) goto L191;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0977  */
    /* JADX WARN: Removed duplicated region for block: B:347:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        s75 s75Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        ym ymVar;
        ym ymVar2;
        TLRPC.TL_wallPaper tL_wallPaper;
        p pVar;
        h41 d;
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
                z05 z05Var = (z05) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                hy0 hy0Var = z05Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    z31 Q = new h41(hy0Var, z05Var.H0).Q(R.raw.contact_check, 36, fg6.M0(2131746533, null));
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
                    gk7.a0(z05Var.a).m2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    gu2.u(null, 2131743476, new h41(hy0Var, z05Var.H0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z05Var.H0, z05Var.getContext());
                    alertDialog$Builder.a.S = fg6.M0(2131746529, null);
                    alertDialog$Builder.a.U = fg6.M0(2131746530, null);
                    f10.u(null, 2131747506, alertDialog$Builder, null);
                }
                z05Var.e2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                b75 b75Var = (b75) this.c;
                wd wdVar = (wd) this.d;
                i65 i65Var = (i65) this.e;
                String str3 = (String) this.f;
                try {
                    wdVar.dismiss();
                    if (b75Var != null && !b75Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (s75Var = cVar.c) != null && !s75Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(uic.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, b75Var, null);
                        }
                    }
                    i65Var.a(b75Var, str3);
                    if (b75Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (b75Var != null) {
                        b75Var.close();
                    }
                }
            case 2:
                b75 b75Var2 = (b75) this.b;
                d95 d95Var = (d95) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                j75 j75Var = (j75) this.e;
                z85 z85Var = (z85) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(b75Var2, d95Var.a, d95Var.h, d95Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = h95.h("decrypt challenge", e);
                    bArr = null;
                }
                ul.e3(new jp1(bArr, j75Var, h, z85Var, (byte) 25));
                return;
            case 3:
                h95 h95Var = (h95) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                d95 d95Var2 = (d95) this.d;
                mkc mkcVar = (mkc) this.e;
                b75 b75Var3 = (b75) this.f;
                try {
                    if (!qh7.s1(h95Var.a).a4.edit().putString(h95.k(d95Var2.a.id, d95Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = h95.h("save transfer", e2);
                }
                ul.e3(new ge7((Object) h95Var, str2, (Object) mkcVar, (Object) d95Var2, (Object) b75Var3, (Object) sendtransfer, (byte) 13));
                return;
            case 4:
                h95 h95Var2 = (h95) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                mkc mkcVar2 = (mkc) this.d;
                String str4 = (String) this.e;
                d95 d95Var3 = (d95) this.f;
                if (jSONObject == null) {
                    mkcVar2.a(str4);
                    return;
                } else {
                    h95Var2.E(d95Var3.a.id, d95Var3.b, jSONObject, mkcVar2);
                    return;
                }
            case 5:
                td5 td5Var = (td5) this.b;
                wd wdVar2 = (wd) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                wdVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new h41(td5Var.E, new a83()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = td5Var.getContext();
                int i6 = td5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                nvb nvbVar = td5Var.H0;
                qe2 qe2Var = td5Var.P2;
                oa1.m0(context, i6, inputGroupCall, str5, nvbVar, false, (qe2Var == null || (groupCall = qe2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 6:
                td5 td5Var2 = (td5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str6 = (String) this.f;
                td5Var2.getClass();
                e S = LaunchActivity.S();
                if (S != null) {
                    z86 z86Var = new z86(34, td5Var2.a, new a83(), S.getContext(), S);
                    z86Var.o1(null, arrayList, arrayList2, arrayList3, str6);
                    z86Var.show();
                    return;
                }
                return;
            case 7:
                ye5 ye5Var = (ye5) this.b;
                ld ldVar = (ld) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                d91 d91Var = (d91) this.f;
                ye5Var.setVisibility(8);
                ldVar.setVisibility(8);
                windowManager.removeView(ye5Var);
                windowManager.removeView(ldVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(d91Var);
                return;
            case 8:
                fr5 fr5Var = (fr5) this.b;
                Drawable drawable = (Drawable) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                String str7 = (String) this.f;
                if (drawable instanceof ym) {
                    ym ymVar3 = (ym) drawable;
                    if (!ymVar3.o0) {
                        int i7 = 0;
                        byte b9 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                ymVar2 = ymVar3;
                                b = b9;
                                b2 = b6;
                                b3 = b8;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = ymVar3.v0;
                                if (animatedFileDrawableStream != null) {
                                    File file = ymVar3.H;
                                    long j = ymVar3.I;
                                    boolean z = ymVar3.J;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    sr5 sr5Var = animatedFileDrawableStream.d;
                                    b2 = b6;
                                    b3 = b8;
                                    long j2 = ymVar3.N;
                                    int i8 = ymVar3.K;
                                    b = b9;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = ymVar3.v0;
                                    ymVar = new ym(file, false, j, z ? 1 : 0, document, sr5Var, document, j2, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b9;
                                    b2 = b6;
                                    b3 = b8;
                                    ymVar = new ym(ymVar3.H, false, ymVar3.I, ymVar3.J ? 1 : 0, ymVar3.p0, null, null, ymVar3.N, ymVar3.K, false);
                                }
                                int[] iArr = ymVar.d;
                                int[] iArr2 = ymVar3.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                                ymVar2 = ymVar;
                            }
                            ym ymVar4 = ymVar2;
                            if (imageReceiver.h0(ymVar2, fr5Var.d, fr5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (ymVar4 == ymVar3) {
                                    b9 = b3;
                                    i7++;
                                    b8 = b3;
                                    b6 = b2;
                                }
                            } else if (ymVar4 != ymVar3) {
                                ymVar4.u();
                            }
                            b9 = b;
                            i7++;
                            b8 = b3;
                            b6 = b2;
                        }
                        if (b9 == 0) {
                            ymVar3.u();
                        }
                        if (str7 == null) {
                            fr5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).h0(drawable, fr5Var.d, ((Integer) fr5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                qr5 qr5Var = (qr5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                qr5Var.a();
                pr5 pr5Var = qr5Var.c;
                if (pr5Var.b != null) {
                    StringBuilder l = f10.l(str8, "@");
                    l.append(pr5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).h0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                qr5Var.d.c.o(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                uh5 uh5Var = (uh5) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.C1;
                try {
                    uh5Var.run();
                } catch (Exception e3) {
                    if4.g(e3, true);
                }
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.F0(xj.K(launchActivity, null, fg6.M0(2131751063, null) + "\n" + tL_error3.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) tLObject3;
                if (tL_wallPaper3.pattern) {
                    String str11 = tL_wallPaper3.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper2.settings;
                    k4d k4dVar = new k4d(str11, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, ul.s1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper2.settings.motion);
                    k4dVar.g = tL_wallPaper3;
                    tL_wallPaper3 = k4dVar;
                }
                jyb jybVar = new jyb(tL_wallPaper3, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper2.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                jybVar.H1 = z2;
                jybVar.G1 = z3;
                jybVar.p1 = f;
                launchActivity.t0(jybVar);
                return;
            case 11:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                xl3 xl3Var = (xl3) this.c;
                e eVar = (e) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                String str12 = (String) this.f;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList8 = launchActivity2.D0;
                if (xl3Var == null) {
                    if (eVar instanceof gw1) {
                        ((gw1) eVar).la(user.id, str12, true);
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
                launchActivity2.t0(xl3Var);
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
                            ix7.a().I(R.raw.error, fg6.M0(2131753114, null), fg6.M0(2131753115, null)).j();
                            return;
                        } else {
                            ix7.a().g0(tL_error4, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    ix7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    ix7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject4 instanceof TLRPC.TL_urlAuthResultDefault) {
                        xj.n0(S2, str14, false, true);
                        return;
                    }
                    return;
                }
            case 13:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                wd wdVar3 = (wd) this.d;
                uh5 uh5Var2 = (uh5) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                String str15 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        rvb P0 = svb.P0(svb.q0(themeSettings));
                        if (P0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) wallPaper;
                                df4.H(launchActivity4.P);
                                if (!df4.L(tL_wallPaper4.document, null, true, true).exists()) {
                                    launchActivity4.V0 = wdVar3;
                                    launchActivity4.U0 = true;
                                    launchActivity4.S0 = P0;
                                    launchActivity4.T0 = tL_theme;
                                    launchActivity4.R0 = tL_wallPaper4;
                                    launchActivity4.Q0 = df4.s(null, tL_wallPaper4.document);
                                    df4.H(launchActivity4.P).Z(tL_wallPaper4.document, tL_wallPaper4, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper4;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                uh5Var2.run();
                            } catch (Exception e4) {
                                if4.g(e4, true);
                            }
                            launchActivity4.r0(tL_theme, tL_wallPaper, P0);
                        } else {
                            b7 = 1;
                        }
                    } else {
                        TLRPC.Document document2 = tL_theme.document;
                        if (document2 != null) {
                            launchActivity4.U0 = false;
                            launchActivity4.T0 = tL_theme;
                            launchActivity4.P0 = df4.s(null, document2);
                            launchActivity4.V0 = wdVar3;
                            df4.H(launchActivity4.P).Z(launchActivity4.T0.document, tL_theme, 1, 1);
                        }
                        b5 = 1;
                    }
                    b5 = b7;
                } else if (tL_error5 != null) {
                    break;
                }
                if (b5 != 0) {
                    try {
                        uh5Var2.run();
                    } catch (Exception e5) {
                        if4.g(e5, true);
                    }
                    if (b5 == 1) {
                        launchActivity4.F0(xj.K(launchActivity4, fg6.M0(2131743785, null), fg6.M0(2131743768, null)));
                        return;
                    } else {
                        launchActivity4.F0(xj.K(launchActivity4, fg6.M0(2131743785, null), fg6.M0(2131743769, null)));
                        return;
                    }
                }
                return;
            case 14:
                sa6 sa6Var = (sa6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = sa6Var.b;
                LaunchActivity launchActivity5 = sa6Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = sa6.d();
                        i = 2131747070;
                    } else {
                        d = sa6.d();
                        i = 2131747071;
                    }
                    pvb.x(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        vba vbaVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        x4b.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new na6(sa6Var, (byte) 1), new y46(vbaVar, b8));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        qh7.s1(i12).k4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        vba vbaVar2 = launchActivity5.Y0;
                        if (vbaVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new z46(vbaVar2, b8);
                        }
                        sa6Var.u(pVar, false);
                    }
                }
                sa6Var.c();
                return;
            case 15:
                ((im6) this.b).v1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                vj6 vj6Var = (vj6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                im6 im6Var = vj6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    im6Var.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) im6Var).currentAccount;
                    xj.c0(i2, tL_error7, im6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                xk6 xk6Var = (xk6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                im6 im6Var2 = xk6Var.F;
                im6Var2.y1(false, true);
                xk6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    im6Var2.J1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        xk6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131751158, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131746961, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131748930, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        im6Var2.J1(0, true, null, true);
                        im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131751979, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        im6Var2.z1(fg6.M0(2131745743, null), fg6.M0(2131750640, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) im6Var2).currentAccount;
                            xj.c0(i3, tL_error8, im6Var2, sendverifyemailcode, xk6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                xk6 xk6Var2 = (xk6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                im6 im6Var3 = xk6Var2.F;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && im6Var3.G == 3) {
                    im6Var3.finishFragment();
                    im6Var3.e0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    im6Var3.q1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            im6Var3.z1(fg6.M0(2131745743, null), fg6.M0(2131751158, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            im6Var3.z1(fg6.M0(2131745743, null), fg6.M0(2131751155, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) im6Var3).currentAccount;
                                xj.c0(i4, tL_error9, im6Var3, verifyemail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                final rl6 rl6Var = (rl6) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.d;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                im6 im6Var4 = rl6Var.w;
                rl6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    im6Var4.getMessagesController().k4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, im6Var4, true);
                    pVar2.W0 = true;
                    pVar2.d1 = new mkc() { // from class: nl6
                        @Override // mkc
                        public final void a(Object obj) {
                            byte b10 = b6;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final rl6 rl6Var2 = rl6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    ul.e3(new Runnable() { // from class: ol6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            rl6 rl6Var3 = rl6Var2;
                                            switch (b12) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!rl6Var3.f) {
                                                        rl6Var3.f = true;
                                                        rl6Var3.h = str18;
                                                        rl6Var3.n = str19;
                                                        rl6Var3.r = j3;
                                                        rl6Var3.b.setLoading(true);
                                                        rl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!rl6Var3.f) {
                                                        rl6Var3.f = true;
                                                        rl6Var3.h = str20;
                                                        rl6Var3.n = str21;
                                                        rl6Var3.r = j4;
                                                        rl6Var3.b.setLoading(true);
                                                        rl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    ul.e3(new Runnable() { // from class: ol6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            rl6 rl6Var3 = rl6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!rl6Var3.f) {
                                                        rl6Var3.f = true;
                                                        rl6Var3.h = str18;
                                                        rl6Var3.n = str19;
                                                        rl6Var3.r = j3;
                                                        rl6Var3.b.setLoading(true);
                                                        rl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!rl6Var3.f) {
                                                        rl6Var3.f = true;
                                                        rl6Var3.h = str20;
                                                        rl6Var3.n = str21;
                                                        rl6Var3.r = j4;
                                                        rl6Var3.b.setLoading(true);
                                                        rl6Var3.o();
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
                    pVar2.e1 = new mkc() { // from class: nl6
                        @Override // mkc
                        public final void a(Object obj) {
                            byte b10 = b8;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final rl6 rl6Var2 = rl6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    ul.e3(new Runnable() { // from class: ol6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            rl6 rl6Var3 = rl6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!rl6Var3.f) {
                                                        rl6Var3.f = true;
                                                        rl6Var3.h = str18;
                                                        rl6Var3.n = str19;
                                                        rl6Var3.r = j3;
                                                        rl6Var3.b.setLoading(true);
                                                        rl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!rl6Var3.f) {
                                                        rl6Var3.f = true;
                                                        rl6Var3.h = str20;
                                                        rl6Var3.n = str21;
                                                        rl6Var3.r = j4;
                                                        rl6Var3.b.setLoading(true);
                                                        rl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    ul.e3(new Runnable() { // from class: ol6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            rl6 rl6Var3 = rl6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!rl6Var3.f) {
                                                        rl6Var3.f = true;
                                                        rl6Var3.h = str18;
                                                        rl6Var3.n = str19;
                                                        rl6Var3.r = j3;
                                                        rl6Var3.b.setLoading(true);
                                                        rl6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!rl6Var3.f) {
                                                        rl6Var3.f = true;
                                                        rl6Var3.h = str20;
                                                        rl6Var3.n = str21;
                                                        rl6Var3.r = j4;
                                                        rl6Var3.b.setLoading(true);
                                                        rl6Var3.o();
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
                    pVar2.f1 = new d32(rl6Var, b4);
                    im6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new h41(im6Var4.a0, null).H(R.raw.error, fg6.M0(2131743476, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        ul.e3(new ml6(rl6Var, b5));
                        return;
                    }
                    String str18 = tL_error10.text;
                    rl6Var.e = str18;
                    new h41(im6Var4.a0, null).H(R.raw.error, fg6.a0(null, null, 2131743475, str18));
                    return;
                }
            case 20:
                MediaController mediaController = (MediaController) this.b;
                File file2 = (File) this.c;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.d;
                byte[] bArr2 = (byte[]) this.e;
                tw6 tw6Var = (tw6) this.f;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (file2.exists()) {
                    c = 3;
                    c2 = 4;
                } else {
                    boolean z4 = j21.a;
                    StringBuilder sb = new StringBuilder("file not found :( recordTimeCount ");
                    c = 3;
                    c2 = 4;
                    sb.append(mediaController.l1);
                    sb.append(" writedFrames");
                    sb.append(mediaController.m1);
                    if4.g(new RuntimeException(sb.toString()), true);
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
                yt7.f(mediaController.i1).k(yt7.q2, new Object[0]);
                yt7 f2 = yt7.f(mediaController.i1);
                Integer valueOf = Integer.valueOf(mediaController.h1);
                String absolutePath = file2.getAbsolutePath();
                Float valueOf2 = Float.valueOf(tw6Var.h);
                Float valueOf3 = Float.valueOf(tw6Var.i);
                Object[] objArr = new Object[6];
                objArr[0] = valueOf;
                objArr[1] = tL_document;
                objArr[2] = absolutePath;
                objArr[c] = Boolean.TRUE;
                objArr[c2] = valueOf2;
                objArr[5] = valueOf3;
                f2.k(yt7.t2, objArr);
                return;
            case 21:
                tb7 tb7Var = (tb7) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                vl1 vl1Var = (vl1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                tb7Var.E = true;
                if (tL_error11 != null || vl1Var == null) {
                    tb7Var.m0();
                    return;
                }
                tb7Var.w.o(str19, vl1Var);
                x8b x8bVar = tb7Var.r;
                x8bVar.e = vl1Var;
                x8bVar.c = tL_loadAsyncGraph.x;
                tb7Var.m0();
                return;
            case 22:
                qh7 qh7Var = (qh7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                qvb qvbVar = (qvb) this.e;
                rvb rvbVar = (rvb) this.f;
                HashMap hashMap = qh7Var.K2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, qvbVar != null ? qvbVar : rvbVar);
                if (qvbVar == null) {
                    rvbVar.J = str21;
                    rvbVar.I = str20;
                } else {
                    qvbVar.v = str21;
                    qvbVar.u = str20;
                }
                qh7Var.getFileLoader().j0(false, 67108864, str21, true);
                qh7Var.getFileLoader().j0(false, 16777216, str20, true);
                return;
            case 23:
                qh7 qh7Var2 = (qh7) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.f;
                Object obj = (TLObject) this.c;
                Long l2 = (Long) this.d;
                k14 k14Var = (k14) this.e;
                if (tL_error12 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                    qh7Var2.k4(tL_channels_channelParticipants.users, false);
                    qh7Var2.d4(tL_channels_channelParticipants.chats, false);
                    qh7Var2.getMessagesStorage().o1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
                    gk7 messagesStorage = qh7Var2.getMessagesStorage();
                    messagesStorage.a.b(new nj7(messagesStorage, l2.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
                    qh7Var2.q1.add(l2);
                }
                qh7Var2.p1.remove(l2);
                if (k14Var != null) {
                    k14Var.a(obj instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) obj : null);
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                qh7 qh7Var3 = (qh7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                qm6 qm6Var = (qm6) this.d;
                qm6 qm6Var2 = (qm6) this.e;
                qm6 qm6Var3 = (qm6) this.f;
                qh7Var3.k4(tL_messages_messageViews.users, false);
                qh7Var3.d4(tL_messages_messageViews.chats, false);
                qh7Var3.getNotificationCenter().k(80, qm6Var, qm6Var2, qm6Var3, Boolean.FALSE);
                return;
            case 26:
                ((jkc) this.b).a((ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f);
                return;
            case 27:
                b();
                return;
            case 28:
                ((gk7) this.b).X1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (qm6) this.e, (LongSparseIntArray) this.f);
                return;
            default:
                kq7 kq7Var = (kq7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.f;
                TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.e;
                e eVar2 = kq7Var.B1;
                kq7Var.w1 = false;
                if (tL_contacts_importedContacts == null) {
                    ul.V3(kq7Var.M1, true, 0.5f, true, true);
                    ul.V3(kq7Var.N1, false, 0.5f, true, true);
                    xj.c0(kq7Var.a, tL_error13, eVar2, tL_contacts_importContacts, new Object[0]);
                    return;
                } else if (!tL_contacts_importedContacts.users.isEmpty()) {
                    qh7.s1(kq7Var.a).k4(tL_contacts_importedContacts.users, false);
                    qh7.s1(kq7Var.a).J3(tL_contacts_importedContacts.users.get(0), null, eVar2, 1);
                    kq7Var.dismiss();
                    return;
                } else {
                    if (eVar2.getParentActivity() != null) {
                        ul.V3(kq7Var.M1, true, 0.5f, true, true);
                        ul.V3(kq7Var.N1, false, 0.5f, true, true);
                        xj.u(eVar2, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ r05(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    public /* synthetic */ r05(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ r05(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }
}
