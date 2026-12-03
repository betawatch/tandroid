// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                    ol.C2(otcVar);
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
                        bw1 bw1Var = chatActivityEnterView.E3;
                        dy1 dy1Var = chatActivityEnterView.K0;
                        if (dy1Var != null && dy1Var.getWidth() > 0) {
                            ta7 ta7Var = chatActivityEnterView.M0;
                            if (ta7Var != null) {
                                ta7Var.f(false);
                            }
                            ol.r(chatActivityEnterView.q6);
                            az1 az1Var = new az1(chatActivityEnterView, chatActivityEnterView.getContext(), stbVar, otcVar3);
                            chatActivityEnterView.M0 = az1Var;
                            az1Var.setOnDismissListener(new cx1(chatActivityEnterView, (byte) 0));
                            dy dyVar = otcVar3 != null ? new dy(otcVar3) : null;
                            boolean[] zArr = new boolean[1];
                            if (dyVar != null) {
                                ta7 ta7Var2 = chatActivityEnterView.M0;
                                qk4 qk4Var = new qk4();
                                qk4Var.c = zArr;
                                qk4Var.d = dyVar;
                                qk4Var.b = new float[4];
                                ta7Var2.m0 = qk4Var;
                                ta7Var2.n0 = dyVar;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = zg7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = zg7.s1(chatActivityEnterView.R).y1(ygc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            t87.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(hw6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            t87 t87Var = chatActivityEnterView.I3;
                            if (t87Var != null && !t87Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                t87 t87Var2 = chatActivityEnterView.J3;
                                if (t87Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = t87Var2.e1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            t87 t87Var3 = new t87(chatActivityEnterView.R, tL_message, false, false);
                            t87 t87Var4 = chatActivityEnterView.I3;
                            if (t87Var4 != null && !t87Var4.p) {
                                t87Var3.C = t87Var4;
                            }
                            t87Var3.B0 = true;
                            t87Var3.W2 = Boolean.TRUE;
                            t87Var3.D = 0;
                            t87Var3.n0(null);
                            t87Var3.w1 = true;
                            chatActivityEnterView.M0.r(jg4.t(t87Var3));
                            dx1 dx1Var = new dx1(chatActivityEnterView, zArr, ptcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(dy1Var, true, new r91(dx1Var, (byte) 10));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(bw1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.p7);
                            }
                            cy5 I = cy5.I(chatActivityEnterView, stbVar, dy1Var);
                            boolean z = bw1Var != null && mhc.D(bw1Var.i());
                            if (bw1Var != null && bw1Var.M4()) {
                                I.b(R.drawable.msg_calendar2, pf6.M0(z ? 2131745229 : 2131745574, null), new kk1(chatActivityEnterView, dx1Var, (byte) 26), false);
                            }
                            if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(R.drawable.input_notify_off, pf6.M0(2131745298, null), new ap1(dx1Var, (byte) 13), false);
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
