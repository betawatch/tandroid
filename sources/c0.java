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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        w22 w22Var;
        boolean R0;
        fa7 fa7Var;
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
                hvb hvbVar = (hvb) obj;
                b61 b61Var = f0Var.W1;
                if (b61Var.e0 && !b61Var.R) {
                    if (f0Var.T0()) {
                        f0Var.dismiss();
                        break;
                    } else {
                        b61Var.setLoading(true);
                        TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                        savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                        ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new qc(false ? (byte) 1 : (byte) 0), new p((Object) f0Var, (Object) hvbVar, (Object) aiComposeTone, (byte) (1 == true ? 1 : 0)));
                        break;
                    }
                }
                break;
            case 1:
                new tz((Context) obj2, null, null, (cz4) obj).show();
                ((k9) obj3).dismiss();
                break;
            case 2:
                tla.k0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = kh7.e1().edit();
                edit.putInt("mapPreviewType", tla.k0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                break;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((pj) obj2).y(-1, 0, true);
                ((ly0) ((ghd) obj).a).w0.run();
                break;
            case 4:
                cd cdVar = (cd) obj2;
                nj njVar = (nj) obj;
                qd qdVar = ((qd[]) obj3)[0];
                if (qdVar != null) {
                    qdVar.setOnDismissListener(null);
                }
                cdVar.run();
                njVar.a(((l5) view).getAccountNumber());
                break;
            case 5:
                b49 b49Var = (b49) obj3;
                yx0 yx0Var = (yx0) obj;
                SharedPreferences.Editor edit2 = kh7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                b49Var.i(edit2);
                edit2.commit();
                tla.w1 = tla.a(new sla(b49Var));
                ConnectionsManager.setProxySettings(true, b49Var);
                rt7.e().k(rt7.F4, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).N().getLastFragment();
                if (lastFragment instanceof bw1) {
                    bw1 bw1Var = (bw1) lastFragment;
                    bw1Var.i6();
                    UndoView undoView = bw1Var.N3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        yx0Var.run();
                        break;
                    }
                }
                rt7.e().k(rt7.U4, 6, ag6.M0(2131746284, null));
                yx0Var.run();
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.i0.k(false);
                pl.v1(oVar.i0.c0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                pl.g(str);
                new c41(mVar.f, null).k(false).k(true);
                break;
            case 7:
                tz tzVar = (tz) obj3;
                boolean[] zArr = (boolean[]) obj2;
                hvb hvbVar2 = (hvb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    gz4.c(tzVar.a).e(tzVar.O1, new tt(tzVar, zArr, hvbVar2, b4));
                    break;
                }
                break;
            case 8:
                e00 e00Var = (e00) obj3;
                int i = e00Var.a;
                cz4 cz4Var = e00Var.d2;
                new mya((Context) obj2, (hvb) obj, i, cz4Var.d.title, cz4Var.h, false).show();
                e00Var.dismiss();
                break;
            case 9:
                e00 e00Var2 = (e00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                hvb hvbVar3 = (hvb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    gz4.c(e00Var2.a).e(e00Var2.P1, new tt(e00Var2, zArr2, hvbVar3, b2));
                    break;
                }
                break;
            case 10:
                ((f30) obj3).n.M0((h30) obj2, (e97) obj);
                break;
            case 11:
                w41 w41Var = (w41) obj3;
                ny5 I = ny5.I(((bw1) obj2).getLayoutContainer(), (hvb) obj, w41Var.n);
                I.b(R.drawable.msg_cancel, ag6.M0(2131753687, null), new v41(w41Var, 1 == true ? 1 : 0), true);
                I.H();
                if (w41Var.y != null) {
                    I.b(R.drawable.msg_settings, ag6.M0(2131753688, null), new v41(w41Var, b4), false);
                }
                I.d0(pl.M(10.0f), pl.M(7.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 12:
                g81 g81Var = (g81) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                b81 b81Var = ((o81) obj2).d;
                long j = b81Var.b;
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                bundle.putInt("message_id", b81Var.g);
                eVar.presentFragment(new bw1(bundle));
                g81Var.f.G.dismiss();
                n8 n8Var = g81Var.a;
                if (n8Var != null) {
                    n8Var.d(true);
                    break;
                }
                break;
            case 13:
                rib ribVar = (rib) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                w73 w73Var = (w73) obj;
                ny5 ny5Var = ribVar.V0;
                if (ny5Var == null || !ny5Var.G()) {
                    wc1 wc1Var = new wc1(ribVar, false ? (byte) 1 : (byte) 0);
                    boolean p = nic.h(ribVar.V).p();
                    wc1 wc1Var2 = p ? null : new wc1(ribVar, 1 == true ? 1 : 0);
                    ny5 I2 = ny5.I(frameLayout, w73Var, ribVar.T0);
                    ribVar.V0 = I2;
                    I2.p(13, pl.M(200.0f), ag6.N0("StoryPeriodHint"));
                    ribVar.V0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = zc1.Q1;
                        if (i2 >= b3) {
                            ny5 ny5Var2 = ribVar.V0;
                            ny5Var2.s = (short) 0;
                            ny5Var2.c0();
                            break;
                        } else {
                            int i3 = iArr[i2];
                            ny5 ny5Var3 = ribVar.V0;
                            String N0 = i3 == Integer.MAX_VALUE ? ag6.N0("StoryPeriodKeep") : ag6.G(i3 / 3600, "Hours", new Object[0]);
                            int i4 = lvb.E8;
                            ny5Var3.a(0, null, N0, null, i4, i4, new he((Object) wc1Var, i3, (byte) 11));
                            ny5Var3.P((p || i3 == 86400 || i3 == Integer.MAX_VALUE) ? null : new he((Object) wc1Var2, i3, (byte) 12));
                            if (ribVar.X0 == i2) {
                                ribVar.V0.O();
                            }
                            i2++;
                            b3 = 4;
                        }
                    }
                }
                break;
            case 14:
                bw1 bw1Var2 = (bw1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                e97 e97Var = (e97) obj;
                if (bw1Var2.getParentActivity() != null) {
                    if (bw1Var2.d1.getVisibility() != 0 || nob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || nob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || nob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || nob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || nob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || nob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || nob.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        bw1Var2.a0.u0(keyboardInlineButton, e97Var, e97Var, null);
                        break;
                    }
                }
                break;
            case 15:
                ((bw1) obj3).Ma((hg0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                break;
            case 16:
                ((bw1) obj3).K8((boolean[]) obj2, (Context) obj);
                break;
            case 17:
                ga9 ga9Var = (ga9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (ga9Var == null || ga9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    break;
                }
                break;
            case 18:
                ((bw1) obj3).M8((ps1) obj2, (boolean[]) obj);
                break;
            case 19:
                lv1 lv1Var = (lv1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                ld2 ld2Var = (ld2) obj;
                e eVar2 = lv1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (ld2Var.w != null) {
                    eVar2.getNotificationCenter().k(rt7.i3, Long.valueOf(ld2Var.w.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new xu1(lv1Var, chat, false ? (byte) 1 : (byte) 0), null);
                break;
            case 20:
                w22 w22Var2 = (w22) obj3;
                e eVar3 = (e) obj2;
                hvb hvbVar4 = (hvb) obj;
                e eVar4 = w22Var2.k1;
                int i5 = w22Var2.N2;
                y12 y12Var = w22Var2.R1;
                qy1 qy1Var = w22Var2.m1;
                long i6 = qy1Var != null ? qy1Var.i() : 0L;
                w22Var2.W1 = i6;
                y12Var.setEffect(i6);
                if (w22Var2.L0 - w22Var2.M0 < 0) {
                    pl.B3(w22Var2.A0);
                    pl.B3(w22Var2.B0);
                    try {
                        y12Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!kh7.s1(i5).N3() && kh7.s1(i5).n4.s1.f() > w22Var2.M0) {
                        w22Var2.b1(eVar3);
                    }
                    qy1 qy1Var2 = w22Var2.m1;
                    if (qy1Var2 != null) {
                        qy1Var2.f(false);
                        w22Var2.m1 = null;
                        break;
                    }
                } else {
                    if (w22Var2.L2 == null && (eVar4 instanceof bw1)) {
                        bw1 bw1Var3 = (bw1) eVar4;
                        if (bw1Var3.W7()) {
                            ghd I3 = rj.I(w22Var2.getContext(), bw1Var3.a(), new h12(w22Var2, i6, false ? (byte) 1 : (byte) 0), hvbVar4);
                            w22Var2.n1 = I3 != null ? (ly0) I3.a : null;
                            w22Var = w22Var2;
                            w22Var.T0(false, false);
                            break;
                        }
                    }
                    k22 k22Var = w22Var2.H1;
                    if (k22Var == w22Var2.p1 || k22Var == w22Var2.w1) {
                        w22Var = w22Var2;
                        R0 = w22Var.R0(true, 0, 0, i6, w22Var2.w0());
                    } else {
                        if (!k22Var.W(true, 0, 0, i6, w22Var2.w0())) {
                            w22Var2.F4 = true;
                            w22Var2.dismiss();
                        }
                        w22Var = w22Var2;
                        R0 = false;
                    }
                    qy1 qy1Var3 = w22Var.m1;
                    if (qy1Var3 != null) {
                        qy1Var3.f(!R0);
                        w22Var.m1 = null;
                    }
                    w22Var.T0(false, false);
                }
                break;
            case 21:
                w22 w22Var3 = (w22) obj3;
                e97 e97Var2 = (e97) obj2;
                w22Var3.T0(!w22Var3.h1, true);
                TLRPC.Message message = e97Var2.k;
                boolean z2 = w22Var3.h1;
                message.invert_media = z2;
                ((fa7) obj).a(!z2, true);
                w22Var3.m1.d(e97Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var3.p1;
                if (chatAttachAlertPhotoLayout != null && (fa7Var = chatAttachAlertPhotoLayout.s1) != null) {
                    fa7Var.a(!w22Var3.h1, true);
                }
                w22Var3.m1.n(!w22Var3.h1);
                break;
            case 22:
                ua2 ua2Var = (ua2) obj3;
                a99[] a99VarArr = (a99[]) obj2;
                ghd ghdVar = (ghd) obj;
                Integer num = (Integer) view.getTag();
                a99VarArr[0].a(num.intValue() == 0);
                a99VarArr[1].a(num.intValue() == 1);
                ua2Var.K0 = num.intValue() == 1;
                ((ly0) ghdVar.a).w0.run();
                ua2Var.u0(true, true);
                break;
            case 23:
                th2 th2Var = (th2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                yi7 yi7Var = (yi7) obj;
                b61 b61Var2 = th2Var.T1;
                if (!b61Var2.R) {
                    b61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = kh7.s1(th2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(th2Var.a).sendRequest(updateconnectedbot, new yl(th2Var, yi7Var, (byte) 24));
                    break;
                }
                break;
            case 24:
                e97 e97Var3 = (e97) obj2;
                PhotoViewer photoViewer = ((si2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                ArrayList arrayList = ((ymc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            anc ancVar = (anc) obj4;
                            if (ancVar.b()) {
                                document = ancVar.g;
                            }
                        } else {
                            long j2 = Long.MAX_VALUE;
                            anc ancVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                anc ancVar3 = (anc) arrayList.get(i8);
                                if (ancVar3.k < j2 && bnc.C0(ancVar3.m)) {
                                    j2 = ancVar3.k;
                                    ancVar2 = ancVar3;
                                }
                            }
                            document = ancVar2 != null ? ancVar2.g : ((anc) arrayList.get(0)).g;
                        }
                    }
                }
                if (document != null) {
                    ze4.H(photoViewer.U);
                    File L = ze4.L(document, null, false, true);
                    if (L == null || !L.exists()) {
                        ze4.H(photoViewer.U);
                        L = ze4.L(document, null, true, true);
                    }
                    if (L == null || !L.exists()) {
                        ArrayList arrayList2 = new ArrayList();
                        e97Var3.f3 = document;
                        arrayList2.add(e97Var3);
                        MediaController.i0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new ag1(photoViewer, b3));
                    } else {
                        MediaController.g0(L.toString(), photoViewer.E, 1, null, null, new ng8(photoViewer, 1 == true ? 1 : 0));
                    }
                    photoViewer.p0.U(null, null);
                    break;
                }
                break;
            case 25:
                ap2 ap2Var = (ap2) obj3;
                fkc fkcVar = (fkc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z3 = ap2Var.P1;
                if (chat2 != null && !ne2.w(27, chat2)) {
                    z = true;
                }
                ap2Var.T0(fkcVar, z3, z);
                break;
            case 26:
                yv2 yv2Var = (yv2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                rj.L((Context) obj2, ag6.M0(2131745757, null), ag6.a0(null, null, 2131745758, user.first_name), ag6.M0(2131745789, null), new ov2(yv2Var, user, 1 == true ? 1 : 0), yv2Var.r).o();
                break;
            case 27:
                bw3 bw3Var = (bw3) obj3;
                wt0 wt0Var = (wt0) obj2;
                kf7 kf7Var = (kf7) obj;
                try {
                    charSequence = ((ClipboardManager) bw3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(bw3Var.getContext());
                } catch (Exception e) {
                    ef4.g(e, true);
                }
                if (charSequence != null) {
                    wt0Var.setText(charSequence);
                    wt0Var.setSelection(0, wt0Var.getText().length());
                }
                kf7Var.run();
                break;
            case 28:
                pw3 pw3Var = (pw3) obj3;
                bua buaVar = (bua) obj2;
                hvb hvbVar5 = (hvb) obj;
                iw3 iw3Var = pw3Var.a;
                c51 c51Var = pw3Var.b;
                if (c51Var.isEnabled() && c51Var.getAlpha() >= 0.5f) {
                    if (pw3Var.n) {
                        iw3Var.m();
                        ny5 ny5Var4 = new ny5(buaVar, hvbVar5, c51Var, false, false, true);
                        ny5Var4.o0 = pl.M(280.0f);
                        iw3Var.o(null, new j77(ny5Var4, iw3Var));
                        ny5Var4.k0 = true;
                        ny5Var4.c0();
                        break;
                    } else if (pw3Var.e) {
                        if (pw3Var.y) {
                            pw3Var.m(true);
                            pw3Var.y = false;
                            pw3Var.r();
                        }
                        pw3Var.z();
                        break;
                    } else {
                        pw3Var.B(1);
                        boolean isFocused = iw3Var.isFocused();
                        pw3Var.d.B(iw3Var.length() > 0, false);
                        iw3Var.requestFocus();
                        if (!isFocused) {
                            iw3Var.setSelection(iw3Var.length());
                            break;
                        }
                    }
                }
                break;
            default:
                ws6 ws6Var = (ws6) obj2;
                yw4 yw4Var = (yw4) obj;
                cx4 cx4Var = ((ww4) obj3).c;
                ArrayList arrayList3 = cx4Var.k0;
                if (arrayList3.contains(ws6Var)) {
                    arrayList3.remove(ws6Var);
                } else if (arrayList3.size() + 1 > cx4Var.S) {
                    int i9 = -cx4Var.O;
                    cx4Var.O = i9;
                    pl.C3(i9, yw4Var, null);
                    wx0.E.a();
                    break;
                } else {
                    arrayList3.add(ws6Var);
                }
                pl.X3(cx4Var.d);
                cx4Var.k();
                break;
        }
    }
}
