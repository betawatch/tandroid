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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v15 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ v15(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        xi7 xi7Var = (xi7) this.b;
        TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
        ArrayList arrayList = (ArrayList) this.d;
        wn6 wn6Var = (wn6) this.e;
        wn6 wn6Var2 = (wn6) this.f;
        byte b = 0;
        xi7Var.getMessagesStorage().o1(updates_difference.users, updates_difference.chats, true, false);
        if (!arrayList.isEmpty()) {
            SparseArray sparseArray = new SparseArray();
            for (int i = 0; i < arrayList.size(); i++) {
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList.get(i);
                long[] d2 = xi7Var.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    sparseArray.put(tL_updateMessageID.id, d2);
                }
            }
            if (sparseArray.size() != 0) {
                bm.f3(new mf7(xi7Var, sparseArray, b));
            }
        }
        Utilities.d.b(new nf7(xi7Var, updates_difference, wn6Var, wn6Var2, (byte) 0));
    }

    private final void b() {
        long j;
        ml7 ml7Var = (ml7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        wn6 wn6Var = (wn6) this.f;
        ml7Var.getMessagesController().k4(arrayList, true);
        ml7Var.getMessagesController().d4(arrayList2, true);
        ml7Var.getMessagesController().h4(arrayList3);
        for (int i = 0; i < wn6Var.m(); i++) {
            long j2 = wn6Var.j(i);
            il7 il7Var = (il7) wn6Var.n(i);
            if (ml7Var.getMessagesController().v2(j2) || ml7Var.u0(8, j2) || ml7Var.getMessagesController().C2(j2)) {
                xi7 messagesController = ml7Var.getMessagesController();
                j = j2;
                ml7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.b(new tg2((Object) messagesStorage, j, (Object) new zf7(messagesController, j), (byte) 5));
            } else {
                j = j2;
            }
            int i2 = il7Var.a;
            ml7Var.getMessagesController().r3(j, i2, i2, il7Var.b, false, 0L, il7Var.c, true, 0);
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
        x85 x85Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        fn fnVar;
        fn fnVar2;
        TLRPC.TL_wallPaper tL_wallPaper;
        p pVar;
        m41 d;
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
                d25 d25Var = (d25) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                my0 my0Var = d25Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    e41 Q = new m41(my0Var, d25Var.H0).Q(R.raw.contact_check, 36, kh6.M0(2131746524, null));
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
                    ml7.a0(d25Var.a).m2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    lu2.u(null, 2131743467, new m41(my0Var, d25Var.H0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d25Var.H0, d25Var.getContext());
                    alertDialog$Builder.a.S = kh6.M0(2131746520, null);
                    alertDialog$Builder.a.U = kh6.M0(2131746521, null);
                    k10.u(null, 2131747497, alertDialog$Builder, null);
                }
                d25Var.e2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                h85 h85Var = (h85) this.c;
                de deVar = (de) this.d;
                n75 n75Var = (n75) this.e;
                String str3 = (String) this.f;
                try {
                    deVar.dismiss();
                    if (h85Var != null && !h85Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (x85Var = cVar.c) != null && !x85Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(njc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, h85Var, null);
                        }
                    }
                    n75Var.a(h85Var, str3);
                    if (h85Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (h85Var != null) {
                        h85Var.close();
                    }
                }
            case 2:
                h85 h85Var2 = (h85) this.b;
                ia5 ia5Var = (ia5) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                u75 u75Var = (u75) this.e;
                ea5 ea5Var = (ea5) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(h85Var2, ia5Var.a, ia5Var.h, ia5Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = ma5.h("decrypt challenge", e);
                    bArr = null;
                }
                bm.f3(new np1(bArr, u75Var, h, ea5Var, (byte) 25));
                return;
            case 3:
                ma5 ma5Var = (ma5) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                ia5 ia5Var2 = (ia5) this.d;
                glc glcVar = (glc) this.e;
                h85 h85Var3 = (h85) this.f;
                try {
                    if (!xi7.s1(ma5Var.a).a4.edit().putString(ma5.k(ia5Var2.a.id, ia5Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = ma5.h("save transfer", e2);
                }
                bm.f3(new lf7((Object) ma5Var, str2, (Object) glcVar, (Object) ia5Var2, (Object) h85Var3, (Object) sendtransfer, (byte) 13));
                return;
            case 4:
                ma5 ma5Var2 = (ma5) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                glc glcVar2 = (glc) this.d;
                String str4 = (String) this.e;
                ia5 ia5Var3 = (ia5) this.f;
                if (jSONObject == null) {
                    glcVar2.a(str4);
                    return;
                } else {
                    ma5Var2.E(ia5Var3.a.id, ia5Var3.b, jSONObject, glcVar2);
                    return;
                }
            case 5:
                xe5 xe5Var = (xe5) this.b;
                de deVar2 = (de) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                deVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new m41(xe5Var.E, new f83()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = xe5Var.getContext();
                int i6 = xe5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                iwb iwbVar = xe5Var.H0;
                ue2 ue2Var = xe5Var.P2;
                ta1.m0(context, i6, inputGroupCall, str5, iwbVar, false, (ue2Var == null || (groupCall = ue2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 6:
                xe5 xe5Var2 = (xe5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str6 = (String) this.f;
                xe5Var2.getClass();
                e S = LaunchActivity.S();
                if (S != null) {
                    fa6 fa6Var = new fa6(34, xe5Var2.a, new f83(), S.getContext(), S);
                    fa6Var.o1(null, arrayList, arrayList2, arrayList3, str6);
                    fa6Var.show();
                    return;
                }
                return;
            case 7:
                dg5 dg5Var = (dg5) this.b;
                kd kdVar = (kd) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                j91 j91Var = (j91) this.f;
                dg5Var.setVisibility(8);
                kdVar.setVisibility(8);
                windowManager.removeView(dg5Var);
                windowManager.removeView(kdVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(j91Var);
                return;
            case 8:
                js5 js5Var = (js5) this.b;
                Drawable drawable = (Drawable) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                String str7 = (String) this.f;
                if (drawable instanceof fn) {
                    fn fnVar3 = (fn) drawable;
                    if (!fnVar3.o0) {
                        int i7 = 0;
                        byte b9 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                fnVar2 = fnVar3;
                                b = b9;
                                b2 = b6;
                                b3 = b8;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = fnVar3.v0;
                                if (animatedFileDrawableStream != null) {
                                    File file = fnVar3.H;
                                    long j = fnVar3.I;
                                    boolean z = fnVar3.J;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    ws5 ws5Var = animatedFileDrawableStream.d;
                                    b2 = b6;
                                    b3 = b8;
                                    long j2 = fnVar3.N;
                                    int i8 = fnVar3.K;
                                    b = b9;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = fnVar3.v0;
                                    fnVar = new fn(file, false, j, z ? 1 : 0, document, ws5Var, document, j2, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b9;
                                    b2 = b6;
                                    b3 = b8;
                                    fnVar = new fn(fnVar3.H, false, fnVar3.I, fnVar3.J ? 1 : 0, fnVar3.p0, null, null, fnVar3.N, fnVar3.K, false);
                                }
                                int[] iArr = fnVar.d;
                                int[] iArr2 = fnVar3.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                                fnVar2 = fnVar;
                            }
                            fn fnVar4 = fnVar2;
                            if (imageReceiver.h0(fnVar2, js5Var.d, js5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (fnVar4 == fnVar3) {
                                    b9 = b3;
                                    i7++;
                                    b8 = b3;
                                    b6 = b2;
                                }
                            } else if (fnVar4 != fnVar3) {
                                fnVar4.u();
                            }
                            b9 = b;
                            i7++;
                            b8 = b3;
                            b6 = b2;
                        }
                        if (b9 == 0) {
                            fnVar3.u();
                        }
                        if (str7 == null) {
                            js5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).h0(drawable, js5Var.d, ((Integer) js5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                us5 us5Var = (us5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                us5Var.a();
                ts5 ts5Var = us5Var.c;
                if (ts5Var.b != null) {
                    StringBuilder l = k10.l(str8, "@");
                    l.append(ts5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).h0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                us5Var.d.c.o(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                g76 g76Var = (g76) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.C1;
                try {
                    g76Var.run();
                } catch (Exception e3) {
                    mf4.g(e3, true);
                }
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.F0(dk.K(launchActivity, null, kh6.M0(2131751063, null) + "\n" + tL_error3.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) tLObject3;
                if (tL_wallPaper3.pattern) {
                    String str11 = tL_wallPaper3.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper2.settings;
                    g5d g5dVar = new g5d(str11, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, bm.t1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper2.settings.motion);
                    g5dVar.g = tL_wallPaper3;
                    tL_wallPaper3 = g5dVar;
                }
                dzb dzbVar = new dzb(tL_wallPaper3, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper2.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                dzbVar.H1 = z2;
                dzbVar.G1 = z3;
                dzbVar.p1 = f;
                launchActivity.t0(dzbVar);
                return;
            case 11:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                bm3 bm3Var = (bm3) this.c;
                e eVar = (e) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                String str12 = (String) this.f;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList8 = launchActivity2.D0;
                if (bm3Var == null) {
                    if (eVar instanceof kw1) {
                        ((kw1) eVar).la(user.id, str12, true);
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
                launchActivity2.t0(bm3Var);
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
                            ny7.a().I(R.raw.error, kh6.M0(2131753114, null), kh6.M0(2131753115, null)).j();
                            return;
                        } else {
                            ny7.a().g0(tL_error4, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    ny7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    ny7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject4 instanceof TLRPC.TL_urlAuthResultDefault) {
                        dk.n0(S2, str14, false, true);
                        return;
                    }
                    return;
                }
            case 13:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                de deVar3 = (de) this.d;
                g76 g76Var2 = (g76) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                String str15 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        mwb P0 = nwb.P0(nwb.q0(themeSettings));
                        if (P0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) wallPaper;
                                hf4.H(launchActivity4.P);
                                if (!hf4.L(tL_wallPaper4.document, null, true, true).exists()) {
                                    launchActivity4.V0 = deVar3;
                                    launchActivity4.U0 = true;
                                    launchActivity4.S0 = P0;
                                    launchActivity4.T0 = tL_theme;
                                    launchActivity4.R0 = tL_wallPaper4;
                                    launchActivity4.Q0 = hf4.s(null, tL_wallPaper4.document);
                                    hf4.H(launchActivity4.P).Z(tL_wallPaper4.document, tL_wallPaper4, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper4;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                g76Var2.run();
                            } catch (Exception e4) {
                                mf4.g(e4, true);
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
                            launchActivity4.P0 = hf4.s(null, document2);
                            launchActivity4.V0 = deVar3;
                            hf4.H(launchActivity4.P).Z(launchActivity4.T0.document, tL_theme, 1, 1);
                        }
                        b5 = 1;
                    }
                    b5 = b7;
                } else if (tL_error5 != null) {
                    break;
                }
                if (b5 != 0) {
                    try {
                        g76Var2.run();
                    } catch (Exception e5) {
                        mf4.g(e5, true);
                    }
                    if (b5 == 1) {
                        launchActivity4.F0(dk.K(launchActivity4, kh6.M0(2131743776, null), kh6.M0(2131743759, null)));
                        return;
                    } else {
                        launchActivity4.F0(dk.K(launchActivity4, kh6.M0(2131743776, null), kh6.M0(2131743760, null)));
                        return;
                    }
                }
                return;
            case 14:
                xb6 xb6Var = (xb6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = xb6Var.b;
                LaunchActivity launchActivity5 = xb6Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = xb6.d();
                        i = 2131747061;
                    } else {
                        d = xb6.d();
                        i = 2131747062;
                    }
                    kwb.x(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        pca pcaVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        s5b.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new tb6(xb6Var, (byte) 1), new e66(pcaVar, b8));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        xi7.s1(i12).k4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        pca pcaVar2 = launchActivity5.Y0;
                        if (pcaVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new f66(pcaVar2, b8);
                        }
                        xb6Var.u(pVar, false);
                    }
                }
                xb6Var.c();
                return;
            case 15:
                ((nn6) this.b).v1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                al6 al6Var = (al6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                nn6 nn6Var = al6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    nn6Var.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) nn6Var).currentAccount;
                    dk.c0(i2, tL_error7, nn6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                dm6 dm6Var = (dm6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                nn6 nn6Var2 = dm6Var.F;
                nn6Var2.y1(false, true);
                dm6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    nn6Var2.K1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        dm6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131751158, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131746952, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131748921, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        nn6Var2.K1(0, true, null, true);
                        nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131751979, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        nn6Var2.z1(kh6.M0(2131745734, null), kh6.M0(2131750640, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) nn6Var2).currentAccount;
                            dk.c0(i3, tL_error8, nn6Var2, sendverifyemailcode, dm6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                dm6 dm6Var2 = (dm6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                nn6 nn6Var3 = dm6Var2.F;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && nn6Var3.G == 3) {
                    nn6Var3.finishFragment();
                    nn6Var3.g0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    nn6Var3.q1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            nn6Var3.z1(kh6.M0(2131745734, null), kh6.M0(2131751158, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            nn6Var3.z1(kh6.M0(2131745734, null), kh6.M0(2131751155, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) nn6Var3).currentAccount;
                                dk.c0(i4, tL_error9, nn6Var3, verifyemail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                final wm6 wm6Var = (wm6) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.d;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                nn6 nn6Var4 = wm6Var.w;
                wm6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    nn6Var4.getMessagesController().k4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, nn6Var4, true);
                    pVar2.W0 = true;
                    pVar2.d1 = new glc() { // from class: tm6
                        @Override // glc
                        public final void a(Object obj) {
                            byte b10 = b6;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final wm6 wm6Var2 = wm6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    bm.f3(new Runnable() { // from class: um6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            wm6 wm6Var3 = wm6Var2;
                                            switch (b12) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str18;
                                                        wm6Var3.n = str19;
                                                        wm6Var3.r = j3;
                                                        wm6Var3.b.setLoading(true);
                                                        wm6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str20;
                                                        wm6Var3.n = str21;
                                                        wm6Var3.r = j4;
                                                        wm6Var3.b.setLoading(true);
                                                        wm6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    bm.f3(new Runnable() { // from class: um6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            wm6 wm6Var3 = wm6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str18;
                                                        wm6Var3.n = str19;
                                                        wm6Var3.r = j3;
                                                        wm6Var3.b.setLoading(true);
                                                        wm6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str20;
                                                        wm6Var3.n = str21;
                                                        wm6Var3.r = j4;
                                                        wm6Var3.b.setLoading(true);
                                                        wm6Var3.o();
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
                    pVar2.e1 = new glc() { // from class: tm6
                        @Override // glc
                        public final void a(Object obj) {
                            byte b10 = b8;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final wm6 wm6Var2 = wm6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    bm.f3(new Runnable() { // from class: um6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            wm6 wm6Var3 = wm6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str18;
                                                        wm6Var3.n = str19;
                                                        wm6Var3.r = j3;
                                                        wm6Var3.b.setLoading(true);
                                                        wm6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str20;
                                                        wm6Var3.n = str21;
                                                        wm6Var3.r = j4;
                                                        wm6Var3.b.setLoading(true);
                                                        wm6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    bm.f3(new Runnable() { // from class: um6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            wm6 wm6Var3 = wm6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str18;
                                                        wm6Var3.n = str19;
                                                        wm6Var3.r = j3;
                                                        wm6Var3.b.setLoading(true);
                                                        wm6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str20;
                                                        wm6Var3.n = str21;
                                                        wm6Var3.r = j4;
                                                        wm6Var3.b.setLoading(true);
                                                        wm6Var3.o();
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
                    pVar2.f1 = new h32(wm6Var, b4);
                    nn6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new m41(nn6Var4.a0, null).H(R.raw.error, kh6.M0(2131743467, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        bm.f3(new sm6(wm6Var, b5));
                        return;
                    }
                    String str18 = tL_error10.text;
                    wm6Var.e = str18;
                    new m41(nn6Var4.a0, null).H(R.raw.error, kh6.a0(null, null, 2131743466, str18));
                    return;
                }
            case 20:
                MediaController mediaController = (MediaController) this.b;
                File file2 = (File) this.c;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.d;
                byte[] bArr2 = (byte[]) this.e;
                yx6 yx6Var = (yx6) this.f;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (file2.exists()) {
                    c = 3;
                    c2 = 4;
                } else {
                    boolean z4 = o21.a;
                    StringBuilder sb = new StringBuilder("file not found :( recordTimeCount ");
                    c = 3;
                    c2 = 4;
                    sb.append(mediaController.l1);
                    sb.append(" writedFrames");
                    sb.append(mediaController.m1);
                    mf4.g(new RuntimeException(sb.toString()), true);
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
                dv7.f(mediaController.i1).k(dv7.q2, new Object[0]);
                dv7 f2 = dv7.f(mediaController.i1);
                Integer valueOf = Integer.valueOf(mediaController.h1);
                String absolutePath = file2.getAbsolutePath();
                Float valueOf2 = Float.valueOf(yx6Var.h);
                Float valueOf3 = Float.valueOf(yx6Var.i);
                Object[] objArr = new Object[6];
                objArr[0] = valueOf;
                objArr[1] = tL_document;
                objArr[2] = absolutePath;
                objArr[c] = Boolean.TRUE;
                objArr[c2] = valueOf2;
                objArr[5] = valueOf3;
                f2.k(dv7.t2, objArr);
                return;
            case 21:
                zc7 zc7Var = (zc7) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                am1 am1Var = (am1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                zc7Var.E = true;
                if (tL_error11 != null || am1Var == null) {
                    zc7Var.m0();
                    return;
                }
                zc7Var.w.o(str19, am1Var);
                t9b t9bVar = zc7Var.r;
                t9bVar.e = am1Var;
                t9bVar.c = tL_loadAsyncGraph.x;
                zc7Var.m0();
                return;
            case 22:
                xi7 xi7Var = (xi7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                lwb lwbVar = (lwb) this.e;
                mwb mwbVar = (mwb) this.f;
                HashMap hashMap = xi7Var.K2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, lwbVar != null ? lwbVar : mwbVar);
                if (lwbVar == null) {
                    mwbVar.J = str21;
                    mwbVar.I = str20;
                } else {
                    lwbVar.v = str21;
                    lwbVar.u = str20;
                }
                xi7Var.getFileLoader().j0(false, 67108864, str21, true);
                xi7Var.getFileLoader().j0(false, 16777216, str20, true);
                return;
            case 23:
                xi7 xi7Var2 = (xi7) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.f;
                Object obj = (TLObject) this.c;
                Long l2 = (Long) this.d;
                p14 p14Var = (p14) this.e;
                if (tL_error12 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                    xi7Var2.k4(tL_channels_channelParticipants.users, false);
                    xi7Var2.d4(tL_channels_channelParticipants.chats, false);
                    xi7Var2.getMessagesStorage().o1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
                    ml7 messagesStorage = xi7Var2.getMessagesStorage();
                    messagesStorage.a.b(new uk7(messagesStorage, l2.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
                    xi7Var2.q1.add(l2);
                }
                xi7Var2.p1.remove(l2);
                if (p14Var != null) {
                    p14Var.a(obj instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) obj : null);
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                xi7 xi7Var3 = (xi7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                wn6 wn6Var = (wn6) this.d;
                wn6 wn6Var2 = (wn6) this.e;
                wn6 wn6Var3 = (wn6) this.f;
                xi7Var3.k4(tL_messages_messageViews.users, false);
                xi7Var3.d4(tL_messages_messageViews.chats, false);
                xi7Var3.getNotificationCenter().k(80, wn6Var, wn6Var2, wn6Var3, Boolean.FALSE);
                return;
            case 26:
                ((dlc) this.b).a((ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f);
                return;
            case 27:
                b();
                return;
            case 28:
                ((ml7) this.b).X1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (wn6) this.e, (LongSparseIntArray) this.f);
                return;
            default:
                sr7 sr7Var = (sr7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.f;
                TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.e;
                e eVar2 = sr7Var.B1;
                sr7Var.w1 = false;
                if (tL_contacts_importedContacts == null) {
                    bm.W3(sr7Var.M1, true, 0.5f, true, true);
                    bm.W3(sr7Var.N1, false, 0.5f, true, true);
                    dk.c0(sr7Var.a, tL_error13, eVar2, tL_contacts_importContacts, new Object[0]);
                    return;
                } else if (!tL_contacts_importedContacts.users.isEmpty()) {
                    xi7.s1(sr7Var.a).k4(tL_contacts_importedContacts.users, false);
                    xi7.s1(sr7Var.a).J3(tL_contacts_importedContacts.users.get(0), null, eVar2, 1);
                    sr7Var.dismiss();
                    return;
                } else {
                    if (eVar2.getParentActivity() != null) {
                        bm.W3(sr7Var.M1, true, 0.5f, true, true);
                        bm.W3(sr7Var.N1, false, 0.5f, true, true);
                        dk.u(eVar2, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ v15(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    public /* synthetic */ v15(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ v15(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }
}
