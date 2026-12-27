// default package

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ u02(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((ose) this.b).a((gs3) this.c);
                break;
            case 1:
                c cVar = (c) this.b;
                yse yseVar = (yse) this.c;
                cVar.getClass();
                an.F2(yseVar);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.w1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    break;
                }
                break;
            case 2:
                mse mseVar = (mse) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                mseVar.setPillAlpha(1.0f);
                an.F2(frameLayout);
                break;
            case 3:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                break;
            case 4:
                l lVar = (l) this.b;
                t12 t12Var = (t12) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                chatActivityEnterView2.a2 = chatActivityEnterView2.l1.getAudioRightMs() - lVar.n1.l1.getAudioLeftMs();
                MediaController x = MediaController.x();
                long audioLeftMs = lVar.n1.l1.getAudioLeftMs();
                long audioRightMs = lVar.n1.l1.getAudioRightMs();
                if (x.z1 != null) {
                    y50 y50Var = x.z1.b;
                    y50Var.getClass();
                    y50.s();
                    if (y50Var.G == 5) {
                        long k = y50Var.k();
                        long max = Math.max(0L, Math.min(k, audioLeftMs));
                        long max2 = Math.max(max, Math.min(k, audioRightMs));
                        if (max2 - max >= Math.min(y50Var.c, k)) {
                            y50Var.r = max;
                            y50Var.s = max2;
                            sd4 sd4Var = y50Var.A;
                            if (sd4Var != null) {
                                sd4Var.l1(max);
                            }
                            y50Var.f.getClass();
                            y50Var.n();
                            an.h3(t12Var);
                            break;
                        }
                    }
                }
                g09.r(audioRightMs, g09.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                an.h3(t12Var);
            case 5:
                ((s42) this.b).d.removeView((ls5) this.c);
                break;
            case 6:
                s42 s42Var = (s42) this.b;
                e eVar = (e) this.c;
                s42Var.V(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 7:
                s42 s42Var2 = (s42) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!s42Var2.Q && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    s42Var2.v(editTextBoldCursor);
                    break;
                }
                break;
            case 8:
                s42 s42Var3 = (s42) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((h42) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                s42Var3.a1(tL_attachMenuBot.bot_id, null, false, true);
                c57 e0 = c57.e0(s42Var3.Q2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
                if (tL_attachMenuBots != null) {
                    e0.getMessagesStorage().a.b(new kk7((Object) e0, (Object) tL_attachMenuBots, e0.a, e0.e, (byte) 7));
                    break;
                }
                break;
            case 9:
                s42 s42Var4 = (s42) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = (TLRPC.TL_attachMenuBot) this.c;
                c57.e0(s42Var4.Q2).I0(false, true, null);
                if (s42Var4.K1 == s42Var4.J1.get(tL_attachMenuBot2.bot_id)) {
                    s42Var4.d1(s42Var4.s1);
                    break;
                }
                break;
            case 10:
                c52 c52Var = (c52) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                c52Var.V = false;
                c52Var.W = arrayList;
                c52Var.h0();
                break;
            case 11:
                m52 m52Var = (m52) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!m52Var.j0) {
                    if (tL_error != null) {
                        m52Var.d.dismiss();
                        break;
                    } else {
                        an.i3(m52Var.k0, 60000L);
                        break;
                    }
                }
                break;
            case 12:
                m52 m52Var2 = (m52) this.b;
                p51 Q = new w51(m52Var2.d.b, m52Var2.c).Q(R.raw.contact_check, 36, an.X2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                break;
            case 13:
                an.h3(new u02((e62) this.b, ((d62) this.c).run(), (byte) 14));
                break;
            case 14:
                ((e62) this.b).setStatus((CharSequence) this.c);
                break;
            case 15:
                x62 x62Var = (x62) this.b;
                String str = (String) this.c;
                x62Var.getClass();
                ArrayList arrayList2 = new ArrayList(x62Var.b0.P.e);
                if (x62Var.b0.P.f.isEmpty()) {
                    arrayList2.addAll(0, (ArrayList) x62Var.b0.P.h);
                }
                Utilities.g.b(new fi((Object) x62Var, (Object) str, !x62Var.V.isEmpty(), (Object) arrayList2, (byte) 8));
                break;
            case 16:
                x62 x62Var2 = (x62) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                y62 y62Var = x62Var2.b0;
                boolean z = y62Var.q0;
                m62 m62Var = y62Var.N;
                if (z) {
                    un9 adapter = m62Var.getAdapter();
                    x62 x62Var3 = y62Var.S;
                    if (adapter != x62Var3) {
                        m62Var.setAdapter(x62Var3);
                    }
                }
                x62Var2.s = arrayList3;
                x62Var2.f();
                break;
            case 17:
                l72 l72Var = (l72) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                s42 s42Var5 = l72Var.d;
                s42Var5.dismiss();
                s42Var5.n1.presentFragment(qx1.ra(user.id));
                break;
            case 18:
                rw2.v(null, 2131742645, new w51((l72) this.b, (bqd) this.c), R.raw.copy, 36);
                break;
            case 19:
                z72 z72Var = (z72) this.b;
                float[] fArr = (float[]) this.c;
                z72Var.w0(fArr[0], fArr[1]);
                break;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                a92 a92Var = (a92) this.c;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.d.b.removeView(a92Var);
                break;
            case 21:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                a92 a92Var2 = chatAttachAlertPhotoLayout2.h0;
                if (a92Var2 != null) {
                    a92Var2.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 22:
                mc2 mc2Var = (mc2) this.b;
                ao aoVar = (ao) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(mc2Var.h.getText());
                for (ao aoVar2 : (ao[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), ao.class)) {
                    if (aoVar2 == aoVar) {
                        int editTextSelectionEnd = mc2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(aoVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(aoVar2);
                        mc2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        jc2 jc2Var = mc2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        jc2Var.setSelection(editTextSelectionEnd);
                        break;
                    }
                }
                break;
            case 23:
                mc2 mc2Var2 = (mc2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (mc2Var2.a0 == null || !tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    String str2 = tL_error2.text;
                    if (str2.equals("REACTIONS_TOO_MANY")) {
                        str2 = oo6.G(mc2Var2.R, "ReactionMaxCountError", new Object[0]);
                    }
                    w51.b0(mc2Var2).t(str2, null).j();
                    break;
                } else {
                    nl9.f(-mc2Var2.W, mc2Var2.b0, mc2Var2.a0);
                    break;
                }
                break;
            case 24:
                kc2 kc2Var = (kc2) this.b;
                ao aoVar3 = (ao) this.c;
                mc2 mc2Var3 = kc2Var.j2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(mc2Var3.h.getText());
                for (ao aoVar4 : (ao[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), ao.class)) {
                    if (aoVar4 == aoVar3) {
                        int editTextSelectionEnd2 = mc2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(aoVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(aoVar4);
                        mc2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        jc2 jc2Var2 = mc2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        jc2Var2.setSelection(editTextSelectionEnd2);
                        break;
                    }
                }
                break;
            case 25:
                bd2 bd2Var = (bd2) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                bd2Var.getClass();
                bd2Var.presentFragment(fkb.m0(chat, true));
                break;
            case 26:
                pd2 pd2Var = (pd2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                boolean z4 = tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                pd2Var.g0 = z4;
                if (!z4 && pd2Var.getUserConfig().p() && !pd2Var.h0 && pd2Var.y != null) {
                    pd2Var.h0 = true;
                    pd2Var.q0();
                    pd2Var.getConnectionsManager().sendRequest(new hxc(), new cd2(pd2Var, b));
                    break;
                }
                break;
            case 27:
                pd2 pd2Var2 = (pd2) this.b;
                String str3 = (String) this.c;
                qwc qwcVar = new qwc();
                qwcVar.username = str3;
                qwcVar.channel = pd2Var2.getMessagesController().j1(pd2Var2.d0);
                pd2Var2.l0 = pd2Var2.getConnectionsManager().sendRequest(qwcVar, new aq0((Object) pd2Var2, (Object) str3, (Object) qwcVar, (byte) 18), 2);
                break;
            case 28:
                sd2 sd2Var = (sd2) this.b;
                s61 s61Var = (s61) this.c;
                sd2Var.c.d();
                s61Var.run();
                break;
            default:
                ((ke2) this.b).h0((df[]) this.c);
                break;
        }
    }
}
