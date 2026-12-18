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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class q65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ q65(byte b, Object obj, Object obj2, Object obj3, Object obj4, TLRPC.TL_error tL_error) {
        this.a = b;
        this.b = obj;
        this.f = tL_error;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    private final void a() {
        jy7 jy7Var = (jy7) this.b;
        TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
        TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.e;
        e eVar = jy7Var.E1;
        jy7Var.z1 = false;
        if (tL_contacts_importedContacts == null) {
            cm.W3(jy7Var.P1, true, 0.5f, true, true);
            cm.W3(jy7Var.Q1, false, 0.5f, true, true);
            ek.c0(jy7Var.a, tL_error, eVar, tL_contacts_importContacts, new Object[0]);
        } else if (!tL_contacts_importedContacts.users.isEmpty()) {
            ep7.s1(jy7Var.a).k4(tL_contacts_importedContacts.users, false);
            ep7.s1(jy7Var.a).J3(tL_contacts_importedContacts.users.get(0), null, eVar, 1);
            jy7Var.dismiss();
        } else {
            if (eVar.getParentActivity() == null) {
                return;
            }
            cm.W3(jy7Var.P1, true, 0.5f, true, true);
            cm.W3(jy7Var.Q1, false, 0.5f, true, true);
            ek.u(eVar, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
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
        ge5 ge5Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        ImageReceiver imageReceiver;
        gn gnVar;
        gn gnVar2;
        TLRPC.TL_wallPaper tL_wallPaper;
        p pVar;
        d51 d;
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
                y65 y65Var = (y65) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                az0 az0Var = y65Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    w41 Q = new d51(az0Var, y65Var.K0).Q(R.raw.contact_check, 36, on6.M0(2131746464, null));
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
                    sr7.a0(y65Var.a).p2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    xv2.v(null, 2131743401, new d51(az0Var, y65Var.K0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, y65Var.K0, y65Var.getContext());
                    alertDialog$Builder.a.V = on6.M0(2131746460, null);
                    alertDialog$Builder.a.X = on6.M0(2131746461, null);
                    y40.v(null, 2131747437, alertDialog$Builder, null);
                }
                y65Var.h2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                pd5 pd5Var = (pd5) this.c;
                ee eeVar = (ee) this.d;
                vc5 vc5Var = (vc5) this.e;
                String str3 = (String) this.f;
                try {
                    eeVar.dismiss();
                    if (pd5Var != null && !pd5Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (ge5Var = cVar.c) != null && !ge5Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(ztc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, pd5Var, null);
                        }
                    }
                    vc5Var.a(pd5Var, str3);
                    if (pd5Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (pd5Var != null) {
                        pd5Var.close();
                    }
                }
            case 2:
                pd5 pd5Var2 = (pd5) this.b;
                sf5 sf5Var = (sf5) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                cd5 cd5Var = (cd5) this.e;
                of5 of5Var = (of5) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(pd5Var2, sf5Var.a, sf5Var.h, sf5Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = wf5.h("decrypt challenge", e);
                    bArr = null;
                }
                cm.f3(new eq1((Object) bArr, (Object) cd5Var, (Object) h, (Object) of5Var, (byte) 26));
                return;
            case 3:
                wf5 wf5Var = (wf5) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                sf5 sf5Var2 = (sf5) this.d;
                yvc yvcVar = (yvc) this.e;
                pd5 pd5Var3 = (pd5) this.f;
                try {
                    if (!ep7.s1(wf5Var.a).d4.edit().putString(wf5.k(sf5Var2.a.id, sf5Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = wf5.h("save transfer", e2);
                }
                cm.f3(new rl7((Object) wf5Var, str2, (Object) yvcVar, (Object) sf5Var2, (Object) pd5Var3, (Object) sendtransfer, (byte) 13));
                return;
            case 4:
                wf5 wf5Var2 = (wf5) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                yvc yvcVar2 = (yvc) this.d;
                String str4 = (String) this.e;
                sf5 sf5Var3 = (sf5) this.f;
                if (jSONObject == null) {
                    yvcVar2.a(str4);
                    return;
                } else {
                    wf5Var2.E(sf5Var3.a.id, sf5Var3.b, jSONObject, yvcVar2);
                    return;
                }
            case 5:
                rk5 rk5Var = (rk5) this.b;
                ee eeVar2 = (ee) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                eeVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new d51(rk5Var.H, new x93()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = rk5Var.getContext();
                int i6 = rk5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                f6c f6cVar = rk5Var.K0;
                bg2 bg2Var = rk5Var.S2;
                nb1.t0(context, i6, inputGroupCall, str5, f6cVar, false, (bg2Var == null || (groupCall = bg2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 6:
                rk5 rk5Var2 = (rk5) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                ArrayList arrayList2 = (ArrayList) this.d;
                ArrayList arrayList3 = (ArrayList) this.e;
                String str6 = (String) this.f;
                rk5Var2.getClass();
                e S = LaunchActivity.S();
                if (S != null) {
                    ig6 ig6Var = new ig6(34, rk5Var2.a, new x93(), S.getContext(), S);
                    ig6Var.o1(null, arrayList, arrayList2, arrayList3, str6);
                    ig6Var.show();
                    return;
                }
                return;
            case 7:
                wl5 wl5Var = (wl5) this.b;
                ld ldVar = (ld) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                da1 da1Var = (da1) this.f;
                wl5Var.setVisibility(8);
                ldVar.setVisibility(8);
                windowManager.removeView(wl5Var);
                windowManager.removeView(ldVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(da1Var);
                return;
            case 8:
                dy5 dy5Var = (dy5) this.b;
                Drawable drawable = (Drawable) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                String str7 = (String) this.f;
                if (drawable instanceof gn) {
                    gn gnVar3 = (gn) drawable;
                    if (!gnVar3.r0) {
                        int i7 = 0;
                        byte b8 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver2 = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                gnVar2 = gnVar3;
                                b = b8;
                                b2 = b5;
                                b3 = b7;
                                imageReceiver = imageReceiver2;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = gnVar3.w0;
                                if (animatedFileDrawableStream != null) {
                                    File file = gnVar3.K;
                                    long j2 = gnVar3.L;
                                    boolean z = gnVar3.M;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    qy5 qy5Var = animatedFileDrawableStream.d;
                                    b3 = b7;
                                    imageReceiver = imageReceiver2;
                                    long j3 = gnVar3.Q;
                                    b2 = b5;
                                    int i8 = gnVar3.N;
                                    b = b8;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = gnVar3.w0;
                                    gnVar = new gn(file, false, j2, z ? 1 : 0, document, qy5Var, document, j3, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b8;
                                    b2 = b5;
                                    b3 = b7;
                                    imageReceiver = imageReceiver2;
                                    gnVar = new gn(gnVar3.K, false, gnVar3.L, gnVar3.M ? 1 : 0, gnVar3.s0, null, null, gnVar3.Q, gnVar3.N, false);
                                }
                                int[] iArr = gnVar.d;
                                int[] iArr2 = gnVar3.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                                gnVar2 = gnVar;
                            }
                            gn gnVar4 = gnVar2;
                            if (imageReceiver.g0(gnVar2, dy5Var.d, dy5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (gnVar4 == gnVar3) {
                                    b8 = b3;
                                    i7++;
                                    b7 = b3;
                                    b5 = b2;
                                }
                            } else if (gnVar4 != gnVar3) {
                                gnVar4.u();
                            }
                            b8 = b;
                            i7++;
                            b7 = b3;
                            b5 = b2;
                        }
                        if (b8 == 0) {
                            gnVar3.u();
                        }
                        if (str7 == null) {
                            dy5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).g0(drawable, dy5Var.d, ((Integer) dy5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                oy5 oy5Var = (oy5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                oy5Var.a();
                ny5 ny5Var = oy5Var.c;
                if (ny5Var.b != null) {
                    StringBuilder l = y40.l(str8, "@");
                    l.append(ny5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).g0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                oy5Var.d.c.p(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ee eeVar3 = (ee) this.d;
                xb6 xb6Var = (xb6) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.G1;
                if (tLObject3 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject3;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        i6c O0 = j6c.O0(j6c.o0(themeSettings));
                        if (O0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) wallPaper;
                                kj4.H(launchActivity.S);
                                if (!kj4.L(tL_wallPaper2.document, null, true, true).exists()) {
                                    launchActivity.Y0 = eeVar3;
                                    launchActivity.X0 = true;
                                    launchActivity.V0 = O0;
                                    launchActivity.W0 = tL_theme;
                                    launchActivity.U0 = tL_wallPaper2;
                                    launchActivity.T0 = kj4.s(null, tL_wallPaper2.document);
                                    kj4.H(launchActivity.S).Z(tL_wallPaper2.document, tL_wallPaper2, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper2;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                xb6Var.run();
                            } catch (Exception e3) {
                                pj4.g(e3, true);
                            }
                            launchActivity.r0(tL_theme, tL_wallPaper, O0);
                        } else {
                            b6 = 1;
                        }
                    } else {
                        TLRPC.Document document2 = tL_theme.document;
                        if (document2 != null) {
                            launchActivity.X0 = false;
                            launchActivity.W0 = tL_theme;
                            launchActivity.S0 = kj4.s(null, document2);
                            launchActivity.Y0 = eeVar3;
                            kj4.H(launchActivity.S).Z(launchActivity.W0.document, tL_theme, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b6;
                } else if (tL_error3 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        xb6Var.run();
                    } catch (Exception e4) {
                        pj4.g(e4, true);
                    }
                    if (b4 == 1) {
                        launchActivity.F0(ek.K(launchActivity, on6.M0(2131743710, null), on6.M0(2131743693, null)));
                        return;
                    } else {
                        launchActivity.F0(ek.K(launchActivity, on6.M0(2131743710, null), on6.M0(2131743694, null)));
                        return;
                    }
                }
                return;
            case 11:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                xb6 xb6Var2 = (xb6) this.d;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                String str11 = LaunchActivity.G1;
                try {
                    xb6Var2.run();
                } catch (Exception e5) {
                    pj4.g(e5, true);
                }
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.F0(ek.K(launchActivity2, null, on6.M0(2131751064, null) + "\n" + tL_error4.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) tLObject4;
                if (tL_wallPaper4.pattern) {
                    String str12 = tL_wallPaper4.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper3.settings;
                    lhd lhdVar = new lhd(str12, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, cm.t1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper3.settings.motion);
                    lhdVar.g = tL_wallPaper4;
                    tL_wallPaper4 = lhdVar;
                }
                f9c f9cVar = new f9c(tL_wallPaper4, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper3.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                f9cVar.K1 = z2;
                f9cVar.J1 = z3;
                f9cVar.s1 = f;
                launchActivity2.t0(f9cVar);
                return;
            case 12:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                bp3 bp3Var = (bp3) this.c;
                e eVar = (e) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                String str13 = (String) this.f;
                String str14 = LaunchActivity.G1;
                ArrayList arrayList8 = launchActivity3.G0;
                if (bp3Var == null) {
                    if (eVar instanceof zw1) {
                        ((zw1) eVar).pa(user.id, str13, true);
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
                launchActivity3.t0(bp3Var);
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
                            e58.a().I(R.raw.error, on6.M0(2131753115, null), on6.M0(2131753116, null)).j();
                            return;
                        } else {
                            e58.a().g0(tL_error5, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject5 instanceof TLRPC.TL_urlAuthResultRequest) {
                    e58.b(false, launchActivity4.S, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject5, null, null, null, false, null);
                    return;
                } else if (tLObject5 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    e58.b(false, launchActivity4.S, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject5, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject5 instanceof TLRPC.TL_urlAuthResultDefault) {
                        ek.n0(S2, str15, false, true);
                        return;
                    }
                    return;
                }
            case 14:
                bi6 bi6Var = (bi6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = bi6Var.b;
                LaunchActivity launchActivity5 = bi6Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = bi6.d();
                        i = 2131747001;
                    } else {
                        d = bi6.d();
                        i = 2131747002;
                    }
                    cyb.v(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        nla nlaVar = launchActivity5.b1;
                        launchActivity5.b1 = null;
                        afb.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new xh6(bi6Var, b4), new ac6(nlaVar, b7));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        ep7.s1(i12).k4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        nla nlaVar2 = launchActivity5.b1;
                        if (nlaVar2 != null) {
                            launchActivity5.b1 = null;
                            pVar.d1 = new bc6(nlaVar2, b7);
                        }
                        bi6Var.v(pVar, false);
                    }
                }
                bi6Var.c();
                return;
            case 15:
                ((ut6) this.b).D1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                fr6 fr6Var = (fr6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                ut6 ut6Var = fr6Var.d0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    ut6Var.y1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) ut6Var).currentAccount;
                    ek.c0(i2, tL_error7, ut6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                is6 is6Var = (is6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                ut6 ut6Var2 = is6Var.I;
                ut6Var2.G1(false, true);
                is6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    ut6Var2.S1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        is6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131751159, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131750641, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131746892, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131748868, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        ut6Var2.S1(0, true, null, true);
                        ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131751980, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        ut6Var2.H1(on6.M0(2131745674, null), on6.M0(2131750641, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) ut6Var2).currentAccount;
                            ek.c0(i3, tL_error8, ut6Var2, sendverifyemailcode, is6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                is6 is6Var2 = (is6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                ut6 ut6Var3 = is6Var2.I;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && ut6Var3.J == 3) {
                    ut6Var3.finishFragment();
                    ut6Var3.j0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    ut6Var3.y1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            ut6Var3.H1(on6.M0(2131745674, null), on6.M0(2131751159, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            ut6Var3.H1(on6.M0(2131745674, null), on6.M0(2131751156, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) ut6Var3).currentAccount;
                                ek.c0(i4, tL_error9, ut6Var3, verifyemail, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                final dt6 dt6Var = (dt6) this.b;
                TLObject tLObject10 = (TLObject) this.c;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.d;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.f;
                ut6 ut6Var4 = dt6Var.w;
                dt6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    ut6Var4.getMessagesController().k4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, ut6Var4, true);
                    pVar2.Z0 = true;
                    pVar2.g1 = new yvc() { // from class: at6
                        @Override // yvc
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final dt6 dt6Var2 = dt6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    cm.f3(new Runnable() { // from class: bt6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            dt6 dt6Var3 = dt6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!dt6Var3.f) {
                                                        dt6Var3.f = true;
                                                        dt6Var3.h = str18;
                                                        dt6Var3.n = str19;
                                                        dt6Var3.r = j4;
                                                        dt6Var3.b.setLoading(true);
                                                        dt6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!dt6Var3.f) {
                                                        dt6Var3.f = true;
                                                        dt6Var3.h = str20;
                                                        dt6Var3.n = str21;
                                                        dt6Var3.r = j5;
                                                        dt6Var3.b.setLoading(true);
                                                        dt6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    cm.f3(new Runnable() { // from class: bt6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            dt6 dt6Var3 = dt6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!dt6Var3.f) {
                                                        dt6Var3.f = true;
                                                        dt6Var3.h = str18;
                                                        dt6Var3.n = str19;
                                                        dt6Var3.r = j4;
                                                        dt6Var3.b.setLoading(true);
                                                        dt6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!dt6Var3.f) {
                                                        dt6Var3.f = true;
                                                        dt6Var3.h = str20;
                                                        dt6Var3.n = str21;
                                                        dt6Var3.r = j5;
                                                        dt6Var3.b.setLoading(true);
                                                        dt6Var3.o();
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
                    pVar2.h1 = new yvc() { // from class: at6
                        @Override // yvc
                        public final void a(Object obj) {
                            byte b9 = b7;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final dt6 dt6Var2 = dt6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    cm.f3(new Runnable() { // from class: bt6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            dt6 dt6Var3 = dt6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!dt6Var3.f) {
                                                        dt6Var3.f = true;
                                                        dt6Var3.h = str18;
                                                        dt6Var3.n = str19;
                                                        dt6Var3.r = j4;
                                                        dt6Var3.b.setLoading(true);
                                                        dt6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!dt6Var3.f) {
                                                        dt6Var3.f = true;
                                                        dt6Var3.h = str20;
                                                        dt6Var3.n = str21;
                                                        dt6Var3.r = j5;
                                                        dt6Var3.b.setLoading(true);
                                                        dt6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    cm.f3(new Runnable() { // from class: bt6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            dt6 dt6Var3 = dt6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!dt6Var3.f) {
                                                        dt6Var3.f = true;
                                                        dt6Var3.h = str18;
                                                        dt6Var3.n = str19;
                                                        dt6Var3.r = j4;
                                                        dt6Var3.b.setLoading(true);
                                                        dt6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!dt6Var3.f) {
                                                        dt6Var3.f = true;
                                                        dt6Var3.h = str20;
                                                        dt6Var3.n = str21;
                                                        dt6Var3.r = j5;
                                                        dt6Var3.b.setLoading(true);
                                                        dt6Var3.o();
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
                    pVar2.i1 = new f42(dt6Var, (byte) 5);
                    ut6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new d51(ut6Var4.d0, null).H(R.raw.error, on6.M0(2131743401, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        cm.f3(new zs6(dt6Var, b4));
                        return;
                    }
                    String str18 = tL_error10.text;
                    dt6Var.e = str18;
                    new d51(ut6Var4.d0, null).H(R.raw.error, on6.a0(null, null, 2131743400, str18));
                    return;
                }
            case 20:
                ej7 ej7Var = (ej7) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                wm1 wm1Var = (wm1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                ej7Var.H = true;
                if (tL_error11 != null || wm1Var == null) {
                    ej7Var.t0();
                    return;
                }
                ej7Var.w.p(str19, wm1Var);
                ajb ajbVar = ej7Var.r;
                ajbVar.e = wm1Var;
                ajbVar.c = tL_loadAsyncGraph.x;
                ej7Var.t0();
                return;
            case 21:
                ep7 ep7Var = (ep7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                h6c h6cVar = (h6c) this.e;
                i6c i6cVar = (i6c) this.f;
                HashMap hashMap = ep7Var.N2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, h6cVar != null ? h6cVar : i6cVar);
                if (h6cVar == null) {
                    i6cVar.M = str21;
                    i6cVar.L = str20;
                } else {
                    h6cVar.v = str21;
                    h6cVar.u = str20;
                }
                ep7Var.getFileLoader().j0(false, 67108864, str21, true);
                ep7Var.getFileLoader().j0(false, 16777216, str20, true);
                return;
            case 22:
                ep7 ep7Var2 = (ep7) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.f;
                Object obj = (TLObject) this.c;
                Long l2 = (Long) this.d;
                y44 y44Var = (y44) this.e;
                if (tL_error12 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                    ep7Var2.k4(tL_channels_channelParticipants.users, false);
                    ep7Var2.d4(tL_channels_channelParticipants.chats, false);
                    ep7Var2.getMessagesStorage().q1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
                    sr7 messagesStorage = ep7Var2.getMessagesStorage();
                    messagesStorage.a.b(new ar7(messagesStorage, l2.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
                    ep7Var2.t1.add(l2);
                }
                ep7Var2.s1.remove(l2);
                if (y44Var != null) {
                    y44Var.a(obj instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) obj : null);
                    return;
                }
                return;
            case 23:
                ep7 ep7Var3 = (ep7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                cu6 cu6Var = (cu6) this.e;
                cu6 cu6Var2 = (cu6) this.f;
                ep7Var3.getMessagesStorage().q1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] f2 = ep7Var3.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (f2 != null) {
                            sparseArray.put(tL_updateMessageID.id, f2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        cm.f3(new sl7(ep7Var3, sparseArray, b5));
                    }
                }
                Utilities.d.b(new tl7(ep7Var3, updates_difference, cu6Var, cu6Var2, (byte) 0));
                return;
            case 24:
                ep7 ep7Var4 = (ep7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                cu6 cu6Var3 = (cu6) this.d;
                cu6 cu6Var4 = (cu6) this.e;
                cu6 cu6Var5 = (cu6) this.f;
                ep7Var4.k4(tL_messages_messageViews.users, false);
                ep7Var4.d4(tL_messages_messageViews.chats, false);
                ep7Var4.getNotificationCenter().k(80, cu6Var3, cu6Var4, cu6Var5, Boolean.FALSE);
                return;
            case 25:
                ((vvc) this.b).a((ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f);
                return;
            case 26:
                sr7 sr7Var = (sr7) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                ArrayList arrayList12 = (ArrayList) this.e;
                cu6 cu6Var6 = (cu6) this.f;
                sr7Var.getMessagesController().k4(arrayList10, true);
                sr7Var.getMessagesController().d4(arrayList11, true);
                sr7Var.getMessagesController().h4(arrayList12);
                for (int i14 = 0; i14 < cu6Var6.m(); i14++) {
                    long j4 = cu6Var6.j(i14);
                    or7 or7Var = (or7) cu6Var6.n(i14);
                    if (sr7Var.getMessagesController().v2(j4) || sr7Var.u0(8, j4) || sr7Var.getMessagesController().C2(j4)) {
                        ep7 messagesController = sr7Var.getMessagesController();
                        sr7 messagesStorage2 = messagesController.getMessagesStorage();
                        j = j4;
                        messagesStorage2.a.b(new ei2((Object) messagesStorage2, j4, (Object) new fm7(messagesController, j4), (byte) 5));
                    } else {
                        j = j4;
                    }
                    ep7 messagesController2 = sr7Var.getMessagesController();
                    int i15 = or7Var.a;
                    messagesController2.r3(j, i15, i15, or7Var.b, false, 0L, or7Var.c, true, 0);
                }
                return;
            case 27:
                ((sr7) this.b).Z1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (cu6) this.e, (LongSparseIntArray) this.f);
                return;
            case 28:
                a();
                return;
            default:
                ((t38) this.b).C((ArrayList) this.c, (cu6) this.d, (ArrayList) this.e, (Collection) this.f);
                return;
        }
    }

    public /* synthetic */ q65(KeyEvent.Callback callback, TLObject tLObject, Object obj, TLRPC.TL_error tL_error, TLObject tLObject2, byte b) {
        this.a = b;
        this.b = callback;
        this.c = tLObject;
        this.d = obj;
        this.f = tL_error;
        this.e = tLObject2;
    }

    public /* synthetic */ q65(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
        this.f = obj5;
    }

    public /* synthetic */ q65(Object obj, Object obj2, TLObject tLObject, TLObject tLObject2, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = tLObject;
        this.e = tLObject2;
        this.f = tL_error;
    }
}
