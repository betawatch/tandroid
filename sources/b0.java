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
import org.telegram.tlgen.TLMethod_account_updateConnectedBot;
import org.telegram.tlgen.TLMethod_aicompose_saveTone;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.m;
import org.telegram.ui.o;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        y42 y42Var;
        boolean R0;
        ri7 ri7Var;
        TLRPC.Document document;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 2;
        byte b4 = 4;
        CharSequence charSequence = null;
        r8 = false;
        boolean z = false;
        Object obj = this.d;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 0:
                e0 e0Var = (e0) obj3;
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj2;
                z6c z6cVar = (z6c) obj;
                d81 d81Var = e0Var.Z1;
                if (d81Var.h0 && !d81Var.U) {
                    if (e0Var.U0()) {
                        e0Var.dismiss();
                        break;
                    } else {
                        d81Var.setLoading(true);
                        TLMethod_aicompose_saveTone tLMethod_aicompose_saveTone = new TLMethod_aicompose_saveTone();
                        tLMethod_aicompose_saveTone.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(tLMethod_aicompose_saveTone, new oc(false ? (byte) 1 : (byte) 0), new o((Object) e0Var, (Object) z6cVar, (Object) aiComposeTone, (byte) (1 == true ? 1 : 0)));
                        break;
                    }
                }
                break;
            case 1:
                new k10((Context) obj2, null, null, (g55) obj).show();
                ((m9) obj3).dismiss();
                break;
            case 2:
                xwa.j0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = cq7.g1().edit();
                edit.putInt("mapPreviewType", xwa.j0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                break;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((cl) obj2).B(-1, 0, true);
                ((h01) ((wvd) obj).b).z0.run();
                break;
            case 4:
                ge geVar = (ge) obj2;
                al alVar = (al) obj;
                ef efVar = ((ef[]) obj3)[0];
                if (efVar != null) {
                    efVar.setOnDismissListener(null);
                }
                geVar.run();
                alVar.a(((l5) view).getAccountNumber());
                break;
            case 5:
                ce9 ce9Var = (ce9) obj3;
                uz0 uz0Var = (uz0) obj;
                SharedPreferences.Editor edit2 = cq7.g1().edit();
                edit2.putBoolean("proxy_enabled", true);
                ce9Var.i(edit2);
                edit2.commit();
                xwa.x1 = xwa.a(new wwa(ce9Var));
                ConnectionsManager.setProxySettings(true, ce9Var);
                v28.e().k(v28.J4, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).O().getLastFragment();
                if (lastFragment instanceof wx1) {
                    wx1 wx1Var = (wx1) lastFragment;
                    wx1Var.o6();
                    UndoView undoView = wx1Var.R3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        uz0Var.run();
                        break;
                    }
                }
                v28.e().k(v28.Y4, 6, uo6.M0(2131746174, null));
                uz0Var.run();
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.l0.k(false);
                cn.x1(oVar.l0.f0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                cn.g(str);
                new b61(mVar.f, null).k(false).k(true);
                break;
            case 7:
                k10 k10Var = (k10) obj3;
                boolean[] zArr = (boolean[]) obj2;
                z6c z6cVar2 = (z6c) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    k55.c(k10Var.a).e(k10Var.R1, new se(k10Var, zArr, z6cVar2, b2));
                    break;
                }
                break;
            case 8:
                v10 v10Var = (v10) obj3;
                int i = v10Var.a;
                g55 g55Var = v10Var.g2;
                new q9b((Context) obj2, (z6c) obj, i, g55Var.d.title, g55Var.h, false).show();
                v10Var.dismiss();
                break;
            case 9:
                v10 v10Var2 = (v10) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                z6c z6cVar3 = (z6c) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    k55.c(v10Var2.a).e(v10Var2.S1, new se(v10Var2, zArr2, z6cVar3, b4));
                    break;
                }
                break;
            case 10:
                ((z40) obj3).n.N0((b50) obj2, (qh7) obj);
                break;
            case 11:
                v61 v61Var = (v61) obj3;
                d76 I = d76.I(((wx1) obj2).getLayoutContainer(), (z6c) obj, v61Var.n);
                I.b(R.drawable.msg_cancel, uo6.M0(2131753656, null), new u61(v61Var, 1 == true ? 1 : 0), true);
                I.H();
                if (v61Var.y != null) {
                    I.b(R.drawable.msg_settings, uo6.M0(2131753657, null), new u61(v61Var, b3), false);
                }
                I.d0(cn.M(10.0f), cn.M(7.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 12:
                ja1 ja1Var = (ja1) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                ea1 ea1Var = ((ra1) obj2).d;
                long j = ea1Var.b;
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                bundle.putInt("message_id", ea1Var.g);
                eVar.presentFragment(new wx1(bundle));
                ja1Var.f.J.dismiss();
                o8 o8Var = ja1Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 13:
                kub kubVar = (kub) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                ab3 ab3Var = (ab3) obj;
                d76 d76Var = kubVar.Y0;
                if (d76Var == null || !d76Var.G()) {
                    xe1 xe1Var = new xe1(kubVar, false ? (byte) 1 : (byte) 0);
                    boolean p = yuc.h(kubVar.b0).p();
                    xe1 xe1Var2 = p ? null : new xe1(kubVar, 1 == true ? 1 : 0);
                    d76 I2 = d76.I(frameLayout, ab3Var, kubVar.W0);
                    kubVar.Y0 = I2;
                    byte b5 = 13;
                    I2.p(13, cn.M(200.0f), uo6.N0("StoryPeriodHint"));
                    kubVar.Y0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = bf1.T1;
                        if (i2 >= 4) {
                            d76 d76Var2 = kubVar.Y0;
                            d76Var2.s = (short) 0;
                            d76Var2.c0();
                            break;
                        } else {
                            int i3 = iArr[i2];
                            d76 d76Var3 = kubVar.Y0;
                            String N0 = i3 == Integer.MAX_VALUE ? uo6.N0("StoryPeriodKeep") : uo6.G(i3 / 3600, "Hours", new Object[0]);
                            int i4 = d7c.y8;
                            d76Var3.a(0, null, N0, null, i4, i4, new cf((Object) xe1Var, i3, (byte) 12));
                            d76Var3.P((p || i3 == 86400 || i3 == Integer.MAX_VALUE) ? null : new cf(xe1Var2, i3, b5));
                            if (kubVar.a1 == i2) {
                                kubVar.Y0.O();
                            }
                            i2++;
                        }
                    }
                }
                break;
            case 14:
                wx1 wx1Var2 = (wx1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                qh7 qh7Var = (qh7) obj;
                if (wx1Var2.getParentActivity() != null) {
                    if (wx1Var2.h1.getVisibility() != 0 || i0c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || i0c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || i0c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || i0c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || i0c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || i0c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || i0c.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        wx1Var2.e0.w0(keyboardInlineButton, qh7Var, qh7Var, null);
                        break;
                    }
                }
                break;
            case 15:
                ((wx1) obj3).Ua((di0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                break;
            case 16:
                ((wx1) obj3).S8((boolean[]) obj2, (Context) obj);
                break;
            case 17:
                jk9 jk9Var = (jk9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (jk9Var == null || jk9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    break;
                }
                break;
            case 18:
                ((wx1) obj3).U8((lu1) obj2, (boolean[]) obj);
                break;
            case 19:
                gx1 gx1Var = (gx1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                dg2 dg2Var = (dg2) obj;
                e eVar2 = gx1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (dg2Var.s != null) {
                    eVar2.getNotificationCenter().k(v28.l3, Long.valueOf(dg2Var.s.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new rw1(gx1Var, chat, false ? (byte) 1 : (byte) 0), null);
                break;
            case 20:
                y42 y42Var2 = (y42) obj3;
                e eVar3 = (e) obj2;
                z6c z6cVar4 = (z6c) obj;
                e eVar4 = y42Var2.n1;
                int i5 = y42Var2.Q2;
                a42 a42Var = y42Var2.U1;
                r02 r02Var = y42Var2.p1;
                long i6 = r02Var != null ? r02Var.i() : 0L;
                y42Var2.Z1 = i6;
                a42Var.setEffect(i6);
                if (y42Var2.O0 - y42Var2.P0 < 0) {
                    cn.D3(y42Var2.D0);
                    cn.D3(y42Var2.E0);
                    try {
                        a42Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!cq7.w1(i5).S3() && cq7.w1(i5).r4.w1.f() > y42Var2.P0) {
                        y42Var2.b1(eVar3);
                    }
                    r02 r02Var2 = y42Var2.p1;
                    if (r02Var2 != null) {
                        r02Var2.f(false);
                        y42Var2.p1 = null;
                        break;
                    }
                } else {
                    if (y42Var2.O2 == null && (eVar4 instanceof wx1)) {
                        wx1 wx1Var3 = (wx1) eVar4;
                        if (wx1Var3.c8()) {
                            wvd I3 = el.I(y42Var2.getContext(), wx1Var3.a(), new j32(y42Var2, i6, false ? (byte) 1 : (byte) 0), z6cVar4);
                            y42Var2.q1 = I3 != null ? (h01) I3.b : null;
                            y42Var = y42Var2;
                            y42Var.T0(false, false);
                            break;
                        }
                    }
                    m42 m42Var = y42Var2.K1;
                    if (m42Var == y42Var2.s1 || m42Var == y42Var2.z1) {
                        y42Var = y42Var2;
                        R0 = y42Var.R0(true, 0, 0, i6, y42Var2.w0());
                    } else {
                        if (!m42Var.W(true, 0, 0, i6, y42Var2.w0())) {
                            y42Var2.I4 = true;
                            y42Var2.dismiss();
                        }
                        y42Var = y42Var2;
                        R0 = false;
                    }
                    r02 r02Var3 = y42Var.p1;
                    if (r02Var3 != null) {
                        r02Var3.f(!R0);
                        y42Var.p1 = null;
                    }
                    y42Var.T0(false, false);
                }
                break;
            case 21:
                y42 y42Var3 = (y42) obj3;
                qh7 qh7Var2 = (qh7) obj2;
                y42Var3.T0(!y42Var3.k1, true);
                TLRPC.Message message = qh7Var2.k;
                boolean z2 = y42Var3.k1;
                message.invert_media = z2;
                ((ri7) obj).a(!z2, true);
                y42Var3.p1.d(qh7Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = y42Var3.s1;
                if (chatAttachAlertPhotoLayout != null && (ri7Var = chatAttachAlertPhotoLayout.B1) != null) {
                    ri7Var.a(!y42Var3.k1, true);
                }
                y42Var3.p1.n(!y42Var3.k1);
                break;
            case 22:
                id2 id2Var = (id2) obj3;
                bj9[] bj9VarArr = (bj9[]) obj2;
                wvd wvdVar = (wvd) obj;
                Integer num = (Integer) view.getTag();
                bj9VarArr[0].a(num.intValue() == 0);
                bj9VarArr[1].a(num.intValue() == 1);
                id2Var.O0 = num.intValue() == 1;
                ((h01) wvdVar.b).z0.run();
                id2Var.C0(true, true);
                break;
            case 23:
                sk2 sk2Var = (sk2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                pr7 pr7Var = (pr7) obj;
                d81 d81Var2 = sk2Var.W1;
                if (!d81Var2.U) {
                    d81Var2.setLoading(true);
                    TLMethod_account_updateConnectedBot tLMethod_account_updateConnectedBot = new TLMethod_account_updateConnectedBot();
                    tLMethod_account_updateConnectedBot.deleted = true;
                    tLMethod_account_updateConnectedBot.bot = cq7.w1(sk2Var.a).s1(tL_connectedBot.bot_id);
                    tLMethod_account_updateConnectedBot.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(sk2Var.a).sendRequest(tLMethod_account_updateConnectedBot, new ln(sk2Var, pr7Var, (byte) 24));
                    break;
                }
                break;
            case 24:
                qh7 qh7Var3 = (qh7) obj2;
                PhotoViewer photoViewer = ((rl2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.i9;
                ArrayList arrayList = ((x0d) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            z0d z0dVar = (z0d) obj4;
                            if (z0dVar.b()) {
                                document = z0dVar.g;
                            }
                        } else {
                            long j2 = Long.MAX_VALUE;
                            z0d z0dVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                z0d z0dVar3 = (z0d) arrayList.get(i8);
                                if (z0dVar3.k < j2 && a1d.D0(z0dVar3.m)) {
                                    j2 = z0dVar3.k;
                                    z0dVar2 = z0dVar3;
                                }
                            }
                            document = z0dVar2 != null ? z0dVar2.g : ((z0d) arrayList.get(0)).g;
                        }
                    }
                }
                if (document != null) {
                    mk4.I(photoViewer.X);
                    File M = mk4.M(document, null, false, true);
                    if (M == null || !M.exists()) {
                        mk4.I(photoViewer.X);
                        M = mk4.M(document, null, true, true);
                    }
                    if (M == null || !M.exists()) {
                        ArrayList arrayList2 = new ArrayList();
                        qh7Var3.n3 = document;
                        arrayList2.add(qh7Var3);
                        MediaController.d0(photoViewer.H, k5.a(photoViewer.X), arrayList2, new ci1(photoViewer, b4));
                    } else {
                        MediaController.b0(M.toString(), photoViewer.H, 1, null, null, new bq8(photoViewer, 1 == true ? 1 : 0));
                    }
                    photoViewer.s0.U(null, null);
                    break;
                }
                break;
            case 25:
                as2 as2Var = (as2) obj3;
                cxc cxcVar = (cxc) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z3 = as2Var.S1;
                if (chat2 != null && !fh2.w(27, chat2)) {
                    z = true;
                }
                as2Var.U0(cxcVar, z3, z);
                break;
            case 26:
                zy2 zy2Var = (zy2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                el.L((Context) obj2, uo6.M0(2131745647, null), uo6.a0(null, null, 2131745648, user.first_name), uo6.M0(2131745679, null), new py2(zy2Var, user, 1 == true ? 1 : 0), zy2Var.r).o();
                break;
            case 27:
                r04 r04Var = (r04) obj3;
                ad adVar = (ad) obj2;
                bo7 bo7Var = (bo7) obj;
                try {
                    charSequence = ((ClipboardManager) r04Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(r04Var.getContext());
                } catch (Exception e) {
                    rk4.g(e, true);
                }
                if (charSequence != null) {
                    adVar.setText(charSequence);
                    adVar.setSelection(0, adVar.getText().length());
                }
                bo7Var.run();
                break;
            case 28:
                e14 e14Var = (e14) obj3;
                j5b j5bVar = (j5b) obj2;
                z6c z6cVar5 = (z6c) obj;
                y04 y04Var = e14Var.a;
                b71 b71Var = e14Var.b;
                if (b71Var.isEnabled() && b71Var.getAlpha() >= 0.5f) {
                    if (e14Var.n) {
                        y04Var.m();
                        d76 d76Var4 = new d76(j5bVar, z6cVar5, b71Var, false, false, true);
                        d76Var4.p0 = cn.M(280.0f);
                        y04Var.o(null, new wf7(d76Var4, y04Var));
                        d76Var4.l0 = true;
                        d76Var4.c0();
                        break;
                    } else if (e14Var.e) {
                        if (e14Var.y) {
                            e14Var.m(true);
                            e14Var.y = false;
                            e14Var.r();
                        }
                        e14Var.z();
                        break;
                    } else {
                        e14Var.B(1);
                        boolean isFocused = y04Var.isFocused();
                        e14Var.d.B(y04Var.length() > 0, false);
                        y04Var.requestFocus();
                        if (!isFocused) {
                            y04Var.setSelection(y04Var.length());
                            break;
                        }
                    }
                }
                break;
            default:
                l17 l17Var = (l17) obj2;
                c35 c35Var = (c35) obj;
                g35 g35Var = ((a35) obj3).c;
                ArrayList arrayList3 = g35Var.n0;
                if (arrayList3.contains(l17Var)) {
                    arrayList3.remove(l17Var);
                } else if (arrayList3.size() + 1 > g35Var.V) {
                    int i9 = -g35Var.R;
                    g35Var.R = i9;
                    cn.E3(i9, c35Var, null);
                    sz0.H.a();
                    break;
                } else {
                    arrayList3.add(l17Var);
                }
                cn.Z3(g35Var.d);
                g35Var.k();
                break;
        }
    }
}
