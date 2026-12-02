// default package

import android.animation.Animator;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import java.io.Serializable;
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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fz1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((qtc) this.b).a((zn3) this.c);
                break;
            case 1:
                c cVar = (c) this.b;
                xtc xtcVar = (xtc) this.c;
                cVar.getClass();
                ol.C2(xtcVar);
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
                ap1 ap1Var = (ap1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController y = MediaController.y();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                if (y.I1) {
                    r30 r30Var = y.G1;
                    if (r30Var != null) {
                        e40 e40Var = r30Var.b;
                        e40Var.getClass();
                        e40.q();
                        if (e40Var.G == 5) {
                            long j = e40Var.j();
                            long max = Math.max(0L, Math.min(j, audioLeftMs));
                            long max2 = Math.max(max, Math.min(j, audioRightMs));
                            if (max2 - max >= Math.min(e40Var.c, j)) {
                                e40Var.r = max;
                                e40Var.s = max2;
                                t84 t84Var = e40Var.A;
                                if (t84Var != null) {
                                    t84Var.k1(max);
                                }
                                e40Var.f.getClass();
                                e40Var.m();
                                ol.d3(ap1Var);
                                break;
                            }
                        }
                    }
                    op8.q(audioRightMs, op8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                    ol.d3(ap1Var);
                } else if (y.k1 == null) {
                    ol.d3(ap1Var);
                    break;
                } else {
                    y.N1.c(new qy4((Object) y, (Serializable) new ur6(qe4.A(1), System.currentTimeMillis() + "_" + qe4.s(null, y.g1), (byte) 0), audioLeftMs, audioRightMs, (Object) ap1Var, (byte) 5));
                    break;
                }
            case 4:
                ((w22) this.b).d.removeView((fk5) this.c);
                break;
            case 5:
                w22 w22Var = (w22) this.b;
                e eVar = (e) this.c;
                w22Var.W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 6:
                w22 w22Var2 = (w22) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!w22Var2.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    w22Var2.v(editTextBoldCursor);
                    break;
                }
                break;
            case 7:
                w22 w22Var3 = (w22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((l22) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                w22Var3.a1(tL_attachMenuBot.bot_id, null, false, true);
                hw6 d0 = hw6.d0(w22Var3.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.c(new ub7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    break;
                }
                break;
            case 8:
                w22 w22Var4 = (w22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = (TLRPC.TL_attachMenuBot) this.c;
                hw6.d0(w22Var4.N2).H0(false, true, null);
                if (w22Var4.H1 == w22Var4.G1.get(tL_attachMenuBot2.bot_id)) {
                    w22Var4.d1(w22Var4.p1);
                    break;
                }
                break;
            case 9:
                g32 g32Var = (g32) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                g32Var.S = false;
                g32Var.T = arrayList;
                g32Var.g0();
                break;
            case 10:
                r32 r32Var = (r32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!r32Var.g0) {
                    if (tL_error != null) {
                        r32Var.d.dismiss();
                        break;
                    } else {
                        ol.e3(r32Var.h0, 60000L);
                        break;
                    }
                }
                break;
            case 11:
                r32 r32Var2 = (r32) this.b;
                t31 Q = new b41(r32Var2.d.b, r32Var2.c).Q(R.raw.contact_check, 36, ol.T2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                break;
            case 12:
                ol.d3(new fz1((i42) this.b, ((h42) this.c).run(), (byte) 13));
                break;
            case 13:
                ((i42) this.b).setStatus((CharSequence) this.c);
                break;
            case 14:
                b52 b52Var = (b52) this.b;
                String str = (String) this.c;
                b52Var.getClass();
                ArrayList arrayList2 = new ArrayList(b52Var.Y.M.e);
                if (b52Var.Y.M.f.isEmpty()) {
                    arrayList2.addAll(0, (ArrayList) b52Var.Y.M.h);
                }
                Utilities.g.c(new sg((Object) b52Var, (Object) str, !b52Var.S.isEmpty(), (Object) arrayList2, (byte) 8));
                break;
            case 15:
                b52 b52Var2 = (b52) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                c52 c52Var = b52Var2.Y;
                boolean z = c52Var.n0;
                q42 q42Var = c52Var.K;
                if (z) {
                    sc9 adapter = q42Var.getAdapter();
                    b52 b52Var3 = c52Var.P;
                    if (adapter != b52Var3) {
                        q42Var.setAdapter(b52Var3);
                    }
                }
                b52Var2.s = arrayList3;
                b52Var2.f();
                break;
            case 16:
                p52 p52Var = (p52) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                w22 w22Var5 = p52Var.d;
                w22Var5.dismiss();
                w22Var5.k1.presentFragment(bw1.ga(user.id));
                break;
            case 17:
                wt2.v(null, 2131742838, new b41((p52) this.b, (stb) this.c), R.raw.copy, 36);
                break;
            case 18:
                c62 c62Var = (c62) this.b;
                float[] fArr = (float[]) this.c;
                c62Var.v0(fArr[0], fArr[1]);
                break;
            case 19:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                c72 c72Var = (c72) this.c;
                boolean z2 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.d.b.removeView(c72Var);
                break;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                c72 c72Var2 = chatAttachAlertPhotoLayout2.e0;
                if (c72Var2 != null) {
                    c72Var2.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 21:
                ha2 ha2Var = (ha2) this.b;
                om omVar = (om) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ha2Var.h.getText());
                for (om omVar2 : (om[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), om.class)) {
                    if (omVar2 == omVar) {
                        int editTextSelectionEnd = ha2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(omVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(omVar2);
                        ha2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        ea2 ea2Var = ha2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        ea2Var.setSelection(editTextSelectionEnd);
                        break;
                    }
                }
                break;
            case 22:
                ha2 ha2Var2 = (ha2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (ha2Var2.X == null || !tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    String str2 = tL_error2.text;
                    if (str2.equals("REACTIONS_TOO_MANY")) {
                        str2 = pf6.G(ha2Var2.O, "ReactionMaxCountError", new Object[0]);
                    }
                    b41.b0(ha2Var2).t(str2, null).j();
                    break;
                } else {
                    ia9.f(-ha2Var2.T, ha2Var2.Y, ha2Var2.X);
                    break;
                }
            case 23:
                fa2 fa2Var = (fa2) this.b;
                om omVar3 = (om) this.c;
                ha2 ha2Var3 = fa2Var.g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ha2Var3.h.getText());
                for (om omVar4 : (om[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), om.class)) {
                    if (omVar4 == omVar3) {
                        int editTextSelectionEnd2 = ha2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(omVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(omVar4);
                        ha2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        ea2 ea2Var2 = ha2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        ea2Var2.setSelection(editTextSelectionEnd2);
                        break;
                    }
                }
                break;
            case 24:
                ua2 ua2Var = (ua2) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ua2Var.getClass();
                ua2Var.presentFragment(p7b.e0(chat, true));
                break;
            case 25:
                jb2 jb2Var = (jb2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                boolean z4 = tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                jb2Var.d0 = z4;
                if (!z4 && jb2Var.getUserConfig().p() && !jb2Var.e0 && jb2Var.y != null) {
                    jb2Var.e0 = true;
                    jb2Var.h0();
                    jb2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new va2(jb2Var, b));
                    break;
                }
                break;
            case 26:
                jb2 jb2Var2 = (jb2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = jb2Var2.getMessagesController().h1(jb2Var2.a0);
                jb2Var2.i0 = jb2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new co0((Object) jb2Var2, (Object) str3, (Object) tL_channels_checkUsername, (byte) 18), 2);
                break;
            case 27:
                lb2 lb2Var = (lb2) this.b;
                x41 x41Var = (x41) this.c;
                lb2Var.c.d();
                x41Var.run();
                break;
            case 28:
                ((cc2) this.b).Z((pd[]) this.c);
                break;
            default:
                cc2 cc2Var = (cc2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    cc2Var.getMessagesController().b4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList4 = messages_chats.chats;
                    cc2Var.w = arrayList4;
                    Iterator<TLRPC.Chat> it = arrayList4.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (ne2.c0(next) || ne2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                cc2Var.x = false;
                cc2Var.y = true;
                cc2Var.g0();
                break;
        }
    }
}
