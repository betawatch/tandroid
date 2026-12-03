// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ktc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ otc b;

    public /* synthetic */ ktc(otc otcVar, byte b) {
        this.a = b;
        this.b = otcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        otc otcVar;
        byte b = this.a;
        otc otcVar2 = this.b;
        switch (b) {
            case 0:
                if (!otcVar2.R && otcVar2.W <= 0.0f && (otcVar = ((wtc) otcVar2.a.e).L) != null) {
                    pl.D2(otcVar);
                    break;
                }
                break;
            default:
                if (otcVar2.f0 == 0) {
                    otcVar2.f0 = -1;
                    otcVar2.invalidate();
                    byte b2 = 3;
                    try {
                        otcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    wtc wtcVar = (wtc) otcVar2.a.e;
                    String trim = wtcVar.n.trim();
                    if (!trim.isEmpty() && wtcVar.c == 4) {
                        c cVar = wtcVar.b;
                        ptc ptcVar = new ptc(wtcVar, b2);
                        otc otcVar3 = wtcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i = ChatActivityEnterView.Y7;
                        stb stbVar = chatActivityEnterView.K4;
                        cw1 cw1Var = chatActivityEnterView.E3;
                        ey1 ey1Var = chatActivityEnterView.K0;
                        if (ey1Var != null && ey1Var.getWidth() > 0) {
                            ua7 ua7Var = chatActivityEnterView.M0;
                            if (ua7Var != null) {
                                ua7Var.f(false);
                            }
                            pl.r(chatActivityEnterView.q6);
                            bz1 bz1Var = new bz1(chatActivityEnterView, chatActivityEnterView.getContext(), stbVar, otcVar3);
                            chatActivityEnterView.M0 = bz1Var;
                            bz1Var.setOnDismissListener(new dx1(chatActivityEnterView, (byte) 0));
                            ey eyVar = otcVar3 != null ? new ey(otcVar3) : null;
                            boolean[] zArr = new boolean[1];
                            if (eyVar != null) {
                                ua7 ua7Var2 = chatActivityEnterView.M0;
                                qk4 qk4Var = new qk4();
                                qk4Var.c = zArr;
                                qk4Var.d = eyVar;
                                qk4Var.b = new float[4];
                                ua7Var2.m0 = qk4Var;
                                ua7Var2.n0 = eyVar;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = ah7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = ah7.s1(chatActivityEnterView.R).y1(ygc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            u87.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(iw6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            u87 u87Var = chatActivityEnterView.I3;
                            if (u87Var != null && !u87Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                u87 u87Var2 = chatActivityEnterView.J3;
                                if (u87Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = u87Var2.f1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.f1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            u87 u87Var3 = new u87(chatActivityEnterView.R, tL_message, false, false);
                            u87 u87Var4 = chatActivityEnterView.I3;
                            if (u87Var4 != null && !u87Var4.p) {
                                u87Var3.C = u87Var4;
                            }
                            u87Var3.B0 = true;
                            u87Var3.W2 = Boolean.TRUE;
                            u87Var3.D = 0;
                            u87Var3.n0(null);
                            u87Var3.w1 = true;
                            chatActivityEnterView.M0.r(en4.t(u87Var3));
                            ex1 ex1Var = new ex1(chatActivityEnterView, zArr, ptcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(ey1Var, true, new s91(ex1Var, (byte) 10));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(cw1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.p7);
                            }
                            dy5 I = dy5.I(chatActivityEnterView, stbVar, ey1Var);
                            boolean z = cw1Var != null && mhc.D(cw1Var.i());
                            if (cw1Var != null && cw1Var.M4()) {
                                I.b(R.drawable.msg_calendar2, qf6.M0(z ? 2131745227 : 2131745572, null), new lk1(chatActivityEnterView, ex1Var, (byte) 26), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(R.drawable.input_notify_off, qf6.M0(2131745296, null), new cp1(ex1Var, (byte) 13), false);
                            }
                            I.b0();
                            chatActivityEnterView.M0.q(I);
                            chatActivityEnterView.M0.show();
                            break;
                        }
                    }
                }
                break;
        }
    }
}
