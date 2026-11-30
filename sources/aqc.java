// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class aqc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eqc b;

    public /* synthetic */ aqc(eqc eqcVar, byte b) {
        this.a = b;
        this.b = eqcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        eqc eqcVar;
        byte b = this.a;
        eqc eqcVar2 = this.b;
        switch (b) {
            case 0:
                if (!eqcVar2.R && eqcVar2.W <= 0.0f && (eqcVar = ((mqc) eqcVar2.a.e).L) != null) {
                    gl.C2(eqcVar);
                    break;
                }
                break;
            default:
                if (eqcVar2.f0 == 0) {
                    eqcVar2.f0 = -1;
                    eqcVar2.invalidate();
                    try {
                        eqcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    mqc mqcVar = (mqc) eqcVar2.a.e;
                    String trim = mqcVar.n.trim();
                    if (!trim.isEmpty() && mqcVar.c == 4) {
                        c cVar = mqcVar.b;
                        fqc fqcVar = new fqc(mqcVar, (byte) 1);
                        eqc eqcVar3 = mqcVar.L;
                        ChatActivityEnterView chatActivityEnterView = cVar.a;
                        int i = ChatActivityEnterView.X7;
                        kqb kqbVar = chatActivityEnterView.K4;
                        cv1 cv1Var = chatActivityEnterView.E3;
                        ex1 ex1Var = chatActivityEnterView.K0;
                        if (ex1Var != null && ex1Var.getWidth() > 0) {
                            x77 x77Var = chatActivityEnterView.M0;
                            if (x77Var != null) {
                                x77Var.f(false);
                            }
                            gl.r(chatActivityEnterView.p6);
                            by1 by1Var = new by1(chatActivityEnterView, chatActivityEnterView.getContext(), kqbVar, eqcVar3);
                            chatActivityEnterView.M0 = by1Var;
                            by1Var.setOnDismissListener(new dw1(chatActivityEnterView, (byte) 0));
                            qx qxVar = eqcVar3 != null ? new qx(eqcVar3) : null;
                            boolean[] zArr = new boolean[1];
                            if (qxVar != null) {
                                x77 x77Var2 = chatActivityEnterView.M0;
                                si4 si4Var = new si4();
                                si4Var.c = zArr;
                                si4Var.d = qxVar;
                                si4Var.b = new float[4];
                                x77Var2.m0 = si4Var;
                                x77Var2.n0 = qxVar;
                            }
                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                            tL_message.out = true;
                            tL_message.peer_id = ce7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                            tL_message.from_id = ce7.s1(chatActivityEnterView.R).y1(pdc.h(chatActivityEnterView.R).e());
                            CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                            y57.d(charSequenceArr[0], true);
                            tL_message.entities.addAll(ot6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                            tL_message.message = charSequenceArr[0].toString();
                            y57 y57Var = chatActivityEnterView.I3;
                            if (y57Var != null && !y57Var.p) {
                                TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                y57 y57Var2 = chatActivityEnterView.J3;
                                if (y57Var2 != null) {
                                    tL_messageReplyHeader.flags |= 2;
                                    tL_messageReplyHeader.reply_to_top_id = y57Var2.e1();
                                }
                                tL_messageReplyHeader.flags |= 16;
                                tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.e1();
                                tL_message.reply_to = tL_messageReplyHeader;
                            }
                            y57 y57Var3 = new y57(chatActivityEnterView.R, tL_message, false, false);
                            y57 y57Var4 = chatActivityEnterView.I3;
                            if (y57Var4 != null && !y57Var4.p) {
                                y57Var3.C = y57Var4;
                            }
                            y57Var3.B0 = true;
                            y57Var3.W2 = Boolean.TRUE;
                            y57Var3.D = 0;
                            y57Var3.n0(null);
                            y57Var3.w1 = true;
                            chatActivityEnterView.M0.r(me4.t(y57Var3));
                            ew1 ew1Var = new ew1(chatActivityEnterView, zArr, fqcVar, trim, (byte) 0);
                            chatActivityEnterView.M0.s(ex1Var, true, new t81(ew1Var, (byte) 10));
                            if (chatActivityEnterView.F3 >= 0) {
                                chatActivityEnterView.M0.a(cv1Var);
                                chatActivityEnterView.M0.p(chatActivityEnterView.o7);
                            }
                            gv5 I = gv5.I(chatActivityEnterView, kqbVar, ex1Var);
                            byte b2 = (cv1Var == null || !cec.D(cv1Var.h())) ? (byte) 0 : (byte) 1;
                            if (cv1Var != null && cv1Var.L4()) {
                                I.b(R.drawable.msg_calendar2, sc6.M0(b2 != 0 ? 2131745234 : 2131745579, null), new lj1(chatActivityEnterView, ew1Var, (byte) 26), false);
                            }
                            if (b2 == 0 && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                I.b(R.drawable.input_notify_off, sc6.M0(2131745303, null), new io1(ew1Var, (byte) 11), false);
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
