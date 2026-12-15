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
import java.util.Collection;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.support.LongSparseIntArray;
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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ o25(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        hs7 hs7Var = (hs7) this.b;
        TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
        TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.e;
        e eVar = hs7Var.B1;
        hs7Var.w1 = false;
        if (tL_contacts_importedContacts == null) {
            bm.W3(hs7Var.M1, true, 0.5f, true, true);
            bm.W3(hs7Var.N1, false, 0.5f, true, true);
            dk.c0(hs7Var.a, tL_error, eVar, tL_contacts_importContacts, new Object[0]);
        } else if (!tL_contacts_importedContacts.users.isEmpty()) {
            oj7.s1(hs7Var.a).k4(tL_contacts_importedContacts.users, false);
            oj7.s1(hs7Var.a).J3(tL_contacts_importedContacts.users.get(0), null, eVar, 1);
            hs7Var.dismiss();
        } else {
            if (eVar.getParentActivity() == null) {
                return;
            }
            bm.W3(hs7Var.M1, true, 0.5f, true, true);
            bm.W3(hs7Var.N1, false, 0.5f, true, true);
            dk.u(eVar, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:302:0x0794, code lost:
    
        if ("THEME_FORMAT_INVALID".equals(r0.text) != false) goto L241;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:352:0x0950  */
    /* JADX WARN: Removed duplicated region for block: B:354:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        s95 s95Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        ImageReceiver imageReceiver;
        fn fnVar;
        fn fnVar2;
        TLRPC.TL_wallPaper tL_wallPaper;
        p pVar;
        m41 d;
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        byte b4 = 2;
        String str2 = null;
        final byte b5 = 0;
        r13 = 0;
        byte b6 = 0;
        final byte b7 = 1;
        switch (this.a) {
            case 0:
                w25 w25Var = (w25) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                my0 my0Var = w25Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    e41 Q = new m41(my0Var, w25Var.H0).Q(R.raw.contact_check, 36, ki6.M0(2131746500, null));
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
                    cm7.a0(w25Var.a).p2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    zu2.u(null, 2131743437, new m41(my0Var, w25Var.H0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, w25Var.H0, w25Var.getContext());
                    alertDialog$Builder.a.S = ki6.M0(2131746496, null);
                    alertDialog$Builder.a.U = ki6.M0(2131746497, null);
                    o40.v(null, 2131747473, alertDialog$Builder, null);
                }
                w25Var.e2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                b95 b95Var = (b95) this.c;
                de deVar = (de) this.d;
                h85 h85Var = (h85) this.e;
                String str3 = (String) this.f;
                try {
                    deVar.dismiss();
                    if (b95Var != null && !b95Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (s95Var = cVar.c) != null && !s95Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(ilc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, b95Var, null);
                        }
                    }
                    h85Var.a(b95Var, str3);
                    if (b95Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (b95Var != null) {
                        b95Var.close();
                    }
                }
            case 2:
                b95 b95Var2 = (b95) this.b;
                eb5 eb5Var = (eb5) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                o85 o85Var = (o85) this.e;
                ab5 ab5Var = (ab5) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(b95Var2, eb5Var.a, eb5Var.h, eb5Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = ib5.h("decrypt challenge", e);
                    bArr = null;
                }
                bm.f3(new kp1(bArr, o85Var, h, ab5Var, (byte) 26));
                return;
            case 3:
                ib5 ib5Var = (ib5) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                eb5 eb5Var2 = (eb5) this.d;
                cnc cncVar = (cnc) this.e;
                b95 b95Var3 = (b95) this.f;
                try {
                    if (!oj7.s1(ib5Var.a).a4.edit().putString(ib5.k(eb5Var2.a.id, eb5Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = ib5.h("save transfer", e2);
                }
                bm.f3(new cg7((Object) ib5Var, str2, (Object) cncVar, (Object) eb5Var2, (Object) b95Var3, (Object) sendtransfer, (byte) 13));
                return;
            case 4:
                ib5 ib5Var2 = (ib5) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                cnc cncVar2 = (cnc) this.d;
                String str4 = (String) this.e;
                eb5 eb5Var3 = (eb5) this.f;
                if (jSONObject == null) {
                    cncVar2.a(str4);
                    return;
                } else {
                    ib5Var2.E(eb5Var3.a.id, eb5Var3.b, jSONObject, cncVar2);
                    return;
                }
            case 5:
                xf5 xf5Var = (xf5) this.b;
                de deVar2 = (de) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                deVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new m41(xf5Var.E, new r83()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = xf5Var.getContext();
                int i6 = xf5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                cyb cybVar = xf5Var.H0;
                ze2 ze2Var = xf5Var.P2;
                wa1.n0(context, i6, inputGroupCall, str5, cybVar, false, (ze2Var == null || (groupCall = ze2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 6:
                xf5 xf5Var2 = (xf5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str6 = (String) this.f;
                xf5Var2.getClass();
                e S = LaunchActivity.S();
                if (S != null) {
                    eb6 eb6Var = new eb6(34, xf5Var2.a, new r83(), S.getContext(), S);
                    eb6Var.o1(null, arrayList, arrayList2, arrayList3, str6);
                    eb6Var.show();
                    return;
                }
                return;
            case 7:
                dh5 dh5Var = (dh5) this.b;
                kd kdVar = (kd) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                m91 m91Var = (m91) this.f;
                dh5Var.setVisibility(8);
                kdVar.setVisibility(8);
                windowManager.removeView(dh5Var);
                windowManager.removeView(kdVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(m91Var);
                return;
            case 8:
                it5 it5Var = (it5) this.b;
                Drawable drawable = (Drawable) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                String str7 = (String) this.f;
                if (drawable instanceof fn) {
                    fn fnVar3 = (fn) drawable;
                    if (!fnVar3.o0) {
                        int i7 = 0;
                        byte b8 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver2 = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                fnVar2 = fnVar3;
                                b = b8;
                                b2 = b5;
                                b3 = b7;
                                imageReceiver = imageReceiver2;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = fnVar3.v0;
                                if (animatedFileDrawableStream != null) {
                                    File file = fnVar3.H;
                                    long j2 = fnVar3.I;
                                    boolean z = fnVar3.J;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    vt5 vt5Var = animatedFileDrawableStream.d;
                                    b3 = b7;
                                    imageReceiver = imageReceiver2;
                                    long j3 = fnVar3.N;
                                    b2 = b5;
                                    int i8 = fnVar3.K;
                                    b = b8;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = fnVar3.v0;
                                    fnVar = new fn(file, false, j2, z ? 1 : 0, document, vt5Var, document, j3, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b8;
                                    b2 = b5;
                                    b3 = b7;
                                    imageReceiver = imageReceiver2;
                                    fnVar = new fn(fnVar3.H, false, fnVar3.I, fnVar3.J ? 1 : 0, fnVar3.p0, null, null, fnVar3.N, fnVar3.K, false);
                                }
                                int[] iArr = fnVar.d;
                                int[] iArr2 = fnVar3.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                                fnVar2 = fnVar;
                            }
                            fn fnVar4 = fnVar2;
                            if (imageReceiver.h0(fnVar2, it5Var.d, it5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (fnVar4 == fnVar3) {
                                    b8 = b3;
                                    i7++;
                                    b7 = b3;
                                    b5 = b2;
                                }
                            } else if (fnVar4 != fnVar3) {
                                fnVar4.u();
                            }
                            b8 = b;
                            i7++;
                            b7 = b3;
                            b5 = b2;
                        }
                        if (b8 == 0) {
                            fnVar3.u();
                        }
                        if (str7 == null) {
                            it5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).h0(drawable, it5Var.d, ((Integer) it5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                tt5 tt5Var = (tt5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                tt5Var.a();
                st5 st5Var = tt5Var.c;
                if (st5Var.b != null) {
                    StringBuilder m = o40.m(str8, "@");
                    m.append(st5Var.b);
                    str8 = m.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).h0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                tt5Var.d.c.o(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                de deVar3 = (de) this.d;
                d86 d86Var = (d86) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.D1;
                if (tLObject3 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject3;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        fyb O0 = gyb.O0(gyb.o0(themeSettings));
                        if (O0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) wallPaper;
                                xf4.H(launchActivity.P);
                                if (!xf4.L(tL_wallPaper2.document, null, true, true).exists()) {
                                    launchActivity.V0 = deVar3;
                                    launchActivity.U0 = true;
                                    launchActivity.S0 = O0;
                                    launchActivity.T0 = tL_theme;
                                    launchActivity.R0 = tL_wallPaper2;
                                    launchActivity.Q0 = xf4.s(null, tL_wallPaper2.document);
                                    xf4.H(launchActivity.P).Z(tL_wallPaper2.document, tL_wallPaper2, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper2;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                d86Var.run();
                            } catch (Exception e3) {
                                cg4.g(e3, true);
                            }
                            launchActivity.r0(tL_theme, tL_wallPaper, O0);
                        } else {
                            b6 = 1;
                        }
                    } else {
                        TLRPC.Document document2 = tL_theme.document;
                        if (document2 != null) {
                            launchActivity.U0 = false;
                            launchActivity.T0 = tL_theme;
                            launchActivity.P0 = xf4.s(null, document2);
                            launchActivity.V0 = deVar3;
                            xf4.H(launchActivity.P).Z(launchActivity.T0.document, tL_theme, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b6;
                } else if (tL_error3 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        d86Var.run();
                    } catch (Exception e4) {
                        cg4.g(e4, true);
                    }
                    if (b4 == 1) {
                        launchActivity.F0(dk.K(launchActivity, ki6.M0(2131743746, null), ki6.M0(2131743729, null)));
                        return;
                    } else {
                        launchActivity.F0(dk.K(launchActivity, ki6.M0(2131743746, null), ki6.M0(2131743730, null)));
                        return;
                    }
                }
                return;
            case 11:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                d86 d86Var2 = (d86) this.d;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                String str11 = LaunchActivity.D1;
                try {
                    d86Var2.run();
                } catch (Exception e5) {
                    cg4.g(e5, true);
                }
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.F0(dk.K(launchActivity2, null, ki6.M0(2131751064, null) + "\n" + tL_error4.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) tLObject4;
                if (tL_wallPaper4.pattern) {
                    String str12 = tL_wallPaper4.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper3.settings;
                    d7d d7dVar = new d7d(str12, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, bm.t1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper3.settings.motion);
                    d7dVar.g = tL_wallPaper4;
                    tL_wallPaper4 = d7dVar;
                }
                a1c a1cVar = new a1c(tL_wallPaper4, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper3.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                a1cVar.H1 = z2;
                a1cVar.G1 = z3;
                a1cVar.p1 = f;
                launchActivity2.t0(a1cVar);
                return;
            case 12:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                om3 om3Var = (om3) this.c;
                e eVar = (e) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                String str13 = (String) this.f;
                String str14 = LaunchActivity.D1;
                ArrayList arrayList8 = launchActivity3.D0;
                if (om3Var == null) {
                    if (eVar instanceof gw1) {
                        ((gw1) eVar).ia(user.id, str13, true);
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
                launchActivity3.t0(om3Var);
                return;
            case 13:
                LaunchActivity launchActivity4 = (LaunchActivity) this.b;
                TLObject tLObject5 = (TLObject) this.c;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.d;
                String str15 = (String) this.e;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.f;
                e S2 = LaunchActivity.S();
                if (tLObject5 == null) {
                    if (tL_error5 != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error5.text)) {
                            dz7.a().I(R.raw.error, ki6.M0(2131753115, null), ki6.M0(2131753116, null)).j();
                            return;
                        } else {
                            dz7.a().g0(tL_error5, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject5 instanceof TLRPC.TL_urlAuthResultRequest) {
                    dz7.b(false, launchActivity4.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject5, null, null, null, false, null);
                    return;
                } else if (tLObject5 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    dz7.b(false, launchActivity4.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject5, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject5 instanceof TLRPC.TL_urlAuthResultDefault) {
                        dk.n0(S2, str15, false, true);
                        return;
                    }
                    return;
                }
            case 14:
                xc6 xc6Var = (xc6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = xc6Var.b;
                LaunchActivity launchActivity5 = xc6Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = xc6.d();
                        i = 2131747037;
                    } else {
                        d = xc6.d();
                        i = 2131747038;
                    }
                    n4c.x(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        sda sdaVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        g7b.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new tc6(xc6Var, b4), new u66(sdaVar, b7));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        oj7.s1(i12).k4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        sda sdaVar2 = launchActivity5.Y0;
                        if (sdaVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new v66(sdaVar2, b7);
                        }
                        xc6Var.v(pVar, false);
                    }
                }
                xc6Var.c();
                return;
            case 15:
                ((no6) this.b).w1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                am6 am6Var = (am6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                no6 no6Var = am6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    no6Var.r1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) no6Var).currentAccount;
                    dk.c0(i2, tL_error7, no6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                dn6 dn6Var = (dn6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                no6 no6Var2 = dn6Var.F;
                no6Var2.z1(false, true);
                dn6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    no6Var2.L1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        dn6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131751159, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131750641, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131746928, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131748904, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        no6Var2.L1(0, true, null, true);
                        no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131751980, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        no6Var2.A1(ki6.M0(2131745710, null), ki6.M0(2131750641, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) no6Var2).currentAccount;
                            dk.c0(i3, tL_error8, no6Var2, sendverifyemailcode, dn6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                dn6 dn6Var2 = (dn6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                no6 no6Var3 = dn6Var2.F;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && no6Var3.G == 3) {
                    no6Var3.finishFragment();
                    no6Var3.g0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    no6Var3.r1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            no6Var3.A1(ki6.M0(2131745710, null), ki6.M0(2131751159, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            no6Var3.A1(ki6.M0(2131745710, null), ki6.M0(2131751156, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) no6Var3).currentAccount;
                                dk.c0(i4, tL_error9, no6Var3, verifyemail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                final xn6 xn6Var = (xn6) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.d;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                no6 no6Var4 = xn6Var.w;
                xn6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    no6Var4.getMessagesController().k4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, no6Var4, true);
                    pVar2.W0 = true;
                    pVar2.d1 = new cnc() { // from class: tn6
                        @Override // cnc
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final xn6 xn6Var2 = xn6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    bm.f3(new Runnable() { // from class: un6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            xn6 xn6Var3 = xn6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!xn6Var3.f) {
                                                        xn6Var3.f = true;
                                                        xn6Var3.h = str18;
                                                        xn6Var3.n = str19;
                                                        xn6Var3.r = j4;
                                                        xn6Var3.b.setLoading(true);
                                                        xn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!xn6Var3.f) {
                                                        xn6Var3.f = true;
                                                        xn6Var3.h = str20;
                                                        xn6Var3.n = str21;
                                                        xn6Var3.r = j5;
                                                        xn6Var3.b.setLoading(true);
                                                        xn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    bm.f3(new Runnable() { // from class: un6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            xn6 xn6Var3 = xn6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!xn6Var3.f) {
                                                        xn6Var3.f = true;
                                                        xn6Var3.h = str18;
                                                        xn6Var3.n = str19;
                                                        xn6Var3.r = j4;
                                                        xn6Var3.b.setLoading(true);
                                                        xn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!xn6Var3.f) {
                                                        xn6Var3.f = true;
                                                        xn6Var3.h = str20;
                                                        xn6Var3.n = str21;
                                                        xn6Var3.r = j5;
                                                        xn6Var3.b.setLoading(true);
                                                        xn6Var3.o();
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
                    pVar2.e1 = new cnc() { // from class: tn6
                        @Override // cnc
                        public final void a(Object obj) {
                            byte b9 = b7;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final xn6 xn6Var2 = xn6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    bm.f3(new Runnable() { // from class: un6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            xn6 xn6Var3 = xn6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!xn6Var3.f) {
                                                        xn6Var3.f = true;
                                                        xn6Var3.h = str18;
                                                        xn6Var3.n = str19;
                                                        xn6Var3.r = j4;
                                                        xn6Var3.b.setLoading(true);
                                                        xn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!xn6Var3.f) {
                                                        xn6Var3.f = true;
                                                        xn6Var3.h = str20;
                                                        xn6Var3.n = str21;
                                                        xn6Var3.r = j5;
                                                        xn6Var3.b.setLoading(true);
                                                        xn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    bm.f3(new Runnable() { // from class: un6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            xn6 xn6Var3 = xn6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!xn6Var3.f) {
                                                        xn6Var3.f = true;
                                                        xn6Var3.h = str18;
                                                        xn6Var3.n = str19;
                                                        xn6Var3.r = j4;
                                                        xn6Var3.b.setLoading(true);
                                                        xn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!xn6Var3.f) {
                                                        xn6Var3.f = true;
                                                        xn6Var3.h = str20;
                                                        xn6Var3.n = str21;
                                                        xn6Var3.r = j5;
                                                        xn6Var3.b.setLoading(true);
                                                        xn6Var3.o();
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
                    pVar2.f1 = new d32(xn6Var, (byte) 5);
                    no6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new m41(no6Var4.a0, null).H(R.raw.error, ki6.M0(2131743437, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        bm.f3(new sn6(xn6Var, b4));
                        return;
                    }
                    String str18 = tL_error10.text;
                    xn6Var.e = str18;
                    new m41(no6Var4.a0, null).H(R.raw.error, ki6.a0(null, null, 2131743436, str18));
                    return;
                }
            case 20:
                od7 od7Var = (od7) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                am1 am1Var = (am1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                od7Var.E = true;
                if (tL_error11 != null || am1Var == null) {
                    od7Var.n0();
                    return;
                }
                od7Var.w.o(str19, am1Var);
                hbb hbbVar = od7Var.r;
                hbbVar.e = am1Var;
                hbbVar.c = tL_loadAsyncGraph.x;
                od7Var.n0();
                return;
            case 21:
                oj7 oj7Var = (oj7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                eyb eybVar = (eyb) this.e;
                fyb fybVar = (fyb) this.f;
                HashMap hashMap = oj7Var.K2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, eybVar != null ? eybVar : fybVar);
                if (eybVar == null) {
                    fybVar.J = str21;
                    fybVar.I = str20;
                } else {
                    eybVar.v = str21;
                    eybVar.u = str20;
                }
                oj7Var.getFileLoader().j0(false, 67108864, str21, true);
                oj7Var.getFileLoader().j0(false, 16777216, str20, true);
                return;
            case 22:
                oj7 oj7Var2 = (oj7) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.f;
                Object obj = (TLObject) this.c;
                Long l = (Long) this.d;
                d24 d24Var = (d24) this.e;
                if (tL_error12 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                    oj7Var2.k4(tL_channels_channelParticipants.users, false);
                    oj7Var2.d4(tL_channels_channelParticipants.chats, false);
                    oj7Var2.getMessagesStorage().q1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
                    cm7 messagesStorage = oj7Var2.getMessagesStorage();
                    messagesStorage.a.b(new kl7(messagesStorage, l.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
                    oj7Var2.q1.add(l);
                }
                oj7Var2.p1.remove(l);
                if (d24Var != null) {
                    d24Var.a(obj instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) obj : null);
                    return;
                }
                return;
            case 23:
                oj7 oj7Var3 = (oj7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                wo6 wo6Var = (wo6) this.e;
                wo6 wo6Var2 = (wo6) this.f;
                oj7Var3.getMessagesStorage().q1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] f2 = oj7Var3.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (f2 != null) {
                            sparseArray.put(tL_updateMessageID.id, f2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        bm.f3(new dg7(oj7Var3, sparseArray, b5));
                    }
                }
                Utilities.d.b(new eg7(oj7Var3, updates_difference, wo6Var, wo6Var2, (byte) 0));
                return;
            case 24:
                oj7 oj7Var4 = (oj7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                wo6 wo6Var3 = (wo6) this.d;
                wo6 wo6Var4 = (wo6) this.e;
                wo6 wo6Var5 = (wo6) this.f;
                oj7Var4.k4(tL_messages_messageViews.users, false);
                oj7Var4.d4(tL_messages_messageViews.chats, false);
                oj7Var4.getNotificationCenter().k(80, wo6Var3, wo6Var4, wo6Var5, Boolean.FALSE);
                return;
            case 25:
                ((zmc) this.b).a((ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f);
                return;
            case 26:
                cm7 cm7Var = (cm7) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                ArrayList arrayList12 = (ArrayList) this.e;
                wo6 wo6Var6 = (wo6) this.f;
                cm7Var.getMessagesController().k4(arrayList10, true);
                cm7Var.getMessagesController().d4(arrayList11, true);
                cm7Var.getMessagesController().h4(arrayList12);
                for (int i14 = 0; i14 < wo6Var6.m(); i14++) {
                    long j4 = wo6Var6.j(i14);
                    yl7 yl7Var = (yl7) wo6Var6.n(i14);
                    if (cm7Var.getMessagesController().v2(j4) || cm7Var.u0(8, j4) || cm7Var.getMessagesController().C2(j4)) {
                        oj7 messagesController = cm7Var.getMessagesController();
                        cm7 messagesStorage2 = messagesController.getMessagesStorage();
                        j = j4;
                        messagesStorage2.a.b(new bh2((Object) messagesStorage2, j4, (Object) new qg7(messagesController, j4), (byte) 5));
                    } else {
                        j = j4;
                    }
                    oj7 messagesController2 = cm7Var.getMessagesController();
                    int i15 = yl7Var.a;
                    messagesController2.r3(j, i15, i15, yl7Var.b, false, 0L, yl7Var.c, true, 0);
                }
                return;
            case 27:
                ((cm7) this.b).Z1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (wo6) this.e, (LongSparseIntArray) this.f);
                return;
            case 28:
                a();
                return;
            default:
                ((sx7) this.b).C((ArrayList) this.c, (wo6) this.d, (ArrayList) this.e, (Collection) this.f);
                return;
        }
    }

    public /* synthetic */ o25(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    public /* synthetic */ o25(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ o25(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }
}
