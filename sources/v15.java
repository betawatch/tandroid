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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
        fr7 fr7Var = (fr7) this.b;
        TLRPC.TL_contacts_importedContacts tL_contacts_importedContacts = (TLRPC.TL_contacts_importedContacts) this.c;
        TLRPC.TL_inputPhoneContact tL_inputPhoneContact = (TLRPC.TL_inputPhoneContact) this.d;
        TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
        TLRPC.TL_contacts_importContacts tL_contacts_importContacts = (TLRPC.TL_contacts_importContacts) this.e;
        e eVar = fr7Var.B1;
        fr7Var.w1 = false;
        if (tL_contacts_importedContacts == null) {
            am.W3(fr7Var.M1, true, 0.5f, true, true);
            am.W3(fr7Var.N1, false, 0.5f, true, true);
            ck.c0(fr7Var.a, tL_error, eVar, tL_contacts_importContacts, new Object[0]);
        } else if (!tL_contacts_importedContacts.users.isEmpty()) {
            li7.s1(fr7Var.a).k4(tL_contacts_importedContacts.users, false);
            li7.s1(fr7Var.a).J3(tL_contacts_importedContacts.users.get(0), null, eVar, 1);
            fr7Var.dismiss();
        } else {
            if (eVar.getParentActivity() == null) {
                return;
            }
            am.W3(fr7Var.M1, true, 0.5f, true, true);
            am.W3(fr7Var.N1, false, 0.5f, true, true);
            ck.u(eVar, tL_inputPhoneContact.first_name, tL_inputPhoneContact.last_name, tL_inputPhoneContact.phone);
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
        w85 w85Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        ImageReceiver imageReceiver;
        en enVar;
        en enVar2;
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
                d25 d25Var = (d25) this.b;
                TLObject tLObject = (TLObject) this.c;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.d;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.e;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.f;
                my0 my0Var = d25Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    e41 Q = new m41(my0Var, d25Var.H0).Q(R.raw.contact_check, 36, jh6.M0(2131746516, null));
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
                    zk7.a0(d25Var.a).m2(userFull, false);
                }
                if (tL_error == null || (str = tL_error.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    ku2.u(null, 2131743453, new m41(my0Var, d25Var.H0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, d25Var.H0, d25Var.getContext());
                    alertDialog$Builder.a.S = jh6.M0(2131746512, null);
                    alertDialog$Builder.a.U = jh6.M0(2131746513, null);
                    j10.u(null, 2131747489, alertDialog$Builder, null);
                }
                d25Var.e2.O(true);
                return;
            case 1:
                c cVar = (c) this.b;
                g85 g85Var = (g85) this.c;
                ce ceVar = (ce) this.d;
                m75 m75Var = (m75) this.e;
                String str3 = (String) this.f;
                try {
                    ceVar.dismiss();
                    if (g85Var != null && !g85Var.d()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (w85Var = cVar.c) != null && !w85Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(djc.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, g85Var, null);
                        }
                    }
                    m75Var.a(g85Var, str3);
                    if (g85Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (g85Var != null) {
                        g85Var.close();
                    }
                }
            case 2:
                g85 g85Var2 = (g85) this.b;
                ha5 ha5Var = (ha5) this.c;
                TL_wallet.tonConnectChallenge tonconnectchallenge = (TL_wallet.tonConnectChallenge) this.d;
                t75 t75Var = (t75) this.e;
                da5 da5Var = (da5) this.f;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(g85Var2, ha5Var.a, ha5Var.h, ha5Var.g, new JSONObject().put("challenge", Base64.encodeToString(tonconnectchallenge.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e) {
                    h = la5.h("decrypt challenge", e);
                    bArr = null;
                }
                am.f3(new lp1(bArr, t75Var, h, da5Var, (byte) 25));
                return;
            case 3:
                la5 la5Var = (la5) this.b;
                TL_wallet.sendTransfer sendtransfer = (TL_wallet.sendTransfer) this.c;
                ha5 ha5Var2 = (ha5) this.d;
                xkc xkcVar = (xkc) this.e;
                g85 g85Var3 = (g85) this.f;
                try {
                    if (!li7.s1(la5Var.a).a4.edit().putString(la5.k(ha5Var2.a.id, ha5Var2.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(sendtransfer.data_normal, 2)).put("randomId", sendtransfer.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e2) {
                    str2 = la5.h("save transfer", e2);
                }
                am.f3(new ze7((Object) la5Var, str2, (Object) xkcVar, (Object) ha5Var2, (Object) g85Var3, (Object) sendtransfer, (byte) 13));
                return;
            case 4:
                la5 la5Var2 = (la5) this.b;
                JSONObject jSONObject = (JSONObject) this.c;
                xkc xkcVar2 = (xkc) this.d;
                String str4 = (String) this.e;
                ha5 ha5Var3 = (ha5) this.f;
                if (jSONObject == null) {
                    xkcVar2.a(str4);
                    return;
                } else {
                    la5Var2.E(ha5Var3.a.id, ha5Var3.b, jSONObject, xkcVar2);
                    return;
                }
            case 5:
                xe5 xe5Var = (xe5) this.b;
                ce ceVar2 = (ce) this.d;
                TLObject tLObject2 = (TLObject) this.c;
                TL_phone.exportGroupCallInvite exportgroupcallinvite = (TL_phone.exportGroupCallInvite) this.e;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.f;
                ceVar2.dismiss();
                if (!(tLObject2 instanceof TL_phone.exportedGroupCallInvite)) {
                    if (tL_error2 != null) {
                        new m41(xe5Var.E, new d83()).g0(tL_error2, false);
                        return;
                    }
                    return;
                }
                Context context = xe5Var.getContext();
                int i6 = xe5Var.a;
                TLRPC.InputGroupCall inputGroupCall = exportgroupcallinvite.call;
                String str5 = ((TL_phone.exportedGroupCallInvite) tLObject2).link;
                ewb ewbVar = xe5Var.H0;
                te2 te2Var = xe5Var.P2;
                ta1.n0(context, i6, inputGroupCall, str5, ewbVar, false, (te2Var == null || (groupCall = te2Var.b) == null || !groupCall.creator) ? false : true);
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
                    da6 da6Var = new da6(34, xe5Var2.a, new d83(), S.getContext(), S);
                    da6Var.o1(null, arrayList, arrayList2, arrayList3, str6);
                    da6Var.show();
                    return;
                }
                return;
            case 7:
                dg5 dg5Var = (dg5) this.b;
                jd jdVar = (jd) this.c;
                WindowManager windowManager = (WindowManager) this.d;
                FrameLayout frameLayout = (FrameLayout) this.e;
                j91 j91Var = (j91) this.f;
                dg5Var.setVisibility(8);
                jdVar.setVisibility(8);
                windowManager.removeView(dg5Var);
                windowManager.removeView(jdVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(j91Var);
                return;
            case 8:
                is5 is5Var = (is5) this.b;
                Drawable drawable = (Drawable) this.c;
                ArrayList arrayList4 = (ArrayList) this.d;
                ArrayList arrayList5 = (ArrayList) this.e;
                String str7 = (String) this.f;
                if (drawable instanceof en) {
                    en enVar3 = (en) drawable;
                    if (!enVar3.o0) {
                        int i7 = 0;
                        byte b8 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver2 = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                enVar2 = enVar3;
                                b = b8;
                                b2 = b5;
                                b3 = b7;
                                imageReceiver = imageReceiver2;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = enVar3.v0;
                                if (animatedFileDrawableStream != null) {
                                    File file = enVar3.H;
                                    long j2 = enVar3.I;
                                    boolean z = enVar3.J;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    vs5 vs5Var = animatedFileDrawableStream.d;
                                    b3 = b7;
                                    imageReceiver = imageReceiver2;
                                    long j3 = enVar3.N;
                                    b2 = b5;
                                    int i8 = enVar3.K;
                                    b = b8;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = enVar3.v0;
                                    enVar = new en(file, false, j2, z ? 1 : 0, document, vs5Var, document, j3, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b8;
                                    b2 = b5;
                                    b3 = b7;
                                    imageReceiver = imageReceiver2;
                                    enVar = new en(enVar3.H, false, enVar3.I, enVar3.J ? 1 : 0, enVar3.p0, null, null, enVar3.N, enVar3.K, false);
                                }
                                int[] iArr = enVar.d;
                                int[] iArr2 = enVar3.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                                enVar2 = enVar;
                            }
                            en enVar4 = enVar2;
                            if (imageReceiver.h0(enVar2, is5Var.d, is5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (enVar4 == enVar3) {
                                    b8 = b3;
                                    i7++;
                                    b7 = b3;
                                    b5 = b2;
                                }
                            } else if (enVar4 != enVar3) {
                                enVar4.u();
                            }
                            b8 = b;
                            i7++;
                            b7 = b3;
                            b5 = b2;
                        }
                        if (b8 == 0) {
                            enVar3.u();
                        }
                        if (str7 == null) {
                            is5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).h0(drawable, is5Var.d, ((Integer) is5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 9:
                ts5 ts5Var = (ts5) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.e;
                ArrayList arrayList7 = (ArrayList) this.f;
                ts5Var.a();
                ss5 ss5Var = ts5Var.c;
                if (ss5Var.b != null) {
                    StringBuilder l = j10.l(str8, "@");
                    l.append(ss5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).h0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                ts5Var.d.c.o(str9, bitmapDrawable);
                return;
            case 10:
                LaunchActivity launchActivity = (LaunchActivity) this.b;
                TLObject tLObject3 = (TLObject) this.c;
                ce ceVar3 = (ce) this.d;
                b76 b76Var = (b76) this.e;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.f;
                String str10 = LaunchActivity.D1;
                if (tLObject3 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject3;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        iwb P0 = jwb.P0(jwb.q0(themeSettings));
                        if (P0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) wallPaper;
                                gf4.H(launchActivity.P);
                                if (!gf4.L(tL_wallPaper2.document, null, true, true).exists()) {
                                    launchActivity.V0 = ceVar3;
                                    launchActivity.U0 = true;
                                    launchActivity.S0 = P0;
                                    launchActivity.T0 = tL_theme;
                                    launchActivity.R0 = tL_wallPaper2;
                                    launchActivity.Q0 = gf4.s(null, tL_wallPaper2.document);
                                    gf4.H(launchActivity.P).Z(tL_wallPaper2.document, tL_wallPaper2, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper2;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                b76Var.run();
                            } catch (Exception e3) {
                                lf4.g(e3, true);
                            }
                            launchActivity.r0(tL_theme, tL_wallPaper, P0);
                        } else {
                            b6 = 1;
                        }
                    } else {
                        TLRPC.Document document2 = tL_theme.document;
                        if (document2 != null) {
                            launchActivity.U0 = false;
                            launchActivity.T0 = tL_theme;
                            launchActivity.P0 = gf4.s(null, document2);
                            launchActivity.V0 = ceVar3;
                            gf4.H(launchActivity.P).Z(launchActivity.T0.document, tL_theme, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b6;
                } else if (tL_error3 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        b76Var.run();
                    } catch (Exception e4) {
                        lf4.g(e4, true);
                    }
                    if (b4 == 1) {
                        launchActivity.F0(ck.K(launchActivity, jh6.M0(2131743762, null), jh6.M0(2131743745, null)));
                        return;
                    } else {
                        launchActivity.F0(ck.K(launchActivity, jh6.M0(2131743762, null), jh6.M0(2131743746, null)));
                        return;
                    }
                }
                return;
            case 11:
                LaunchActivity launchActivity2 = (LaunchActivity) this.b;
                b76 b76Var2 = (b76) this.d;
                TLObject tLObject4 = (TLObject) this.c;
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) this.e;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.f;
                String str11 = LaunchActivity.D1;
                try {
                    b76Var2.run();
                } catch (Exception e5) {
                    lf4.g(e5, true);
                }
                if (!(tLObject4 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity2.F0(ck.K(launchActivity2, null, jh6.M0(2131751064, null) + "\n" + tL_error4.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) tLObject4;
                if (tL_wallPaper4.pattern) {
                    String str12 = tL_wallPaper4.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper3.settings;
                    w4d w4dVar = new w4d(str12, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, am.t1(wallPaperSettings.rotation, false), r2.intensity / 100.0f, tL_wallPaper3.settings.motion);
                    w4dVar.g = tL_wallPaper4;
                    tL_wallPaper4 = w4dVar;
                }
                zyb zybVar = new zyb(tL_wallPaper4, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper3.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                zybVar.H1 = z2;
                zybVar.G1 = z3;
                zybVar.p1 = f;
                launchActivity2.t0(zybVar);
                return;
            case 12:
                LaunchActivity launchActivity3 = (LaunchActivity) this.b;
                am3 am3Var = (am3) this.c;
                e eVar = (e) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                String str13 = (String) this.f;
                String str14 = LaunchActivity.D1;
                ArrayList arrayList8 = launchActivity3.D0;
                if (am3Var == null) {
                    if (eVar instanceof hw1) {
                        ((hw1) eVar).ma(user.id, str13, true);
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
                launchActivity3.t0(am3Var);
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
                            ay7.a().I(R.raw.error, jh6.M0(2131753115, null), jh6.M0(2131753116, null)).j();
                            return;
                        } else {
                            ay7.a().g0(tL_error5, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject5 instanceof TLRPC.TL_urlAuthResultRequest) {
                    ay7.b(false, launchActivity4.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultRequest) tLObject5, null, null, null, false, null);
                    return;
                } else if (tLObject5 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    ay7.b(false, launchActivity4.P, tL_messages_requestUrlAuth, (TLRPC.TL_urlAuthResultAccepted) tLObject5, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject5 instanceof TLRPC.TL_urlAuthResultDefault) {
                        ck.n0(S2, str15, false, true);
                        return;
                    }
                    return;
                }
            case 14:
                wb6 wb6Var = (wb6) this.b;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.f;
                TLObject tLObject6 = (TLObject) this.c;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.d;
                String str16 = (String) this.e;
                int i12 = wb6Var.b;
                LaunchActivity launchActivity5 = wb6Var.a;
                if (tL_error6 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error6.text)) {
                        d = wb6.d();
                        i = 2131747053;
                    } else {
                        d = wb6.d();
                        i = 2131747054;
                    }
                    gwb.x(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        ica icaVar = launchActivity5.Y0;
                        launchActivity5.Y0 = null;
                        o5b.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new sb6(wb6Var, b4), new t56(icaVar, b7));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        li7.s1(i12).k4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.S());
                    } else {
                        pVar = tLObject6 instanceof TLRPC.PaymentReceipt ? new p((TLRPC.PaymentReceipt) tLObject6) : null;
                    }
                    if (pVar != null) {
                        ica icaVar2 = launchActivity5.Y0;
                        if (icaVar2 != null) {
                            launchActivity5.Y0 = null;
                            pVar.a1 = new u56(icaVar2, b7);
                        }
                        wb6Var.v(pVar, false);
                    }
                }
                wb6Var.c();
                return;
            case 15:
                ((nn6) this.b).w1((TLRPC.TL_error) this.f, (String) this.c, (String) this.d, (String) this.e);
                return;
            case 16:
                zk6 zk6Var = (zk6) this.b;
                TLObject tLObject7 = (TLObject) this.c;
                Bundle bundle = (Bundle) this.d;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.f;
                TLRPC.TL_auth_resendCode tL_auth_resendCode = (TLRPC.TL_auth_resendCode) this.e;
                nn6 nn6Var = zk6Var.a0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    nn6Var.r1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error7 == null || tL_error7.text == null) {
                        return;
                    }
                    i2 = ((e) nn6Var).currentAccount;
                    ck.c0(i2, tL_error7, nn6Var, tL_auth_resendCode, new Object[0]);
                    return;
                }
            case 17:
                cm6 cm6Var = (cm6) this.b;
                TLObject tLObject8 = (TLObject) this.c;
                Bundle bundle2 = (Bundle) this.d;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.f;
                TL_account.sendVerifyEmailCode sendverifyemailcode = (TL_account.sendVerifyEmailCode) this.e;
                nn6 nn6Var2 = cm6Var.F;
                nn6Var2.z1(false, true);
                cm6Var.r = false;
                if (tLObject8 instanceof TL_account.sentEmailCode) {
                    TL_account.sentEmailCode sentemailcode = (TL_account.sentEmailCode) tLObject8;
                    bundle2.putString("emailPattern", sentemailcode.email_pattern);
                    bundle2.putInt("length", sentemailcode.length);
                    nn6Var2.L1(13, true, bundle2, false);
                    return;
                }
                String str17 = tL_error8.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        cm6Var.n();
                        return;
                    }
                    if (tL_error8.text.contains("EMAIL_NOT_ALLOWED")) {
                        nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131751159, null));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_PASSWORD_FLOOD")) {
                        nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, "FloodWait"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_NUMBER_FLOOD")) {
                        nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131746944, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EMPTY") || tL_error8.text.contains("PHONE_CODE_INVALID")) {
                        nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131748913, "InvalidCode"));
                        return;
                    }
                    if (tL_error8.text.contains("PHONE_CODE_EXPIRED")) {
                        nn6Var2.L1(0, true, null, true);
                        nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131751980, "CodeExpired"));
                        return;
                    } else if (tL_error8.text.startsWith("FLOOD_WAIT")) {
                        nn6Var2.A1(jh6.M0(2131745726, null), jh6.M0(2131750641, "FloodWait"));
                        return;
                    } else {
                        if (tL_error8.code != -1000) {
                            i3 = ((e) nn6Var2).currentAccount;
                            ck.c0(i3, tL_error8, nn6Var2, sendverifyemailcode, cm6Var.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 18:
                cm6 cm6Var2 = (cm6) this.b;
                TLObject tLObject9 = (TLObject) this.c;
                Bundle bundle3 = (Bundle) this.d;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.f;
                TL_account.verifyEmail verifyemail = (TL_account.verifyEmail) this.e;
                nn6 nn6Var3 = cm6Var2.F;
                if ((tLObject9 instanceof TL_account.TL_emailVerified) && nn6Var3.G == 3) {
                    nn6Var3.finishFragment();
                    nn6Var3.g0.run();
                    return;
                }
                if (tLObject9 instanceof TL_account.TL_emailVerifiedLogin) {
                    TL_account.TL_emailVerifiedLogin tL_emailVerifiedLogin = (TL_account.TL_emailVerifiedLogin) tLObject9;
                    bundle3.putString("email", tL_emailVerifiedLogin.email);
                    nn6Var3.r1(bundle3, tL_emailVerifiedLogin.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            nn6Var3.A1(jh6.M0(2131745726, null), jh6.M0(2131751159, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            nn6Var3.A1(jh6.M0(2131745726, null), jh6.M0(2131751156, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i4 = ((e) nn6Var3).currentAccount;
                                ck.c0(i4, tL_error9, nn6Var3, verifyemail, new Object[0]);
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
                    pVar2.d1 = new xkc() { // from class: sm6
                        @Override // xkc
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final wm6 wm6Var2 = wm6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    am.f3(new Runnable() { // from class: tm6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            wm6 wm6Var3 = wm6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str18;
                                                        wm6Var3.n = str19;
                                                        wm6Var3.r = j4;
                                                        wm6Var3.b.setLoading(true);
                                                        wm6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str20;
                                                        wm6Var3.n = str21;
                                                        wm6Var3.r = j5;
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
                                    final byte b11 = 1;
                                    am.f3(new Runnable() { // from class: tm6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            wm6 wm6Var3 = wm6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str18;
                                                        wm6Var3.n = str19;
                                                        wm6Var3.r = j4;
                                                        wm6Var3.b.setLoading(true);
                                                        wm6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str20;
                                                        wm6Var3.n = str21;
                                                        wm6Var3.r = j5;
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
                    pVar2.e1 = new xkc() { // from class: sm6
                        @Override // xkc
                        public final void a(Object obj) {
                            byte b9 = b7;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final wm6 wm6Var2 = wm6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    am.f3(new Runnable() { // from class: tm6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            wm6 wm6Var3 = wm6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str18;
                                                        wm6Var3.n = str19;
                                                        wm6Var3.r = j4;
                                                        wm6Var3.b.setLoading(true);
                                                        wm6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str20;
                                                        wm6Var3.n = str21;
                                                        wm6Var3.r = j5;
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
                                    final byte b11 = 1;
                                    am.f3(new Runnable() { // from class: tm6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            wm6 wm6Var3 = wm6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str18;
                                                        wm6Var3.n = str19;
                                                        wm6Var3.r = j4;
                                                        wm6Var3.b.setLoading(true);
                                                        wm6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!wm6Var3.f) {
                                                        wm6Var3.f = true;
                                                        wm6Var3.h = str20;
                                                        wm6Var3.n = str21;
                                                        wm6Var3.r = j5;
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
                    pVar2.f1 = new d32(wm6Var, (byte) 5);
                    nn6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error10 == null) {
                    new m41(nn6Var4.a0, null).H(R.raw.error, jh6.M0(2131743453, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error10.text)) {
                        am.f3(new rm6(wm6Var, b4));
                        return;
                    }
                    String str18 = tL_error10.text;
                    wm6Var.e = str18;
                    new m41(nn6Var4.a0, null).H(R.raw.error, jh6.a0(null, null, 2131743452, str18));
                    return;
                }
            case 20:
                nc7 nc7Var = (nc7) this.b;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.f;
                xl1 xl1Var = (xl1) this.c;
                String str19 = (String) this.d;
                TL_stats.TL_loadAsyncGraph tL_loadAsyncGraph = (TL_stats.TL_loadAsyncGraph) this.e;
                nc7Var.E = true;
                if (tL_error11 != null || xl1Var == null) {
                    nc7Var.n0();
                    return;
                }
                nc7Var.w.o(str19, xl1Var);
                o9b o9bVar = nc7Var.r;
                o9bVar.e = xl1Var;
                o9bVar.c = tL_loadAsyncGraph.x;
                nc7Var.n0();
                return;
            case 21:
                li7 li7Var = (li7) this.b;
                String str20 = (String) this.c;
                String str21 = (String) this.d;
                hwb hwbVar = (hwb) this.e;
                iwb iwbVar = (iwb) this.f;
                HashMap hashMap = li7Var.K2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, hwbVar != null ? hwbVar : iwbVar);
                if (hwbVar == null) {
                    iwbVar.J = str21;
                    iwbVar.I = str20;
                } else {
                    hwbVar.v = str21;
                    hwbVar.u = str20;
                }
                li7Var.getFileLoader().j0(false, 67108864, str21, true);
                li7Var.getFileLoader().j0(false, 16777216, str20, true);
                return;
            case 22:
                li7 li7Var2 = (li7) this.b;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.f;
                Object obj = (TLObject) this.c;
                Long l2 = (Long) this.d;
                n14 n14Var = (n14) this.e;
                if (tL_error12 == null) {
                    TLRPC.TL_channels_channelParticipants tL_channels_channelParticipants = (TLRPC.TL_channels_channelParticipants) obj;
                    li7Var2.k4(tL_channels_channelParticipants.users, false);
                    li7Var2.d4(tL_channels_channelParticipants.chats, false);
                    li7Var2.getMessagesStorage().o1(tL_channels_channelParticipants.users, tL_channels_channelParticipants.chats, true, true);
                    zk7 messagesStorage = li7Var2.getMessagesStorage();
                    messagesStorage.a.b(new hk7(messagesStorage, l2.longValue(), (ArrayList) tL_channels_channelParticipants.participants, (byte) 6));
                    li7Var2.q1.add(l2);
                }
                li7Var2.p1.remove(l2);
                if (n14Var != null) {
                    n14Var.a(obj instanceof TLRPC.TL_channels_channelParticipants ? (TLRPC.TL_channels_channelParticipants) obj : null);
                    return;
                }
                return;
            case 23:
                li7 li7Var3 = (li7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                vn6 vn6Var = (vn6) this.e;
                vn6 vn6Var2 = (vn6) this.f;
                li7Var3.getMessagesStorage().o1(updates_difference.users, updates_difference.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) arrayList9.get(i13);
                        long[] d2 = li7Var3.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                        if (d2 != null) {
                            sparseArray.put(tL_updateMessageID.id, d2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        am.f3(new af7(li7Var3, sparseArray, b5));
                    }
                }
                Utilities.d.b(new bf7(li7Var3, updates_difference, vn6Var, vn6Var2, (byte) 0));
                return;
            case 24:
                li7 li7Var4 = (li7) this.b;
                TLRPC.TL_messages_messageViews tL_messages_messageViews = (TLRPC.TL_messages_messageViews) this.c;
                vn6 vn6Var3 = (vn6) this.d;
                vn6 vn6Var4 = (vn6) this.e;
                vn6 vn6Var5 = (vn6) this.f;
                li7Var4.k4(tL_messages_messageViews.users, false);
                li7Var4.d4(tL_messages_messageViews.chats, false);
                li7Var4.getNotificationCenter().k(80, vn6Var3, vn6Var4, vn6Var5, Boolean.FALSE);
                return;
            case 25:
                ((ukc) this.b).a((ArrayList) this.c, (ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f);
                return;
            case 26:
                zk7 zk7Var = (zk7) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = (ArrayList) this.d;
                ArrayList arrayList12 = (ArrayList) this.e;
                vn6 vn6Var6 = (vn6) this.f;
                zk7Var.getMessagesController().k4(arrayList10, true);
                zk7Var.getMessagesController().d4(arrayList11, true);
                zk7Var.getMessagesController().h4(arrayList12);
                for (int i14 = 0; i14 < vn6Var6.m(); i14++) {
                    long j4 = vn6Var6.j(i14);
                    vk7 vk7Var = (vk7) vn6Var6.n(i14);
                    if (zk7Var.getMessagesController().v2(j4) || zk7Var.u0(8, j4) || zk7Var.getMessagesController().C2(j4)) {
                        li7 messagesController = zk7Var.getMessagesController();
                        zk7 messagesStorage2 = messagesController.getMessagesStorage();
                        j = j4;
                        messagesStorage2.a.b(new sg2((Object) messagesStorage2, j4, (Object) new nf7(messagesController, j4), (byte) 5));
                    } else {
                        j = j4;
                    }
                    li7 messagesController2 = zk7Var.getMessagesController();
                    int i15 = vk7Var.a;
                    messagesController2.r3(j, i15, i15, vk7Var.b, false, 0L, vk7Var.c, true, 0);
                }
                return;
            case 27:
                ((zk7) this.b).X1(null, (LongSparseIntArray) this.c, (LongSparseIntArray) this.d, (vn6) this.e, (LongSparseIntArray) this.f);
                return;
            case 28:
                a();
                return;
            default:
                ((pw7) this.b).C((ArrayList) this.c, (vn6) this.d, (ArrayList) this.e, (Collection) this.f);
                return;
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
