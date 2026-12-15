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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j25 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ j25(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        bs7 bs7Var = (bs7) this.b;
        TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
        TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.e;
        e eVar = bs7Var.B1;
        bs7Var.w1 = false;
        if (tL_contacts_importedContacts == null) {
            bm.W3(bs7Var.M1, true, 0.5f, true, true);
            bm.W3(bs7Var.N1, false, 0.5f, true, true);
            dk.c0(bs7Var.a, tL_error, eVar, tL_contacts_importContacts, new Object[0]);
        } else if (!tL_contacts_importedContacts.users.isEmpty()) {
            ij7.s1(bs7Var.a).k4(tL_contacts_importedContacts.users, false);
            ij7.s1(bs7Var.a).J3(tL_contacts_importedContacts.users.get(0), null, eVar, 1);
            bs7Var.dismiss();
        } else {
            if (eVar.getParentActivity() == null) {
                return;
            }
            bm.W3(bs7Var.M1, true, 0.5f, true, true);
            bm.W3(bs7Var.N1, false, 0.5f, true, true);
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
        n95 n95Var;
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
                r25 r25Var = (r25) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                my0 my0Var = r25Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    e41 Q = new m41(my0Var, r25Var.H0).Q(R.raw.contact_check, 36, fi6.M0(2131746500, null));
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
                    wl7.a0(r25Var.a).o2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    zu2.u(null, 2131743437, new m41(my0Var, r25Var.H0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, r25Var.H0, r25Var.getContext());
                    alertDialog$Builder.a.S = fi6.M0(2131746496, null);
                    alertDialog$Builder.a.U = fi6.M0(2131746497, null);
                    o40.v(null, 2131747473, alertDialog$Builder, null);
                }
                r25Var.e2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                w85 w85Var = (w85) this.c;
                de deVar = (de) this.d;
                c85 c85Var = (c85) this.e;
                String str3 = (String) this.f;
                try {
                    deVar.dismiss();
                    if (w85Var != null && !w85Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (n95Var = cVar.c) != null && !n95Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(wkc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, w85Var, null);
                        }
                    }
                    c85Var.a(w85Var, str3);
                    if (w85Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (w85Var != null) {
                        w85Var.close();
                    }
                }
            case 2:
                w85 w85Var2 = (w85) this.b;
                ya5 ya5Var = (ya5) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                j85 j85Var = (j85) this.e;
                ua5 ua5Var = (ua5) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(w85Var2, ya5Var.a, ya5Var.h, ya5Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = cb5.h("decrypt challenge", e);
                    bArr = null;
                }
                bm.f3(new kp1(bArr, j85Var, h, ua5Var, (byte) 26));
                return;
            case 3:
                cb5 cb5Var = (cb5) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                ya5 ya5Var2 = (ya5) this.d;
                qmc qmcVar = (qmc) this.e;
                w85 w85Var3 = (w85) this.f;
                try {
                    if (!ij7.s1(cb5Var.a).a4.edit().putString(cb5.k(ya5Var2.a.id, ya5Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = cb5.h("save transfer", e2);
                }
                bm.f3(new wf7((Object) cb5Var, str2, (Object) qmcVar, (Object) ya5Var2, (Object) w85Var3, (Object) sendtransfer, (byte) 13));
                return;
            case 4:
                cb5 cb5Var2 = (cb5) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                qmc qmcVar2 = (qmc) this.d;
                String str4 = (String) this.e;
                ya5 ya5Var3 = (ya5) this.f;
                if (jSONObject == null) {
                    qmcVar2.a(str4);
                    return;
                } else {
                    cb5Var2.E(ya5Var3.a.id, ya5Var3.b, jSONObject, qmcVar2);
                    return;
                }
            case 5:
                sf5 sf5Var = (sf5) this.b;
                de deVar2 = (de) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                deVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new m41(sf5Var.E, new r83()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = sf5Var.getContext();
                int i6 = sf5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                rxb rxbVar = sf5Var.H0;
                ze2 ze2Var = sf5Var.P2;
                wa1.n0(context, i6, inputGroupCall, str5, rxbVar, false, (ze2Var == null || (groupCall = ze2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 6:
                sf5 sf5Var2 = (sf5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str6 = (String) this.f;
                sf5Var2.getClass();
                e S = LaunchActivity.S();
                if (S != null) {
                    za6 za6Var = new za6(34, sf5Var2.a, new r83(), S.getContext(), S);
                    za6Var.o1(null, arrayList, arrayList2, arrayList3, str6);
                    za6Var.show();
                    return;
                }
                return;
            case 7:
                yg5 yg5Var = (yg5) this.b;
                kd kdVar = (kd) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                m91 m91Var = (m91) this.f;
                yg5Var.setVisibility(8);
                kdVar.setVisibility(8);
                windowManager.removeView(yg5Var);
                windowManager.removeView(kdVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(m91Var);
                return;
            case 8:
                dt5 dt5Var = (dt5) this.b;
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
                                    qt5 qt5Var = animatedFileDrawableStream.d;
                                    b3 = b7;
                                    imageReceiver = imageReceiver2;
                                    long j3 = fnVar3.N;
                                    b2 = b5;
                                    int i8 = fnVar3.K;
                                    b = b8;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = fnVar3.v0;
                                    fnVar = new fn(file, false, j2, z ? 1 : 0, document, qt5Var, document, j3, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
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
                            if (imageReceiver.h0(fnVar2, dt5Var.d, dt5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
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
                            dt5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).h0(drawable, dt5Var.d, ((Integer) dt5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                ot5 ot5Var = (ot5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                ot5Var.a();
                nt5 nt5Var = ot5Var.c;
                if (nt5Var.b != null) {
                    StringBuilder m = o40.m(str8, "@");
                    m.append(nt5Var.b);
                    str8 = m.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).h0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                ot5Var.d.c.o(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                de deVar3 = (de) this.d;
                x76 x76Var = (x76) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.D1;
                if (tLObject3 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject3;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        uxb O0 = vxb.O0(vxb.o0(themeSettings));
                        if (O0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) wallPaper;
                                uf4.H(launchActivity.P);
                                if (!uf4.L(tL_wallPaper2.document, null, true, true).exists()) {
                                    launchActivity.V0 = deVar3;
                                    launchActivity.U0 = true;
                                    launchActivity.S0 = O0;
                                    launchActivity.T0 = tL_theme;
                                    launchActivity.R0 = tL_wallPaper2;
                                    launchActivity.Q0 = uf4.s(null, tL_wallPaper2.document);
                                    uf4.H(launchActivity.P).Z(tL_wallPaper2.document, tL_wallPaper2, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper2;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                x76Var.run();
                            } catch (Exception e3) {
                                zf4.g(e3, true);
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
                            launchActivity.P0 = uf4.s(null, document2);
                            launchActivity.V0 = deVar3;
                            uf4.H(launchActivity.P).Z(launchActivity.T0.document, tL_theme, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b6;
                } else if (tL_error3 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        x76Var.run();
                    } catch (Exception e4) {
                        zf4.g(e4, true);
                    }
                    if (b4 == 1) {
                        launchActivity.F0(dk.K(launchActivity, fi6.M0(2131743746, null), fi6.M0(2131743729, null)));
                        return;
                    } else {
                        launchActivity.F0(dk.K(launchActivity, fi6.M0(2131743746, null), fi6.M0(2131743730, null)));
                        return;
                    }
                }
                return;
            case 11:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                x76 x76Var2 = (x76) this.d;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                String str11 = LaunchActivity.D1;
                try {
                    x76Var2.run();
                } catch (Exception e5) {
                    zf4.g(e5, true);
                }
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.F0(dk.K(launchActivity2, null, fi6.M0(2131751064, null) + "\n" + tL_error4.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) tLObject4;
                if (tL_wallPaper4.pattern) {
                    String str12 = tL_wallPaper4.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper3.settings;
                    p6d p6dVar = new p6d(str12, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, bm.t1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper3.settings.motion);
                    p6dVar.g = tL_wallPaper4;
                    tL_wallPaper4 = p6dVar;
                }
                p0c p0cVar = new p0c(tL_wallPaper4, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper3.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                p0cVar.H1 = z2;
                p0cVar.G1 = z3;
                p0cVar.p1 = f;
                launchActivity2.t0(p0cVar);
                return;
            case 12:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                nm3 nm3Var = (nm3) this.c;
                e eVar = (e) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                String str13 = (String) this.f;
                String str14 = LaunchActivity.D1;
                ArrayList arrayList8 = launchActivity3.D0;
                if (nm3Var == null) {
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
                launchActivity3.t0(nm3Var);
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
                            xy7.a().I(R.raw.error, fi6.M0(2131753115, null), fi6.M0(2131753116, null)).j();
                            return;
                        } else {
                            xy7.a().g0(tL_error5, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject5 instanceof TLRPC.TL_urlAuthResultRequest) {
                    xy7.b(false, launchActivity4.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject5, null, null, null, false, null);
                    return;
                } else if (tLObject5 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    xy7.b(false, launchActivity4.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject5, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject5 instanceof TLRPC.TL_urlAuthResultDefault) {
                        dk.n0(S2, str15, false, true);
                        return;
                    }
                    return;
                }
            case 14:
                sc6 sc6Var = (sc6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = sc6Var.b;
                LaunchActivity launchActivity5 = sc6Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = sc6.d();
                        i = 2131747037;
                    } else {
                        d = sc6.d();
                        i = 2131747038;
                    }
                    c4c.x(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        mda mdaVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        a7b.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new oc6(sc6Var, b4), new p66(mdaVar, b7));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        ij7.s1(i12).k4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        mda mdaVar2 = launchActivity5.Y0;
                        if (mdaVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new q66(mdaVar2, b7);
                        }
                        sc6Var.v(pVar, false);
                    }
                }
                sc6Var.c();
                return;
            case 15:
                ((io6) this.b).w1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                vl6 vl6Var = (vl6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                io6 io6Var = vl6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    io6Var.r1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) io6Var).currentAccount;
                    dk.c0(i2, tL_error7, io6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                ym6 ym6Var = (ym6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                io6 io6Var2 = ym6Var.F;
                io6Var2.z1(false, true);
                ym6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    io6Var2.L1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        ym6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131751159, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131746928, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131748904, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        io6Var2.L1(0, true, null, true);
                        io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131751980, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        io6Var2.A1(fi6.M0(2131745710, null), fi6.M0(2131750641, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) io6Var2).currentAccount;
                            dk.c0(i3, tL_error8, io6Var2, sendverifyemailcode, ym6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                ym6 ym6Var2 = (ym6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                io6 io6Var3 = ym6Var2.F;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && io6Var3.G == 3) {
                    io6Var3.finishFragment();
                    io6Var3.g0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    io6Var3.r1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            io6Var3.A1(fi6.M0(2131745710, null), fi6.M0(2131751159, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            io6Var3.A1(fi6.M0(2131745710, null), fi6.M0(2131751156, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) io6Var3).currentAccount;
                                dk.c0(i4, tL_error9, io6Var3, verifyemail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                final sn6 sn6Var = (sn6) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.d;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                io6 io6Var4 = sn6Var.w;
                sn6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    io6Var4.getMessagesController().k4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, io6Var4, true);
                    pVar2.W0 = true;
                    pVar2.d1 = new qmc() { // from class: on6
                        @Override // qmc
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final sn6 sn6Var2 = sn6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    bm.f3(new Runnable() { // from class: pn6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            sn6 sn6Var3 = sn6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!sn6Var3.f) {
                                                        sn6Var3.f = true;
                                                        sn6Var3.h = str18;
                                                        sn6Var3.n = str19;
                                                        sn6Var3.r = j4;
                                                        sn6Var3.b.setLoading(true);
                                                        sn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!sn6Var3.f) {
                                                        sn6Var3.f = true;
                                                        sn6Var3.h = str20;
                                                        sn6Var3.n = str21;
                                                        sn6Var3.r = j5;
                                                        sn6Var3.b.setLoading(true);
                                                        sn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    bm.f3(new Runnable() { // from class: pn6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            sn6 sn6Var3 = sn6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!sn6Var3.f) {
                                                        sn6Var3.f = true;
                                                        sn6Var3.h = str18;
                                                        sn6Var3.n = str19;
                                                        sn6Var3.r = j4;
                                                        sn6Var3.b.setLoading(true);
                                                        sn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!sn6Var3.f) {
                                                        sn6Var3.f = true;
                                                        sn6Var3.h = str20;
                                                        sn6Var3.n = str21;
                                                        sn6Var3.r = j5;
                                                        sn6Var3.b.setLoading(true);
                                                        sn6Var3.o();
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
                    pVar2.e1 = new qmc() { // from class: on6
                        @Override // qmc
                        public final void a(Object obj) {
                            byte b9 = b7;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final sn6 sn6Var2 = sn6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    bm.f3(new Runnable() { // from class: pn6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            sn6 sn6Var3 = sn6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!sn6Var3.f) {
                                                        sn6Var3.f = true;
                                                        sn6Var3.h = str18;
                                                        sn6Var3.n = str19;
                                                        sn6Var3.r = j4;
                                                        sn6Var3.b.setLoading(true);
                                                        sn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!sn6Var3.f) {
                                                        sn6Var3.f = true;
                                                        sn6Var3.h = str20;
                                                        sn6Var3.n = str21;
                                                        sn6Var3.r = j5;
                                                        sn6Var3.b.setLoading(true);
                                                        sn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    bm.f3(new Runnable() { // from class: pn6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            sn6 sn6Var3 = sn6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!sn6Var3.f) {
                                                        sn6Var3.f = true;
                                                        sn6Var3.h = str18;
                                                        sn6Var3.n = str19;
                                                        sn6Var3.r = j4;
                                                        sn6Var3.b.setLoading(true);
                                                        sn6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!sn6Var3.f) {
                                                        sn6Var3.f = true;
                                                        sn6Var3.h = str20;
                                                        sn6Var3.n = str21;
                                                        sn6Var3.r = j5;
                                                        sn6Var3.b.setLoading(true);
                                                        sn6Var3.o();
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
                    pVar2.f1 = new d32(sn6Var, (byte) 5);
                    io6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new m41(io6Var4.a0, null).H(R.raw.error, fi6.M0(2131743437, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        bm.f3(new nn6(sn6Var, b4));
                        return;
                    }
                    String str18 = tL_error10.text;
                    sn6Var.e = str18;
                    new m41(io6Var4.a0, null).H(R.raw.error, fi6.a0(null, null, 2131743436, str18));
                    return;
                }
            case 20:
                id7 id7Var = (id7) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                am1 am1Var = (am1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                id7Var.E = true;
                if (tL_error11 != null || am1Var == null) {
                    id7Var.n0();
                    return;
                }
                id7Var.w.o(str19, am1Var);
                bbb bbbVar = id7Var.r;
                bbbVar.e = am1Var;
                bbbVar.c = tL_loadAsyncGraph.x;
                id7Var.n0();
                return;
            case 21:
                ij7 ij7Var = (ij7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                txb txbVar = (txb) this.e;
                uxb uxbVar = (uxb) this.f;
                HashMap hashMap = ij7Var.K2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, txbVar != null ? txbVar : uxbVar);
                if (txbVar == null) {
                    uxbVar.J = str21;
                    uxbVar.I = str20;
                } else {
                    txbVar.v = str21;
                    txbVar.u = str20;
                }
                ij7Var.getFileLoader().j0(false, 67108864, str21, true);
                ij7Var.getFileLoader().j0(false, 16777216, str20, true);
                return;
            case 22:
                ij7 ij7Var2 = (ij7) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.f;
                Object obj = (TLObject) this.c;
                Long l = (Long) this.d;
                a24 a24Var = (a24) this.e;
                if (tL_error12 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                    ij7Var2.k4(tL_channels_channelParticipants.users, false);
                    ij7Var2.d4(tL_channels_channelParticipants.chats, false);
                    ij7Var2.getMessagesStorage().p1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
                    wl7 messagesStorage = ij7Var2.getMessagesStorage();
                    messagesStorage.a.b(new el7(messagesStorage, l.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
                    ij7Var2.q1.add(l);
                }
                ij7Var2.p1.remove(l);
                if (a24Var != null) {
                    a24Var.a(obj instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) obj : null);
                    return;
                }
                return;
            case 23:
                ij7 ij7Var3 = (ij7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                ro6 ro6Var = (ro6) this.e;
                ro6 ro6Var2 = (ro6) this.f;
                ij7Var3.getMessagesStorage().p1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] e22 = ij7Var3.getMessagesStorage().e2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (e22 != null) {
                            sparseArray.put(tL_updateMessageID.id, e22);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        bm.f3(new xf7(ij7Var3, sparseArray, b5));
                    }
                }
                Utilities.d.b(new yf7(ij7Var3, updates_difference, ro6Var, ro6Var2, (byte) 0));
                return;
            case 24:
                ij7 ij7Var4 = (ij7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                ro6 ro6Var3 = (ro6) this.d;
                ro6 ro6Var4 = (ro6) this.e;
                ro6 ro6Var5 = (ro6) this.f;
                ij7Var4.k4(tL_messages_messageViews.users, false);
                ij7Var4.d4(tL_messages_messageViews.chats, false);
                ij7Var4.getNotificationCenter().k(80, ro6Var3, ro6Var4, ro6Var5, Boolean.FALSE);
                return;
            case 25:
                ((nmc) this.b).a((ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f);
                return;
            case 26:
                wl7 wl7Var = (wl7) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                ArrayList arrayList12 = (ArrayList) this.e;
                ro6 ro6Var6 = (ro6) this.f;
                wl7Var.getMessagesController().k4(arrayList10, true);
                wl7Var.getMessagesController().d4(arrayList11, true);
                wl7Var.getMessagesController().h4(arrayList12);
                for (int i14 = 0; i14 < ro6Var6.m(); i14++) {
                    long j4 = ro6Var6.j(i14);
                    sl7 sl7Var = (sl7) ro6Var6.n(i14);
                    if (wl7Var.getMessagesController().v2(j4) || wl7Var.u0(8, j4) || wl7Var.getMessagesController().C2(j4)) {
                        ij7 messagesController = wl7Var.getMessagesController();
                        wl7 messagesStorage2 = messagesController.getMessagesStorage();
                        j = j4;
                        messagesStorage2.a.b(new bh2((Object) messagesStorage2, j4, (Object) new kg7(messagesController, j4), (byte) 5));
                    } else {
                        j = j4;
                    }
                    ij7 messagesController2 = wl7Var.getMessagesController();
                    int i15 = sl7Var.a;
                    messagesController2.r3(j, i15, i15, sl7Var.b, false, 0L, sl7Var.c, true, 0);
                }
                return;
            case 27:
                ((wl7) this.b).Y1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (ro6) this.e, (LongSparseIntArray) this.f);
                return;
            case 28:
                a();
                return;
            default:
                ((mx7) this.b).C((ArrayList) this.c, (ro6) this.d, (ArrayList) this.e, (Collection) this.f);
                return;
        }
    }

    public /* synthetic */ j25(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    public /* synthetic */ j25(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ j25(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }
}
