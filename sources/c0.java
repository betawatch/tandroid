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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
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
        t97 t97Var;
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
                rtb rtbVar = (rtb) obj;
                a61 a61Var = f0Var.W1;
                if (a61Var.e0 && !a61Var.R) {
                    if (f0Var.T0()) {
                        f0Var.dismiss();
                        break;
                    } else {
                        a61Var.setLoading(true);
                        TL_aicompose.saveTone savetone = new TL_aicompose.saveTone();
                        savetone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                        ConnectionsManager.getInstance(f0Var.a).sendRequestTyped(savetone, new pc(false ? (byte) 1 : (byte) 0), new p((Object) f0Var, (Object) rtbVar, (Object) aiComposeTone, (byte) (1 == true ? 1 : 0)));
                        break;
                    }
                }
                break;
            case 1:
                new sz((Context) obj2, null, null, (sy4) obj).show();
                ((j9) obj3).dismiss();
                break;
            case 2:
                lka.k0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = yg7.e1().edit();
                edit.putInt("mapPreviewType", lka.k0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                break;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((oj) obj2).y(-1, 0, true);
                ((ky0) ((rfd) obj).a).w0.run();
                break;
            case 4:
                bd bdVar = (bd) obj2;
                mj mjVar = (mj) obj;
                pd pdVar = ((pd[]) obj3)[0];
                if (pdVar != null) {
                    pdVar.setOnDismissListener(null);
                }
                bdVar.run();
                mjVar.a(((l5) view).getAccountNumber());
                break;
            case 5:
                s29 s29Var = (s29) obj3;
                xx0 xx0Var = (xx0) obj;
                SharedPreferences.Editor edit2 = yg7.e1().edit();
                edit2.putBoolean("proxy_enabled", true);
                s29Var.i(edit2);
                edit2.commit();
                lka.w1 = lka.a(new kka(s29Var));
                ConnectionsManager.setProxySettings(true, s29Var);
                ds7.e().k(ds7.D4, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).N().getLastFragment();
                if (lastFragment instanceof bw1) {
                    bw1 bw1Var = (bw1) lastFragment;
                    bw1Var.i6();
                    UndoView undoView = bw1Var.N3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        xx0Var.run();
                        break;
                    }
                }
                ds7.e().k(ds7.S4, 6, of6.M0(2131746324, null));
                xx0Var.run();
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.i0.k(false);
                ol.u1(oVar.i0.c0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                ol.g(str);
                new b41(mVar.f, null).k(false).k(true);
                break;
            case 7:
                sz szVar = (sz) obj3;
                boolean[] zArr = (boolean[]) obj2;
                rtb rtbVar2 = (rtb) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    wy4.c(szVar.a).e(szVar.O1, new st(szVar, zArr, rtbVar2, b4));
                    break;
                }
                break;
            case 8:
                d00 d00Var = (d00) obj3;
                int i = d00Var.a;
                sy4 sy4Var = d00Var.d2;
                new xwa((Context) obj2, (rtb) obj, i, sy4Var.d.title, sy4Var.h, false).show();
                d00Var.dismiss();
                break;
            case 9:
                d00 d00Var2 = (d00) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                rtb rtbVar3 = (rtb) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    wy4.c(d00Var2.a).e(d00Var2.P1, new st(d00Var2, zArr2, rtbVar3, b2));
                    break;
                }
                break;
            case 10:
                ((e30) obj3).n.M0((g30) obj2, (s87) obj);
                break;
            case 11:
                v41 v41Var = (v41) obj3;
                by5 I = by5.I(((bw1) obj2).getLayoutContainer(), (rtb) obj, v41Var.n);
                I.b(R.drawable.msg_cancel, of6.M0(2131753687, null), new u41(v41Var, 1 == true ? 1 : 0), true);
                I.H();
                if (v41Var.y != null) {
                    I.b(R.drawable.msg_settings, of6.M0(2131753688, null), new u41(v41Var, b4), false);
                }
                I.d0(ol.M(10.0f), ol.M(7.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 12:
                f81 f81Var = (f81) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                a81 a81Var = ((n81) obj2).d;
                long j = a81Var.b;
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                bundle.putInt("message_id", a81Var.g);
                eVar.presentFragment(new bw1(bundle));
                f81Var.f.G.dismiss();
                m8 m8Var = f81Var.a;
                if (m8Var != null) {
                    m8Var.d(true);
                    break;
                }
                break;
            case 13:
                dhb dhbVar = (dhb) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                w73 w73Var = (w73) obj;
                by5 by5Var = dhbVar.V0;
                if (by5Var == null || !by5Var.G()) {
                    vc1 vc1Var = new vc1(dhbVar, false ? (byte) 1 : (byte) 0);
                    boolean p = xgc.h(dhbVar.V).p();
                    vc1 vc1Var2 = p ? null : new vc1(dhbVar, 1 == true ? 1 : 0);
                    by5 I2 = by5.I(frameLayout, w73Var, dhbVar.T0);
                    dhbVar.V0 = I2;
                    I2.p(13, ol.M(200.0f), of6.N0("StoryPeriodHint"));
                    dhbVar.V0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = yc1.Q1;
                        if (i2 >= b3) {
                            by5 by5Var2 = dhbVar.V0;
                            by5Var2.s = (short) 0;
                            by5Var2.c0();
                            break;
                        } else {
                            int i3 = iArr[i2];
                            by5 by5Var3 = dhbVar.V0;
                            String N0 = i3 == Integer.MAX_VALUE ? of6.N0("StoryPeriodKeep") : of6.G(i3 / 3600, "Hours", new Object[0]);
                            int i4 = wtb.E8;
                            by5Var3.a(0, null, N0, null, i4, i4, new ge((Object) vc1Var, i3, (byte) 11));
                            by5Var3.P((p || i3 == 86400 || i3 == Integer.MAX_VALUE) ? null : new ge((Object) vc1Var2, i3, (byte) 12));
                            if (dhbVar.X0 == i2) {
                                dhbVar.V0.O();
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
                s87 s87Var = (s87) obj;
                if (bw1Var2.getParentActivity() != null) {
                    if (bw1Var2.d1.getVisibility() != 0 || zmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || zmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || zmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || zmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || zmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || zmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || zmb.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        bw1Var2.a0.v0(keyboardInlineButton, s87Var, s87Var, null);
                        break;
                    }
                }
                break;
            case 15:
                ((bw1) obj3).Ma((gg0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                break;
            case 16:
                ((bw1) obj3).K8((boolean[]) obj2, (Context) obj);
                break;
            case 17:
                x89 x89Var = (x89) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (x89Var == null || x89Var.x) {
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
                    eVar2.getNotificationCenter().k(203, Long.valueOf(ld2Var.w.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new xu1(lv1Var, chat, false ? (byte) 1 : (byte) 0), null);
                break;
            case 20:
                w22 w22Var2 = (w22) obj3;
                e eVar3 = (e) obj2;
                rtb rtbVar4 = (rtb) obj;
                e eVar4 = w22Var2.k1;
                int i5 = w22Var2.N2;
                y12 y12Var = w22Var2.R1;
                qy1 qy1Var = w22Var2.m1;
                long i6 = qy1Var != null ? qy1Var.i() : 0L;
                w22Var2.W1 = i6;
                y12Var.setEffect(i6);
                if (w22Var2.L0 - w22Var2.M0 < 0) {
                    ol.A3(w22Var2.A0);
                    ol.A3(w22Var2.B0);
                    try {
                        y12Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!yg7.s1(i5).L3() && yg7.s1(i5).l4.r1.f() > w22Var2.M0) {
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
                            rfd I3 = qj.I(w22Var2.getContext(), bw1Var3.a(), new h12(w22Var2, i6, false ? (byte) 1 : (byte) 0), rtbVar4);
                            w22Var2.n1 = I3 != null ? (ky0) I3.a : null;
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
                s87 s87Var2 = (s87) obj2;
                w22Var3.T0(!w22Var3.h1, true);
                TLRPC.Message message = s87Var2.k;
                boolean z2 = w22Var3.h1;
                message.invert_media = z2;
                ((t97) obj).a(!z2, true);
                w22Var3.m1.d(s87Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = w22Var3.p1;
                if (chatAttachAlertPhotoLayout != null && (t97Var = chatAttachAlertPhotoLayout.s1) != null) {
                    t97Var.a(!w22Var3.h1, true);
                }
                w22Var3.m1.n(!w22Var3.h1);
                break;
            case 22:
                ua2 ua2Var = (ua2) obj3;
                q79[] q79VarArr = (q79[]) obj2;
                rfd rfdVar = (rfd) obj;
                Integer num = (Integer) view.getTag();
                q79VarArr[0].a(num.intValue() == 0);
                q79VarArr[1].a(num.intValue() == 1);
                ua2Var.K0 = num.intValue() == 1;
                ((ky0) rfdVar.a).w0.run();
                ua2Var.u0(true, true);
                break;
            case 23:
                th2 th2Var = (th2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                mi7 mi7Var = (mi7) obj;
                a61 a61Var2 = th2Var.T1;
                if (!a61Var2.R) {
                    a61Var2.setLoading(true);
                    TL_account.updateConnectedBot updateconnectedbot = new TL_account.updateConnectedBot();
                    updateconnectedbot.deleted = true;
                    updateconnectedbot.bot = yg7.s1(th2Var.a).o1(tL_connectedBot.bot_id);
                    updateconnectedbot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(th2Var.a).sendRequest(updateconnectedbot, new xl(th2Var, mi7Var, (byte) 24));
                    break;
                }
                break;
            case 24:
                s87 s87Var3 = (s87) obj2;
                PhotoViewer photoViewer = ((si2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.e9;
                ArrayList arrayList = ((ilc) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            klc klcVar = (klc) obj4;
                            if (klcVar.b()) {
                                document = klcVar.g;
                            }
                        } else {
                            long j2 = Long.MAX_VALUE;
                            klc klcVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                klc klcVar3 = (klc) arrayList.get(i8);
                                if (klcVar3.k < j2 && llc.C0(klcVar3.m)) {
                                    j2 = klcVar3.k;
                                    klcVar2 = klcVar3;
                                }
                            }
                            document = klcVar2 != null ? klcVar2.g : ((klc) arrayList.get(0)).g;
                        }
                    }
                }
                if (document != null) {
                    pe4.H(photoViewer.U);
                    File L = pe4.L(document, null, false, true);
                    if (L == null || !L.exists()) {
                        pe4.H(photoViewer.U);
                        L = pe4.L(document, null, true, true);
                    }
                    if (L == null || !L.exists()) {
                        ArrayList arrayList2 = new ArrayList();
                        s87Var3.f3 = document;
                        arrayList2.add(s87Var3);
                        MediaController.h0(photoViewer.E, k5.a(photoViewer.U), arrayList2, new ag1(photoViewer, b3));
                    } else {
                        MediaController.f0(L.toString(), photoViewer.E, 1, null, null, new ef8(photoViewer, 1 == true ? 1 : 0));
                    }
                    photoViewer.p0.U(null, null);
                    break;
                }
                break;
            case 25:
                zo2 zo2Var = (zo2) obj3;
                pic picVar = (pic) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z3 = zo2Var.P1;
                if (chat2 != null && !ne2.w(27, chat2)) {
                    z = true;
                }
                zo2Var.T0(picVar, z3, z);
                break;
            case 26:
                yv2 yv2Var = (yv2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                qj.L((Context) obj2, of6.M0(2131745800, null), of6.a0(null, null, 2131745801, user.first_name), of6.M0(2131745832, null), new ov2(yv2Var, user, 1 == true ? 1 : 0), yv2Var.r).o();
                break;
            case 27:
                zv3 zv3Var = (zv3) obj3;
                vt0 vt0Var = (vt0) obj2;
                ye7 ye7Var = (ye7) obj;
                try {
                    charSequence = ((ClipboardManager) zv3Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(zv3Var.getContext());
                } catch (Exception e) {
                    ue4.g(e, true);
                }
                if (charSequence != null) {
                    vt0Var.setText(charSequence);
                    vt0Var.setSelection(0, vt0Var.getText().length());
                }
                ye7Var.run();
                break;
            case 28:
                nw3 nw3Var = (nw3) obj3;
                osa osaVar = (osa) obj2;
                rtb rtbVar5 = (rtb) obj;
                gw3 gw3Var = nw3Var.a;
                b51 b51Var = nw3Var.b;
                if (b51Var.isEnabled() && b51Var.getAlpha() >= 0.5f) {
                    if (nw3Var.n) {
                        gw3Var.m();
                        by5 by5Var4 = new by5(osaVar, rtbVar5, b51Var, false, false, true);
                        by5Var4.i0 = ol.M(280.0f);
                        gw3Var.o(null, new x67(by5Var4, gw3Var));
                        by5Var4.f0 = true;
                        by5Var4.c0();
                        break;
                    } else if (nw3Var.e) {
                        if (nw3Var.y) {
                            nw3Var.m(true);
                            nw3Var.y = false;
                            nw3Var.r();
                        }
                        nw3Var.z();
                        break;
                    } else {
                        nw3Var.B(1);
                        boolean isFocused = gw3Var.isFocused();
                        nw3Var.d.A(gw3Var.length() > 0, false);
                        gw3Var.requestFocus();
                        if (!isFocused) {
                            gw3Var.setSelection(gw3Var.length());
                            break;
                        }
                    }
                }
                break;
            default:
                ks6 ks6Var = (ks6) obj2;
                nw4 nw4Var = (nw4) obj;
                rw4 rw4Var = ((lw4) obj3).c;
                ArrayList arrayList3 = rw4Var.k0;
                if (arrayList3.contains(ks6Var)) {
                    arrayList3.remove(ks6Var);
                } else if (arrayList3.size() + 1 > rw4Var.S) {
                    int i9 = -rw4Var.O;
                    rw4Var.O = i9;
                    ol.B3(i9, nw4Var, null);
                    vx0.E.a();
                    break;
                } else {
                    arrayList3.add(ks6Var);
                }
                ol.W3(rw4Var.d);
                rw4Var.k();
                break;
        }
    }
}
