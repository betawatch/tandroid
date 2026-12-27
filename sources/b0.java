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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        s42 s42Var;
        boolean R0;
        ii7 ii7Var;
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
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj2;
                bqd bqdVar = (bqd) obj;
                y71 y71Var = e0Var.Z1;
                if (y71Var.h0 && !y71Var.U) {
                    if (e0Var.U0()) {
                        e0Var.dismiss();
                        break;
                    } else {
                        y71Var.setLoading(true);
                        uuc uucVar = new uuc();
                        uucVar.tone = TL_aicompose.InputAiComposeTone.from(aiComposeTone);
                        ConnectionsManager.getInstance(e0Var.a).sendRequestTyped(uucVar, new oc(false ? (byte) 1 : (byte) 0), new o((Object) e0Var, (Object) bqdVar, (Object) aiComposeTone, (byte) (1 == true ? 1 : 0)));
                        break;
                    }
                }
                break;
            case 1:
                new i10((Context) obj2, null, null, (c55) obj).show();
                ((m9) obj3).dismiss();
                break;
            case 2:
                pwa.j0 = ((Integer) ((ArrayList) obj3).get(((Integer) view.getTag()).intValue())).intValue();
                SharedPreferences.Editor edit = wp7.g1().edit();
                edit.putInt("mapPreviewType", pwa.j0);
                edit.apply();
                ((Runnable) obj2).run();
                ((AlertDialog$Builder) obj).a.M0.run();
                break;
            case 3:
                ((boolean[]) obj3)[0] = false;
                ((bl) obj2).D(-1, 0, true);
                ((d01) ((xef) obj).b).z0.run();
                break;
            case 4:
                ge geVar = (ge) obj2;
                zk zkVar = (zk) obj;
                df dfVar = ((df[]) obj3)[0];
                if (dfVar != null) {
                    dfVar.setOnDismissListener(null);
                }
                geVar.run();
                zkVar.a(((l5) view).getAccountNumber());
                break;
            case 5:
                yd9 yd9Var = (yd9) obj3;
                qz0 qz0Var = (qz0) obj;
                SharedPreferences.Editor edit2 = wp7.g1().edit();
                edit2.putBoolean("proxy_enabled", true);
                yd9Var.i(edit2);
                edit2.commit();
                pwa.x1 = pwa.a(new owa(yd9Var));
                ConnectionsManager.setProxySettings(true, yd9Var);
                q28.e().k(q28.J4, new Object[0]);
                e lastFragment = ((LaunchActivity) obj2).O().getLastFragment();
                if (lastFragment instanceof qx1) {
                    qx1 qx1Var = (qx1) lastFragment;
                    qx1Var.o6();
                    UndoView undoView = qx1Var.R3;
                    if (undoView != null) {
                        undoView.j(87, 0L, null);
                        qz0Var.run();
                        break;
                    }
                }
                q28.e().k(q28.Y4, 6, oo6.M0(2131746174, null));
                qz0Var.run();
            case 6:
                o oVar = (o) obj3;
                String str = (String) obj2;
                m mVar = (m) obj;
                oVar.l0.k(false);
                an.x1(oVar.l0.f0);
                if (TextUtils.isEmpty(str)) {
                    str = "about:blank";
                }
                an.g(str);
                new w51(mVar.f, null).k(false).k(true);
                break;
            case 7:
                i10 i10Var = (i10) obj3;
                boolean[] zArr = (boolean[]) obj2;
                bqd bqdVar2 = (bqd) obj;
                if (!zArr[0]) {
                    zArr[0] = true;
                    g55.c(i10Var.a).e(i10Var.R1, new ho7(i10Var, zArr, bqdVar2, b3));
                    break;
                }
                break;
            case 8:
                t10 t10Var = (t10) obj3;
                int i = t10Var.a;
                c55 c55Var = t10Var.g2;
                new j9b((Context) obj2, (bqd) obj, i, c55Var.d.title, c55Var.h, false).show();
                t10Var.dismiss();
                break;
            case 9:
                t10 t10Var2 = (t10) obj3;
                boolean[] zArr2 = (boolean[]) obj2;
                bqd bqdVar3 = (bqd) obj;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    g55.c(t10Var2.a).e(t10Var2.S1, new ho7(t10Var2, zArr2, bqdVar3, (byte) 5));
                    break;
                }
                break;
            case 10:
                ((x40) obj3).n.N0((z40) obj2, (hh7) obj);
                break;
            case 11:
                q61 q61Var = (q61) obj3;
                w66 I = w66.I(((qx1) obj2).getLayoutContainer(), (bqd) obj, q61Var.n);
                I.b(R.drawable.msg_cancel, oo6.M0(2131753656, null), new p61(q61Var, 1 == true ? 1 : 0), true);
                I.H();
                if (q61Var.y != null) {
                    I.b(R.drawable.msg_settings, oo6.M0(2131753657, null), new p61(q61Var, b2), false);
                }
                I.d0(an.M(10.0f), an.M(7.0f));
                I.s = (short) 0;
                I.c0();
                break;
            case 12:
                ea1 ea1Var = (ea1) obj3;
                e eVar = (e) obj;
                Bundle bundle = new Bundle();
                z91 z91Var = ((ma1) obj2).d;
                long j = z91Var.b;
                if (j > 0) {
                    bundle.putLong("user_id", j);
                } else {
                    bundle.putLong("chat_id", -j);
                }
                bundle.putInt("message_id", z91Var.g);
                eVar.presentFragment(new qx1(bundle));
                ea1Var.f.J.dismiss();
                o8 o8Var = ea1Var.a;
                if (o8Var != null) {
                    o8Var.d(true);
                    break;
                }
                break;
            case 13:
                dub dubVar = (dub) obj3;
                FrameLayout frameLayout = (FrameLayout) obj2;
                ta3 ta3Var = (ta3) obj;
                w66 w66Var = dubVar.Y0;
                if (w66Var == null || !w66Var.G()) {
                    se1 se1Var = new se1(dubVar, false ? (byte) 1 : (byte) 0);
                    boolean p = aee.h(dubVar.b0).p();
                    se1 se1Var2 = p ? null : new se1(dubVar, 1 == true ? 1 : 0);
                    w66 I2 = w66.I(frameLayout, ta3Var, dubVar.W0);
                    dubVar.Y0 = I2;
                    byte b4 = 13;
                    I2.p(13, an.M(200.0f), oo6.N0("StoryPeriodHint"));
                    dubVar.Y0.k();
                    int i2 = 0;
                    while (true) {
                        int[] iArr = we1.T1;
                        if (i2 >= 4) {
                            w66 w66Var2 = dubVar.Y0;
                            w66Var2.s = (short) 0;
                            w66Var2.c0();
                            break;
                        } else {
                            int i3 = iArr[i2];
                            w66 w66Var3 = dubVar.Y0;
                            String N0 = i3 == Integer.MAX_VALUE ? oo6.N0("StoryPeriodKeep") : oo6.G(i3 / 3600, "Hours", new Object[0]);
                            int i4 = fqd.y8;
                            w66Var3.a(0, null, N0, null, i4, i4, new bf((Object) se1Var, i3, (byte) 12));
                            w66Var3.P((p || i3 == 86400 || i3 == Integer.MAX_VALUE) ? null : new bf(se1Var2, i3, b4));
                            if (dubVar.a1 == i2) {
                                dubVar.Y0.O();
                            }
                            i2++;
                        }
                    }
                }
                break;
            case 14:
                qx1 qx1Var2 = (qx1) obj3;
                TL_keyboard.KeyboardInlineButton keyboardInlineButton = (TL_keyboard.KeyboardInlineButton) obj2;
                hh7 hh7Var = (hh7) obj;
                if (qx1Var2.getParentActivity() != null) {
                    if (qx1Var2.h1.getVisibility() != 0 || wpc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeSwitchInline.class) || wpc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeCallback.class) || wpc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeGame.class) || wpc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrl.class) || wpc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeBuy.class) || wpc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUrlAuth.class) || wpc.c(keyboardInlineButton, TL_keyboard.TL_inlineButtonTypeUserProfile.class)) {
                        qx1Var2.e0.w0(keyboardInlineButton, hh7Var, hh7Var, null);
                        break;
                    }
                }
                break;
            case 15:
                ((qx1) obj3).Xa((ai0) obj2, (TLRPC.ReactionCount) obj, 0.0f, 0.0f);
                break;
            case 16:
                ((qx1) obj3).V8((boolean[]) obj2, (Context) obj);
                break;
            case 17:
                ek9 ek9Var = (ek9) obj3;
                ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) obj2;
                int[] iArr2 = (int[]) obj;
                if (ek9Var == null || ek9Var.x) {
                    actionBarPopupWindow$ActionBarPopupWindowLayout.getSwipeBack().e(iArr2[0]);
                    break;
                }
                break;
            case 18:
                ((qx1) obj3).X8((fu1) obj2, (boolean[]) obj);
                break;
            case 19:
                ax1 ax1Var = (ax1) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj2;
                vf2 vf2Var = (vf2) obj;
                e eVar2 = ax1Var.a;
                eVar2.finishPreviewFragment();
                chat.left = false;
                if (vf2Var.s != null) {
                    eVar2.getNotificationCenter().k(q28.l3, Long.valueOf(vf2Var.s.e));
                }
                eVar2.getMessagesController().k(chat.id, eVar2.getUserConfig().f(), null, eVar2, false, new lw1(ax1Var, chat, false ? (byte) 1 : (byte) 0), null);
                break;
            case 20:
                s42 s42Var2 = (s42) obj3;
                e eVar3 = (e) obj2;
                bqd bqdVar4 = (bqd) obj;
                e eVar4 = s42Var2.n1;
                int i5 = s42Var2.Q2;
                u32 u32Var = s42Var2.U1;
                l02 l02Var = s42Var2.p1;
                long i6 = l02Var != null ? l02Var.i() : 0L;
                s42Var2.Z1 = i6;
                u32Var.setEffect(i6);
                if (s42Var2.O0 - s42Var2.P0 < 0) {
                    an.E3(s42Var2.D0);
                    an.E3(s42Var2.E0);
                    try {
                        u32Var.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    if (!wp7.w1(i5).T3() && wp7.w1(i5).r4.x1.f() > s42Var2.P0) {
                        s42Var2.b1(eVar3);
                    }
                    l02 l02Var2 = s42Var2.p1;
                    if (l02Var2 != null) {
                        l02Var2.f(false);
                        s42Var2.p1 = null;
                        break;
                    }
                } else {
                    if (s42Var2.O2 == null && (eVar4 instanceof qx1)) {
                        qx1 qx1Var3 = (qx1) eVar4;
                        if (qx1Var3.f8()) {
                            xef I3 = dl.I(s42Var2.getContext(), qx1Var3.a(), new d32(s42Var2, i6, false ? (byte) 1 : (byte) 0), bqdVar4);
                            s42Var2.q1 = I3 != null ? (d01) I3.b : null;
                            s42Var = s42Var2;
                            s42Var.T0(false, false);
                            break;
                        }
                    }
                    g42 g42Var = s42Var2.K1;
                    if (g42Var == s42Var2.s1 || g42Var == s42Var2.z1) {
                        s42Var = s42Var2;
                        R0 = s42Var.R0(true, 0, 0, i6, s42Var2.w0());
                    } else {
                        if (!g42Var.W(true, 0, 0, i6, s42Var2.w0())) {
                            s42Var2.I4 = true;
                            s42Var2.dismiss();
                        }
                        s42Var = s42Var2;
                        R0 = false;
                    }
                    l02 l02Var3 = s42Var.p1;
                    if (l02Var3 != null) {
                        l02Var3.f(!R0);
                        s42Var.p1 = null;
                    }
                    s42Var.T0(false, false);
                }
                break;
            case 21:
                s42 s42Var3 = (s42) obj3;
                hh7 hh7Var2 = (hh7) obj2;
                s42Var3.T0(!s42Var3.k1, true);
                TLRPC.Message message = hh7Var2.k;
                boolean z2 = s42Var3.k1;
                message.invert_media = z2;
                ((ii7) obj).a(!z2, true);
                s42Var3.p1.d(hh7Var2);
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = s42Var3.s1;
                if (chatAttachAlertPhotoLayout != null && (ii7Var = chatAttachAlertPhotoLayout.B1) != null) {
                    ii7Var.a(!s42Var3.k1, true);
                }
                s42Var3.p1.n(!s42Var3.k1);
                break;
            case 22:
                bd2 bd2Var = (bd2) obj3;
                wi9[] wi9VarArr = (wi9[]) obj2;
                xef xefVar = (xef) obj;
                Integer num = (Integer) view.getTag();
                wi9VarArr[0].a(num.intValue() == 0);
                wi9VarArr[1].a(num.intValue() == 1);
                bd2Var.O0 = num.intValue() == 1;
                ((d01) xefVar.b).z0.run();
                bd2Var.C0(true, true);
                break;
            case 23:
                kk2 kk2Var = (kk2) obj3;
                TL_account.TL_connectedBot tL_connectedBot = (TL_account.TL_connectedBot) obj2;
                jr7 jr7Var = (jr7) obj;
                y71 y71Var2 = kk2Var.W1;
                if (!y71Var2.U) {
                    y71Var2.setLoading(true);
                    stc stcVar = new stc();
                    stcVar.deleted = true;
                    stcVar.bot = wp7.w1(kk2Var.a).s1(tL_connectedBot.bot_id);
                    stcVar.recipients = new TL_account.TL_inputBusinessBotRecipients();
                    ConnectionsManager.getInstance(kk2Var.a).sendRequest(stcVar, new jn(kk2Var, jr7Var, (byte) 24));
                    break;
                }
                break;
            case 24:
                hh7 hh7Var3 = (hh7) obj2;
                PhotoViewer photoViewer = ((jl2) obj3).c.a;
                Drawable[] drawableArr = PhotoViewer.i9;
                ArrayList arrayList = ((zje) obj).d;
                if (arrayList.isEmpty()) {
                    document = null;
                } else {
                    int size = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 < size) {
                            Object obj4 = arrayList.get(i7);
                            i7++;
                            bke bkeVar = (bke) obj4;
                            if (bkeVar.b()) {
                                document = bkeVar.g;
                            }
                        } else {
                            long j2 = Long.MAX_VALUE;
                            bke bkeVar2 = null;
                            for (int i8 = 0; i8 < arrayList.size(); i8++) {
                                bke bkeVar3 = (bke) arrayList.get(i8);
                                if (bkeVar3.k < j2 && cke.D0(bkeVar3.m)) {
                                    j2 = bkeVar3.k;
                                    bkeVar2 = bkeVar3;
                                }
                            }
                            document = bkeVar2 != null ? bkeVar2.g : ((bke) arrayList.get(0)).g;
                        }
                    }
                }
                if (document != null) {
                    gk4.I(photoViewer.X);
                    File M = gk4.M(document, null, false, true);
                    if (M == null || !M.exists()) {
                        gk4.I(photoViewer.X);
                        M = gk4.M(document, null, true, true);
                    }
                    if (M == null || !M.exists()) {
                        ArrayList arrayList2 = new ArrayList();
                        hh7Var3.n3 = document;
                        arrayList2.add(hh7Var3);
                        MediaController.d0(photoViewer.H, k5.a(photoViewer.X), arrayList2, new xh1(photoViewer, b3));
                    } else {
                        MediaController.b0(M.toString(), photoViewer.H, 1, null, null, new wp8(photoViewer, 1 == true ? 1 : 0));
                    }
                    photoViewer.s0.U(null, null);
                    break;
                }
                break;
            case 25:
                tr2 tr2Var = (tr2) obj3;
                ege egeVar = (ege) obj2;
                TLRPC.Chat chat2 = (TLRPC.Chat) obj;
                boolean z3 = tr2Var.S1;
                if (chat2 != null && !xg2.w(27, chat2)) {
                    z = true;
                }
                tr2Var.U0(egeVar, z3, z);
                break;
            case 26:
                sy2 sy2Var = (sy2) obj3;
                TLRPC.User user = (TLRPC.User) obj;
                dl.L((Context) obj2, oo6.M0(2131745647, null), oo6.a0(null, null, 2131745648, user.first_name), oo6.M0(2131745679, null), new iy2(sy2Var, user, 1 == true ? 1 : 0), sy2Var.r).o();
                break;
            case 27:
                n04 n04Var = (n04) obj3;
                ad adVar = (ad) obj2;
                un7 un7Var = (un7) obj;
                try {
                    charSequence = ((ClipboardManager) n04Var.getContext().getSystemService("clipboard")).getPrimaryClip().getItemAt(0).coerceToText(n04Var.getContext());
                } catch (Exception e) {
                    lk4.g(e, true);
                }
                if (charSequence != null) {
                    adVar.setText(charSequence);
                    adVar.setSelection(0, adVar.getText().length());
                }
                un7Var.run();
                break;
            case 28:
                a14 a14Var = (a14) obj3;
                c5b c5bVar = (c5b) obj2;
                bqd bqdVar5 = (bqd) obj;
                u04 u04Var = a14Var.a;
                w61 w61Var = a14Var.b;
                if (w61Var.isEnabled() && w61Var.getAlpha() >= 0.5f) {
                    if (a14Var.n) {
                        u04Var.m();
                        w66 w66Var4 = new w66(c5bVar, bqdVar5, w61Var, false, false, true);
                        w66Var4.p0 = an.M(280.0f);
                        u04Var.o(null, new of7(w66Var4, u04Var));
                        w66Var4.l0 = true;
                        w66Var4.c0();
                        break;
                    } else if (a14Var.e) {
                        if (a14Var.y) {
                            a14Var.m(true);
                            a14Var.y = false;
                            a14Var.r();
                        }
                        a14Var.z();
                        break;
                    } else {
                        a14Var.B(1);
                        boolean isFocused = u04Var.isFocused();
                        a14Var.d.A(u04Var.length() > 0, false);
                        u04Var.requestFocus();
                        if (!isFocused) {
                            u04Var.setSelection(u04Var.length());
                            break;
                        }
                    }
                }
                break;
            default:
                f17 f17Var = (f17) obj2;
                x25 x25Var = (x25) obj;
                b35 b35Var = ((v25) obj3).c;
                ArrayList arrayList3 = b35Var.n0;
                if (arrayList3.contains(f17Var)) {
                    arrayList3.remove(f17Var);
                } else if (arrayList3.size() + 1 > b35Var.V) {
                    int i9 = -b35Var.R;
                    b35Var.R = i9;
                    an.F3(i9, x25Var, null);
                    oz0.H.a();
                    break;
                } else {
                    arrayList3.add(f17Var);
                }
                an.a4(b35Var.d);
                b35Var.k();
                break;
        }
    }
}
