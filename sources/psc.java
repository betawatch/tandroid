// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class psc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tsc b;

    public /* synthetic */ psc(tsc tscVar, byte b) {
        this.a = b;
        this.b = tscVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        tsc tscVar;
        byte b = this.a;
        tsc tscVar2 = this.b;
        switch (b) {
            case 0:
                if (!tscVar2.R && tscVar2.W <= 0.0f && (tscVar = ((btc) tscVar2.a.e).L) != null) {
                    gl.C2(tscVar);
                    break;
                }
                break;
            default:
                if (tscVar2.f0 == 0) {
                    tscVar2.f0 = -1;
                    tscVar2.invalidate();
                    try {
                        tscVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    btc btcVar = (btc) tscVar2.a.e;
                    String trim = btcVar.n.trim();
                    if (!trim.isEmpty() && btcVar.c == 4) {
                        c cVar = btcVar.b;
                        usc uscVar = new usc(btcVar, (byte) 1);
                        tsc tscVar3 = btcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i = ChatActivityEnterView.X7;
                        atb atbVar = chatActivityEnterView.K4;
                        ov1 ov1Var = chatActivityEnterView.E3;
                        qx1 qx1Var = chatActivityEnterView.K0;
                        if (qx1Var != null && qx1Var.getWidth() > 0) {
                            z97 z97Var = chatActivityEnterView.M0;
                            if (z97Var != null) {
                                z97Var.f(false);
                            }
                            gl.r(chatActivityEnterView.p6);
                            ny1 ny1Var = new ny1(chatActivityEnterView, chatActivityEnterView.getContext(), atbVar, tscVar3);
                            chatActivityEnterView.M0 = ny1Var;
                            ny1Var.setOnDismissListener(new pw1(chatActivityEnterView, (byte) 0));
                            px pxVar = tscVar3 != null ? new px(tscVar3) : null;
                            boolean[] zArr = new boolean[1];
                            if (pxVar != null) {
                                z97 z97Var2 = chatActivityEnterView.M0;
                                wj4 wj4Var = new wj4();
                                wj4Var.c = zArr;
                                wj4Var.d = pxVar;
                                wj4Var.b = new float[4];
                                z97Var2.m0 = wj4Var;
                                z97Var2.n0 = pxVar;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = fg7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = fg7.s1(chatActivityEnterView.R).y1(dgc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            z77.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(nv6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            z77 z77Var = chatActivityEnterView.I3;
                            if (z77Var != null && !z77Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                z77 z77Var2 = chatActivityEnterView.J3;
                                if (z77Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = z77Var2.e1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            z77 z77Var3 = new z77(chatActivityEnterView.R, tL_message, false, false);
                            z77 z77Var4 = chatActivityEnterView.I3;
                            if (z77Var4 != null && !z77Var4.p) {
                                z77Var3.C = z77Var4;
                            }
                            z77Var3.B0 = true;
                            z77Var3.W2 = Boolean.TRUE;
                            z77Var3.D = 0;
                            z77Var3.n0(null);
                            z77Var3.w1 = true;
                            chatActivityEnterView.M0.r(nf4.u(z77Var3));
                            qw1 qw1Var = new qw1(chatActivityEnterView, zArr, uscVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(qx1Var, true, new f91(qw1Var, (byte) 10));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(ov1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.o7);
                            }
                            hx5 I = hx5.I(chatActivityEnterView, atbVar, qx1Var);
                            byte b2 = (ov1Var == null || !rgc.D(ov1Var.i())) ? (byte) 0 : (byte) 1;
                            if (ov1Var != null && ov1Var.M4()) {
                                I.b(R.drawable.msg_calendar2, ue6.M0(b2 != 0 ? 2131745229 : 2131745574, null), new xj1(chatActivityEnterView, qw1Var, (byte) 26), false);
                            }
                            if (b2 == 0 && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(R.drawable.input_notify_off, ue6.M0(2131745298, null), new no1(qw1Var, (byte) 13), false);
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
