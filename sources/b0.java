// default package

import android.content.ClipboardManager;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import java.io.File;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.k;
import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class b0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ b0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        s12 s12Var;
        boolean R0;
        x87 x87Var;
        TLRPC.Document document;
        byte b = this.a;
        byte b2 = 2;
        byte b3 = 4;
        CharSequence charSequence = null;
        r7 = false;
        boolean z = false;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e0 e0Var = (e0) obj3;
                ikb ikbVar = (ikb) obj2;
                wue wueVar = (wue) obj;
                k61 k61Var = e0Var.Z1;
                if (k61Var.h0 && !k61Var.U) {
                    if (e0Var.U0()) {
                        e0Var.dismiss();
                        break;
                    } else {
                        k61Var.setLoading(true);
                        d0e d0eVar = new d0e();
                        d0eVar.tone = kbi.b(ikbVar);
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(d0eVar, new mc(false ? (byte) 1 : (byte) 0), new p((Object) e0Var, (Object) wueVar, (Object) ikbVar, (byte) (1 == true ? 1 : 0)));
                        break;
                    }
                }
                break;
            case 1:
                new p00((Context) obj2, null, null, (ny4) obj).show();
                ((m9) obj3).dismiss();
                break;
            case 2:
                oia.j0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = gg7.g1().edit();
                edit.putInt("mapPreviewType", oia.j0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                break;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((qk) obj2).B(-1, 0, true);
                ((sy0) ((jt2) obj).b).z0.run();
                break;
            case 4:
                ee eeVar = (ee) obj2;
                ok okVar = (ok) obj;
                bf bfVar = ((bf[]) obj3)[0];
                if (bfVar != null) {
                    bfVar.setOnDismissListener(null);
                }
                eeVar.run();
                okVar.a(((m5) view).getAccountNumber());
                break;
            case 5:
                i29 i29Var = (i29) obj3;
                fy0 fy0Var = (fy0) obj;
                SharedPreferences.Editor edit2 = gg7.g1().edit();
                edit2.putBoolean("proxy_enabled", true);
                i29Var.i(edit2);
                edit2.commit();
                oia.x1 = oia.a(new nia(i29Var));
                ConnectionsManager.setProxySettings(true, i29Var);
                ws7.e().k(ws7.J4, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).O().getLastFragment();
                if (lastFragment instanceof wu1) {
                    wu1 wu1Var = (wu1) lastFragment;
                    wu1Var.o6();
                    UndoView undoView = wu1Var.R3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        fy0Var.run();
                        break;
                    }
                }
                ws7.e().k(ws7.Y4, 6, rf6.M0(2131746141, null));
                fy0Var.run();
            case 6:
                l lVar = (l) obj3;
                String str = (String) obj2;
                k kVar = (k) obj;
                lVar.l0.k(false);
                pm.x1(lVar.l0.f0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                pm.g(str);
                new j41(kVar.f, null).k(false).k(true);
                break;
            case 7:
                p00 p00Var = (p00) obj3;
                boolean[] zArr = (boolean[]) obj2;
                wue wueVar2 = (wue) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    ry4.c(p00Var.a).e(p00Var.R1, new se7(p00Var, zArr, wueVar2, b3));
                    break;
                }
                break;
            case 8:
                a10 a10Var = (a10) obj3;
                int i = a10Var.a;
                ny4 ny4Var = a10Var.g2;
                new iua((Context) obj2, (wue) obj, i, ny4Var.d.title, ny4Var.h, false).show();
                a10Var.dismiss();
                break;
            case 9:
                a10 a10Var2 = (a10) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                wue wueVar3 = (wue) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ry4.c(a10Var2.a).e(a10Var2.S1, new se7(a10Var2, zArr2, wueVar3, (byte) 5));
                    break;
                }
                break;
            case 10:
                ((d40) obj3).n.N0((f40) obj2, (z77) obj);
                break;
            case 11:
                d51 d51Var = (d51) obj3;
                wx5 I = wx5.I(((wu1) obj2).getLayoutContainer(), (wue) obj, d51Var.n);
                I.b(R.drawable.msg_cancel, rf6.M0(2131753656, null), new c51(d51Var, 1 == true ? 1 : 0), true);
                I.H();
                if (d51Var.y != null) {
                    I.b(R.drawable.msg_settings, rf6.M0(2131753657, null), new c51(d51Var, b2), false);
                }
                I.d0(pm.M(10.0f), pm.M(7.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 12:
                p81 p81Var = (p81) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                k81 k81Var = ((x81) obj2).d;
                long j = k81Var.b;
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                bundle.putInt("message_id", k81Var.g);
                eVar.presentFragment(new wu1(bundle));
                p81Var.f.J.dismiss();
                o8 o8Var = p81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 13:
                eeb eebVar = (eeb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                j63 j63Var = (j63) obj;
                wx5 wx5Var = eebVar.Y0;
                if (wx5Var == null || !wx5Var.G()) {
                    wc1 wc1Var = new wc1(eebVar, false ? (byte) 1 : (byte) 0);
                    boolean p = zhf.h(eebVar.b0).p();
                    wc1 wc1Var2 = p ? null : new wc1(eebVar, 1 == true ? 1 : 0);
                    wx5 I2 = wx5.I(frameLayout, j63Var, eebVar.W0);
                    eebVar.Y0 = I2;
                    byte b4 = 13;
                    I2.p(13, pm.M(200.0f), rf6.N0("StoryPeriodHint"));
                    eebVar.Y0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = ad1.T1;
                        if (i2 >= 4) {
                            wx5 wx5Var2 = eebVar.Y0;
                            wx5Var2.s = (short) 0;
                            wx5Var2.c0();
                            break;
                        } else {
                            int i3 = iArr[i2];
                            wx5 wx5Var3 = eebVar.Y0;
                            String N0 = i3 == Integer.MAX_VALUE ? rf6.N0("StoryPeriodKeep") : rf6.G(i3 / 3600, "Hours", new Object[0]);
                            int i4 = ave.y8;
                            wx5Var3.a(0, null, N0, null, i4, i4, new ze((Object) wc1Var, i3, (byte) 12));
                            wx5Var3.P((p || i3 == 86400 || i3 == Integer.MAX_VALUE) ? null : new ze(wc1Var2, i3, b4));
                            if (eebVar.a1 == i2) {
                                eebVar.Y0.O();
                            }
                            i2++;
                        }
                    }
                }
                break;
            case 14:
                wu1 wu1Var2 = (wu1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                z77 z77Var = (z77) obj;
                if (wu1Var2.getParentActivity() != null) {
                    if (wu1Var2.h1.getVisibility() != 0 || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || jvd.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        wu1Var2.e0.v0(keyboardInlineButton, z77Var, z77Var, null);
                        break;
                    }
                }
                break;
            case 15:
                ((wu1) obj3).Xa((bh0) obj2, (rqc) obj, 0.0f, 0.0f);
                break;
            case 16:
                ((wu1) obj3).V8((boolean[]) obj2, (Context) obj);
                break;
            case 17:
                k89 k89Var = (k89) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (k89Var == null || k89Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    break;
                }
                break;
            case 18:
                ((wu1) obj3).X8((zr1) obj2, (boolean[]) obj);
                break;
            case 19:
                iu1 iu1Var = (iu1) obj3;
                iqb iqbVar = (iqb) obj2;
                hc2 hc2Var = (hc2) obj;
                e eVar2 = iu1Var.a;
                eVar2.finishPreviewFragment();
                iqbVar.left = false;
                if (hc2Var.s != null) {
                    eVar2.getNotificationCenter().k(ws7.l3, Long.valueOf(hc2Var.s.e));
                }
                eVar2.getMessagesController().k(iqbVar.id, eVar2.getUserConfig().f(), null, eVar2, false, new bu1(iu1Var, iqbVar, false ? (byte) 1 : (byte) 0), null);
                break;
            case 20:
                s12 s12Var2 = (s12) obj3;
                e eVar3 = (e) obj2;
                wue wueVar4 = (wue) obj;
                e eVar4 = s12Var2.n1;
                int i5 = s12Var2.Q2;
                w02 w02Var = s12Var2.U1;
                rx1 rx1Var = s12Var2.p1;
                long i6 = rx1Var != null ? rx1Var.i() : 0L;
                s12Var2.Z1 = i6;
                w02Var.setEffect(i6);
                if (s12Var2.O0 - s12Var2.P0 < 0) {
                    pm.E3(s12Var2.D0);
                    pm.E3(s12Var2.E0);
                    try {
                        w02Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!gg7.w1(i5).R3() && gg7.w1(i5).r4.z1.f() > s12Var2.P0) {
                        s12Var2.b1(eVar3);
                    }
                    rx1 rx1Var2 = s12Var2.p1;
                    if (rx1Var2 != null) {
                        rx1Var2.f(false);
                        s12Var2.p1 = null;
                        break;
                    }
                } else {
                    if (s12Var2.O2 == null && (eVar4 instanceof wu1)) {
                        wu1 wu1Var3 = (wu1) eVar4;
                        if (wu1Var3.f8()) {
                            jt2 I3 = sk.I(s12Var2.getContext(), wu1Var3.a(), new g02(s12Var2, i6, false ? (byte) 1 : (byte) 0), wueVar4);
                            s12Var2.q1 = I3 != null ? (sy0) I3.b : null;
                            s12Var = s12Var2;
                            s12Var.T0(false, false);
                            break;
                        }
                    }
                    g12 g12Var = s12Var2.K1;
                    if (g12Var == s12Var2.s1 || g12Var == s12Var2.z1) {
                        s12Var = s12Var2;
                        R0 = s12Var.R0(true, 0, 0, i6, s12Var2.v0());
                    } else {
                        if (!g12Var.W(true, 0, 0, i6, s12Var2.v0())) {
                            s12Var2.I4 = true;
                            s12Var2.dismiss();
                        }
                        s12Var = s12Var2;
                        R0 = false;
                    }
                    rx1 rx1Var3 = s12Var.p1;
                    if (rx1Var3 != null) {
                        rx1Var3.f(!R0);
                        s12Var.p1 = null;
                    }
                    s12Var.T0(false, false);
                }
                break;
            case 21:
                s12 s12Var3 = (s12) obj3;
                z77 z77Var2 = (z77) obj2;
                s12Var3.T0(!s12Var3.k1, true);
                fac facVar = z77Var2.k;
                boolean z2 = s12Var3.k1;
                facVar.invert_media = z2;
                ((x87) obj).a(!z2, true);
                s12Var3.p1.d(z77Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s12Var3.s1;
                if (chatAttachAlertPhotoLayout != null && (x87Var = chatAttachAlertPhotoLayout.B1) != null) {
                    x87Var.a(!s12Var3.k1, true);
                }
                s12Var3.p1.n(!s12Var3.k1);
                break;
            case 22:
                u92 u92Var = (u92) obj3;
                g79[] g79VarArr = (g79[]) obj2;
                jt2 jt2Var = (jt2) obj;
                Integer num = (Integer) view.getTag();
                g79VarArr[0].a(num.intValue() == 0);
                g79VarArr[1].a(num.intValue() == 1);
                u92Var.O0 = num.intValue() == 1;
                ((sy0) jt2Var.b).z0.run();
                u92Var.B0(true, true);
                break;
            case 23:
                mg2 mg2Var = (mg2) obj3;
                hub hubVar = (hub) obj2;
                uh7 uh7Var = (uh7) obj;
                k61 k61Var2 = mg2Var.W1;
                if (!k61Var2.U) {
                    k61Var2.setLoading(true);
                    czd czdVar = new czd();
                    czdVar.deleted = true;
                    czdVar.bot = gg7.w1(mg2Var.a).s1(hubVar.bot_id);
                    czdVar.recipients = new xzb();
                    ConnectionsManager.getInstance(mg2Var.a).sendRequest(czdVar, new ym(mg2Var, uh7Var, (byte) 24));
                    break;
                }
                break;
            case 24:
                z77 z77Var3 = (z77) obj2;
                PhotoViewer photoViewer = ((lh2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.m9;
                ArrayList arrayList = ((ynf) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            aof aofVar = (aof) obj4;
                            if (aofVar.b()) {
                                document = aofVar.g;
                            }
                        } else {
                            long j2 = Long.MAX_VALUE;
                            aof aofVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                aof aofVar3 = (aof) arrayList.get(i8);
                                if (aofVar3.k < j2 && bof.D0(aofVar3.m)) {
                                    j2 = aofVar3.k;
                                    aofVar2 = aofVar3;
                                }
                            }
                            document = aofVar2 != null ? aofVar2.g : ((aof) arrayList.get(0)).g;
                        }
                    }
                }
                if (document != null) {
                    le4.I(photoViewer.X);
                    File M = le4.M(document, null, false, true);
                    if (M == null || !M.exists()) {
                        le4.I(photoViewer.X);
                        M = le4.M(document, null, true, true);
                    }
                    if (M == null || !M.exists()) {
                        ArrayList arrayList2 = new ArrayList();
                        z77Var3.o3 = document;
                        arrayList2.add(z77Var3);
                        MediaController.d0(photoViewer.H, l5.a(photoViewer.X), arrayList2, new bg1(photoViewer, b3));
                    } else {
                        MediaController.b0(M.toString(), photoViewer.H, 1, null, null, new kf8(photoViewer, 1 == true ? 1 : 0));
                    }
                    photoViewer.s0.V(null, null);
                    break;
                }
                break;
            case 25:
                sn2 sn2Var = (sn2) obj3;
                yjf yjfVar = (yjf) obj2;
                iqb iqbVar2 = (iqb) obj;
                boolean z3 = sn2Var.S1;
                if (iqbVar2 != null && !gd2.w(27, iqbVar2)) {
                    z = true;
                }
                sn2Var.U0(yjfVar, z3, z);
                break;
            case 26:
                nu2 nu2Var = (nu2) obj3;
                s8d s8dVar = (s8d) obj;
                sk.L((Context) obj2, rf6.M0(2131745614, null), rf6.a0(null, null, 2131745615, s8dVar.first_name), rf6.M0(2131745646, null), new cu2(nu2Var, s8dVar, 1 == true ? 1 : 0), nu2Var.r).o();
                break;
            case 27:
                xv3 xv3Var = (xv3) obj3;
                yc ycVar = (yc) obj2;
                sd7 sd7Var = (sd7) obj;
                try {
                    charSequence = ((ClipboardManager) xv3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(xv3Var.getContext());
                } catch (Exception e) {
                    qe4.g(e, true);
                }
                if (charSequence != null) {
                    ycVar.setText(charSequence);
                    ycVar.setSelection(0, ycVar.getText().length());
                }
                sd7Var.run();
                break;
            case 28:
                jw3 jw3Var = (jw3) obj3;
                cqa cqaVar = (cqa) obj2;
                wue wueVar5 = (wue) obj;
                dw3 dw3Var = jw3Var.a;
                j51 j51Var = jw3Var.b;
                if (j51Var.isEnabled() && j51Var.getAlpha() >= 0.5f) {
                    if (jw3Var.n) {
                        dw3Var.m();
                        wx5 wx5Var4 = new wx5(cqaVar, wueVar5, j51Var, false, false, true);
                        wx5Var4.p0 = pm.M(280.0f);
                        dw3Var.o(null, new k67(wx5Var4, dw3Var));
                        wx5Var4.l0 = true;
                        wx5Var4.c0();
                        break;
                    } else if (jw3Var.e) {
                        if (jw3Var.y) {
                            jw3Var.m(true);
                            jw3Var.y = false;
                            jw3Var.r();
                        }
                        jw3Var.z();
                        break;
                    } else {
                        jw3Var.B(1);
                        boolean isFocused = dw3Var.isFocused();
                        jw3Var.d.A(dw3Var.length() > 0, false);
                        dw3Var.requestFocus();
                        if (!isFocused) {
                            dw3Var.setSelection(dw3Var.length());
                            break;
                        }
                    }
                }
                break;
            default:
                ds6 ds6Var = (ds6) obj2;
                jw4 jw4Var = (jw4) obj;
                nw4 nw4Var = ((hw4) obj3).c;
                ArrayList arrayList3 = nw4Var.n0;
                if (arrayList3.contains(ds6Var)) {
                    arrayList3.remove(ds6Var);
                } else if (arrayList3.size() + 1 > nw4Var.V) {
                    int i9 = -nw4Var.R;
                    nw4Var.R = i9;
                    pm.F3(i9, jw4Var, null);
                    dy0.H.a();
                    break;
                } else {
                    arrayList3.add(ds6Var);
                }
                pm.a4(nw4Var.d);
                nw4Var.k();
                break;
        }
    }
}
