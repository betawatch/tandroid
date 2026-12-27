// default package

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.Base64;
import android.util.SparseArray;
import android.view.WindowManager;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONObject;
import org.telegram.messenger.AnimatedFileDrawableStream;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.p;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ j75(pl5 pl5Var, df dfVar, TLObject tLObject, zfd zfdVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = pl5Var;
        this.e = dfVar;
        this.d = tLObject;
        this.f = zfdVar;
        this.b = tL_error;
    }

    private final void a() {
        kq7 kq7Var = (kq7) this.c;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        qo7 qo7Var = (qo7) this.b;
        kq7Var.q4(tL_messages_messages.users, true);
        kq7Var.j4(tL_messages_messages.chats, true);
        int i = ((vh7) arrayList.get(arrayList.size() - 1)).k.date;
        int i2 = 0;
        int i3 = 0;
        while (i2 < arrayList2.size()) {
            vh7 vh7Var = (vh7) arrayList2.get(i2);
            if (vh7Var.k.date < i) {
                break;
            }
            while (i3 < arrayList.size() && ((vh7) arrayList.get(i3)).k.date > vh7Var.k.date) {
                i3++;
            }
            arrayList.add(i3, vh7Var);
            i2++;
            i3++;
        }
        qo7Var.run();
    }

    private final void b() {
        kq7 kq7Var = (kq7) this.c;
        mmc mmcVar = (mmc) this.d;
        fv6 fv6Var = (fv6) this.e;
        fv6 fv6Var2 = (fv6) this.f;
        fv6 fv6Var3 = (fv6) this.b;
        kq7Var.q4(mmcVar.users, false);
        kq7Var.j4(mmcVar.chats, false);
        kq7Var.getNotificationCenter().k(e38.Q0, fv6Var, fv6Var2, fv6Var3, Boolean.FALSE);
    }

    private final void c() {
        ((nhe) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
    }

    /* JADX WARN: Code restructure failed: missing block: B:241:0x05d3, code lost:
    
        if ("THEME_FORMAT_INVALID".equals(r0.text) != false) goto L194;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:350:0x08e5  */
    /* JADX WARN: Removed duplicated region for block: B:352:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        hf5 hf5Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        fo foVar;
        TLRPC.TL_wallPaper tL_wallPaper;
        p pVar;
        x51 d;
        int i;
        int i2;
        int i3;
        int i4;
        long j;
        byte b4 = 2;
        String str2 = null;
        final byte b5 = 0;
        r12 = 0;
        byte b6 = 0;
        final byte b7 = 1;
        switch (this.a) {
            case 0:
                o75 o75Var = (o75) this.c;
                f31 f31Var = (f31) this.d;
                df dfVar = (df) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) this.f;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                mab mabVar = o75Var.C1;
                if (mabVar != null) {
                    mabVar.run();
                }
                f31Var.c(false);
                dfVar.dismiss();
                o75Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (updates == null) {
                        x51.b0(T).g0(tL_error, false);
                        return;
                    }
                    q51 I = x51.b0(T).I(R.raw.forward, qo6.M0(2131749548, null), an.X2(qo6.a0(null, null, 2131749549, o75Var.m1, dm3.s(o75Var.n1))));
                    I.u = true;
                    I.j();
                    return;
                }
                return;
            case 1:
                b85 b85Var = (b85) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                uz0 uz0Var = b85Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    q51 Q = new x51(uz0Var, b85Var.K0).Q(R.raw.contact_check, 36, qo6.M0(2131746422, null));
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
                    at7.b0(b85Var.a).q2(userFull, false);
                }
                if (tL_error2 == null || (str = tL_error2.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    sw2.v(null, 2131743328, new x51(uz0Var, b85Var.K0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, b85Var.K0, b85Var.getContext());
                    alertDialog$Builder.a.V = qo6.M0(2131746418, null);
                    alertDialog$Builder.a.X = qo6.M0(2131746419, null);
                    w50.v(null, 2131747396, alertDialog$Builder, null);
                }
                b85Var.h2.O(true);
                return;
            case 2:
                c cVar = (c) this.c;
                re5 re5Var = (re5) this.d;
                df dfVar2 = (df) this.e;
                ae5 ae5Var = (ae5) this.f;
                String str3 = (String) this.b;
                try {
                    dfVar2.dismiss();
                    if (re5Var != null && !re5Var.e()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (hf5Var = cVar.c) != null && !hf5Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(mfe.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, re5Var, null);
                        }
                    }
                    ae5Var.a(re5Var, str3);
                    if (re5Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (re5Var != null) {
                        re5Var.close();
                    }
                }
            case 3:
                wg5 wg5Var = (wg5) this.c;
                lkd lkdVar = (lkd) this.d;
                tg5 tg5Var = (tg5) this.e;
                qhe qheVar = (qhe) this.f;
                re5 re5Var2 = (re5) this.b;
                try {
                    if (!kq7.w1(wg5Var.a).d4.edit().putString(wg5.k(tg5Var.a.id, tg5Var.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(lkdVar.data_normal, 2)).put("randomId", lkdVar.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e) {
                    str2 = wg5.h("save transfer", e);
                }
                an.h3(new ul7((Object) wg5Var, str2, (Object) qheVar, (Object) tg5Var, (Object) re5Var2, (Object) lkdVar, (byte) 14));
                return;
            case 4:
                wg5 wg5Var2 = (wg5) this.c;
                JSONObject jSONObject = (JSONObject) this.d;
                qhe qheVar2 = (qhe) this.e;
                String str4 = (String) this.f;
                tg5 tg5Var2 = (tg5) this.b;
                if (jSONObject == null) {
                    qheVar2.a(str4);
                    return;
                } else {
                    wg5Var2.E(tg5Var2.a.id, tg5Var2.b, jSONObject, qheVar2);
                    return;
                }
            case 5:
                re5 re5Var3 = (re5) this.c;
                tg5 tg5Var3 = (tg5) this.d;
                zqc zqcVar = (zqc) this.e;
                ee5 ee5Var = (ee5) this.f;
                pg5 pg5Var = (pg5) this.b;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(re5Var3, tg5Var3.a, tg5Var3.h, tg5Var3.g, new JSONObject().put("challenge", Base64.encodeToString(zqcVar.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e2) {
                    h = wg5.h("decrypt challenge", e2);
                    bArr = null;
                }
                an.h3(new xq1(bArr, ee5Var, h, pg5Var, (byte) 24));
                return;
            case 6:
                pl5 pl5Var = (pl5) this.c;
                df dfVar3 = (df) this.e;
                TLObject tLObject2 = (TLObject) this.d;
                zfd zfdVar = (zfd) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                dfVar3.dismiss();
                if (!(tLObject2 instanceof fpc)) {
                    if (tL_error3 != null) {
                        new x51(pl5Var.H, new ta3()).g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                Context context = pl5Var.getContext();
                int i6 = pl5Var.a;
                TLRPC.InputGroupCall inputGroupCall = zfdVar.call;
                String str5 = ((fpc) tLObject2).link;
                krd krdVar = pl5Var.K0;
                wg2 wg2Var = pl5Var.S2;
                gc1.u0(context, i6, inputGroupCall, str5, krdVar, false, (wg2Var == null || (groupCall = wg2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 7:
                pl5 pl5Var2 = (pl5) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                String str6 = (String) this.b;
                pl5Var2.getClass();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    kh6 kh6Var = new kh6(34, pl5Var2.a, new ta3(), T2.getContext(), T2);
                    kh6Var.p1(null, arrayList, arrayList2, arrayList3, str6);
                    kh6Var.show();
                    return;
                }
                return;
            case 8:
                um5 um5Var = (um5) this.c;
                me meVar = (me) this.d;
                WindowManager windowManager = (WindowManager) this.e;
                FrameLayout frameLayout = (FrameLayout) this.f;
                xa1 xa1Var = (xa1) this.b;
                um5Var.setVisibility(8);
                meVar.setVisibility(8);
                windowManager.removeView(um5Var);
                windowManager.removeView(meVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(xa1Var);
                return;
            case 9:
                bz5 bz5Var = (bz5) this.c;
                Drawable drawable = (Drawable) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = (ArrayList) this.f;
                String str7 = (String) this.b;
                if (drawable instanceof fo) {
                    fo foVar2 = (fo) drawable;
                    if (!foVar2.r0) {
                        int i7 = 0;
                        byte b8 = 0;
                        while (i7 < arrayList4.size()) {
                            ImageReceiver imageReceiver = (ImageReceiver) arrayList4.get(i7);
                            if (i7 == 0) {
                                foVar = foVar2;
                                b = b8;
                                b2 = b5;
                                b3 = b7;
                            } else {
                                AnimatedFileDrawableStream animatedFileDrawableStream = foVar2.w0;
                                if (animatedFileDrawableStream != null) {
                                    File file = foVar2.K;
                                    long j2 = foVar2.L;
                                    boolean z = foVar2.M;
                                    b3 = b7;
                                    TLRPC.Document document = animatedFileDrawableStream.c;
                                    oz5 oz5Var = animatedFileDrawableStream.d;
                                    b2 = b5;
                                    long j3 = foVar2.Q;
                                    b = b8;
                                    int i8 = foVar2.N;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = foVar2.w0;
                                    foVar = new fo(file, false, j2, z ? 1 : 0, document, oz5Var, document, j3, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
                                } else {
                                    b = b8;
                                    b2 = b5;
                                    b3 = b7;
                                    foVar = new fo(foVar2.K, false, foVar2.L, foVar2.M ? 1 : 0, foVar2.s0, null, null, foVar2.Q, foVar2.N, false);
                                }
                                int[] iArr = foVar.d;
                                int[] iArr2 = foVar2.d;
                                iArr[b2] = iArr2[b2];
                                iArr[b3] = iArr2[b3];
                            }
                            if (imageReceiver.g0(foVar, bz5Var.d, bz5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
                                if (foVar == foVar2) {
                                    b8 = b3;
                                    i7++;
                                    b7 = b3;
                                    b5 = b2;
                                }
                            } else if (foVar != foVar2) {
                                foVar.u();
                            }
                            b8 = b;
                            i7++;
                            b7 = b3;
                            b5 = b2;
                        }
                        if (b8 == 0) {
                            foVar2.u();
                        }
                        if (str7 == null) {
                            bz5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).g0(drawable, bz5Var.d, ((Integer) bz5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 10:
                mz5 mz5Var = (mz5) this.c;
                String str8 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.f;
                ArrayList arrayList7 = (ArrayList) this.b;
                mz5Var.a();
                lz5 lz5Var = mz5Var.c;
                if (lz5Var.b != null) {
                    StringBuilder l = w50.l(str8, "@");
                    l.append(lz5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).g0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                mz5Var.d.c.p(str9, bitmapDrawable);
                return;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                hc6 hc6Var = (hc6) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str10 = LaunchActivity.I1;
                try {
                    hc6Var.run();
                } catch (Exception e3) {
                    mk4.g(e3, true);
                }
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.G0(dl.K(launchActivity, null, qo6.M0(2131751028, null) + "\n" + tL_error4.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) tLObject3;
                if (tL_wallPaper3.pattern) {
                    String str11 = tL_wallPaper3.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper2.settings;
                    g3f g3fVar = new g3f(str11, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, an.u1(wallPaperSettings.rotation, false), r0.intensity / 100.0f, tL_wallPaper2.settings.motion);
                    g3fVar.g = tL_wallPaper3;
                    tL_wallPaper3 = g3fVar;
                }
                jud judVar = new jud(tL_wallPaper3, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper2.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                judVar.K1 = z2;
                judVar.J1 = z3;
                judVar.s1 = f;
                launchActivity.u0(judVar);
                return;
            case 12:
                LaunchActivity launchActivity2 = (LaunchActivity) this.c;
                zp3 zp3Var = (zp3) this.d;
                e eVar = (e) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str12 = (String) this.b;
                String str13 = LaunchActivity.I1;
                ArrayList arrayList8 = launchActivity2.G0;
                if (zp3Var == null) {
                    if (eVar instanceof rx1) {
                        ((rx1) eVar).wa(user.id, str12, true);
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
                launchActivity2.u0(zp3Var);
                return;
            case 13:
                LaunchActivity launchActivity3 = (LaunchActivity) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                jad jadVar = (jad) this.e;
                String str14 = (String) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                e T3 = LaunchActivity.T();
                if (tLObject4 == null) {
                    if (tL_error5 != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error5.text)) {
                            o68.a().I(R.raw.error, qo6.M0(2131753083, null), qo6.M0(2131753084, null)).j();
                            return;
                        } else {
                            o68.a().g0(tL_error5, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    o68.b(false, launchActivity3.S, jadVar, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    o68.b(false, launchActivity3.S, jadVar, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
                    return;
                } else {
                    if (tLObject4 instanceof TLRPC.TL_urlAuthResultDefault) {
                        dl.n0(T3, str14, false, true);
                        return;
                    }
                    return;
                }
            case 14:
                LaunchActivity launchActivity4 = (LaunchActivity) this.c;
                TLObject tLObject5 = (TLObject) this.d;
                df dfVar4 = (df) this.e;
                hc6 hc6Var2 = (hc6) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                String str15 = LaunchActivity.I1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        nrd Q0 = ord.Q0(ord.p0(themeSettings));
                        if (Q0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) wallPaper;
                                hk4.I(launchActivity4.S);
                                if (!hk4.M(tL_wallPaper4.document, null, true, true).exists()) {
                                    launchActivity4.Y0 = dfVar4;
                                    launchActivity4.X0 = true;
                                    launchActivity4.V0 = Q0;
                                    launchActivity4.W0 = tL_theme;
                                    launchActivity4.U0 = tL_wallPaper4;
                                    launchActivity4.T0 = hk4.t(null, tL_wallPaper4.document);
                                    hk4.I(launchActivity4.S).a0(tL_wallPaper4.document, tL_wallPaper4, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper4;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                hc6Var2.run();
                            } catch (Exception e4) {
                                mk4.g(e4, true);
                            }
                            launchActivity4.s0(tL_theme, tL_wallPaper, Q0);
                        } else {
                            b6 = 1;
                        }
                    } else {
                        TLRPC.Document document2 = tL_theme.document;
                        if (document2 != null) {
                            launchActivity4.X0 = false;
                            launchActivity4.W0 = tL_theme;
                            launchActivity4.S0 = hk4.t(null, document2);
                            launchActivity4.Y0 = dfVar4;
                            hk4.I(launchActivity4.S).a0(launchActivity4.W0.document, tL_theme, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b6;
                } else if (tL_error6 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        hc6Var2.run();
                    } catch (Exception e5) {
                        mk4.g(e5, true);
                    }
                    if (b4 == 1) {
                        launchActivity4.G0(dl.K(launchActivity4, qo6.M0(2131743639, null), qo6.M0(2131743622, null)));
                        return;
                    } else {
                        launchActivity4.G0(dl.K(launchActivity4, qo6.M0(2131743639, null), qo6.M0(2131743623, null)));
                        return;
                    }
                }
                return;
            case 15:
                ej6 ej6Var = (ej6) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.e;
                String str16 = (String) this.f;
                int i12 = ej6Var.b;
                LaunchActivity launchActivity5 = ej6Var.a;
                if (tL_error7 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error7.text)) {
                        d = ej6.d();
                        i = 2131746960;
                    } else {
                        d = ej6.d();
                        i = 2131746961;
                    }
                    ayb.v(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        wma wmaVar = launchActivity5.b1;
                        launchActivity5.b1 = null;
                        sgb.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new aj6(ej6Var, b4), new hd6(wmaVar, b7));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        kq7.w1(i12).q4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.T());
                    } else {
                        pVar = tLObject6 instanceof doc ? new p((doc) tLObject6) : null;
                    }
                    if (pVar != null) {
                        wma wmaVar2 = launchActivity5.b1;
                        if (wmaVar2 != null) {
                            launchActivity5.b1 = null;
                            pVar.d1 = new id6(wmaVar2, b7);
                        }
                        ej6Var.v(pVar, false);
                    }
                }
                ej6Var.c();
                return;
            case 16:
                ((xu6) this.c).L1((TLRPC.TL_error) this.b, (String) this.d, (String) this.e, (String) this.f);
                return;
            case 17:
                js6 js6Var = (js6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                Bundle bundle = (Bundle) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                twc twcVar = (twc) this.f;
                xu6 xu6Var = js6Var.d0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    xu6Var.F1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error8 == null || tL_error8.text == null) {
                        return;
                    }
                    i2 = ((e) xu6Var).currentAccount;
                    dl.c0(i2, tL_error8, xu6Var, twcVar, new Object[0]);
                    return;
                }
            case 18:
                mt6 mt6Var = (mt6) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                Bundle bundle2 = (Bundle) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.b;
                nvc nvcVar = (nvc) this.f;
                xu6 xu6Var2 = mt6Var.I;
                if ((tLObject8 instanceof chc) && xu6Var2.J == 3) {
                    xu6Var2.finishFragment();
                    xu6Var2.j0.run();
                    return;
                }
                if (tLObject8 instanceof dhc) {
                    dhc dhcVar = (dhc) tLObject8;
                    bundle2.putString("email", dhcVar.email);
                    xu6Var2.F1(bundle2, dhcVar.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131751123, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            xu6Var2.P1(qo6.M0(2131745632, null), qo6.M0(2131751120, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i3 = ((e) xu6Var2).currentAccount;
                                dl.c0(i3, tL_error9, xu6Var2, nvcVar, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                mt6 mt6Var2 = (mt6) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                Bundle bundle3 = (Bundle) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.b;
                duc ducVar = (duc) this.f;
                xu6 xu6Var3 = mt6Var2.I;
                xu6Var3.O1(false, true);
                mt6Var2.r = false;
                if (tLObject9 instanceof rhc) {
                    rhc rhcVar = (rhc) tLObject9;
                    bundle3.putString("emailPattern", rhcVar.email_pattern);
                    bundle3.putInt("length", rhcVar.length);
                    xu6Var3.a2(13, true, bundle3, false);
                    return;
                }
                String str17 = tL_error10.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        mt6Var2.n();
                        return;
                    }
                    if (tL_error10.text.contains("EMAIL_NOT_ALLOWED")) {
                        xu6Var3.P1(qo6.M0(2131745632, null), qo6.M0(2131751123, null));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_PASSWORD_FLOOD")) {
                        xu6Var3.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, "FloodWait"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_NUMBER_FLOOD")) {
                        xu6Var3.P1(qo6.M0(2131745632, null), qo6.M0(2131746851, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                        xu6Var3.P1(qo6.M0(2131745632, null), qo6.M0(2131748825, "InvalidCode"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                        xu6Var3.a2(0, true, null, true);
                        xu6Var3.P1(qo6.M0(2131745632, null), qo6.M0(2131751944, "CodeExpired"));
                        return;
                    } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                        xu6Var3.P1(qo6.M0(2131745632, null), qo6.M0(2131750605, "FloodWait"));
                        return;
                    } else {
                        if (tL_error10.code != -1000) {
                            i4 = ((e) xu6Var3).currentAccount;
                            dl.c0(i4, tL_error10, xu6Var3, ducVar, mt6Var2.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                ((cu6) this.c).w((String) this.d, (TL_account.inputSimInfo) this.e, (TL_account.inputSimStatus) this.f, (String) this.b, false);
                return;
            case 21:
                final hu6 hu6Var = (hu6) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.e;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.f;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.b;
                xu6 xu6Var4 = hu6Var.w;
                hu6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    xu6Var4.getMessagesController().q4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, xu6Var4, true);
                    pVar2.Z0 = true;
                    pVar2.g1 = new qhe() { // from class: eu6
                        @Override // qhe
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final hu6 hu6Var2 = hu6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    an.h3(new Runnable() { // from class: fu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            hu6 hu6Var3 = hu6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!hu6Var3.f) {
                                                        hu6Var3.f = true;
                                                        hu6Var3.h = str18;
                                                        hu6Var3.n = str19;
                                                        hu6Var3.r = j4;
                                                        hu6Var3.b.setLoading(true);
                                                        hu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!hu6Var3.f) {
                                                        hu6Var3.f = true;
                                                        hu6Var3.h = str20;
                                                        hu6Var3.n = str21;
                                                        hu6Var3.r = j5;
                                                        hu6Var3.b.setLoading(true);
                                                        hu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    an.h3(new Runnable() { // from class: fu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            hu6 hu6Var3 = hu6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!hu6Var3.f) {
                                                        hu6Var3.f = true;
                                                        hu6Var3.h = str18;
                                                        hu6Var3.n = str19;
                                                        hu6Var3.r = j4;
                                                        hu6Var3.b.setLoading(true);
                                                        hu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!hu6Var3.f) {
                                                        hu6Var3.f = true;
                                                        hu6Var3.h = str20;
                                                        hu6Var3.n = str21;
                                                        hu6Var3.r = j5;
                                                        hu6Var3.b.setLoading(true);
                                                        hu6Var3.o();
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
                    pVar2.h1 = new qhe() { // from class: eu6
                        @Override // qhe
                        public final void a(Object obj) {
                            byte b9 = b7;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final hu6 hu6Var2 = hu6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    an.h3(new Runnable() { // from class: fu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            hu6 hu6Var3 = hu6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!hu6Var3.f) {
                                                        hu6Var3.f = true;
                                                        hu6Var3.h = str18;
                                                        hu6Var3.n = str19;
                                                        hu6Var3.r = j4;
                                                        hu6Var3.b.setLoading(true);
                                                        hu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!hu6Var3.f) {
                                                        hu6Var3.f = true;
                                                        hu6Var3.h = str20;
                                                        hu6Var3.n = str21;
                                                        hu6Var3.r = j5;
                                                        hu6Var3.b.setLoading(true);
                                                        hu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    an.h3(new Runnable() { // from class: fu6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            hu6 hu6Var3 = hu6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!hu6Var3.f) {
                                                        hu6Var3.f = true;
                                                        hu6Var3.h = str18;
                                                        hu6Var3.n = str19;
                                                        hu6Var3.r = j4;
                                                        hu6Var3.b.setLoading(true);
                                                        hu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!hu6Var3.f) {
                                                        hu6Var3.f = true;
                                                        hu6Var3.h = str20;
                                                        hu6Var3.n = str21;
                                                        hu6Var3.r = j5;
                                                        hu6Var3.b.setLoading(true);
                                                        hu6Var3.o();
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
                    pVar2.i1 = new v42(hu6Var, (byte) 5);
                    xu6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error11 == null) {
                    new x51(xu6Var4.d0, null).H(R.raw.error, qo6.M0(2131743328, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error11.text)) {
                        an.h3(new du6(hu6Var, b4));
                        return;
                    }
                    String str18 = tL_error11.text;
                    hu6Var.e = str18;
                    new x51(xu6Var4.d0, null).H(R.raw.error, qo6.a0(null, null, 2131743327, str18));
                    return;
                }
            case 22:
                gk7 gk7Var = (gk7) this.c;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.b;
                on1 on1Var = (on1) this.d;
                String str19 = (String) this.e;
                rhd rhdVar = (rhd) this.f;
                gk7Var.H = true;
                if (tL_error12 != null || on1Var == null) {
                    gk7Var.u0();
                    return;
                }
                gk7Var.w.p(str19, on1Var);
                rkb rkbVar = gk7Var.r;
                rkbVar.e = on1Var;
                rkbVar.c = rhdVar.x;
                gk7Var.u0();
                return;
            case 23:
                kq7 kq7Var = (kq7) this.c;
                eqc eqcVar = (eqc) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                fv6 fv6Var = (fv6) this.f;
                fv6 fv6Var2 = (fv6) this.b;
                kq7Var.getMessagesStorage().r1(eqcVar.users, eqcVar.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        scc sccVar = (scc) arrayList9.get(i13);
                        long[] g2 = kq7Var.getMessagesStorage().g2(sccVar.random_id, 0L, null, sccVar.id, 0, -1, 0);
                        if (g2 != null) {
                            sparseArray.put(sccVar.id, g2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        an.h3(new cm7(kq7Var, sparseArray, b5));
                    }
                }
                Utilities.d.b(new dm7(kq7Var, eqcVar, fv6Var, fv6Var2, (byte) 0));
                return;
            case 24:
                kq7 kq7Var2 = (kq7) this.c;
                String str20 = (String) this.d;
                String str21 = (String) this.e;
                mrd mrdVar = (mrd) this.f;
                nrd nrdVar = (nrd) this.b;
                HashMap hashMap = kq7Var2.N2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, mrdVar != null ? mrdVar : nrdVar);
                if (mrdVar == null) {
                    nrdVar.M = str21;
                    nrdVar.L = str20;
                } else {
                    mrdVar.v = str21;
                    mrdVar.u = str20;
                }
                kq7Var2.getFileLoader().k0(false, 67108864, str21, true);
                kq7Var2.getFileLoader().k0(false, 16777216, str20, true);
                return;
            case 25:
                kq7 kq7Var3 = (kq7) this.c;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.b;
                Object obj = (TLObject) this.d;
                Long l2 = (Long) this.e;
                z54 z54Var = (z54) this.f;
                if (tL_error13 == null) {
                    pic picVar = (pic) obj;
                    kq7Var3.q4(picVar.users, false);
                    kq7Var3.j4(picVar.chats, false);
                    kq7Var3.getMessagesStorage().r1(picVar.users, picVar.chats, true, true);
                    at7 messagesStorage = kq7Var3.getMessagesStorage();
                    messagesStorage.a.b(new hs7(messagesStorage, l2.longValue(), (ArrayList) picVar.participants, (byte) 6));
                    kq7Var3.t1.add(l2);
                }
                kq7Var3.s1.remove(l2);
                if (z54Var != null) {
                    z54Var.a(obj instanceof pic ? (pic) obj : null);
                    return;
                }
                return;
            case 26:
                a();
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                at7 at7Var = (at7) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                ArrayList arrayList12 = (ArrayList) this.f;
                fv6 fv6Var3 = (fv6) this.b;
                at7Var.getMessagesController().q4(arrayList10, true);
                at7Var.getMessagesController().j4(arrayList11, true);
                at7Var.getMessagesController().n4(arrayList12);
                for (int i14 = 0; i14 < fv6Var3.m(); i14++) {
                    long j4 = fv6Var3.j(i14);
                    ws7 ws7Var = (ws7) fv6Var3.n(i14);
                    if (at7Var.getMessagesController().z2(j4) || at7Var.v0(8, j4) || at7Var.getMessagesController().G2(j4)) {
                        kq7 messagesController = at7Var.getMessagesController();
                        at7 messagesStorage2 = messagesController.getMessagesStorage();
                        j = j4;
                        messagesStorage2.a.b(new zi2((Object) messagesStorage2, j, (Object) new nn7(messagesController, j4), (byte) 5));
                    } else {
                        j = j4;
                    }
                    kq7 messagesController2 = at7Var.getMessagesController();
                    int i15 = ws7Var.a;
                    messagesController2.w3(j, i15, i15, ws7Var.b, false, 0L, ws7Var.c, true, 0);
                }
                return;
        }
    }

    public /* synthetic */ j75(h6b h6bVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = h6bVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public /* synthetic */ j75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }

    public /* synthetic */ j75(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
