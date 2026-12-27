// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ise implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mse b;

    public /* synthetic */ ise(mse mseVar, byte b) {
        this.a = b;
        this.b = mseVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        mse mseVar;
        byte b = this.a;
        mse mseVar2 = this.b;
        switch (b) {
            case 0:
                if (!mseVar2.T && mseVar2.b0 <= 0.0f && (mseVar = ((xse) mseVar2.a.e).R) != null) {
                    an.F2(mseVar);
                    break;
                }
                break;
            default:
                if (mseVar2.h0 == 8) {
                    mseVar2.h0 = -1;
                    mseVar2.invalidate();
                    try {
                        mseVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    xse xseVar = (xse) mseVar2.a.e;
                    String trim = xseVar.n.trim();
                    if (!trim.isEmpty()) {
                        byte b2 = 4;
                        if (xseVar.c == 4) {
                            c cVar = xseVar.b;
                            nse nseVar = new nse(xseVar, b2);
                            mse mseVar3 = xseVar.R;
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            bqd bqdVar = chatActivityEnterView.N4;
                            qx1 qx1Var = chatActivityEnterView.H3;
                            wz1 wz1Var = chatActivityEnterView.N0;
                            if (wz1Var != null && wz1Var.getWidth() > 0) {
                                hj7 hj7Var = chatActivityEnterView.P0;
                                if (hj7Var != null) {
                                    hj7Var.f(false);
                                }
                                an.r(chatActivityEnterView.r6);
                                t02 t02Var = new t02(chatActivityEnterView, chatActivityEnterView.getContext(), bqdVar, mseVar3);
                                chatActivityEnterView.P0 = t02Var;
                                t02Var.setOnDismissListener(new wy1(chatActivityEnterView, (byte) 0));
                                rz rzVar = mseVar3 != null ? new rz(mseVar3) : null;
                                boolean[] zArr = new boolean[1];
                                if (rzVar != null) {
                                    hj7 hj7Var2 = chatActivityEnterView.P0;
                                    lq4 lq4Var = new lq4();
                                    lq4Var.c = zArr;
                                    lq4Var.d = rzVar;
                                    lq4Var.b = new float[4];
                                    hj7Var2.p0 = lq4Var;
                                    hj7Var2.q0 = rzVar;
                                }
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.peer_id = wp7.w1(chatActivityEnterView.U).C1(chatActivityEnterView.I3);
                                tL_message.from_id = wp7.w1(chatActivityEnterView.U).C1(aee.h(chatActivityEnterView.U).e());
                                CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                                hh7.d(charSequenceArr[0], true);
                                tL_message.entities.addAll(c57.e0(chatActivityEnterView.U).Z(charSequenceArr, true, true));
                                tL_message.message = charSequenceArr[0].toString();
                                hh7 hh7Var = chatActivityEnterView.L3;
                                if (hh7Var != null && !hh7Var.p) {
                                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                    hh7 hh7Var2 = chatActivityEnterView.M3;
                                    if (hh7Var2 != null) {
                                        tL_messageReplyHeader.flags |= 2;
                                        tL_messageReplyHeader.reply_to_top_id = hh7Var2.i1();
                                    }
                                    tL_messageReplyHeader.flags |= 16;
                                    tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.L3.i1();
                                    tL_message.reply_to = tL_messageReplyHeader;
                                }
                                hh7 hh7Var3 = new hh7(chatActivityEnterView.U, tL_message, false, false);
                                hh7 hh7Var4 = chatActivityEnterView.L3;
                                if (hh7Var4 != null && !hh7Var4.p) {
                                    hh7Var3.C = hh7Var4;
                                }
                                hh7Var3.B0 = true;
                                hh7Var3.c3 = Boolean.TRUE;
                                hh7Var3.D = 0;
                                hh7Var3.o0(null);
                                hh7Var3.w1 = true;
                                chatActivityEnterView.P0.r(cz6.s(hh7Var3));
                                xy1 xy1Var = new xy1(chatActivityEnterView, zArr, nseVar, trim, (byte) 0);
                                chatActivityEnterView.P0.s(wz1Var, true, new s91(xy1Var, (byte) 12));
                                if (chatActivityEnterView.I3 >= 0) {
                                    chatActivityEnterView.P0.a(qx1Var);
                                    chatActivityEnterView.P0.p(chatActivityEnterView.G8);
                                }
                                w66 I = w66.I(chatActivityEnterView, bqdVar, wz1Var);
                                boolean z = qx1Var != null && nee.D(qx1Var.j());
                                if (qx1Var != null && qx1Var.T4()) {
                                    I.b(R.drawable.msg_calendar2, oo6.M0(z ? 2131745070 : 2131745421, null), new wk1(chatActivityEnterView, xy1Var, (byte) 27), false);
                                }
                                if (!z && (chatActivityEnterView.K0 <= 0 || chatActivityEnterView.d())) {
                                    I.b(R.drawable.input_notify_off, oo6.M0(2131745139, null), new sq1(xy1Var, (byte) 14), false);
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
