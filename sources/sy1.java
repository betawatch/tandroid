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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sy1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((vsc) this.b).a((gn3) this.c);
                break;
            case 1:
                c cVar = (c) this.b;
                ctc ctcVar = (ctc) this.c;
                cVar.getClass();
                gl.C2(ctcVar);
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
                no1 no1Var = (no1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController z = MediaController.z();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                if (z.I1) {
                    e30 e30Var = z.G1;
                    if (e30Var != null) {
                        r30 r30Var = e30Var.b;
                        r30Var.getClass();
                        r30.q();
                        if (r30Var.G == 5) {
                            long j = r30Var.j();
                            long max = Math.max(0L, Math.min(j, audioLeftMs));
                            long max2 = Math.max(max, Math.min(j, audioRightMs));
                            if (max2 - max >= Math.min(r30Var.c, j)) {
                                r30Var.r = max;
                                r30Var.s = max2;
                                y74 y74Var = r30Var.A;
                                if (y74Var != null) {
                                    y74Var.k1(max);
                                }
                                r30Var.f.getClass();
                                r30Var.m();
                                gl.d3(no1Var);
                                break;
                            }
                        }
                    }
                    zo8.q(audioRightMs, zo8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                    gl.d3(no1Var);
                } else if (z.k1 == null) {
                    gl.d3(no1Var);
                    break;
                } else {
                    z.N1.c(new vx4((Object) z, (Serializable) new ar6(ud4.A(1), System.currentTimeMillis() + "_" + ud4.s(null, z.g1), (byte) 0), audioLeftMs, audioRightMs, (Object) no1Var, (byte) 5));
                    break;
                }
            case 4:
                ((j22) this.b).d.removeView((kj5) this.c);
                break;
            case 5:
                j22 j22Var = (j22) this.b;
                e eVar = (e) this.c;
                j22Var.W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 6:
                j22 j22Var2 = (j22) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!j22Var2.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    j22Var2.w(editTextBoldCursor);
                    break;
                }
                break;
            case 7:
                j22 j22Var3 = (j22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((y12) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                j22Var3.a1(tL_attachMenuBot.bot_id, null, false, true);
                nv6 d0 = nv6.d0(j22Var3.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.c(new bb7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    break;
                }
                break;
            case 8:
                j22 j22Var4 = (j22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = (TLRPC.TL_attachMenuBot) this.c;
                nv6.d0(j22Var4.N2).H0(false, true, null);
                if (j22Var4.H1 == j22Var4.G1.get(tL_attachMenuBot2.bot_id)) {
                    j22Var4.d1(j22Var4.p1);
                    break;
                }
                break;
            case 9:
                t22 t22Var = (t22) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                t22Var.S = false;
                t22Var.T = arrayList;
                t22Var.g0();
                break;
            case 10:
                e32 e32Var = (e32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!e32Var.g0) {
                    if (tL_error != null) {
                        e32Var.d.dismiss();
                        break;
                    } else {
                        gl.e3(e32Var.h0, 60000L);
                        break;
                    }
                }
                break;
            case 11:
                e32 e32Var2 = (e32) this.b;
                h31 Q = new p31(e32Var2.d.b, e32Var2.c).Q(R.raw.contact_check, 36, gl.T2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                break;
            case 12:
                gl.d3(new sy1((v32) this.b, ((u32) this.c).run(), (byte) 13));
                break;
            case 13:
                ((v32) this.b).setStatus((CharSequence) this.c);
                break;
            case 14:
                o42 o42Var = (o42) this.b;
                String str = (String) this.c;
                o42Var.getClass();
                ArrayList arrayList2 = new ArrayList(o42Var.Y.M.e);
                if (o42Var.Y.M.f.isEmpty()) {
                    arrayList2.addAll(0, (ArrayList) o42Var.Y.M.h);
                }
                Utilities.g.c(new kg((Object) o42Var, (Object) str, !o42Var.S.isEmpty(), (Object) arrayList2, (byte) 8));
                break;
            case 15:
                o42 o42Var2 = (o42) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                p42 p42Var = o42Var2.Y;
                boolean z2 = p42Var.n0;
                d42 d42Var = p42Var.K;
                if (z2) {
                    cc9 adapter = d42Var.getAdapter();
                    o42 o42Var3 = p42Var.P;
                    if (adapter != o42Var3) {
                        d42Var.setAdapter(o42Var3);
                    }
                }
                o42Var2.s = arrayList3;
                o42Var2.f();
                break;
            case 16:
                c52 c52Var = (c52) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                j22 j22Var5 = c52Var.d;
                j22Var5.dismiss();
                j22Var5.k1.presentFragment(ov1.ga(user.id));
                break;
            case 17:
                et2.u(null, 2131742839, new p31((c52) this.b, (atb) this.c), R.raw.copy, 36);
                break;
            case 18:
                p52 p52Var = (p52) this.b;
                float[] fArr = (float[]) this.c;
                p52Var.v0(fArr[0], fArr[1]);
                break;
            case 19:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                p62 p62Var = (p62) this.c;
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.d.b.removeView(p62Var);
                break;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                p62 p62Var2 = chatAttachAlertPhotoLayout2.e0;
                if (p62Var2 != null) {
                    p62Var2.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 21:
                u92 u92Var = (u92) this.b;
                gm gmVar = (gm) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(u92Var.h.getText());
                for (gm gmVar2 : (gm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), gm.class)) {
                    if (gmVar2 == gmVar) {
                        int editTextSelectionEnd = u92Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(gmVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(gmVar2);
                        u92Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        r92 r92Var = u92Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        r92Var.setSelection(editTextSelectionEnd);
                        break;
                    }
                }
                break;
            case 22:
                u92 u92Var2 = (u92) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (u92Var2.X == null || !tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    String str2 = tL_error2.text;
                    if (str2.equals("REACTIONS_TOO_MANY")) {
                        str2 = ue6.G(u92Var2.O, "ReactionMaxCountError", new Object[0]);
                    }
                    p31.b0(u92Var2).t(str2, null).j();
                    break;
                } else {
                    r99.f(-u92Var2.T, u92Var2.Y, u92Var2.X);
                    break;
                }
            case 23:
                s92 s92Var = (s92) this.b;
                gm gmVar3 = (gm) this.c;
                u92 u92Var3 = s92Var.g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(u92Var3.h.getText());
                for (gm gmVar4 : (gm[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), gm.class)) {
                    if (gmVar4 == gmVar3) {
                        int editTextSelectionEnd2 = u92Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(gmVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(gmVar4);
                        u92Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        r92 r92Var2 = u92Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        r92Var2.setSelection(editTextSelectionEnd2);
                        break;
                    }
                }
                break;
            case 24:
                ha2 ha2Var = (ha2) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                ha2Var.getClass();
                ha2Var.presentFragment(w6b.e0(chat, true));
                break;
            case 25:
                wa2 wa2Var = (wa2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                boolean z5 = tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                wa2Var.d0 = z5;
                if (!z5 && wa2Var.getUserConfig().p() && !wa2Var.e0 && wa2Var.y != null) {
                    wa2Var.e0 = true;
                    wa2Var.h0();
                    wa2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new ia2(wa2Var, b));
                    break;
                }
                break;
            case 26:
                wa2 wa2Var2 = (wa2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = wa2Var2.getMessagesController().h1(wa2Var2.a0);
                wa2Var2.i0 = wa2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new qn0((Object) wa2Var2, (Object) str3, (Object) tL_channels_checkUsername, (byte) 18), 2);
                break;
            case 27:
                ya2 ya2Var = (ya2) this.b;
                l41 l41Var = (l41) this.c;
                ya2Var.c.d();
                l41Var.run();
                break;
            case 28:
                ((pb2) this.b).Z((hd[]) this.c);
                break;
            default:
                pb2 pb2Var = (pb2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    pb2Var.getMessagesController().c4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList4 = messages_chats.chats;
                    pb2Var.w = arrayList4;
                    Iterator<TLRPC.Chat> it = arrayList4.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (ae2.c0(next) || ae2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                pb2Var.x = false;
                pb2Var.y = true;
                pb2Var.g0();
                break;
        }
    }
}
