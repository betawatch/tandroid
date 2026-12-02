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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hz4 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ hz4(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    private final void a() {
        fg7 fg7Var = (fg7) this.b;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLObject tLObject = (TLObject) this.c;
        Long l = (Long) this.d;
        k04 k04Var = (k04) this.e;
        if (tL_error == null) {
            TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) tLObject;
            fg7Var.j4(tL_channels_channelParticipants.users, false);
            fg7Var.c4(tL_channels_channelParticipants.chats, false);
            fg7Var.getMessagesStorage().n1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
            vi7 messagesStorage = fg7Var.getMessagesStorage();
            messagesStorage.a.c(new di7(messagesStorage, l.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
            fg7Var.o1.add(l);
        }
        fg7Var.n1.remove(l);
        if (k04Var != null) {
            k04Var.a(tLObject instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) tLObject : null);
        }
    }

    private final void b() {
        long j;
        vi7 vi7Var = (vi7) this.b;
        ArrayList arrayList = (ArrayList) this.c;
        ArrayList arrayList2 = (ArrayList) this.d;
        ArrayList arrayList3 = (ArrayList) this.e;
        fl6 fl6Var = (fl6) this.f;
        vi7Var.getMessagesController().j4(arrayList, true);
        vi7Var.getMessagesController().c4(arrayList2, true);
        vi7Var.getMessagesController().g4(arrayList3);
        for (int i = 0; i < fl6Var.m(); i++) {
            long j2 = fl6Var.j(i);
            ri7 ri7Var = (ri7) fl6Var.n(i);
            if (vi7Var.getMessagesController().v2(j2) || vi7Var.u0(8, j2) || vi7Var.getMessagesController().C2(j2)) {
                fg7 messagesController = vi7Var.getMessagesController();
                j = j2;
                vi7 messagesStorage = messagesController.getMessagesStorage();
                messagesStorage.a.c(new xf2((Object) messagesStorage, j, (Object) new id7(messagesController, j), (byte) 5));
            } else {
                j = j2;
            }
            int i2 = ri7Var.a;
            vi7Var.getMessagesController().r3(j, i2, i2, ri7Var.b, false, 0L, ri7Var.c, true, 0);
        }
    }

    private final void c() {
        ((vi7) this.b).W1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (fl6) this.e, (LongSparseIntArray) this.f);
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
        i65 i65Var;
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
        p31 d;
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
                pz4 pz4Var = (pz4) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                px0 px0Var = pz4Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    h31 Q = new p31(px0Var, pz4Var.H0).Q(R.raw.contact_check, 36, ue6.M0(2131746572, null));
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
                    vi7.a0(pz4Var.a).l2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    et2.u(null, 2131743521, new p31(px0Var, pz4Var.H0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, pz4Var.H0, pz4Var.getContext());
                    alertDialog$Builder.a.S = ue6.M0(2131746568, null);
                    alertDialog$Builder.a.U = ue6.M0(2131746569, null);
                    m00.u(null, 2131747545, alertDialog$Builder, null);
                }
                pz4Var.e2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                r55 r55Var = (r55) this.c;
                hd hdVar = (hd) this.d;
                y45 y45Var = (y45) this.e;
                String str3 = (String) this.f;
                try {
                    hdVar.dismiss();
                    if (r55Var != null && !r55Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (i65Var = cVar.c) != null && !i65Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(dgc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, r55Var, null);
                        }
                    }
                    y45Var.a(r55Var, str3);
                    if (r55Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (r55Var != null) {
                        r55Var.close();
                    }
                }
            case 2:
                r55 r55Var2 = (r55) this.b;
                t75 t75Var = (t75) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                z55 z55Var = (z55) this.e;
                p75 p75Var = (p75) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(r55Var2, t75Var.a, t75Var.h, t75Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = x75.h("decrypt challenge", e);
                    bArr = null;
                }
                gl.d3(new po1(bArr, z55Var, h, p75Var, (byte) 25));
                return;
            case 3:
                x75 x75Var = (x75) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                t75 t75Var2 = (t75) this.d;
                vhc vhcVar = (vhc) this.e;
                r55 r55Var3 = (r55) this.f;
                try {
                    if (!fg7.s1(x75Var.a).Y3.edit().putString(x75.k(t75Var2.a.id, t75Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = x75.h("save transfer", e2);
                }
                gl.d3(new jc7((Object) x75Var, str2, (Object) vhcVar, (Object) t75Var2, (Object) r55Var3, (Object) sendtransfer, (byte) 13));
                return;
            case 4:
                x75 x75Var2 = (x75) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                vhc vhcVar2 = (vhc) this.d;
                String str4 = (String) this.e;
                t75 t75Var3 = (t75) this.f;
                if (jSONObject == null) {
                    vhcVar2.a(str4);
                    return;
                } else {
                    x75Var2.E(t75Var3.a.id, t75Var3.b, jSONObject, vhcVar2);
                    return;
                }
            case 5:
                jc5 jc5Var = (jc5) this.b;
                hd hdVar2 = (hd) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                hdVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new p31(jc5Var.E, new c73()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = jc5Var.getContext();
                int i6 = jc5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                atb atbVar = jc5Var.H0;
                yd2 yd2Var = jc5Var.P2;
                w91.m0(context, i6, inputGroupCall, str5, atbVar, false, (yd2Var == null || (groupCall = yd2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 6:
                jc5 jc5Var2 = (jc5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str6 = (String) this.f;
                jc5Var2.getClass();
                e S = LaunchActivity.S();
                if (S != null) {
                    o76 o76Var = new o76(34, jc5Var2.a, new c73(), S.getContext(), S);
                    o76Var.o1(null, arrayList, arrayList2, arrayList3, str6);
                    o76Var.show();
                    return;
                }
                return;
            case 7:
                pd5 pd5Var = (pd5) this.b;
                yc ycVar = (yc) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                l81 l81Var = (l81) this.f;
                pd5Var.setVisibility(8);
                ycVar.setVisibility(8);
                windowManager.removeView(pd5Var);
                windowManager.removeView(ycVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(l81Var);
                return;
            case 8:
                vp5 vp5Var = (vp5) this.b;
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
                                    iq5 iq5Var = animatedFileDrawableStream.d;
                                    b2 = b6;
                                    b3 = b8;
                                    long j2 = kmVar3.N;
                                    int i8 = kmVar3.K;
                                    b = b9;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = kmVar3.v0;
                                    kmVar = new km(file, false, j, z ? 1 : 0, document, iq5Var, document, j2, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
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
                            if (imageReceiver.h0(kmVar2, vp5Var.d, vp5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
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
                            vp5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).h0(drawable, vp5Var.d, ((Integer) vp5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                gq5 gq5Var = (gq5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                gq5Var.a();
                fq5 fq5Var = gq5Var.c;
                if (fq5Var.b != null) {
                    StringBuilder l = m00.l(str8, "@");
                    l.append(fq5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).h0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                gq5Var.d.c.o(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                tj5 tj5Var = (tj5) this.d;
                TLObject tLObject3 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.C1;
                try {
                    tj5Var.run();
                } catch (Exception e3) {
                    zd4.g(e3, true);
                }
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.F0(ij.K(launchActivity, null, ue6.M0(2131751062, null) + "\n" + tL_error3.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) tLObject3;
                if (tL_wallPaper3.pattern) {
                    String str11 = tL_wallPaper3.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper2.settings;
                    p1d p1dVar = new p1d(str11, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, gl.r1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper2.settings.motion);
                    p1dVar.g = tL_wallPaper3;
                    tL_wallPaper3 = p1dVar;
                }
                uvb uvbVar = new uvb(tL_wallPaper3, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper2.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                uvbVar.H1 = z2;
                uvbVar.G1 = z3;
                uvbVar.p1 = f;
                launchActivity.t0(uvbVar);
                return;
            case 11:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                yk3 yk3Var = (yk3) this.c;
                e eVar = (e) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                String str12 = (String) this.f;
                String str13 = LaunchActivity.C1;
                ArrayList arrayList8 = launchActivity2.D0;
                if (yk3Var == null) {
                    if (eVar instanceof ov1) {
                        ((ov1) eVar).la(user.id, str12, true);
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
                launchActivity2.t0(yk3Var);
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
                            cv7.a().I(R.raw.error, ue6.M0(2131753113, null), ue6.M0(2131753114, null)).j();
                            return;
                        } else {
                            cv7.a().g0(tL_error4, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    cv7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    cv7.b(false, launchActivity3.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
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
                tj5 tj5Var2 = (tj5) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                String str15 = LaunchActivity.C1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        dtb O0 = etb.O0(etb.q0(themeSettings));
                        if (O0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) wallPaper;
                                ud4.H(launchActivity4.P);
                                if (!ud4.L(tL_wallPaper4.document, null, true, true).exists()) {
                                    launchActivity4.V0 = hdVar3;
                                    launchActivity4.U0 = true;
                                    launchActivity4.S0 = O0;
                                    launchActivity4.T0 = tL_theme;
                                    launchActivity4.R0 = tL_wallPaper4;
                                    launchActivity4.Q0 = ud4.s(null, tL_wallPaper4.document);
                                    ud4.H(launchActivity4.P).Z(tL_wallPaper4.document, tL_wallPaper4, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper4;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                tj5Var2.run();
                            } catch (Exception e4) {
                                zd4.g(e4, true);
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
                            launchActivity4.P0 = ud4.s(null, document2);
                            launchActivity4.V0 = hdVar3;
                            ud4.H(launchActivity4.P).Z(launchActivity4.T0.document, tL_theme, 1, 1);
                        }
                        b5 = 1;
                    }
                    b5 = b7;
                } else if (tL_error5 != null) {
                    break;
                }
                if (b5 != 0) {
                    try {
                        tj5Var2.run();
                    } catch (Exception e5) {
                        zd4.g(e5, true);
                    }
                    if (b5 == 1) {
                        launchActivity4.F0(ij.K(launchActivity4, ue6.M0(2131743830, null), ue6.M0(2131743813, null)));
                        return;
                    } else {
                        launchActivity4.F0(ij.K(launchActivity4, ue6.M0(2131743830, null), ue6.M0(2131743814, null)));
                        return;
                    }
                }
                return;
            case 14:
                i96 i96Var = (i96) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = i96Var.b;
                LaunchActivity launchActivity5 = i96Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = i96.d();
                        i = 2131747109;
                    } else {
                        d = i96.d();
                        i = 2131747110;
                    }
                    psb.y(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        n9a n9aVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        j2b.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new d96(i96Var, (byte) 1), new o36(n9aVar, b8));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        fg7.s1(i12).j4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        n9a n9aVar2 = launchActivity5.Y0;
                        if (n9aVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new p36(n9aVar2, b8);
                        }
                        i96Var.u(pVar, false);
                    }
                }
                i96Var.c();
                return;
            case 15:
                ((xk6) this.b).v1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                ki6 ki6Var = (ki6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                xk6 xk6Var = ki6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    xk6Var.q1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) xk6Var).currentAccount;
                    ij.c0(i2, tL_error7, xk6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                mj6 mj6Var = (mj6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                xk6 xk6Var2 = mj6Var.F;
                xk6Var2.y1(false, true);
                mj6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    xk6Var2.J1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        mj6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131751157, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131750639, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131747000, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131748929, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        xk6Var2.J1(0, true, null, true);
                        xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131751978, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        xk6Var2.z1(ue6.M0(2131745785, null), ue6.M0(2131750639, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) xk6Var2).currentAccount;
                            ij.c0(i3, tL_error8, xk6Var2, sendverifyemailcode, mj6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                mj6 mj6Var2 = (mj6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                xk6 xk6Var3 = mj6Var2.F;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && xk6Var3.G == 3) {
                    xk6Var3.finishFragment();
                    xk6Var3.e0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    xk6Var3.q1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            xk6Var3.z1(ue6.M0(2131745785, null), ue6.M0(2131751157, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            xk6Var3.z1(ue6.M0(2131745785, null), ue6.M0(2131751154, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) xk6Var3).currentAccount;
                                ij.c0(i4, tL_error9, xk6Var3, verifyemail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                final fk6 fk6Var = (fk6) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.d;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                xk6 xk6Var4 = fk6Var.w;
                fk6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    xk6Var4.getMessagesController().j4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, xk6Var4, true);
                    pVar2.W0 = true;
                    pVar2.d1 = new vhc() { // from class: ck6
                        @Override // vhc
                        public final void a(Object obj) {
                            byte b10 = b6;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final fk6 fk6Var2 = fk6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    gl.d3(new Runnable() { // from class: dk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b12 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            fk6 fk6Var3 = fk6Var2;
                                            switch (b12) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!fk6Var3.f) {
                                                        fk6Var3.f = true;
                                                        fk6Var3.h = str18;
                                                        fk6Var3.n = str19;
                                                        fk6Var3.r = j3;
                                                        fk6Var3.b.setLoading(true);
                                                        fk6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!fk6Var3.f) {
                                                        fk6Var3.f = true;
                                                        fk6Var3.h = str20;
                                                        fk6Var3.n = str21;
                                                        fk6Var3.r = j4;
                                                        fk6Var3.b.setLoading(true);
                                                        fk6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    gl.d3(new Runnable() { // from class: dk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            fk6 fk6Var3 = fk6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!fk6Var3.f) {
                                                        fk6Var3.f = true;
                                                        fk6Var3.h = str18;
                                                        fk6Var3.n = str19;
                                                        fk6Var3.r = j3;
                                                        fk6Var3.b.setLoading(true);
                                                        fk6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!fk6Var3.f) {
                                                        fk6Var3.f = true;
                                                        fk6Var3.h = str20;
                                                        fk6Var3.n = str21;
                                                        fk6Var3.r = j4;
                                                        fk6Var3.b.setLoading(true);
                                                        fk6Var3.o();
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
                    pVar2.e1 = new vhc() { // from class: ck6
                        @Override // vhc
                        public final void a(Object obj) {
                            byte b10 = b8;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final fk6 fk6Var2 = fk6Var;
                            switch (b10) {
                                case 0:
                                    final byte b11 = 0;
                                    gl.d3(new Runnable() { // from class: dk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            fk6 fk6Var3 = fk6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!fk6Var3.f) {
                                                        fk6Var3.f = true;
                                                        fk6Var3.h = str18;
                                                        fk6Var3.n = str19;
                                                        fk6Var3.r = j3;
                                                        fk6Var3.b.setLoading(true);
                                                        fk6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!fk6Var3.f) {
                                                        fk6Var3.f = true;
                                                        fk6Var3.h = str20;
                                                        fk6Var3.n = str21;
                                                        fk6Var3.r = j4;
                                                        fk6Var3.b.setLoading(true);
                                                        fk6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b12 = 1;
                                    gl.d3(new Runnable() { // from class: dk6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b122 = b12;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            fk6 fk6Var3 = fk6Var2;
                                            switch (b122) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j3 = paymentForm4.form_id;
                                                    if (!fk6Var3.f) {
                                                        fk6Var3.f = true;
                                                        fk6Var3.h = str18;
                                                        fk6Var3.n = str19;
                                                        fk6Var3.r = j3;
                                                        fk6Var3.b.setLoading(true);
                                                        fk6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!fk6Var3.f) {
                                                        fk6Var3.f = true;
                                                        fk6Var3.h = str20;
                                                        fk6Var3.n = str21;
                                                        fk6Var3.r = j4;
                                                        fk6Var3.b.setLoading(true);
                                                        fk6Var3.o();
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
                    pVar2.f1 = new l22(fk6Var, b4);
                    xk6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new p31(xk6Var4.a0, null).H(R.raw.error, ue6.M0(2131743521, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        gl.d3(new bk6(fk6Var, b5));
                        return;
                    }
                    String str18 = tL_error10.text;
                    fk6Var.e = str18;
                    new p31(xk6Var4.a0, null).H(R.raw.error, ue6.a0(null, null, 2131743520, str18));
                    return;
                }
            case 20:
                MediaController mediaController = (MediaController) this.b;
                File file2 = (File) this.c;
                TLRPC.TL_document tL_document = (TLRPC.TL_document) this.d;
                byte[] bArr2 = (byte[]) this.e;
                iv6 iv6Var = (iv6) this.f;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                if (file2.exists()) {
                    c = 3;
                    c2 = 4;
                } else {
                    boolean z4 = r11.a;
                    StringBuilder sb = new StringBuilder("file not found :( recordTimeCount ");
                    c = 3;
                    c2 = 4;
                    sb.append(mediaController.l1);
                    sb.append(" writedFrames");
                    sb.append(mediaController.m1);
                    zd4.g(new RuntimeException(sb.toString()), true);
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
                or7.f(mediaController.i1).k(or7.o2, new Object[0]);
                or7 f2 = or7.f(mediaController.i1);
                Integer valueOf = Integer.valueOf(mediaController.h1);
                String absolutePath = file2.getAbsolutePath();
                Float valueOf2 = Float.valueOf(iv6Var.h);
                Float valueOf3 = Float.valueOf(iv6Var.i);
                Object[] objArr = new Object[6];
                objArr[0] = valueOf;
                objArr[1] = tL_document;
                objArr[2] = absolutePath;
                objArr[c] = Boolean.TRUE;
                objArr[c2] = valueOf2;
                objArr[5] = valueOf3;
                f2.k(or7.r2, objArr);
                return;
            case 21:
                ia7 ia7Var = (ia7) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                cl1 cl1Var = (cl1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                ia7Var.E = true;
                if (tL_error11 != null || cl1Var == null) {
                    ia7Var.m0();
                    return;
                }
                ia7Var.w.o(str19, cl1Var);
                i6b i6bVar = ia7Var.r;
                i6bVar.e = cl1Var;
                i6bVar.c = tL_loadAsyncGraph.x;
                ia7Var.m0();
                return;
            case 22:
                fg7 fg7Var = (fg7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                fl6 fl6Var = (fl6) this.e;
                fl6 fl6Var2 = (fl6) this.f;
                fg7Var.getMessagesStorage().n1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] c22 = fg7Var.getMessagesStorage().c2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (c22 != null) {
                            sparseArray.put(tL_updateMessageID.id, c22);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        gl.d3(new xc7(fg7Var, sparseArray, b6));
                    }
                }
                Utilities.d.c(new yc7(fg7Var, updates_difference, fl6Var, fl6Var2, (byte) 0));
                return;
            case 23:
                fg7 fg7Var2 = (fg7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                ctb ctbVar = (ctb) this.e;
                dtb dtbVar = (dtb) this.f;
                HashMap hashMap = fg7Var2.I2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, ctbVar != null ? ctbVar : dtbVar);
                if (ctbVar == null) {
                    dtbVar.J = str21;
                    dtbVar.I = str20;
                } else {
                    ctbVar.v = str21;
                    ctbVar.u = str20;
                }
                fg7Var2.getFileLoader().j0(false, 67108864, str21, true);
                fg7Var2.getFileLoader().j0(false, 16777216, str20, true);
                return;
            case 24:
                a();
                return;
            case 25:
                fg7 fg7Var3 = (fg7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                fl6 fl6Var3 = (fl6) this.d;
                fl6 fl6Var4 = (fl6) this.e;
                fl6 fl6Var5 = (fl6) this.f;
                fg7Var3.j4(tL_messages_messageViews.users, false);
                fg7Var3.c4(tL_messages_messageViews.chats, false);
                fg7Var3.getNotificationCenter().k(78, fl6Var3, fl6Var4, fl6Var5, Boolean.FALSE);
                return;
            case 26:
                ((shc) this.b).a((ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f);
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                ep7 ep7Var = (ep7) this.b;
                TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
                TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.f;
                TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.e;
                e eVar2 = ep7Var.B1;
                ep7Var.w1 = false;
                if (tL_contacts_importedContacts == null) {
                    gl.U3(ep7Var.M1, true, 0.5f, true, true);
                    gl.U3(ep7Var.N1, false, 0.5f, true, true);
                    ij.c0(ep7Var.a, tL_error12, eVar2, tL_contacts_importContacts, new Object[0]);
                    return;
                } else if (!tL_contacts_importedContacts.users.isEmpty()) {
                    fg7.s1(ep7Var.a).j4(tL_contacts_importedContacts.users, false);
                    fg7.s1(ep7Var.a).I3(tL_contacts_importedContacts.users.get(0), null, eVar2, 1);
                    ep7Var.dismiss();
                    return;
                } else {
                    if (eVar2.getParentActivity() != null) {
                        gl.U3(ep7Var.M1, true, 0.5f, true, true);
                        gl.U3(ep7Var.N1, false, 0.5f, true, true);
                        ij.u(eVar2, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
                        return;
                    }
                    return;
                }
        }
    }

    public /* synthetic */ hz4(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ hz4(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }

    public /* synthetic */ hz4(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }
}
