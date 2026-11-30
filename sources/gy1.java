// default package

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import java.io.Serializable;
import java.util.ArrayList;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.c;
import org.telegram.ui.Components.f;
import org.telegram.ui.Components.l;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gy1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((qrc) this.b).a((om3) this.c);
                break;
            case 1:
                c cVar = (c) this.b;
                xrc xrcVar = (xrc) this.c;
                cVar.getClass();
                hl.C2(xrcVar);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.t1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    break;
                }
                break;
            case 2:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                break;
            case 3:
                l lVar = (l) this.b;
                io1 io1Var = (io1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController z = MediaController.z();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                if (z.I1) {
                    u20 u20Var = z.G1;
                    if (u20Var != null) {
                        h30 h30Var = u20Var.b;
                        h30Var.getClass();
                        h30.q();
                        if (h30Var.G == 5) {
                            long j = h30Var.j();
                            long max = Math.max(0L, Math.min(j, audioLeftMs));
                            long max2 = Math.max(max, Math.min(j, audioRightMs));
                            if (max2 - max >= Math.min(h30Var.c, j)) {
                                h30Var.r = max;
                                h30Var.s = max2;
                                d74 d74Var = h30Var.A;
                                if (d74Var != null) {
                                    d74Var.k1(max);
                                }
                                h30Var.f.getClass();
                                h30Var.m();
                                hl.d3(io1Var);
                                break;
                            }
                        }
                    }
                    tn8.q(audioRightMs, tn8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                    hl.d3(io1Var);
                } else if (z.k1 == null) {
                    hl.d3(io1Var);
                    break;
                } else {
                    z.N1.c(new zw4((Object) z, (Serializable) new dq6(zc4.A(1), System.currentTimeMillis() + "_" + zc4.s(null, z.g1), (byte) 0), audioLeftMs, audioRightMs, (Object) io1Var, (byte) 5));
                    break;
                }
            case 4:
                ((s12) this.b).b.removeView((ni5) this.c);
                break;
            case 5:
                s12 s12Var = (s12) this.b;
                e eVar = (e) this.c;
                s12Var.a(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 6:
                s12 s12Var2 = (s12) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!s12Var2.J && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    hl.F3(editTextBoldCursor);
                    break;
                }
                break;
            case 7:
                s12 s12Var3 = (s12) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((l12) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                s12Var3.y1(tL_attachMenuBot.bot_id, null, false, true);
                qu6 d0 = qu6.d0(s12Var3.G3);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.c(new aa7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    break;
                }
                break;
            case 8:
                s12 s12Var4 = (s12) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = (TLRPC.TL_attachMenuBot) this.c;
                qu6.d0(s12Var4.G3).H0(false, true, null);
                if (s12Var4.v2 == s12Var4.u2.get(tL_attachMenuBot2.bot_id)) {
                    s12Var4.B1(s12Var4.d2);
                    break;
                }
                break;
            case 9:
                c22 c22Var = (c22) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                c22Var.H = false;
                c22Var.I = arrayList;
                c22Var.S();
                break;
            case 10:
                o22 o22Var = (o22) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!o22Var.U) {
                    if (tL_error != null) {
                        o22Var.b.dismiss();
                        break;
                    } else {
                        hl.e3(o22Var.V, 60000L);
                        break;
                    }
                }
                break;
            case 11:
                o22 o22Var2 = (o22) this.b;
                w21 Q = new e31(o22Var2.b.c, o22Var2.a).Q(R.raw.contact_check, 36, hl.T2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                break;
            case 12:
                hl.d3(new gy1((f32) this.b, ((e32) this.c).run(), (byte) 13));
                break;
            case 13:
                ((f32) this.b).setStatus((CharSequence) this.c);
                break;
            case 14:
                y32 y32Var = (y32) this.b;
                String str = (String) this.c;
                y32Var.getClass();
                ArrayList arrayList2 = new ArrayList(y32Var.Y.w.e);
                if (y32Var.Y.w.f.isEmpty()) {
                    arrayList2.addAll(0, (ArrayList) y32Var.Y.w.h);
                }
                Utilities.g.c(new lg((Object) y32Var, (Object) str, !y32Var.S.isEmpty(), (Object) arrayList2, (byte) 8));
                break;
            case 15:
                y32 y32Var2 = (y32) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                z32 z32Var = y32Var2.Y;
                boolean z2 = z32Var.c0;
                n32 n32Var = z32Var.r;
                if (z2) {
                    xa9 adapter = n32Var.getAdapter();
                    y32 y32Var3 = z32Var.E;
                    if (adapter != y32Var3) {
                        n32Var.setAdapter(y32Var3);
                    }
                }
                y32Var2.s = arrayList3;
                y32Var2.f();
                break;
            case 16:
                m42 m42Var = (m42) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                s12 s12Var5 = m42Var.b;
                s12Var5.dismiss();
                s12Var5.Z1.presentFragment(cv1.fa(user.id));
                break;
            case 17:
                ls2.u(null, 2131742844, new e31((m42) this.b, (trb) this.c), R.raw.copy, 36);
                break;
            case 18:
                x42 x42Var = (x42) this.b;
                float[] fArr = (float[]) this.c;
                x42Var.g0(fArr[0], fArr[1]);
                break;
            case 19:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                k12 k12Var = (k12) this.c;
                boolean z3 = ChatAttachAlertPhotoLayout.x1;
                int currentItemTop = k12Var.getCurrentItemTop();
                int listTopPadding = k12Var.getListTopPadding();
                n52 n52Var = chatAttachAlertPhotoLayout.F;
                if (currentItemTop > hl.M(8.0f)) {
                    listTopPadding -= currentItemTop;
                }
                n52Var.scrollBy(0, listTopPadding);
                break;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.x1;
                x52 x52Var = chatAttachAlertPhotoLayout2.Q;
                if (x52Var != null) {
                    x52Var.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 21:
                j62 j62Var = (j62) this.b;
                k12 k12Var2 = (k12) this.c;
                int currentItemTop2 = k12Var2.getCurrentItemTop();
                int listTopPadding2 = k12Var2.getListTopPadding();
                fu fuVar = j62Var.r;
                if (currentItemTop2 > hl.M(7.0f)) {
                    listTopPadding2 -= currentItemTop2;
                }
                fuVar.scrollBy(0, listTopPadding2);
                break;
            case 22:
                a92 a92Var = (a92) this.b;
                hm hmVar = (hm) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(a92Var.h.getText());
                for (hm hmVar2 : (hm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), hm.class)) {
                    if (hmVar2 == hmVar) {
                        int editTextSelectionEnd = a92Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(hmVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(hmVar2);
                        a92Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        x82 x82Var = a92Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        x82Var.setSelection(editTextSelectionEnd);
                        break;
                    }
                }
                break;
            case 23:
                a92 a92Var2 = (a92) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (a92Var2.X == null || !tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    String str2 = tL_error2.text;
                    if (str2.equals("REACTIONS_TOO_MANY")) {
                        str2 = xd6.G(a92Var2.O, "ReactionMaxCountError", new Object[0]);
                    }
                    e31.b0(a92Var2).t(str2, null).j();
                    break;
                } else {
                    n89.f(-a92Var2.T, a92Var2.Y, a92Var2.X);
                    break;
                }
                break;
            case 24:
                y82 y82Var = (y82) this.b;
                hm hmVar3 = (hm) this.c;
                a92 a92Var3 = y82Var.g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(a92Var3.h.getText());
                for (hm hmVar4 : (hm[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), hm.class)) {
                    if (hmVar4 == hmVar3) {
                        int editTextSelectionEnd2 = a92Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(hmVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(hmVar4);
                        a92Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        x82 x82Var2 = a92Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        x82Var2.setSelection(editTextSelectionEnd2);
                        break;
                    }
                }
                break;
            case 25:
                n92 n92Var = (n92) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                n92Var.getClass();
                n92Var.presentFragment(q5b.d0(chat, true));
                break;
            case 26:
                ca2 ca2Var = (ca2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                boolean z5 = tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                ca2Var.d0 = z5;
                if (!z5 && ca2Var.getUserConfig().p() && !ca2Var.e0 && ca2Var.y != null) {
                    ca2Var.e0 = true;
                    ca2Var.g0();
                    ca2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new o92(ca2Var, b));
                    break;
                }
                break;
            case 27:
                ca2 ca2Var2 = (ca2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = ca2Var2.getMessagesController().h1(ca2Var2.a0);
                ca2Var2.i0 = ca2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new fn0((Object) ca2Var2, (Object) str3, (Object) tL_channels_checkUsername, (byte) 18), 2);
                break;
            case 28:
                ea2 ea2Var = (ea2) this.b;
                a41 a41Var = (a41) this.c;
                ea2Var.c.d();
                a41Var.run();
                break;
            default:
                ((va2) this.b).Y((id[]) this.c);
                break;
        }
    }
}
