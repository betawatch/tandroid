// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jkf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nkf b;

    public /* synthetic */ jkf(nkf nkfVar, byte b) {
        this.a = b;
        this.b = nkfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        nkf nkfVar;
        byte b = this.a;
        nkf nkfVar2 = this.b;
        switch (b) {
            case 0:
                if (!nkfVar2.T && nkfVar2.b0 <= 0.0f && (nkfVar = ((ykf) nkfVar2.a.e).R) != null) {
                    nm.F2(nkfVar);
                    break;
                }
                break;
            default:
                if (nkfVar2.h0 == 8) {
                    nkfVar2.h0 = -1;
                    nkfVar2.invalidate();
                    try {
                        nkfVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ykf ykfVar = (ykf) nkfVar2.a.e;
                    String trim = ykfVar.n.trim();
                    if (!trim.isEmpty()) {
                        byte b2 = 4;
                        if (ykfVar.c == 4) {
                            c cVar = ykfVar.b;
                            okf okfVar = new okf(ykfVar, b2);
                            nkf nkfVar3 = ykfVar.R;
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            wie wieVar = chatActivityEnterView.N4;
                            yv1 yv1Var = chatActivityEnterView.H3;
                            cy1 cy1Var = chatActivityEnterView.N0;
                            if (cy1Var != null && cy1Var.getWidth() > 0) {
                                vc7 vc7Var = chatActivityEnterView.P0;
                                if (vc7Var != null) {
                                    vc7Var.f(false);
                                }
                                nm.r(chatActivityEnterView.r6);
                                zy1 zy1Var = new zy1(chatActivityEnterView, chatActivityEnterView.getContext(), wieVar, nkfVar3);
                                chatActivityEnterView.P0 = zy1Var;
                                zy1Var.setOnDismissListener(new dx1(chatActivityEnterView, (byte) 0));
                                cz czVar = nkfVar3 != null ? new cz(nkfVar3) : null;
                                boolean[] zArr = new boolean[1];
                                if (czVar != null) {
                                    vc7 vc7Var2 = chatActivityEnterView.P0;
                                    vc7Var2.p0 = new sm4(zArr, czVar);
                                    vc7Var2.q0 = czVar;
                                }
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.peer_id = gj7.w1(chatActivityEnterView.U).C1(chatActivityEnterView.I3);
                                tL_message.from_id = gj7.w1(chatActivityEnterView.U).C1(b6f.h(chatActivityEnterView.U).e());
                                CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                                xa7.d(charSequenceArr[0], true);
                                tL_message.entities.addAll(sy6.e0(chatActivityEnterView.U).Z(charSequenceArr, true, true));
                                tL_message.message = charSequenceArr[0].toString();
                                xa7 xa7Var = chatActivityEnterView.L3;
                                if (xa7Var != null && !xa7Var.p) {
                                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                    xa7 xa7Var2 = chatActivityEnterView.M3;
                                    if (xa7Var2 != null) {
                                        tL_messageReplyHeader.flags |= 2;
                                        tL_messageReplyHeader.reply_to_top_id = xa7Var2.j1();
                                    }
                                    tL_messageReplyHeader.flags |= 16;
                                    tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.L3.j1();
                                    tL_message.reply_to = tL_messageReplyHeader;
                                }
                                xa7 xa7Var3 = new xa7(chatActivityEnterView.U, tL_message, false, false);
                                xa7 xa7Var4 = chatActivityEnterView.L3;
                                if (xa7Var4 != null && !xa7Var4.p) {
                                    xa7Var3.C = xa7Var4;
                                }
                                xa7Var3.B0 = true;
                                xa7Var3.c3 = Boolean.TRUE;
                                xa7Var3.D = 0;
                                xa7Var3.o0(null);
                                xa7Var3.w1 = true;
                                chatActivityEnterView.P0.r(ss6.t(xa7Var3));
                                ex1 ex1Var = new ex1(chatActivityEnterView, zArr, okfVar, trim, (byte) 0);
                                chatActivityEnterView.P0.s(cy1Var, true, new o81(ex1Var, (byte) 12));
                                if (chatActivityEnterView.I3 >= 0) {
                                    chatActivityEnterView.P0.a(yv1Var);
                                    chatActivityEnterView.P0.p(chatActivityEnterView.G8);
                                }
                                g16 I = g16.I(chatActivityEnterView, wieVar, cy1Var);
                                boolean z = yv1Var != null && n6f.D(yv1Var.i());
                                if (yv1Var != null && yv1Var.T4()) {
                                    I.b(R.drawable.msg_calendar2, ki6.M0(z ? 2131745070 : 2131745421, null), new nj1(chatActivityEnterView, ex1Var, (byte) 27), false);
                                }
                                if (!z && (chatActivityEnterView.K0 <= 0 || chatActivityEnterView.e())) {
                                    I.b(R.drawable.input_notify_off, ki6.M0(2131745139, null), new ep1(ex1Var, (byte) 14), false);
                                }
                                I.b0();
                                chatActivityEnterView.P0.q(I);
                                chatActivityEnterView.P0.show();
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
