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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qx4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ qx4(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    private final void a() {
        ce7 ce7Var = (ce7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        lz3 lz3Var = (lz3) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            ce7Var.j4(tL_channels_channelParticipants.users, false);
            ce7Var.c4(tL_channels_channelParticipants.chats, false);
            ce7Var.getMessagesStorage().n1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
            rg7 messagesStorage = ce7Var.getMessagesStorage();
            messagesStorage.a.c(new ag7(messagesStorage, l.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
            ce7Var.o1.add(l);
        }
        ce7Var.n1.remove(l);
        if (lz3Var != null) {
            lz3Var.a(tLObject instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) tLObject : null);
        }
    }

    private final void b() {
        long j;
        rg7 rg7Var = (rg7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        ej6 ej6Var = (ej6) this.f;
        rg7Var.getMessagesController().j4(arrayList, true);
        rg7Var.getMessagesController().c4(arrayList2, true);
        rg7Var.getMessagesController().g4(arrayList3);
        for (int i = 0; i < ej6Var.m(); i++) {
            long j2 = ej6Var.j(i);
            ng7 ng7Var = (ng7) ej6Var.n(i);
            if (rg7Var.getMessagesController().v2(j2) || rg7Var.u0(8, j2) || rg7Var.getMessagesController().C2(j2)) {
                ce7 messagesController = rg7Var.getMessagesController();
                j = j2;
                rg7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.c(new df2((Object) messagesStorage, j, (Object) new fb7(messagesController, j), (byte) 5));
            } else {
                j = j2;
            }
            int i2 = ng7Var.a;
            rg7Var.getMessagesController().r3(j, i2, i2, ng7Var.b, false, 0L, ng7Var.c, true, 0);
        }
    }

    private final void c() {
        ((rg7) this.b).W1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (ej6) this.e, (LongSparseIntArray) this.f);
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
        h45 h45Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        km kmVar;
        km kmVar2;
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
                yx4 yx4Var = (yx4) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                ex0 ex0Var = yx4Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    w21 Q = new e31(ex0Var, yx4Var.J0).Q(R.raw.contact_check, 36, sc6.M0(2131746577, null));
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
                    rg7.a0(yx4Var.a).l2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    ks2.v(null, 2131743526, new e31(ex0Var, yx4Var.J0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, yx4Var.J0, yx4Var.getContext());
                    alertDialog$Builder.a.S = sc6.M0(2131746573, null);
                    alertDialog$Builder.a.U = sc6.M0(2131746574, null);
                    b00.u(null, 2131747550, alertDialog$Builder, null);
                }
                yx4Var.i2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                z35 z35Var = (z35) this.c;
                hd hdVar = (hd) this.d;
                g35 g35Var = (g35) this.e;
                String str3 = (String) this.f;
                try {
                    hdVar.dismiss();
                    if (z35Var != null && !z35Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (h45Var = cVar.c) != null && !h45Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(pdc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, z35Var, null);
                        }
                    }
                    g35Var.a(z35Var, str3);
                    if (z35Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (z35Var != null) {
                        z35Var.close();
                    }
                }
            case 2:
                z35 z35Var2 = (z35) this.b;
                t55 t55Var = (t55) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                s45 s45Var = (s45) this.e;
                p55 p55Var = (p55) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(z35Var2, t55Var.a, t55Var.h, t55Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = x55.h("decrypt challenge", e);
                    bArr = null;
                }
                gl.d3(new co1(bArr, s45Var, h, p55Var, (byte) 25));
                return;
            case 3:
                x55 x55Var = (x55) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                t55 t55Var2 = (t55) this.d;
                gfc gfcVar = (gfc) this.e;
                z35 z35Var3 = (z35) this.f;
                try {
                    if (!ce7.s1(x55Var.a).Y3.edit().putString(x55.k(t55Var2.a.id, t55Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = x55.h("save transfer", e2);
                }
                gl.d3(new ga7((Object) x55Var, str2, (Object) gfcVar, (Object) t55Var2, (Object) z35Var3, (Object) sendtransfer, (byte) 11));
                return;
            case 4:
                x55 x55Var2 = (x55) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                gfc gfcVar2 = (gfc) this.d;
                String str4 = (String) this.e;
                t55 t55Var3 = (t55) this.f;
                if (jSONObject == null) {
                    gfcVar2.a(str4);
                    return;
                } else {
                    x55Var2.E(t55Var3.a.id, t55Var3.b, jSONObject, gfcVar2);
                    return;
                }
            case 5:
                ha5 ha5Var = (ha5) this.b;
                hd hdVar2 = (hd) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                hdVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new e31(ha5Var.F, new f63()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = ha5Var.getContext();
                int i6 = ha5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                kqb kqbVar = ha5Var.J0;
                dd2 dd2Var = ha5Var.T2;
                k91.k0(context, i6, inputGroupCall, str5, kqbVar, false, (dd2Var == null || (groupCall = dd2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 6:
                ha5 ha5Var2 = (ha5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str6 = (String) this.f;
                ha5Var2.getClass();
                e S = LaunchActivity.S();
                if (S != null) {
                    o56 o56Var = new o56(34, ha5Var2.a, new f63(), S.getContext(), S);
                    o56Var.u1(null, arrayList, arrayList2, arrayList3, str6);
                    o56Var.show();
                    return;
                }
                return;
            case 7:
                nb5 nb5Var = (nb5) this.b;
                yc ycVar = (yc) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                a81 a81Var = (a81) this.f;
                nb5Var.setVisibility(8);
                ycVar.setVisibility(8);
                windowManager.removeView(nb5Var);
                windowManager.removeView(ycVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(a81Var);
                return;
            case 8:
                vn5 vn5Var = (vn5) this.b;
                Drawable drawable = (Drawable) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                String str7 = (String) this.f;
                if (drawable instanceof km) {
                    km kmVar3 = (km) drawable;
                    if (!kmVar3.o0) {
                        int i7 = 0;
                        byte b9 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                kmVar2 = kmVar3;
                                b = b9;
                                b2 = b6;
                                b3 = b8;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = kmVar3.v0;
                                if (animatedFileDrawableStream != null) {
                                    File file = kmVar3.H;
                                    long j = kmVar3.I;
                                    boolean z = kmVar3.J;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    io5 io5Var = animatedFileDrawableStream.d;
                                    b2 = b6;
                                    b3 = b8;
                                    long j2 = kmVar3.N;
                                    int i8 = kmVar3.K;
                                    b = b9;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = kmVar3.v0;
                                    kmVar = new km(file, false, j, z ? 1 : 0, document, io5Var, document, j2, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b9;
                                    b2 = b6;
                                    b3 = b8;
                                    kmVar = new km(kmVar3.H, false, kmVar3.I, kmVar3.J ? 1 : 0, kmVar3.p0, null, null, kmVar3.N, kmVar3.K, false);
                                }
                                int[] iArr = kmVar.d;
                                int[] iArr2 = kmVar3.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                                kmVar2 = kmVar;
                            }
                            km kmVar4 = kmVar2;
                            if (imageReceiver.h0(kmVar2, vn5Var.d, vn5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (kmVar4 == kmVar3) {
                                    b9 = b3;
                                    i7++;
                                    b8 = b3;
                                    b6 = b2;
                                }
                            } else if (kmVar4 != kmVar3) {
                                kmVar4.u();
                            }
                            b9 = b;
                            i7++;
                            b8 = b3;
                            b6 = b2;
                        }
                        if (b9 == 0) {
                            kmVar3.u();
                        }
                        if (str7 == null) {
                            vn5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).h0(drawable, vn5Var.d, ((Integer) vn5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                go5 go5Var = (go5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                go5Var.a();
                fo5 fo5Var = go5Var.c;
                if (fo5Var.b != null) {
                    StringBuilder l = b00.l(str8, "@");
                    l.append(fo5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).h0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                go5Var.d.c.l(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                sh5 sh5Var = (sh5) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.C1;
                try {
                    sh5Var.run();
                } catch (Exception e3) {
                    yc4.g(e3, true);
                }
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.F0(ij.K(launchActivity, null, sc6.M0(2131751062, null) + "\n" + tL_error3.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) tLObject3;
                if (tL_wallPaper3.pattern) {
                    String str11 = tL_wallPaper3.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper2.settings;
                    uyc uycVar = new uyc(str11, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, gl.r1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper2.settings.motion);
                    uycVar.g = tL_wallPaper3;
                    tL_wallPaper3 = uycVar;
                }
                ftb ftbVar = new ftb(tL_wallPaper3, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper2.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                ftbVar.H1 = z2;
                ftbVar.G1 = z3;
                ftbVar.p1 = f;
                launchActivity.t0(ftbVar);
                return;
            case 11:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                dk3 dk3Var = (dk3) this.c;
                e eVar = (e) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                String str12 = (String) this.f;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList8 = launchActivity2.D0;
                if (dk3Var == null) {
                    if (eVar instanceof cv1) {
                        ((cv1) eVar).la(user.id, str12, true);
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
                launchActivity2.t0(dk3Var);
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
                            ps7.a().I(R.raw.error, sc6.M0(2131753113, null), sc6.M0(2131753114, null)).j();
                            return;
                        } else {
                            ps7.a().g0(tL_error4, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    ps7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    ps7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject4 instanceof TLRPC.TL_urlAuthResultDefault) {
                        ij.n0(S2, str14, false, true);
                        return;
                    }
                    return;
                }
            case 13:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                hd hdVar3 = (hd) this.d;
                sh5 sh5Var2 = (sh5) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                String str15 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        oqb O0 = pqb.O0(pqb.q0(themeSettings));
                        if (O0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) wallPaper;
                                tc4.H(launchActivity4.P);
                                if (!tc4.K(tL_wallPaper4.document, null, true, true).exists()) {
                                    launchActivity4.V0 = hdVar3;
                                    launchActivity4.U0 = true;
                                    launchActivity4.S0 = O0;
                                    launchActivity4.T0 = tL_theme;
                                    launchActivity4.R0 = tL_wallPaper4;
                                    launchActivity4.Q0 = tc4.s(null, tL_wallPaper4.document);
                                    tc4.H(launchActivity4.P).Y(tL_wallPaper4.document, tL_wallPaper4, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper4;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                sh5Var2.run();
                            } catch (Exception e4) {
                                yc4.g(e4, true);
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
                            launchActivity4.P0 = tc4.s(null, document2);
                            launchActivity4.V0 = hdVar3;
                            tc4.H(launchActivity4.P).Y(launchActivity4.T0.document, tL_theme, 1, 1);
                        }
                        b5 = 1;
                    }
                    b5 = b7;
                } else if (tL_error5 != null) {
                    break;
                }
                if (b5 != 0) {
                    try {
                        sh5Var2.run();
                    } catch (Exception e5) {
                        yc4.g(e5, true);
                    }
                    if (b5 == 1) {
                        launchActivity4.F0(ij.K(launchActivity4, sc6.M0(2131743835, null), sc6.M0(2131743818, null)));
                        return;
                    } else {
                        launchActivity4.F0(ij.K(launchActivity4, sc6.M0(2131743835, null), sc6.M0(2131743819, null)));
                        return;
                    }
                }
                return;
            case 14:
                h76 h76Var = (h76) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = h76Var.b;
                LaunchActivity launchActivity5 = h76Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = h76.d();
                        i = 2131747114;
                    } else {
                        d = h76.d();
                        i = 2131747115;
                    }
                    mqb.x(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        c7a c7aVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        wza.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new d76(h76Var, (byte) 1), new o16(c7aVar, b8));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        ce7.s1(i12).j4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        c7a c7aVar2 = launchActivity5.Y0;
                        if (c7aVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new p16(c7aVar2, b8);
                        }
                        h76Var.u(pVar, false);
                    }
                }
                h76Var.c();
                return;
            case 15:
                ((vi6) this.b).u1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                ig6 ig6Var = (ig6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                vi6 vi6Var = ig6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    vi6Var.p1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) vi6Var).currentAccount;
                    ij.c0(i2, tL_error7, vi6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                kh6 kh6Var = (kh6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                vi6 vi6Var2 = kh6Var.F;
                vi6Var2.x1(false, true);
                kh6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    vi6Var2.I1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        kh6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131751157, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131747005, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131748929, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        vi6Var2.I1(0, true, null, true);
                        vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131751978, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        vi6Var2.y1(sc6.M0(2131745790, null), sc6.M0(2131750639, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) vi6Var2).currentAccount;
                            ij.c0(i3, tL_error8, vi6Var2, sendverifyemailcode, kh6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                kh6 kh6Var2 = (kh6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                vi6 vi6Var3 = kh6Var2.F;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && vi6Var3.G == 3) {
                    vi6Var3.finishFragment();
                    vi6Var3.e0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    vi6Var3.p1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            vi6Var3.y1(sc6.M0(2131745790, null), sc6.M0(2131751157, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            vi6Var3.y1(sc6.M0(2131745790, null), sc6.M0(2131751154, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) vi6Var3).currentAccount;
                                ij.c0(i4, tL_error9, vi6Var3, verifyemail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                final ei6 ei6Var = (ei6) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.d;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                vi6 vi6Var4 = ei6Var.w;
                ei6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    vi6Var4.getMessagesController().j4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, vi6Var4, true);
                    pVar2.W0 = true;
                    pVar2.d1 = new gfc() { // from class: ai6
                        @Override // gfc
                        public final void a(Object obj) {
                            byte b10 = b6;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final ei6 ei6Var2 = ei6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    gl.d3(new Runnable() { // from class: bi6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            ei6 ei6Var3 = ei6Var2;
                                            switch (b12) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!ei6Var3.f) {
                                                        ei6Var3.f = true;
                                                        ei6Var3.h = str18;
                                                        ei6Var3.n = str19;
                                                        ei6Var3.r = j3;
                                                        ei6Var3.b.setLoading(true);
                                                        ei6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!ei6Var3.f) {
                                                        ei6Var3.f = true;
                                                        ei6Var3.h = str20;
                                                        ei6Var3.n = str21;
                                                        ei6Var3.r = j4;
                                                        ei6Var3.b.setLoading(true);
                                                        ei6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    gl.d3(new Runnable() { // from class: bi6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            ei6 ei6Var3 = ei6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!ei6Var3.f) {
                                                        ei6Var3.f = true;
                                                        ei6Var3.h = str18;
                                                        ei6Var3.n = str19;
                                                        ei6Var3.r = j3;
                                                        ei6Var3.b.setLoading(true);
                                                        ei6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!ei6Var3.f) {
                                                        ei6Var3.f = true;
                                                        ei6Var3.h = str20;
                                                        ei6Var3.n = str21;
                                                        ei6Var3.r = j4;
                                                        ei6Var3.b.setLoading(true);
                                                        ei6Var3.o();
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
                    pVar2.e1 = new gfc() { // from class: ai6
                        @Override // gfc
                        public final void a(Object obj) {
                            byte b10 = b8;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final ei6 ei6Var2 = ei6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    gl.d3(new Runnable() { // from class: bi6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            ei6 ei6Var3 = ei6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!ei6Var3.f) {
                                                        ei6Var3.f = true;
                                                        ei6Var3.h = str18;
                                                        ei6Var3.n = str19;
                                                        ei6Var3.r = j3;
                                                        ei6Var3.b.setLoading(true);
                                                        ei6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!ei6Var3.f) {
                                                        ei6Var3.f = true;
                                                        ei6Var3.h = str20;
                                                        ei6Var3.n = str21;
                                                        ei6Var3.r = j4;
                                                        ei6Var3.b.setLoading(true);
                                                        ei6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    gl.d3(new Runnable() { // from class: bi6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            ei6 ei6Var3 = ei6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!ei6Var3.f) {
                                                        ei6Var3.f = true;
                                                        ei6Var3.h = str18;
                                                        ei6Var3.n = str19;
                                                        ei6Var3.r = j3;
                                                        ei6Var3.b.setLoading(true);
                                                        ei6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!ei6Var3.f) {
                                                        ei6Var3.f = true;
                                                        ei6Var3.h = str20;
                                                        ei6Var3.n = str21;
                                                        ei6Var3.r = j4;
                                                        ei6Var3.b.setLoading(true);
                                                        ei6Var3.o();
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
                    pVar2.f1 = new u12(ei6Var, b4);
                    vi6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new e31(vi6Var4.a0, null).H(R.raw.error, sc6.M0(2131743526, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        gl.d3(new zh6(ei6Var, b5));
                        return;
                    }
                    String str18 = tL_error10.text;
                    ei6Var.e = str18;
                    new e31(vi6Var4.a0, null).H(R.raw.error, sc6.a0(null, null, 2131743525, str18));
                    return;
                }
            case 20:
                MediaController mediaController = (MediaController) this.b;
                File file2 = (File) this.c;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.d;
                byte[] bArr2 = (byte[]) this.e;
                jt6 jt6Var = (jt6) this.f;
                String[] strArr = MediaController.W1;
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
                    yc4.g(new RuntimeException(sb.toString()), true);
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
                ep7.f(mediaController.i1).k(ep7.o2, new Object[0]);
                ep7 f2 = ep7.f(mediaController.i1);
                Integer valueOf = Integer.valueOf(mediaController.h1);
                String absolutePath = file2.getAbsolutePath();
                Float valueOf2 = Float.valueOf(jt6Var.h);
                Float valueOf3 = Float.valueOf(jt6Var.i);
                Object[] objArr = new Object[6];
                objArr[0] = valueOf;
                objArr[1] = tL_document;
                objArr[2] = absolutePath;
                objArr[c] = Boolean.TRUE;
                objArr[c2] = valueOf2;
                objArr[5] = valueOf3;
                f2.k(ep7.s2, objArr);
                return;
            case 21:
                g87 g87Var = (g87) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                qk1 qk1Var = (qk1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                g87Var.E = true;
                if (tL_error11 != null || qk1Var == null) {
                    g87Var.k0();
                    return;
                }
                g87Var.w.l(str19, qk1Var);
                w3b w3bVar = g87Var.r;
                w3bVar.e = qk1Var;
                w3bVar.c = tL_loadAsyncGraph.x;
                g87Var.k0();
                return;
            case 22:
                ce7 ce7Var = (ce7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                ej6 ej6Var = (ej6) this.e;
                ej6 ej6Var2 = (ej6) this.f;
                ce7Var.getMessagesStorage().n1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] c22 = ce7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (c22 != null) {
                            sparseArray.put(tL_updateMessageID.id, c22);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        gl.d3(new ua7(ce7Var, sparseArray, b6));
                    }
                }
                Utilities.d.c(new va7(ce7Var, updates_difference, ej6Var, ej6Var2, (byte) 0));
                return;
            case 23:
                ce7 ce7Var2 = (ce7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                nqb nqbVar = (nqb) this.e;
                oqb oqbVar = (oqb) this.f;
                HashMap hashMap = ce7Var2.I2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, nqbVar != null ? nqbVar : oqbVar);
                if (nqbVar == null) {
                    oqbVar.J = str21;
                    oqbVar.I = str20;
                } else {
                    nqbVar.v = str21;
                    nqbVar.u = str20;
                }
                ce7Var2.getFileLoader().i0(false, 67108864, str21, true);
                ce7Var2.getFileLoader().i0(false, 16777216, str20, true);
                return;
            case 24:
                a();
                return;
            case 25:
                ce7 ce7Var3 = (ce7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                ej6 ej6Var3 = (ej6) this.d;
                ej6 ej6Var4 = (ej6) this.e;
                ej6 ej6Var5 = (ej6) this.f;
                ce7Var3.j4(tL_messages_messageViews.users, false);
                ce7Var3.c4(tL_messages_messageViews.chats, false);
                ce7Var3.getNotificationCenter().k(78, ej6Var3, ej6Var4, ej6Var5, Boolean.FALSE);
                return;
            case 26:
                ((dfc) this.b).a((ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f);
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                cn7 cn7Var = (cn7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.f;
                TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.e;
                e eVar2 = cn7Var.F1;
                cn7Var.A1 = false;
                if (tL_contacts_importedContacts == null) {
                    gl.U3(cn7Var.Q1, true, 0.5f, true, true);
                    gl.U3(cn7Var.R1, false, 0.5f, true, true);
                    ij.c0(cn7Var.a, tL_error12, eVar2, tL_contacts_importContacts, new Object[0]);
                    return;
                } else if (!tL_contacts_importedContacts.users.isEmpty()) {
                    ce7.s1(cn7Var.a).j4(tL_contacts_importedContacts.users, false);
                    ce7.s1(cn7Var.a).I3(tL_contacts_importedContacts.users.get(0), null, eVar2, 1);
                    cn7Var.dismiss();
                    return;
                } else {
                    if (eVar2.getParentActivity() != null) {
                        gl.U3(cn7Var.Q1, true, 0.5f, true, true);
                        gl.U3(cn7Var.R1, false, 0.5f, true, true);
                        ij.u(eVar2, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ qx4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ qx4(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }

    public /* synthetic */ qx4(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
