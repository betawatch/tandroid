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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gz1(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((qtc) this.b).a((ao3) this.c);
                break;
            case 1:
                c cVar = (c) this.b;
                xtc xtcVar = (xtc) this.c;
                cVar.getClass();
                pl.D2(xtcVar);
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
                cp1 cp1Var = (cp1) this.c;
                ChatActivityEnterView chatActivityEnterView2 = lVar.W0;
                chatActivityEnterView2.X1 = chatActivityEnterView2.i1.getAudioRightMs() - chatActivityEnterView2.i1.getAudioLeftMs();
                MediaController z = MediaController.z();
                long audioLeftMs = chatActivityEnterView2.i1.getAudioLeftMs();
                long audioRightMs = chatActivityEnterView2.i1.getAudioRightMs();
                if (z.I1) {
                    s30 s30Var = z.G1;
                    if (s30Var != null) {
                        f40 f40Var = s30Var.b;
                        f40Var.getClass();
                        f40.q();
                        if (f40Var.G == 5) {
                            long j = f40Var.j();
                            long max = Math.max(0L, Math.min(j, audioLeftMs));
                            long max2 = Math.max(max, Math.min(j, audioRightMs));
                            if (max2 - max >= Math.min(f40Var.c, j)) {
                                f40Var.r = max;
                                f40Var.s = max2;
                                u84 u84Var = f40Var.A;
                                if (u84Var != null) {
                                    u84Var.k1(max);
                                }
                                f40Var.f.getClass();
                                f40Var.m();
                                pl.e3(cp1Var);
                                break;
                            }
                        }
                    }
                    op8.q(audioRightMs, op8.o(audioLeftMs, "AudioRecorderV2 trim rejected: ", ".."));
                    pl.e3(cp1Var);
                } else if (z.k1 == null) {
                    pl.e3(cp1Var);
                    break;
                } else {
                    z.N1.b(new ry4((Object) z, (Serializable) new vr6(qe4.A(1), System.currentTimeMillis() + "_" + qe4.s(null, z.g1), (byte) 0), audioLeftMs, audioRightMs, (Object) cp1Var, (byte) 5));
                    break;
                }
            case 4:
                ((x22) this.b).d.removeView((gk5) this.c);
                break;
            case 5:
                x22 x22Var = (x22) this.b;
                e eVar = (e) this.c;
                x22Var.W(true);
                if (eVar != null) {
                    eVar.presentFragment(new PremiumPreviewFragment(0, "caption_limit"));
                    break;
                }
                break;
            case 6:
                x22 x22Var2 = (x22) this.b;
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) this.c;
                if (!x22Var2.N && editTextBoldCursor.isFocusable() && editTextBoldCursor.hasFocus() && editTextBoldCursor.isShown()) {
                    x22Var2.v(editTextBoldCursor);
                    break;
                }
                break;
            case 7:
                x22 x22Var3 = (x22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot = ((m22) this.c).c;
                tL_attachMenuBot.side_menu_disclaimer_needed = false;
                tL_attachMenuBot.inactive = false;
                x22Var3.a1(tL_attachMenuBot.bot_id, null, false, true);
                iw6 d0 = iw6.d0(x22Var3.N2);
                TLRPC.TL_attachMenuBots tL_attachMenuBots = d0.b;
                if (tL_attachMenuBots != null) {
                    d0.getMessagesStorage().a.b(new ub7((Object) d0, (Object) tL_attachMenuBots, d0.a, d0.e, (byte) 7));
                    break;
                }
                break;
            case 8:
                x22 x22Var4 = (x22) this.b;
                TLRPC.TL_attachMenuBot tL_attachMenuBot2 = (TLRPC.TL_attachMenuBot) this.c;
                iw6.d0(x22Var4.N2).H0(false, true, null);
                if (x22Var4.H1 == x22Var4.G1.get(tL_attachMenuBot2.bot_id)) {
                    x22Var4.d1(x22Var4.p1);
                    break;
                }
                break;
            case 9:
                h32 h32Var = (h32) this.b;
                ArrayList arrayList = (ArrayList) this.c;
                h32Var.S = false;
                h32Var.T = arrayList;
                h32Var.g0();
                break;
            case 10:
                s32 s32Var = (s32) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (!s32Var.g0) {
                    if (tL_error != null) {
                        s32Var.d.dismiss();
                        break;
                    } else {
                        pl.f3(s32Var.h0, 60000L);
                        break;
                    }
                }
                break;
            case 11:
                s32 s32Var2 = (s32) this.b;
                u31 Q = new c41(s32Var2.d.b, s32Var2.c).Q(R.raw.contact_check, 36, pl.U2((String) this.c));
                Q.j = 5000;
                Q.k(true);
                break;
            case 12:
                pl.e3(new gz1((j42) this.b, ((i42) this.c).run(), (byte) 13));
                break;
            case 13:
                ((j42) this.b).setStatus((CharSequence) this.c);
                break;
            case 14:
                c52 c52Var = (c52) this.b;
                String str = (String) this.c;
                c52Var.getClass();
                ArrayList arrayList2 = new ArrayList(c52Var.Y.M.e);
                if (c52Var.Y.M.f.isEmpty()) {
                    arrayList2.addAll(0, (ArrayList) c52Var.Y.M.h);
                }
                Utilities.g.b(new tg((Object) c52Var, (Object) str, !c52Var.S.isEmpty(), (Object) arrayList2, (byte) 8));
                break;
            case 15:
                c52 c52Var2 = (c52) this.b;
                ArrayList arrayList3 = (ArrayList) this.c;
                d52 d52Var = c52Var2.Y;
                boolean z2 = d52Var.n0;
                r42 r42Var = d52Var.K;
                if (z2) {
                    sc9 adapter = r42Var.getAdapter();
                    c52 c52Var3 = d52Var.P;
                    if (adapter != c52Var3) {
                        r42Var.setAdapter(c52Var3);
                    }
                }
                c52Var2.s = arrayList3;
                c52Var2.f();
                break;
            case 16:
                q52 q52Var = (q52) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                x22 x22Var5 = q52Var.d;
                x22Var5.dismiss();
                x22Var5.k1.presentFragment(cw1.ga(user.id));
                break;
            case 17:
                zt2.v(null, 2131742835, new c41((q52) this.b, (stb) this.c), R.raw.copy, 36);
                break;
            case 18:
                d62 d62Var = (d62) this.b;
                float[] fArr = (float[]) this.c;
                d62Var.v0(fArr[0], fArr[1]);
                break;
            case 19:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) this.b;
                d72 d72Var = (d72) this.c;
                boolean z3 = ChatAttachAlertPhotoLayout.J1;
                chatAttachAlertPhotoLayout.d.b.removeView(d72Var);
                break;
            case 20:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout2 = (ChatAttachAlertPhotoLayout) this.b;
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.c;
                boolean z4 = ChatAttachAlertPhotoLayout.J1;
                d72 d72Var2 = chatAttachAlertPhotoLayout2.e0;
                if (d72Var2 != null) {
                    d72Var2.setLayoutParams(layoutParams);
                    break;
                }
                break;
            case 21:
                ia2 ia2Var = (ia2) this.b;
                pm pmVar = (pm) this.c;
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ia2Var.h.getText());
                for (pm pmVar2 : (pm[]) spannableStringBuilder.getSpans(0, spannableStringBuilder.length(), pm.class)) {
                    if (pmVar2 == pmVar) {
                        int editTextSelectionEnd = ia2Var.h.getEditTextSelectionEnd();
                        int spanEnd = spannableStringBuilder.getSpanEnd(pmVar2);
                        int spanStart = spannableStringBuilder.getSpanStart(pmVar2);
                        ia2Var.h.getText().delete(spanStart, spanEnd);
                        int i = spanEnd - spanStart;
                        fa2 fa2Var = ia2Var.h;
                        if (spanEnd <= editTextSelectionEnd) {
                            editTextSelectionEnd -= i;
                        }
                        fa2Var.setSelection(editTextSelectionEnd);
                        break;
                    }
                }
                break;
            case 22:
                ia2 ia2Var2 = (ia2) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                if (ia2Var2.X == null || !tL_error2.text.equals("BOOSTS_REQUIRED")) {
                    String str2 = tL_error2.text;
                    if (str2.equals("REACTIONS_TOO_MANY")) {
                        str2 = qf6.G(ia2Var2.O, "ReactionMaxCountError", new Object[0]);
                    }
                    c41.b0(ia2Var2).t(str2, null).j();
                    break;
                } else {
                    ja9.f(-ia2Var2.T, ia2Var2.Y, ia2Var2.X);
                    break;
                }
            case 23:
                ga2 ga2Var = (ga2) this.b;
                pm pmVar3 = (pm) this.c;
                ia2 ia2Var3 = ga2Var.g2;
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(ia2Var3.h.getText());
                for (pm pmVar4 : (pm[]) spannableStringBuilder2.getSpans(0, spannableStringBuilder2.length(), pm.class)) {
                    if (pmVar4 == pmVar3) {
                        int editTextSelectionEnd2 = ia2Var3.h.getEditTextSelectionEnd();
                        int spanEnd2 = spannableStringBuilder2.getSpanEnd(pmVar4);
                        int spanStart2 = spannableStringBuilder2.getSpanStart(pmVar4);
                        ia2Var3.h.getText().delete(spanStart2, spanEnd2);
                        int i2 = spanEnd2 - spanStart2;
                        fa2 fa2Var2 = ia2Var3.h;
                        if (spanEnd2 <= editTextSelectionEnd2) {
                            editTextSelectionEnd2 -= i2;
                        }
                        fa2Var2.setSelection(editTextSelectionEnd2);
                        break;
                    }
                }
                break;
            case 24:
                va2 va2Var = (va2) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                va2Var.getClass();
                va2Var.presentFragment(p7b.e0(chat, true));
                break;
            case 25:
                kb2 kb2Var = (kb2) this.b;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.c;
                boolean z5 = tL_error3 == null || !tL_error3.text.equals("CHANNELS_ADMIN_PUBLIC_TOO_MUCH");
                kb2Var.d0 = z5;
                if (!z5 && kb2Var.getUserConfig().p() && !kb2Var.e0 && kb2Var.y != null) {
                    kb2Var.e0 = true;
                    kb2Var.h0();
                    kb2Var.getConnectionsManager().sendRequest(new TLRPC.TL_channels_getAdminedPublicChannels(), new wa2(kb2Var, b));
                    break;
                }
                break;
            case 26:
                kb2 kb2Var2 = (kb2) this.b;
                String str3 = (String) this.c;
                TLRPC.TL_channels_checkUsername tL_channels_checkUsername = new TLRPC.TL_channels_checkUsername();
                tL_channels_checkUsername.username = str3;
                tL_channels_checkUsername.channel = kb2Var2.getMessagesController().h1(kb2Var2.a0);
                kb2Var2.i0 = kb2Var2.getConnectionsManager().sendRequest(tL_channels_checkUsername, new do0((Object) kb2Var2, (Object) str3, (Object) tL_channels_checkUsername, (byte) 18), 2);
                break;
            case 27:
                mb2 mb2Var = (mb2) this.b;
                y41 y41Var = (y41) this.c;
                mb2Var.c.d();
                y41Var.run();
                break;
            case 28:
                ((dc2) this.b).Z((qd[]) this.c);
                break;
            default:
                dc2 dc2Var = (dc2) this.b;
                TLObject tLObject = (TLObject) this.c;
                if (tLObject instanceof TLRPC.messages_Chats) {
                    TLRPC.messages_Chats messages_chats = (TLRPC.messages_Chats) tLObject;
                    dc2Var.getMessagesController().d4(messages_chats.chats, false);
                    ArrayList<TLRPC.Chat> arrayList4 = messages_chats.chats;
                    dc2Var.w = arrayList4;
                    Iterator<TLRPC.Chat> it = arrayList4.iterator();
                    while (it.hasNext()) {
                        TLRPC.Chat next = it.next();
                        if (oe2.c0(next) || oe2.p0(next)) {
                            it.remove();
                        }
                    }
                }
                dc2Var.x = false;
                dc2Var.y = true;
                dc2Var.g0();
                break;
        }
    }
}
