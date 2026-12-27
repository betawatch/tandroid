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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i75 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ i75(nl5 nl5Var, df dfVar, TLObject tLObject, ped pedVar, TLRPC.TL_error tL_error) {
        this.a = (byte) 6;
        this.c = nl5Var;
        this.e = dfVar;
        this.d = tLObject;
        this.f = pedVar;
        this.b = tL_error;
    }

    private final void a() {
        wp7 wp7Var = (wp7) this.c;
        TLRPC.TL_messages_messages tL_messages_messages = (TLRPC.TL_messages_messages) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ArrayList arrayList2 = (ArrayList) this.f;
        co7 co7Var = (co7) this.b;
        wp7Var.q4(tL_messages_messages.users, true);
        wp7Var.j4(tL_messages_messages.chats, true);
        int i = ((hh7) arrayList.get(arrayList.size() - 1)).k.date;
        int i2 = 0;
        int i3 = 0;
        while (i2 < arrayList2.size()) {
            hh7 hh7Var = (hh7) arrayList2.get(i2);
            if (hh7Var.k.date < i) {
                break;
            }
            while (i3 < arrayList.size() && ((hh7) arrayList.get(i3)).k.date > hh7Var.k.date) {
                i3++;
            }
            arrayList.add(i3, hh7Var);
            i2++;
            i3++;
        }
        co7Var.run();
    }

    private final void b() {
        wp7 wp7Var = (wp7) this.c;
        elc elcVar = (elc) this.d;
        dv6 dv6Var = (dv6) this.e;
        dv6 dv6Var2 = (dv6) this.f;
        dv6 dv6Var3 = (dv6) this.b;
        wp7Var.q4(elcVar.users, false);
        wp7Var.j4(elcVar.chats, false);
        wp7Var.getNotificationCenter().k(q28.Q0, dv6Var, dv6Var2, dv6Var3, Boolean.FALSE);
    }

    private final void c() {
        ((bge) this.c).a((ArrayList) this.d, (ArrayList) this.e, (ArrayList) this.f, (ArrayList) this.b);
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
        ff5 ff5Var;
        String h;
        byte[] bArr;
        TLRPC.GroupCall groupCall;
        byte b;
        byte b2;
        byte b3;
        fo foVar;
        TLRPC.TL_wallPaper tL_wallPaper;
        p pVar;
        w51 d;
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
                n75 n75Var = (n75) this.c;
                e31 e31Var = (e31) this.d;
                df dfVar = (df) this.e;
                TLRPC.Updates updates = (TLRPC.Updates) this.f;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.b;
                n9b n9bVar = n75Var.C1;
                if (n9bVar != null) {
                    n9bVar.run();
                }
                e31Var.c(false);
                dfVar.dismiss();
                n75Var.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    if (updates == null) {
                        w51.b0(T).g0(tL_error, false);
                        return;
                    }
                    p51 I = w51.b0(T).I(R.raw.forward, oo6.M0(2131749548, null), an.X2(oo6.a0(null, null, 2131749549, n75Var.m1, cm3.s(n75Var.n1))));
                    I.u = true;
                    I.j();
                    return;
                }
                return;
            case 1:
                a85 a85Var = (a85) this.c;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.e;
                TL_account.TL_birthday tL_birthday = (TL_account.TL_birthday) this.f;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.b;
                uz0 uz0Var = a85Var.c;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    p51 Q = new w51(uz0Var, a85Var.K0).Q(R.raw.contact_check, 36, oo6.M0(2131746422, null));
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
                    ms7.b0(a85Var.a).q2(userFull, false);
                }
                if (tL_error2 == null || (str = tL_error2.text) == null || !str.startsWith("FLOOD_WAIT_")) {
                    rw2.v(null, 2131743328, new w51(uz0Var, a85Var.K0), R.raw.error, 36);
                } else {
                    AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, a85Var.K0, a85Var.getContext());
                    alertDialog$Builder.a.V = oo6.M0(2131746418, null);
                    alertDialog$Builder.a.X = oo6.M0(2131746419, null);
                    w50.v(null, 2131747396, alertDialog$Builder, null);
                }
                a85Var.h2.O(true);
                return;
            case 2:
                c cVar = (c) this.c;
                qe5 qe5Var = (qe5) this.d;
                df dfVar2 = (df) this.e;
                zd5 zd5Var = (zd5) this.f;
                String str3 = (String) this.b;
                try {
                    dfVar2.dismiss();
                    if (qe5Var != null && !qe5Var.e()) {
                        TL_wallet.WalletState walletState = cVar.e;
                        if ((walletState instanceof TL_wallet.TL_walletState) && (ff5Var = cVar.c) != null && !ff5Var.f(((TL_wallet.TL_walletState) walletState).public_key)) {
                            cVar.c.q(aee.h(cVar.a).e(), ((TL_wallet.TL_walletState) cVar.e).public_key, qe5Var, null);
                        }
                    }
                    zd5Var.a(qe5Var, str3);
                    if (qe5Var != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (qe5Var != null) {
                        qe5Var.close();
                    }
                }
            case 3:
                ug5 ug5Var = (ug5) this.c;
                bjd bjdVar = (bjd) this.d;
                rg5 rg5Var = (rg5) this.e;
                ege egeVar = (ege) this.f;
                qe5 qe5Var2 = (qe5) this.b;
                try {
                    if (!wp7.w1(ug5Var.a).d4.edit().putString(ug5.k(rg5Var.a.id, rg5Var.b).concat(".transfer"), new JSONObject().put("boc", Base64.encodeToString(bjdVar.data_normal, 2)).put("randomId", bjdVar.random_id).toString()).commit()) {
                        throw new IllegalStateException("Could not save signed transfer");
                    }
                } catch (Exception e) {
                    str2 = ug5.h("save transfer", e);
                }
                an.h3(new fl7((Object) ug5Var, str2, (Object) egeVar, (Object) rg5Var, (Object) qe5Var2, (Object) bjdVar, (byte) 14));
                return;
            case 4:
                ug5 ug5Var2 = (ug5) this.c;
                JSONObject jSONObject = (JSONObject) this.d;
                ege egeVar2 = (ege) this.e;
                String str4 = (String) this.f;
                rg5 rg5Var2 = (rg5) this.b;
                if (jSONObject == null) {
                    egeVar2.a(str4);
                    return;
                } else {
                    ug5Var2.E(rg5Var2.a.id, rg5Var2.b, jSONObject, egeVar2);
                    return;
                }
            case 5:
                qe5 qe5Var3 = (qe5) this.c;
                rg5 rg5Var3 = (rg5) this.d;
                rpc rpcVar = (rpc) this.e;
                de5 de5Var = (de5) this.f;
                ng5 ng5Var = (ng5) this.b;
                try {
                    bArr = Base64.decode(WalletEngine2.tonConnectCrypto(qe5Var3, rg5Var3.a, rg5Var3.h, rg5Var3.g, new JSONObject().put("challenge", Base64.encodeToString(rpcVar.challenge, 2))).getString("challengeAnswer"), 2);
                    h = null;
                } catch (Exception e2) {
                    h = ug5.h("decrypt challenge", e2);
                    bArr = null;
                }
                an.h3(new wq1(bArr, de5Var, h, ng5Var, (byte) 24));
                return;
            case 6:
                nl5 nl5Var = (nl5) this.c;
                df dfVar3 = (df) this.e;
                TLObject tLObject2 = (TLObject) this.d;
                ped pedVar = (ped) this.f;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.b;
                dfVar3.dismiss();
                if (!(tLObject2 instanceof xnc)) {
                    if (tL_error3 != null) {
                        new w51(nl5Var.H, new sa3()).g0(tL_error3, false);
                        return;
                    }
                    return;
                }
                Context context = nl5Var.getContext();
                int i6 = nl5Var.a;
                TLRPC.InputGroupCall inputGroupCall = pedVar.call;
                String str5 = ((xnc) tLObject2).link;
                bqd bqdVar = nl5Var.K0;
                vg2 vg2Var = nl5Var.S2;
                fc1.u0(context, i6, inputGroupCall, str5, bqdVar, false, (vg2Var == null || (groupCall = vg2Var.b) == null || !groupCall.creator) ? false : true);
                return;
            case 7:
                nl5 nl5Var2 = (nl5) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                ArrayList arrayList2 = (ArrayList) this.e;
                ArrayList arrayList3 = (ArrayList) this.f;
                String str6 = (String) this.b;
                nl5Var2.getClass();
                e T2 = LaunchActivity.T();
                if (T2 != null) {
                    ih6 ih6Var = new ih6(34, nl5Var2.a, new sa3(), T2.getContext(), T2);
                    ih6Var.p1(null, arrayList, arrayList2, arrayList3, str6);
                    ih6Var.show();
                    return;
                }
                return;
            case 8:
                sm5 sm5Var = (sm5) this.c;
                me meVar = (me) this.d;
                WindowManager windowManager = (WindowManager) this.e;
                FrameLayout frameLayout = (FrameLayout) this.f;
                wa1 wa1Var = (wa1) this.b;
                sm5Var.setVisibility(8);
                meVar.setVisibility(8);
                windowManager.removeView(sm5Var);
                windowManager.removeView(meVar);
                windowManager.removeView(frameLayout);
                windowManager.removeView(wa1Var);
                return;
            case 9:
                zy5 zy5Var = (zy5) this.c;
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
                                    mz5 mz5Var = animatedFileDrawableStream.d;
                                    b2 = b5;
                                    long j3 = foVar2.Q;
                                    b = b8;
                                    int i8 = foVar2.N;
                                    AnimatedFileDrawableStream animatedFileDrawableStream2 = foVar2.w0;
                                    foVar = new fo(file, false, j2, z ? 1 : 0, document, mz5Var, document, j3, i8, (animatedFileDrawableStream2 == null || !animatedFileDrawableStream2.w) ? b2 : b3);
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
                            if (imageReceiver.g0(foVar, zy5Var.d, zy5Var.m, false, ((Integer) arrayList5.get(i7)).intValue())) {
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
                            zy5Var.A.l(str7);
                            return;
                        }
                        return;
                    }
                }
                for (int i9 = 0; i9 < arrayList4.size(); i9++) {
                    ((ImageReceiver) arrayList4.get(i9)).g0(drawable, zy5Var.d, ((Integer) zy5Var.z.get(i9)).intValue(), false, ((Integer) arrayList5.get(i9)).intValue());
                }
                if (str7 == null) {
                }
                break;
            case 10:
                kz5 kz5Var = (kz5) this.c;
                String str8 = (String) this.d;
                ArrayList arrayList6 = (ArrayList) this.e;
                BitmapDrawable bitmapDrawable = (BitmapDrawable) this.f;
                ArrayList arrayList7 = (ArrayList) this.b;
                kz5Var.a();
                jz5 jz5Var = kz5Var.c;
                if (jz5Var.b != null) {
                    StringBuilder l = w50.l(str8, "@");
                    l.append(jz5Var.b);
                    str8 = l.toString();
                }
                String str9 = str8;
                for (int i10 = 0; i10 < arrayList6.size(); i10++) {
                    ((ImageReceiver) arrayList6.get(i10)).g0(bitmapDrawable, str9, 0, false, ((Integer) arrayList7.get(i10)).intValue());
                }
                if (str9.contains("nocache")) {
                    return;
                }
                kz5Var.d.c.p(str9, bitmapDrawable);
                return;
            case 11:
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                fc6 fc6Var = (fc6) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                TLRPC.TL_wallPaper tL_wallPaper2 = (TLRPC.TL_wallPaper) this.f;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) this.b;
                String str10 = LaunchActivity.I1;
                try {
                    fc6Var.run();
                } catch (Exception e3) {
                    lk4.g(e3, true);
                }
                if (!(tLObject3 instanceof TLRPC.TL_wallPaper)) {
                    launchActivity.G0(dl.K(launchActivity, null, oo6.M0(2131751028, null) + "\n" + tL_error4.text));
                    return;
                }
                TLRPC.TL_wallPaper tL_wallPaper3 = (TLRPC.TL_wallPaper) tLObject3;
                if (tL_wallPaper3.pattern) {
                    String str11 = tL_wallPaper3.slug;
                    TLRPC.WallPaperSettings wallPaperSettings = tL_wallPaper2.settings;
                    r1f r1fVar = new r1f(str11, wallPaperSettings.background_color, wallPaperSettings.second_background_color, wallPaperSettings.third_background_color, wallPaperSettings.fourth_background_color, an.u1(wallPaperSettings.rotation, false), r0.intensity / 100.0f, tL_wallPaper2.settings.motion);
                    r1fVar.g = tL_wallPaper3;
                    tL_wallPaper3 = r1fVar;
                }
                atd atdVar = new atd(tL_wallPaper3, null, true);
                TLRPC.WallPaperSettings wallPaperSettings2 = tL_wallPaper2.settings;
                boolean z2 = wallPaperSettings2.blur;
                boolean z3 = wallPaperSettings2.motion;
                float f = wallPaperSettings2.intensity;
                atdVar.K1 = z2;
                atdVar.J1 = z3;
                atdVar.s1 = f;
                launchActivity.u0(atdVar);
                return;
            case 12:
                LaunchActivity launchActivity2 = (LaunchActivity) this.c;
                yp3 yp3Var = (yp3) this.d;
                e eVar = (e) this.e;
                TLRPC.User user = (TLRPC.User) this.f;
                String str12 = (String) this.b;
                String str13 = LaunchActivity.I1;
                ArrayList arrayList8 = launchActivity2.G0;
                if (yp3Var == null) {
                    if (eVar instanceof qx1) {
                        ((qx1) eVar).wa(user.id, str12, true);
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
                launchActivity2.u0(yp3Var);
                return;
            case 13:
                LaunchActivity launchActivity3 = (LaunchActivity) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                z8d z8dVar = (z8d) this.e;
                String str14 = (String) this.f;
                TLRPC.TL_error tL_error5 = (TLRPC.TL_error) this.b;
                e T3 = LaunchActivity.T();
                if (tLObject4 == null) {
                    if (tL_error5 != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error5.text)) {
                            a68.a().I(R.raw.error, oo6.M0(2131753083, null), oo6.M0(2131753084, null)).j();
                            return;
                        } else {
                            a68.a().g0(tL_error5, false);
                            return;
                        }
                    }
                    return;
                }
                if (tLObject4 instanceof TLRPC.TL_urlAuthResultRequest) {
                    a68.b(false, launchActivity3.S, z8dVar, (TLRPC.TL_urlAuthResultRequest) tLObject4, null, null, null, false, null);
                    return;
                } else if (tLObject4 instanceof TLRPC.TL_urlAuthResultAccepted) {
                    a68.b(false, launchActivity3.S, z8dVar, (TLRPC.TL_urlAuthResultAccepted) tLObject4, null, null, null, false, null);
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
                fc6 fc6Var2 = (fc6) this.f;
                TLRPC.TL_error tL_error6 = (TLRPC.TL_error) this.b;
                String str15 = LaunchActivity.I1;
                if (tLObject5 instanceof TLRPC.TL_theme) {
                    TLRPC.TL_theme tL_theme = (TLRPC.TL_theme) tLObject5;
                    TLRPC.ThemeSettings themeSettings = tL_theme.settings.size() > 0 ? tL_theme.settings.get(0) : null;
                    if (themeSettings != null) {
                        eqd Q0 = fqd.Q0(fqd.p0(themeSettings));
                        if (Q0 != null) {
                            TLRPC.WallPaper wallPaper = themeSettings.wallpaper;
                            if (wallPaper instanceof TLRPC.TL_wallPaper) {
                                TLRPC.TL_wallPaper tL_wallPaper4 = (TLRPC.TL_wallPaper) wallPaper;
                                gk4.I(launchActivity4.S);
                                if (!gk4.M(tL_wallPaper4.document, null, true, true).exists()) {
                                    launchActivity4.Y0 = dfVar4;
                                    launchActivity4.X0 = true;
                                    launchActivity4.V0 = Q0;
                                    launchActivity4.W0 = tL_theme;
                                    launchActivity4.U0 = tL_wallPaper4;
                                    launchActivity4.T0 = gk4.t(null, tL_wallPaper4.document);
                                    gk4.I(launchActivity4.S).a0(tL_wallPaper4.document, tL_wallPaper4, 1, 1);
                                    return;
                                }
                                tL_wallPaper = tL_wallPaper4;
                            } else {
                                tL_wallPaper = null;
                            }
                            try {
                                fc6Var2.run();
                            } catch (Exception e4) {
                                lk4.g(e4, true);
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
                            launchActivity4.S0 = gk4.t(null, document2);
                            launchActivity4.Y0 = dfVar4;
                            gk4.I(launchActivity4.S).a0(launchActivity4.W0.document, tL_theme, 1, 1);
                        }
                        b4 = 1;
                    }
                    b4 = b6;
                } else if (tL_error6 != null) {
                    break;
                }
                if (b4 != 0) {
                    try {
                        fc6Var2.run();
                    } catch (Exception e5) {
                        lk4.g(e5, true);
                    }
                    if (b4 == 1) {
                        launchActivity4.G0(dl.K(launchActivity4, oo6.M0(2131743639, null), oo6.M0(2131743622, null)));
                        return;
                    } else {
                        launchActivity4.G0(dl.K(launchActivity4, oo6.M0(2131743639, null), oo6.M0(2131743623, null)));
                        return;
                    }
                }
                return;
            case 15:
                cj6 cj6Var = (cj6) this.c;
                TLRPC.TL_error tL_error7 = (TLRPC.TL_error) this.b;
                TLObject tLObject6 = (TLObject) this.d;
                TLRPC.TL_inputInvoiceSlug tL_inputInvoiceSlug = (TLRPC.TL_inputInvoiceSlug) this.e;
                String str16 = (String) this.f;
                int i12 = cj6Var.b;
                LaunchActivity launchActivity5 = cj6Var.a;
                if (tL_error7 != null) {
                    if ("SUBSCRIPTION_ALREADY_ACTIVE".equalsIgnoreCase(tL_error7.text)) {
                        d = cj6.d();
                        i = 2131746960;
                    } else {
                        d = cj6.d();
                        i = 2131746961;
                    }
                    uwb.v(null, i, d, null);
                } else if (!launchActivity5.isFinishing()) {
                    if (tLObject6 instanceof TLRPC.TL_payments_paymentFormStars) {
                        wla wlaVar = launchActivity5.b1;
                        launchActivity5.b1 = null;
                        tfb.v(i12, false).X(null, tL_inputInvoiceSlug, (TLRPC.TL_payments_paymentFormStars) tLObject6, new yi6(cj6Var, b4), new fd6(wlaVar, b7));
                        return;
                    }
                    if (tLObject6 instanceof TLRPC.PaymentForm) {
                        TLRPC.PaymentForm paymentForm = (TLRPC.PaymentForm) tLObject6;
                        wp7.w1(i12).q4(paymentForm.users, false);
                        pVar = new p(paymentForm, null, str16, LaunchActivity.T());
                    } else {
                        pVar = tLObject6 instanceof vmc ? new p((vmc) tLObject6) : null;
                    }
                    if (pVar != null) {
                        wla wlaVar2 = launchActivity5.b1;
                        if (wlaVar2 != null) {
                            launchActivity5.b1 = null;
                            pVar.d1 = new gd6(wlaVar2, b7);
                        }
                        cj6Var.v(pVar, false);
                    }
                }
                cj6Var.c();
                return;
            case 16:
                ((vu6) this.c).L1((TLRPC.TL_error) this.b, (String) this.d, (String) this.e, (String) this.f);
                return;
            case 17:
                hs6 hs6Var = (hs6) this.c;
                TLObject tLObject7 = (TLObject) this.d;
                Bundle bundle = (Bundle) this.e;
                TLRPC.TL_error tL_error8 = (TLRPC.TL_error) this.b;
                lvc lvcVar = (lvc) this.f;
                vu6 vu6Var = hs6Var.d0;
                if (tLObject7 instanceof TLRPC.TL_auth_sentCode) {
                    vu6Var.F1(bundle, (TLRPC.TL_auth_sentCode) tLObject7, true);
                    return;
                } else {
                    if (tL_error8 == null || tL_error8.text == null) {
                        return;
                    }
                    i2 = ((e) vu6Var).currentAccount;
                    dl.c0(i2, tL_error8, vu6Var, lvcVar, new Object[0]);
                    return;
                }
            case 18:
                kt6 kt6Var = (kt6) this.c;
                TLObject tLObject8 = (TLObject) this.d;
                Bundle bundle2 = (Bundle) this.e;
                TLRPC.TL_error tL_error9 = (TLRPC.TL_error) this.b;
                fuc fucVar = (fuc) this.f;
                vu6 vu6Var2 = kt6Var.I;
                if ((tLObject8 instanceof ufc) && vu6Var2.J == 3) {
                    vu6Var2.finishFragment();
                    vu6Var2.j0.run();
                    return;
                }
                if (tLObject8 instanceof vfc) {
                    vfc vfcVar = (vfc) tLObject8;
                    bundle2.putString("email", vfcVar.email);
                    vu6Var2.F1(bundle2, vfcVar.sent_code, true);
                    return;
                } else {
                    if (tL_error9 != null) {
                        if (tL_error9.text.contains("EMAIL_NOT_ALLOWED")) {
                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131751123, null));
                            return;
                        }
                        if (tL_error9.text.contains("EMAIL_TOKEN_INVALID")) {
                            vu6Var2.P1(oo6.M0(2131745632, null), oo6.M0(2131751120, null));
                            return;
                        } else {
                            if (tL_error9.code != -1000) {
                                i3 = ((e) vu6Var2).currentAccount;
                                dl.c0(i3, tL_error9, vu6Var2, fucVar, new Object[0]);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
            case 19:
                kt6 kt6Var2 = (kt6) this.c;
                TLObject tLObject9 = (TLObject) this.d;
                Bundle bundle3 = (Bundle) this.e;
                TLRPC.TL_error tL_error10 = (TLRPC.TL_error) this.b;
                vsc vscVar = (vsc) this.f;
                vu6 vu6Var3 = kt6Var2.I;
                vu6Var3.O1(false, true);
                kt6Var2.r = false;
                if (tLObject9 instanceof jgc) {
                    jgc jgcVar = (jgc) tLObject9;
                    bundle3.putString("emailPattern", jgcVar.email_pattern);
                    bundle3.putInt("length", jgcVar.length);
                    vu6Var3.a2(13, true, bundle3, false);
                    return;
                }
                String str17 = tL_error10.text;
                if (str17 != null) {
                    if (str17.contains("EMAIL_INVALID")) {
                        kt6Var2.n();
                        return;
                    }
                    if (tL_error10.text.contains("EMAIL_NOT_ALLOWED")) {
                        vu6Var3.P1(oo6.M0(2131745632, null), oo6.M0(2131751123, null));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_PASSWORD_FLOOD")) {
                        vu6Var3.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, "FloodWait"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_NUMBER_FLOOD")) {
                        vu6Var3.P1(oo6.M0(2131745632, null), oo6.M0(2131746851, "PhoneNumberFlood"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EMPTY") || tL_error10.text.contains("PHONE_CODE_INVALID")) {
                        vu6Var3.P1(oo6.M0(2131745632, null), oo6.M0(2131748825, "InvalidCode"));
                        return;
                    }
                    if (tL_error10.text.contains("PHONE_CODE_EXPIRED")) {
                        vu6Var3.a2(0, true, null, true);
                        vu6Var3.P1(oo6.M0(2131745632, null), oo6.M0(2131751944, "CodeExpired"));
                        return;
                    } else if (tL_error10.text.startsWith("FLOOD_WAIT")) {
                        vu6Var3.P1(oo6.M0(2131745632, null), oo6.M0(2131750605, "FloodWait"));
                        return;
                    } else {
                        if (tL_error10.code != -1000) {
                            i4 = ((e) vu6Var3).currentAccount;
                            dl.c0(i4, tL_error10, vu6Var3, vscVar, kt6Var2.x);
                            return;
                        }
                        return;
                    }
                }
                return;
            case 20:
                ((au6) this.c).w((String) this.d, (TL_account.inputSimInfo) this.e, (TL_account.inputSimStatus) this.f, (String) this.b, false);
                return;
            case 21:
                final fu6 fu6Var = (fu6) this.c;
                TLObject tLObject10 = (TLObject) this.d;
                TLRPC.TL_inputInvoicePremiumAuthCode tL_inputInvoicePremiumAuthCode = (TLRPC.TL_inputInvoicePremiumAuthCode) this.e;
                final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode = (TLRPC.TL_inputStorePaymentAuthCode) this.f;
                TLRPC.TL_error tL_error11 = (TLRPC.TL_error) this.b;
                vu6 vu6Var4 = fu6Var.w;
                fu6Var.b.setLoading(false);
                if (tLObject10 instanceof TLRPC.PaymentForm) {
                    final TLRPC.PaymentForm paymentForm2 = (TLRPC.PaymentForm) tLObject10;
                    vu6Var4.getMessagesController().q4(paymentForm2.users, false);
                    p pVar2 = new p(tL_inputInvoicePremiumAuthCode, paymentForm2, null, null, 4, null, null, null, null, null, null, false, null, vu6Var4, true);
                    pVar2.Z0 = true;
                    pVar2.g1 = new ege() { // from class: cu6
                        @Override // ege
                        public final void a(Object obj) {
                            byte b9 = b5;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final fu6 fu6Var2 = fu6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    an.h3(new Runnable() { // from class: du6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b11 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            fu6 fu6Var3 = fu6Var2;
                                            switch (b11) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!fu6Var3.f) {
                                                        fu6Var3.f = true;
                                                        fu6Var3.h = str18;
                                                        fu6Var3.n = str19;
                                                        fu6Var3.r = j4;
                                                        fu6Var3.b.setLoading(true);
                                                        fu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!fu6Var3.f) {
                                                        fu6Var3.f = true;
                                                        fu6Var3.h = str20;
                                                        fu6Var3.n = str21;
                                                        fu6Var3.r = j5;
                                                        fu6Var3.b.setLoading(true);
                                                        fu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    an.h3(new Runnable() { // from class: du6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            fu6 fu6Var3 = fu6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!fu6Var3.f) {
                                                        fu6Var3.f = true;
                                                        fu6Var3.h = str18;
                                                        fu6Var3.n = str19;
                                                        fu6Var3.r = j4;
                                                        fu6Var3.b.setLoading(true);
                                                        fu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!fu6Var3.f) {
                                                        fu6Var3.f = true;
                                                        fu6Var3.h = str20;
                                                        fu6Var3.n = str21;
                                                        fu6Var3.r = j5;
                                                        fu6Var3.b.setLoading(true);
                                                        fu6Var3.o();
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
                    pVar2.h1 = new ege() { // from class: cu6
                        @Override // ege
                        public final void a(Object obj) {
                            byte b9 = b7;
                            final TLRPC.PaymentForm paymentForm3 = paymentForm2;
                            final TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode2 = tL_inputStorePaymentAuthCode;
                            final fu6 fu6Var2 = fu6Var;
                            switch (b9) {
                                case 0:
                                    final byte b10 = 0;
                                    an.h3(new Runnable() { // from class: du6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b10;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            fu6 fu6Var3 = fu6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!fu6Var3.f) {
                                                        fu6Var3.f = true;
                                                        fu6Var3.h = str18;
                                                        fu6Var3.n = str19;
                                                        fu6Var3.r = j4;
                                                        fu6Var3.b.setLoading(true);
                                                        fu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!fu6Var3.f) {
                                                        fu6Var3.f = true;
                                                        fu6Var3.h = str20;
                                                        fu6Var3.n = str21;
                                                        fu6Var3.r = j5;
                                                        fu6Var3.b.setLoading(true);
                                                        fu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                            }
                                        }
                                    });
                                    break;
                                default:
                                    final byte b11 = 1;
                                    an.h3(new Runnable() { // from class: du6
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte b112 = b11;
                                            TLRPC.PaymentForm paymentForm4 = paymentForm3;
                                            TLRPC.TL_inputStorePaymentAuthCode tL_inputStorePaymentAuthCode3 = tL_inputStorePaymentAuthCode2;
                                            fu6 fu6Var3 = fu6Var2;
                                            switch (b112) {
                                                case 0:
                                                    String str18 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str19 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j4 = paymentForm4.form_id;
                                                    if (!fu6Var3.f) {
                                                        fu6Var3.f = true;
                                                        fu6Var3.h = str18;
                                                        fu6Var3.n = str19;
                                                        fu6Var3.r = j4;
                                                        fu6Var3.b.setLoading(true);
                                                        fu6Var3.o();
                                                        break;
                                                    }
                                                    break;
                                                default:
                                                    String str20 = tL_inputStorePaymentAuthCode3.phone_number;
                                                    String str21 = tL_inputStorePaymentAuthCode3.phone_code_hash;
                                                    long j5 = paymentForm4.form_id;
                                                    if (!fu6Var3.f) {
                                                        fu6Var3.f = true;
                                                        fu6Var3.h = str20;
                                                        fu6Var3.n = str21;
                                                        fu6Var3.r = j5;
                                                        fu6Var3.b.setLoading(true);
                                                        fu6Var3.o();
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
                    pVar2.i1 = new u42(fu6Var, (byte) 5);
                    vu6Var4.presentFragment(pVar2);
                    return;
                }
                if (tL_error11 == null) {
                    new w51(vu6Var4.d0, null).H(R.raw.error, oo6.M0(2131743328, null));
                    return;
                } else {
                    if ("PHONE_CODE_EXPIRED".equalsIgnoreCase(tL_error11.text)) {
                        an.h3(new bu6(fu6Var, b4));
                        return;
                    }
                    String str18 = tL_error11.text;
                    fu6Var.e = str18;
                    new w51(vu6Var4.d0, null).H(R.raw.error, oo6.a0(null, null, 2131743327, str18));
                    return;
                }
            case 22:
                sj7 sj7Var = (sj7) this.c;
                TLRPC.TL_error tL_error12 = (TLRPC.TL_error) this.b;
                nn1 nn1Var = (nn1) this.d;
                String str19 = (String) this.e;
                hgd hgdVar = (hgd) this.f;
                sj7Var.H = true;
                if (tL_error12 != null || nn1Var == null) {
                    sj7Var.u0();
                    return;
                }
                sj7Var.w.p(str19, nn1Var);
                sjb sjbVar = sj7Var.r;
                sjbVar.e = nn1Var;
                sjbVar.c = hgdVar.x;
                sj7Var.u0();
                return;
            case 23:
                wp7 wp7Var = (wp7) this.c;
                woc wocVar = (woc) this.d;
                ArrayList arrayList9 = (ArrayList) this.e;
                dv6 dv6Var = (dv6) this.f;
                dv6 dv6Var2 = (dv6) this.b;
                wp7Var.getMessagesStorage().r1(wocVar.users, wocVar.chats, true, false);
                if (!arrayList9.isEmpty()) {
                    SparseArray sparseArray = new SparseArray();
                    for (int i13 = 0; i13 < arrayList9.size(); i13++) {
                        kbc kbcVar = (kbc) arrayList9.get(i13);
                        long[] g2 = wp7Var.getMessagesStorage().g2(kbcVar.random_id, 0L, null, kbcVar.id, 0, -1, 0);
                        if (g2 != null) {
                            sparseArray.put(kbcVar.id, g2);
                        }
                    }
                    if (sparseArray.size() != 0) {
                        an.h3(new nl7(wp7Var, sparseArray, b5));
                    }
                }
                Utilities.d.b(new ol7(wp7Var, wocVar, dv6Var, dv6Var2, (byte) 0));
                return;
            case 24:
                wp7 wp7Var2 = (wp7) this.c;
                String str20 = (String) this.d;
                String str21 = (String) this.e;
                dqd dqdVar = (dqd) this.f;
                eqd eqdVar = (eqd) this.b;
                HashMap hashMap = wp7Var2.N2;
                if (str20 == null) {
                    hashMap.remove(str21);
                    return;
                }
                hashMap.put(str20, dqdVar != null ? dqdVar : eqdVar);
                if (dqdVar == null) {
                    eqdVar.M = str21;
                    eqdVar.L = str20;
                } else {
                    dqdVar.v = str21;
                    dqdVar.u = str20;
                }
                wp7Var2.getFileLoader().k0(false, 67108864, str21, true);
                wp7Var2.getFileLoader().k0(false, 16777216, str20, true);
                return;
            case 25:
                wp7 wp7Var3 = (wp7) this.c;
                TLRPC.TL_error tL_error13 = (TLRPC.TL_error) this.b;
                Object obj = (TLObject) this.d;
                Long l2 = (Long) this.e;
                y54 y54Var = (y54) this.f;
                if (tL_error13 == null) {
                    hhc hhcVar = (hhc) obj;
                    wp7Var3.q4(hhcVar.users, false);
                    wp7Var3.j4(hhcVar.chats, false);
                    wp7Var3.getMessagesStorage().r1(hhcVar.users, hhcVar.chats, true, true);
                    ms7 messagesStorage = wp7Var3.getMessagesStorage();
                    messagesStorage.a.b(new tr7(messagesStorage, l2.longValue(), (ArrayList) hhcVar.participants, (byte) 6));
                    wp7Var3.t1.add(l2);
                }
                wp7Var3.s1.remove(l2);
                if (y54Var != null) {
                    y54Var.a(obj instanceof hhc ? (hhc) obj : null);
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
                ms7 ms7Var = (ms7) this.c;
                ArrayList arrayList10 = (ArrayList) this.d;
                ArrayList arrayList11 = (ArrayList) this.e;
                ArrayList arrayList12 = (ArrayList) this.f;
                dv6 dv6Var3 = (dv6) this.b;
                ms7Var.getMessagesController().q4(arrayList10, true);
                ms7Var.getMessagesController().j4(arrayList11, true);
                ms7Var.getMessagesController().n4(arrayList12);
                for (int i14 = 0; i14 < dv6Var3.m(); i14++) {
                    long j4 = dv6Var3.j(i14);
                    is7 is7Var = (is7) dv6Var3.n(i14);
                    if (ms7Var.getMessagesController().z2(j4) || ms7Var.v0(8, j4) || ms7Var.getMessagesController().G2(j4)) {
                        wp7 messagesController = ms7Var.getMessagesController();
                        ms7 messagesStorage2 = messagesController.getMessagesStorage();
                        j = j4;
                        messagesStorage2.a.b(new yi2((Object) messagesStorage2, j, (Object) new ym7(messagesController, j4), (byte) 5));
                    } else {
                        j = j4;
                    }
                    wp7 messagesController2 = ms7Var.getMessagesController();
                    int i15 = is7Var.a;
                    messagesController2.w3(j, i15, i15, is7Var.b, false, 0L, is7Var.c, true, 0);
                }
                return;
        }
    }

    public /* synthetic */ i75(i5b i5bVar, TLObject tLObject, Bundle bundle, TLRPC.TL_error tL_error, TLMethod tLMethod, byte b) {
        this.a = b;
        this.c = i5bVar;
        this.d = tLObject;
        this.e = bundle;
        this.b = tL_error;
        this.f = tLMethod;
    }

    public /* synthetic */ i75(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
        this.b = obj5;
    }

    public /* synthetic */ i75(Object obj, TLRPC.TL_error tL_error, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.c = obj;
        this.b = tL_error;
        this.d = obj2;
        this.e = obj3;
        this.f = obj4;
    }
}
