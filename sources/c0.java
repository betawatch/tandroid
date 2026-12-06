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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_keyboard;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class c0 implements View.OnClickListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ c0(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b32 b32Var;
        boolean R0;
        la7 la7Var;
        TLRPC.Document document;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 4;
        byte b4 = 2;
        CharSequence charSequence = null;
        r8 = false;
        boolean z = false;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                f0 f0Var = (f0) obj3;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj2;
                nvb nvbVar = (nvb) obj;
                g61 g61Var = f0Var.W1;
                if (g61Var.e0 && !g61Var.R) {
                    if (f0Var.T0()) {
                        f0Var.dismiss();
                        break;
                    } else {
                        g61Var.setLoading(true);
                        TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                        savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                        ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new sc(false ? (byte) 1 : (byte) 0), new p((Object) f0Var, (Object) nvbVar, (Object) aiComposeTone, (byte) (1 == true ? 1 : 0)));
                        break;
                    }
                }
                break;
            case 1:
                new yz((Context) obj2, null, null, (iz4) obj).show();
                ((l9) obj3).dismiss();
                break;
            case 2:
                fma.k0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = qh7.e1().edit();
                edit.putInt("mapPreviewType", fma.k0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.J0.run();
                break;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((vj) obj2).B(-1, 0, true);
                ((qy0) ((in6) obj).a).w0.run();
                break;
            case 4:
                ed edVar = (ed) obj2;
                tj tjVar = (tj) obj;
                wd wdVar = ((wd[]) obj3)[0];
                if (wdVar != null) {
                    wdVar.setOnDismissListener(null);
                }
                edVar.run();
                tjVar.a(((l5) view).getAccountNumber());
                break;
            case 5:
                k49 k49Var = (k49) obj3;
                dy0 dy0Var = (dy0) obj;
                SharedPreferences.Editor edit2 = qh7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                k49Var.i(edit2);
                edit2.commit();
                fma.w1 = fma.a(new ema(k49Var));
                ConnectionsManager.setProxySettings(true, k49Var);
                yt7.e().k(yt7.F4, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).N().getLastFragment();
                if (lastFragment instanceof gw1) {
                    gw1 gw1Var = (gw1) lastFragment;
                    gw1Var.i6();
                    UndoView undoView = gw1Var.N3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        dy0Var.run();
                        break;
                    }
                }
                yt7.e().k(yt7.U4, 6, fg6.M0(2131746285, null));
                dy0Var.run();
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.i0.k(false);
                ul.v1(oVar.i0.c0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                ul.g(str);
                new h41(mVar.f, null).k(false).k(true);
                break;
            case 7:
                yz yzVar = (yz) obj3;
                boolean[] zArr = (boolean[]) obj2;
                nvb nvbVar2 = (nvb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    mz4.c(yzVar.a).e(yzVar.O1, new yt(yzVar, zArr, nvbVar2, b4));
                    break;
                }
                break;
            case 8:
                j00 j00Var = (j00) obj3;
                int i = j00Var.a;
                iz4 iz4Var = j00Var.d2;
                new vya((Context) obj2, (nvb) obj, i, iz4Var.d.title, iz4Var.h, false).show();
                j00Var.dismiss();
                break;
            case 9:
                j00 j00Var2 = (j00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                nvb nvbVar3 = (nvb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    mz4.c(j00Var2.a).e(j00Var2.P1, new yt(j00Var2, zArr2, nvbVar3, b2));
                    break;
                }
                break;
            case 10:
                ((k30) obj3).n.M0((m30) obj2, (k97) obj);
                break;
            case 11:
                b51 b51Var = (b51) obj3;
                sy5 I = sy5.I(((gw1) obj2).getLayoutContainer(), (nvb) obj, b51Var.n);
                I.b(R.drawable.msg_cancel, fg6.M0(2131753687, null), new a51(b51Var, 1 == true ? 1 : 0), true);
                I.H();
                if (b51Var.y != null) {
                    I.b(R.drawable.msg_settings, fg6.M0(2131753688, null), new a51(b51Var, b4), false);
                }
                I.d0(ul.M(10.0f), ul.M(7.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 12:
                l81 l81Var = (l81) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                g81 g81Var = ((t81) obj2).d;
                long j = g81Var.b;
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                bundle.putInt("message_id", g81Var.g);
                eVar.presentFragment(new gw1(bundle));
                l81Var.f.G.dismiss();
                o8 o8Var = l81Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 13:
                ajb ajbVar = (ajb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                b83 b83Var = (b83) obj;
                sy5 sy5Var = ajbVar.V0;
                if (sy5Var == null || !sy5Var.G()) {
                    bd1 bd1Var = new bd1(ajbVar, false ? (byte) 1 : (byte) 0);
                    boolean p = uic.h(ajbVar.V).p();
                    bd1 bd1Var2 = p ? null : new bd1(ajbVar, 1 == true ? 1 : 0);
                    sy5 I2 = sy5.I(frameLayout, b83Var, ajbVar.T0);
                    ajbVar.V0 = I2;
                    I2.p(13, ul.M(200.0f), fg6.N0("StoryPeriodHint"));
                    ajbVar.V0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = ed1.Q1;
                        if (i2 >= b3) {
                            sy5 sy5Var2 = ajbVar.V0;
                            sy5Var2.s = (short) 0;
                            sy5Var2.c0();
                            break;
                        } else {
                            int i3 = iArr[i2];
                            sy5 sy5Var3 = ajbVar.V0;
                            String N0 = i3 == Integer.MAX_VALUE ? fg6.N0("StoryPeriodKeep") : fg6.G(i3 / 3600, "Hours", new Object[0]);
                            int i4 = svb.E8;
                            sy5Var3.a(0, null, N0, null, i4, i4, new ne((Object) bd1Var, i3, (byte) 11));
                            sy5Var3.P((p || i3 == 86400 || i3 == Integer.MAX_VALUE) ? null : new ne((Object) bd1Var2, i3, (byte) 12));
                            if (ajbVar.X0 == i2) {
                                ajbVar.V0.O();
                            }
                            i2++;
                            b3 = 4;
                        }
                    }
                }
                break;
            case 14:
                gw1 gw1Var2 = (gw1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                k97 k97Var = (k97) obj;
                if (gw1Var2.getParentActivity() != null) {
                    if (gw1Var2.d1.getVisibility() != 0 || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || vob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        gw1Var2.a0.u0(keyboardInlineButton, k97Var, k97Var, null);
                        break;
                    }
                }
                break;
            case 15:
                ((gw1) obj3).Ma((mg0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                break;
            case 16:
                ((gw1) obj3).K8((boolean[]) obj2, (Context) obj);
                break;
            case 17:
                pa9 pa9Var = (pa9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (pa9Var == null || pa9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    break;
                }
                break;
            case 18:
                ((gw1) obj3).M8((vs1) obj2, (boolean[]) obj);
                break;
            case 19:
                qv1 qv1Var = (qv1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                qd2 qd2Var = (qd2) obj;
                e eVar2 = qv1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (qd2Var.s != null) {
                    eVar2.getNotificationCenter().k(yt7.i3, Long.valueOf(qd2Var.s.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new cv1(qv1Var, chat, false ? (byte) 1 : (byte) 0), null);
                break;
            case 20:
                b32 b32Var2 = (b32) obj3;
                e eVar3 = (e) obj2;
                nvb nvbVar4 = (nvb) obj;
                e eVar4 = b32Var2.k1;
                int i5 = b32Var2.N2;
                d22 d22Var = b32Var2.R1;
                vy1 vy1Var = b32Var2.m1;
                long i6 = vy1Var != null ? vy1Var.i() : 0L;
                b32Var2.W1 = i6;
                d22Var.setEffect(i6);
                if (b32Var2.L0 - b32Var2.M0 < 0) {
                    ul.B3(b32Var2.A0);
                    ul.B3(b32Var2.B0);
                    try {
                        d22Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!qh7.s1(i5).N3() && qh7.s1(i5).n4.s1.f() > b32Var2.M0) {
                        b32Var2.b1(eVar3);
                    }
                    vy1 vy1Var2 = b32Var2.m1;
                    if (vy1Var2 != null) {
                        vy1Var2.f(false);
                        b32Var2.m1 = null;
                        break;
                    }
                } else {
                    if (b32Var2.L2 == null && (eVar4 instanceof gw1)) {
                        gw1 gw1Var3 = (gw1) eVar4;
                        if (gw1Var3.W7()) {
                            in6 I3 = xj.I(b32Var2.getContext(), gw1Var3.a(), new m12(b32Var2, i6, false ? (byte) 1 : (byte) 0), nvbVar4);
                            b32Var2.n1 = I3 != null ? (qy0) I3.a : null;
                            b32Var = b32Var2;
                            b32Var.T0(false, false);
                            break;
                        }
                    }
                    p22 p22Var = b32Var2.H1;
                    if (p22Var == b32Var2.p1 || p22Var == b32Var2.w1) {
                        b32Var = b32Var2;
                        R0 = b32Var.R0(true, 0, 0, i6, b32Var2.w0());
                    } else {
                        if (!p22Var.W(true, 0, 0, i6, b32Var2.w0())) {
                            b32Var2.F4 = true;
                            b32Var2.dismiss();
                        }
                        b32Var = b32Var2;
                        R0 = false;
                    }
                    vy1 vy1Var3 = b32Var.m1;
                    if (vy1Var3 != null) {
                        vy1Var3.f(!R0);
                        b32Var.m1 = null;
                    }
                    b32Var.T0(false, false);
                }
                break;
            case 21:
                b32 b32Var3 = (b32) obj3;
                k97 k97Var2 = (k97) obj2;
                b32Var3.T0(!b32Var3.h1, true);
                TLRPC.Message message = k97Var2.k;
                boolean z2 = b32Var3.h1;
                message.invert_media = z2;
                ((la7) obj).a(!z2, true);
                b32Var3.m1.d(k97Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = b32Var3.p1;
                if (chatAttachAlertPhotoLayout != null && (la7Var = chatAttachAlertPhotoLayout.s1) != null) {
                    la7Var.a(!b32Var3.h1, true);
                }
                b32Var3.m1.n(!b32Var3.h1);
                break;
            case 22:
                za2 za2Var = (za2) obj3;
                j99[] j99VarArr = (j99[]) obj2;
                in6 in6Var = (in6) obj;
                Integer num = (Integer) view.getTag();
                j99VarArr[0].a(num.intValue() == 0);
                j99VarArr[1].a(num.intValue() == 1);
                za2Var.K0 = num.intValue() == 1;
                ((qy0) in6Var.a).w0.run();
                za2Var.u0(true, true);
                break;
            case 23:
                yh2 yh2Var = (yh2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                ej7 ej7Var = (ej7) obj;
                g61 g61Var2 = yh2Var.T1;
                if (!g61Var2.R) {
                    g61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = qh7.s1(yh2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(yh2Var.a).sendRequest(updateconnectedbot, new dm(yh2Var, ej7Var, (byte) 24));
                    break;
                }
                break;
            case 24:
                k97 k97Var3 = (k97) obj2;
                PhotoViewer photoViewer = ((xi2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                ArrayList arrayList = ((fnc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            hnc hncVar = (hnc) obj4;
                            if (hncVar.b()) {
                                document = hncVar.g;
                            }
                        } else {
                            long j2 = Long.MAX_VALUE;
                            hnc hncVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                hnc hncVar3 = (hnc) arrayList.get(i8);
                                if (hncVar3.k < j2 && inc.C0(hncVar3.m)) {
                                    j2 = hncVar3.k;
                                    hncVar2 = hncVar3;
                                }
                            }
                            document = hncVar2 != null ? hncVar2.g : ((hnc) arrayList.get(0)).g;
                        }
                    }
                }
                if (document != null) {
                    df4.H(photoViewer.U);
                    File L = df4.L(document, null, false, true);
                    if (L == null || !L.exists()) {
                        df4.H(photoViewer.U);
                        L = df4.L(document, null, true, true);
                    }
                    if (L == null || !L.exists()) {
                        ArrayList arrayList2 = new ArrayList();
                        k97Var3.f3 = document;
                        arrayList2.add(k97Var3);
                        MediaController.i0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new gg1(photoViewer, b3));
                    } else {
                        MediaController.g0(L.toString(), photoViewer.E, 1, null, null, new ug8(photoViewer, 1 == true ? 1 : 0));
                    }
                    photoViewer.p0.U(null, null);
                    break;
                }
                break;
            case 25:
                ep2 ep2Var = (ep2) obj3;
                mkc mkcVar = (mkc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z3 = ep2Var.P1;
                if (chat2 != null && !se2.w(27, chat2)) {
                    z = true;
                }
                ep2Var.T0(mkcVar, z3, z);
                break;
            case 26:
                dw2 dw2Var = (dw2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                xj.L((Context) obj2, fg6.M0(2131745758, null), fg6.a0(null, null, 2131745759, user.first_name), fg6.M0(2131745790, null), new sv2(dw2Var, user, 1 == true ? 1 : 0), dw2Var.r).o();
                break;
            case 27:
                fw3 fw3Var = (fw3) obj3;
                bu0 bu0Var = (bu0) obj2;
                pf7 pf7Var = (pf7) obj;
                try {
                    charSequence = ((ClipboardManager) fw3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(fw3Var.getContext());
                } catch (Exception e) {
                    if4.g(e, true);
                }
                if (charSequence != null) {
                    bu0Var.setText(charSequence);
                    bu0Var.setSelection(0, bu0Var.getText().length());
                }
                pf7Var.run();
                break;
            case 28:
                tw3 tw3Var = (tw3) obj3;
                kua kuaVar = (kua) obj2;
                nvb nvbVar5 = (nvb) obj;
                mw3 mw3Var = tw3Var.a;
                h51 h51Var = tw3Var.b;
                if (h51Var.isEnabled() && h51Var.getAlpha() >= 0.5f) {
                    if (tw3Var.n) {
                        mw3Var.m();
                        sy5 sy5Var4 = new sy5(kuaVar, nvbVar5, h51Var, false, false, true);
                        sy5Var4.p0 = ul.M(280.0f);
                        mw3Var.o(null, new p77(sy5Var4, mw3Var));
                        sy5Var4.l0 = true;
                        sy5Var4.c0();
                        break;
                    } else if (tw3Var.e) {
                        if (tw3Var.y) {
                            tw3Var.m(true);
                            tw3Var.y = false;
                            tw3Var.r();
                        }
                        tw3Var.z();
                        break;
                    } else {
                        tw3Var.B(1);
                        boolean isFocused = mw3Var.isFocused();
                        tw3Var.d.B(mw3Var.length() > 0, false);
                        mw3Var.requestFocus();
                        if (!isFocused) {
                            mw3Var.setSelection(mw3Var.length());
                            break;
                        }
                    }
                }
                break;
            default:
                ct6 ct6Var = (ct6) obj2;
                dx4 dx4Var = (dx4) obj;
                hx4 hx4Var = ((bx4) obj3).c;
                ArrayList arrayList3 = hx4Var.k0;
                if (arrayList3.contains(ct6Var)) {
                    arrayList3.remove(ct6Var);
                } else if (arrayList3.size() + 1 > hx4Var.S) {
                    int i9 = -hx4Var.O;
                    hx4Var.O = i9;
                    ul.C3(i9, dx4Var, null);
                    by0.E.a();
                    break;
                } else {
                    arrayList3.add(ct6Var);
                }
                ul.X3(hx4Var.d);
                hx4Var.k();
                break;
        }
    }
}
