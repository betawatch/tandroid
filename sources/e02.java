// default package

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Iterator;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.c;
import org.telegram.ui.Components.f;
import org.telegram.ui.Components.l;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e02 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ e02(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                c cVar = (c) this.b;
                t8d t8dVar = (t8d) this.c;
                cVar.getClass();
                cm.E2(t8dVar);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.w1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.F2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    break;
                }
                break;
            case 1:
                j8d j8dVar = (j8d) this.b;
                FrameLayout frameLayout = (FrameLayout) this.c;
                j8dVar.setPillAlpha(1.0f);
                cm.E2(frameLayout);
                break;
            case 2:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                break;
            case 3:
                l lVar = (l) this.b;
                d12 d12Var = (d12) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.n1;
                chatActivityEnterView2.a2 = chatActivityEnterView2.l1.getAudioRightMs() - lVar.n1.l1.getAudioLeftMs();
                MediaController x = MediaController.x();
                long audioLeftMs = lVar.n1.l1.getAudioLeftMs();
                long audioRightMs = lVar.n1.l1.getAudioRightMs();
                if (x.z1 != null) {
                    a50 a50Var = x.z1.b;
                    a50Var.getClass();
                    a50.s();
                    if (a50Var.G == 5) {
                        long k = a50Var.k();
                        long max = Math.max(0L, Math.min(k, audioLeftMs));
                        long max2 = Math.max(max, Math.min(k, audioRightMs));
                        if (max2 - max >= Math.min(a50Var.c, k)) {
                            a50Var.r = max;
                            a50Var.s = max2;
                            vc4 vc4Var = a50Var.A;
                            if (vc4Var != null) {
                                vc4Var.l1(max);
                            }
                            a50Var.f.getClass();
                            a50Var.n();
                            cm.f3(d12Var);
                            break;
                        }
                    }
                }
                wz8.r(audioRightMs, wz8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                cm.f3(d12Var);
            case 4:
                ((d42) this.b).d.removeView((pr5) this.c);
                break;
            case 5:
                d42 d42Var = (d42) this.b;
                e eVar = (e) this.c;
                d42Var.V(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 6:
                d42 d42Var2 = (d42) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!d42Var2.Q && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    d42Var2.v(editTextBoldCursor);
                    break;
                }
                break;
            case 7:
                d42 d42Var3 = (d42) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((s32) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                d42Var3.a1(tL_attachMenuBot.bot_id, null, false, true);
                l47 d0 = l47.d0(d42Var3.Q2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.b(new zj7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    break;
                }
                break;
            case 8:
                d42 d42Var4 = (d42) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = (TLRPC.TL_attachMenuBot) this.c;
                l47.d0(d42Var4.Q2).H0(false, true, null);
                if (d42Var4.K1 == d42Var4.J1.get(tL_attachMenuBot2.bot_id)) {
                    d42Var4.d1(d42Var4.s1);
                    break;
                }
                break;
            case 9:
                n42 n42Var = (n42) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                n42Var.V = false;
                n42Var.W = arrayList;
                n42Var.g0();
                break;
            case 10:
                x42 x42Var = (x42) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!x42Var.j0) {
                    if (tL_error != null) {
                        x42Var.d.dismiss();
                        break;
                    } else {
                        cm.g3(x42Var.k0, 60000L);
                        break;
                    }
                }
                break;
            case 11:
                x42 x42Var2 = (x42) this.b;
                w41 Q = new d51(x42Var2.d.b, x42Var2.c).Q(R.raw.contact_check, 36, cm.V2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                break;
            case 12:
                cm.f3(new e02((p52) this.b, ((o52) this.c).run(), (byte) 13));
                break;
            case 13:
                ((p52) this.b).setStatus((CharSequence) this.c);
                break;
            case 14:
                i62 i62Var = (i62) this.b;
                String str = (String) this.c;
                i62Var.getClass();
                ArrayList arrayList2 = new ArrayList(i62Var.b0.P.e);
                if (i62Var.b0.P.f.isEmpty()) {
                    arrayList2.addAll(0, (ArrayList) i62Var.b0.P.h);
                }
                Utilities.g.b(new gh((Object) i62Var, (Object) str, !i62Var.V.isEmpty(), (Object) arrayList2, (byte) 8));
                break;
            case 15:
                i62 i62Var2 = (i62) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                j62 j62Var = i62Var2.b0;
                boolean z = j62Var.q0;
                x52 x52Var = j62Var.N;
                if (z) {
                    gn9 adapter = x52Var.getAdapter();
                    i62 i62Var3 = j62Var.S;
                    if (adapter != i62Var3) {
                        x52Var.setAdapter(i62Var3);
                    }
                }
                i62Var2.s = arrayList3;
                i62Var2.f();
                break;
            case 16:
                w62 w62Var = (w62) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                d42 d42Var5 = w62Var.d;
                d42Var5.dismiss();
                d42Var5.n1.presentFragment(zw1.ka(user.id));
                break;
            case 17:
                xv2.v(null, 2131742718, new d51((w62) this.b, (f6c) this.c), R.raw.copy, 36);
                break;
            case 18:
                k72 k72Var = (k72) this.b;
                float[] fArr = (float[]) this.c;
                k72Var.v0(fArr[0], fArr[1]);
                break;
            case 19:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                l82 l82Var = (l82) this.c;
                boolean z2 = ChatAttachAlertPhotoLayout.T1;
                chatAttachAlertPhotoLayout.d.b.removeView(l82Var);
                break;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z3 = ChatAttachAlertPhotoLayout.T1;
                l82 l82Var2 = chatAttachAlertPhotoLayout2.h0;
                if (l82Var2 != null) {
                    l82Var2.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 21:
                ub2 ub2Var = (ub2) this.b;
                cn cnVar = (cn) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ub2Var.h.getText());
                for (cn cnVar2 : (cn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), cn.class)) {
                    if (cnVar2 == cnVar) {
                        int editTextSelectionEnd = ub2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(cnVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(cnVar2);
                        ub2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        rb2 rb2Var = ub2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        rb2Var.setSelection(editTextSelectionEnd);
                        break;
                    }
                }
                break;
            case 22:
                ub2 ub2Var2 = (ub2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (ub2Var2.a0 == null || !tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    String str2 = tL_error2.text;
                    if (str2.equals("REACTIONS_TOO_MANY")) {
                        str2 = on6.G(ub2Var2.R, "ReactionMaxCountError", new Object[0]);
                    }
                    d51.b0(ub2Var2).t(str2, null).j();
                    break;
                } else {
                    yk9.f(-ub2Var2.W, ub2Var2.b0, ub2Var2.a0);
                    break;
                }
            case 23:
                sb2 sb2Var = (sb2) this.b;
                cn cnVar3 = (cn) this.c;
                ub2 ub2Var3 = sb2Var.j2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ub2Var3.h.getText());
                for (cn cnVar4 : (cn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), cn.class)) {
                    if (cnVar4 == cnVar3) {
                        int editTextSelectionEnd2 = ub2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(cnVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(cnVar4);
                        ub2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        rb2 rb2Var2 = ub2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        rb2Var2.setSelection(editTextSelectionEnd2);
                        break;
                    }
                }
                break;
            case 24:
                ic2 ic2Var = (ic2) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ic2Var.getClass();
                ic2Var.presentFragment(njb.l0(chat, true));
                break;
            case 25:
                xc2 xc2Var = (xc2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                boolean z4 = tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                xc2Var.g0 = z4;
                if (!z4 && xc2Var.getUserConfig().p() && !xc2Var.h0 && xc2Var.y != null) {
                    xc2Var.h0 = true;
                    xc2Var.o0();
                    xc2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new jc2(xc2Var, b));
                    break;
                }
                break;
            case 26:
                xc2 xc2Var2 = (xc2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = xc2Var2.getMessagesController().h1(xc2Var2.d0);
                xc2Var2.l0 = xc2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new ep0((Object) xc2Var2, (Object) str3, (Object) tL_channels_checkUsername, (byte) 18), 2);
                break;
            case 27:
                ad2 ad2Var = (ad2) this.b;
                z51 z51Var = (z51) this.c;
                ad2Var.c.d();
                z51Var.run();
                break;
            case 28:
                ((sd2) this.b).g0((ee[]) this.c);
                break;
            default:
                sd2 sd2Var = (sd2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    sd2Var.getMessagesController().d4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList4 = messages_chats.chats;
                    sd2Var.w = arrayList4;
                    Iterator<TLRPC.Chat> it = arrayList4.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (dg2.c0(next) || dg2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                sd2Var.x = false;
                sd2Var.y = true;
                sd2Var.n0();
                break;
        }
    }
}
