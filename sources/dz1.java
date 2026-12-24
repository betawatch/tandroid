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
import org.telegram.tlgen.TLMethod_channels_checkUsername;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.Components.c;
import org.telegram.ui.Components.f;
import org.telegram.ui.Components.l;
import org.telegram.ui.PremiumPreviewFragment;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ dz1(Object obj, Object obj2, byte b) {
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
                r1d r1dVar = (r1d) this.c;
                cVar.getClass();
                bm.F2(r1dVar);
                ChatActivityEnterView chatActivityEnterView = cVar.a;
                chatActivityEnterView.t1 = false;
                ChatActivityEnterView.RecordCircle recordCircle = chatActivityEnterView.C2;
                if (recordCircle != null) {
                    recordCircle.invalidate();
                    break;
                }
                break;
            case 1:
                ((f) this.b).onAnimationEnd((Animator) this.c);
                break;
            case 2:
                l lVar = (l) this.b;
                ep1 ep1Var = (ep1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - lVar.W0.i1.getAudioLeftMs();
                MediaController y = MediaController.y();
                long audioLeftMs = lVar.W0.i1.getAudioLeftMs();
                long audioRightMs = lVar.W0.i1.getAudioRightMs();
                if (y.w1 != null) {
                    q40 q40Var = y.w1.b;
                    q40Var.getClass();
                    q40.s();
                    if (q40Var.G == 5) {
                        long k = q40Var.k();
                        long max = Math.max(0L, Math.min(k, audioLeftMs));
                        long max2 = Math.max(max, Math.min(k, audioRightMs));
                        if (max2 - max >= Math.min(q40Var.c, k)) {
                            q40Var.r = max;
                            q40Var.s = max2;
                            o94 o94Var = q40Var.A;
                            if (o94Var != null) {
                                o94Var.k1(max);
                            }
                            q40Var.f.getClass();
                            q40Var.n();
                            bm.g3(ep1Var);
                            break;
                        }
                    }
                }
                vu8.r(audioRightMs, vu8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                bm.g3(ep1Var);
            case 3:
                ((u22) this.b).d.removeView((in5) this.c);
                break;
            case 4:
                u22 u22Var = (u22) this.b;
                e eVar = (e) this.c;
                u22Var.V(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 5:
                u22 u22Var2 = (u22) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!u22Var2.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    u22Var2.v(editTextBoldCursor);
                    break;
                }
                break;
            case 6:
                u22 u22Var3 = (u22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((j22) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                u22Var3.a1(tL_attachMenuBot.bot_id, null, false, true);
                uz6 e0 = uz6.e0(u22Var3.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = e0.b;
                if (tL_attachMenuBots != null) {
                    e0.getMessagesStorage().a.b(new kf7((Object) e0, (Object) tL_attachMenuBots, e0.a, e0.e, (byte) 7));
                    break;
                }
                break;
            case 7:
                u22 u22Var4 = (u22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = (TLRPC.TL_attachMenuBot) this.c;
                uz6.e0(u22Var4.N2).I0(false, true, null);
                if (u22Var4.H1 == u22Var4.G1.get(tL_attachMenuBot2.bot_id)) {
                    u22Var4.d1(u22Var4.p1);
                    break;
                }
                break;
            case 8:
                e32 e32Var = (e32) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                e32Var.S = false;
                e32Var.T = arrayList;
                e32Var.g0();
                break;
            case 9:
                p32 p32Var = (p32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!p32Var.g0) {
                    if (tL_error != null) {
                        p32Var.d.dismiss();
                        break;
                    } else {
                        bm.h3(p32Var.h0, 60000L);
                        break;
                    }
                }
                break;
            case 10:
                p32 p32Var2 = (p32) this.b;
                b41 Q = new j41(p32Var2.d.b, p32Var2.c).Q(R.raw.contact_check, 36, bm.W2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                break;
            case 11:
                bm.g3(new dz1((h42) this.b, ((g42) this.c).run(), (byte) 12));
                break;
            case 12:
                ((h42) this.b).setStatus((CharSequence) this.c);
                break;
            case 13:
                a52 a52Var = (a52) this.b;
                String str = (String) this.c;
                a52Var.getClass();
                ArrayList arrayList2 = new ArrayList(a52Var.Y.M.e);
                if (a52Var.Y.M.f.isEmpty()) {
                    arrayList2.addAll(0, (ArrayList) a52Var.Y.M.h);
                }
                Utilities.g.b(new fh((Object) a52Var, (Object) str, !a52Var.S.isEmpty(), (Object) arrayList2, (byte) 8));
                break;
            case 14:
                a52 a52Var2 = (a52) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                b52 b52Var = a52Var2.Y;
                boolean z = b52Var.n0;
                p42 p42Var = b52Var.K;
                if (z) {
                    gi9 adapter = p42Var.getAdapter();
                    a52 a52Var3 = b52Var.P;
                    if (adapter != a52Var3) {
                        p42Var.setAdapter(a52Var3);
                    }
                }
                a52Var2.s = arrayList3;
                a52Var2.f();
                break;
            case 15:
                o52 o52Var = (o52) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                u22 u22Var5 = o52Var.d;
                u22Var5.dismiss();
                u22Var5.k1.presentFragment(zv1.fa(user.id));
                break;
            case 16:
                xu2.u(null, 2131742673, new j41((o52) this.b, (k0c) this.c), R.raw.copy, 36);
                break;
            case 17:
                c62 c62Var = (c62) this.b;
                float[] fArr = (float[]) this.c;
                c62Var.w0(fArr[0], fArr[1]);
                break;
            case 18:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                d72 d72Var = (d72) this.c;
                boolean z2 = ChatAttachAlertPhotoLayout.Q1;
                chatAttachAlertPhotoLayout.d.b.removeView(d72Var);
                break;
            case 19:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z3 = ChatAttachAlertPhotoLayout.Q1;
                d72 d72Var2 = chatAttachAlertPhotoLayout2.e0;
                if (d72Var2 != null) {
                    d72Var2.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 20:
                qa2 qa2Var = (qa2) this.b;
                bn bnVar = (bn) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qa2Var.h.getText());
                for (bn bnVar2 : (bn[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), bn.class)) {
                    if (bnVar2 == bnVar) {
                        int editTextSelectionEnd = qa2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(bnVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(bnVar2);
                        qa2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        na2 na2Var = qa2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        na2Var.setSelection(editTextSelectionEnd);
                        break;
                    }
                }
                break;
            case 21:
                qa2 qa2Var2 = (qa2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (qa2Var2.X == null || !tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    String str2 = tL_error2.text;
                    if (str2.equals("REACTIONS_TOO_MANY")) {
                        str2 = wi6.G(qa2Var2.O, "ReactionMaxCountError", new Object[0]);
                    }
                    j41.b0(qa2Var2).t(str2, null).j();
                    break;
                } else {
                    yf9.f(-qa2Var2.T, qa2Var2.Y, qa2Var2.X);
                    break;
                }
            case 22:
                oa2 oa2Var = (oa2) this.b;
                bn bnVar3 = (bn) this.c;
                qa2 qa2Var3 = oa2Var.g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(qa2Var3.h.getText());
                for (bn bnVar4 : (bn[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), bn.class)) {
                    if (bnVar4 == bnVar3) {
                        int editTextSelectionEnd2 = qa2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(bnVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(bnVar4);
                        qa2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        na2 na2Var2 = qa2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        na2Var2.setSelection(editTextSelectionEnd2);
                        break;
                    }
                }
                break;
            case 23:
                eb2 eb2Var = (eb2) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                eb2Var.getClass();
                eb2Var.presentFragment(pdb.e0(chat, true));
                break;
            case 24:
                tb2 tb2Var = (tb2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                boolean z4 = tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                tb2Var.d0 = z4;
                if (!z4 && tb2Var.getUserConfig().p() && !tb2Var.e0 && tb2Var.y != null) {
                    tb2Var.e0 = true;
                    tb2Var.i0();
                    tb2Var.getConnectionsManager().sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new fb2(tb2Var, b));
                    break;
                }
                break;
            case 25:
                tb2 tb2Var2 = (tb2) this.b;
                String str3 = (String) this.c;
                TLMethod_channels_checkUsername tLMethod_channels_checkUsername = new TLMethod_channels_checkUsername();
                tLMethod_channels_checkUsername.username = str3;
                tLMethod_channels_checkUsername.channel = tb2Var2.getMessagesController().h1(tb2Var2.a0);
                tb2Var2.i0 = tb2Var2.getConnectionsManager().sendRequest(tLMethod_channels_checkUsername, new mo0((Object) tb2Var2, (Object) str3, (Object) tLMethod_channels_checkUsername, (byte) 18), 2);
                break;
            case 26:
                wb2 wb2Var = (wb2) this.b;
                f51 f51Var = (f51) this.c;
                wb2Var.c.d();
                f51Var.run();
                break;
            case 27:
                ((oc2) this.b).Z((de[]) this.c);
                break;
            case 28:
                oc2 oc2Var = (oc2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    oc2Var.getMessagesController().f4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList4 = messages_chats.chats;
                    oc2Var.w = arrayList4;
                    Iterator<TLRPC.Chat> it = arrayList4.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (bf2.c0(next) || bf2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                oc2Var.x = false;
                oc2Var.y = true;
                oc2Var.g0();
                break;
            default:
                kc2 kc2Var = (kc2) this.b;
                l36 l36Var = (l36) this.c;
                kc2Var.y.d.Q = false;
                l36Var.run();
                break;
        }
    }
}
