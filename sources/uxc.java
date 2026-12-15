// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yxc b;

    public /* synthetic */ uxc(yxc yxcVar, byte b) {
        this.a = b;
        this.b = yxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        yxc yxcVar;
        byte b = this.a;
        yxc yxcVar2 = this.b;
        switch (b) {
            case 0:
                if (!yxcVar2.Q && yxcVar2.V <= 0.0f && (yxcVar = ((hyc) yxcVar2.a.e).O) != null) {
                    bm.E2(yxcVar);
                    break;
                }
                break;
            default:
                if (yxcVar2.e0 == 8) {
                    yxcVar2.e0 = -1;
                    yxcVar2.invalidate();
                    try {
                        yxcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    hyc hycVar = (hyc) yxcVar2.a.e;
                    String trim = hycVar.n.trim();
                    if (!trim.isEmpty()) {
                        byte b2 = 4;
                        if (hycVar.c == 4) {
                            c cVar = hycVar.b;
                            zxc zxcVar = new zxc(hycVar, b2);
                            yxc yxcVar3 = hycVar.O;
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i = ChatActivityEnterView.U7;
                            ayb aybVar = chatActivityEnterView.K4;
                            gw1 gw1Var = chatActivityEnterView.E3;
                            jy1 jy1Var = chatActivityEnterView.K0;
                            if (jy1Var != null && jy1Var.getWidth() > 0) {
                                cd7 cd7Var = chatActivityEnterView.M0;
                                if (cd7Var != null) {
                                    cd7Var.f(false);
                                }
                                bm.r(chatActivityEnterView.o6);
                                fz1 fz1Var = new fz1(chatActivityEnterView, chatActivityEnterView.getContext(), aybVar, yxcVar3);
                                chatActivityEnterView.M0 = fz1Var;
                                fz1Var.setOnDismissListener(new ix1(chatActivityEnterView, (byte) 0));
                                oy oyVar = yxcVar3 != null ? new oy(yxcVar3) : null;
                                boolean[] zArr = new boolean[1];
                                if (oyVar != null) {
                                    cd7 cd7Var2 = chatActivityEnterView.M0;
                                    wl4 wl4Var = new wl4();
                                    wl4Var.c = zArr;
                                    wl4Var.d = oyVar;
                                    wl4Var.b = new float[4];
                                    cd7Var2.m0 = wl4Var;
                                    cd7Var2.n0 = oyVar;
                                }
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.peer_id = mj7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                                tL_message.from_id = mj7.s1(chatActivityEnterView.R).y1(glc.h(chatActivityEnterView.R).e());
                                CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                                bb7.d(charSequenceArr[0], true);
                                tL_message.entities.addAll(qy6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                                tL_message.message = charSequenceArr[0].toString();
                                bb7 bb7Var = chatActivityEnterView.I3;
                                if (bb7Var != null && !bb7Var.p) {
                                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                    bb7 bb7Var2 = chatActivityEnterView.J3;
                                    if (bb7Var2 != null) {
                                        tL_messageReplyHeader.flags |= 2;
                                        tL_messageReplyHeader.reply_to_top_id = bb7Var2.f1();
                                    }
                                    tL_messageReplyHeader.flags |= 16;
                                    tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.f1();
                                    tL_message.reply_to = tL_messageReplyHeader;
                                }
                                bb7 bb7Var3 = new bb7(chatActivityEnterView.R, tL_message, false, false);
                                bb7 bb7Var4 = chatActivityEnterView.I3;
                                if (bb7Var4 != null && !bb7Var4.p) {
                                    bb7Var3.C = bb7Var4;
                                }
                                bb7Var3.B0 = true;
                                bb7Var3.X2 = Boolean.TRUE;
                                bb7Var3.D = 0;
                                bb7Var3.n0(null);
                                bb7Var3.w1 = true;
                                chatActivityEnterView.M0.r(jo4.t(bb7Var3));
                                jx1 jx1Var = new jx1(chatActivityEnterView, zArr, zxcVar, trim, (byte) 0);
                                chatActivityEnterView.M0.s(jy1Var, true, new x81(jx1Var, (byte) 11));
                                if (chatActivityEnterView.F3 >= 0) {
                                    chatActivityEnterView.M0.a(gw1Var);
                                    chatActivityEnterView.M0.p(chatActivityEnterView.l7);
                                }
                                t06 I = t06.I(chatActivityEnterView, aybVar, jy1Var);
                                boolean z = gw1Var != null && tlc.D(gw1Var.h());
                                if (gw1Var != null && gw1Var.L4()) {
                                    I.b(R.drawable.msg_calendar2, ii6.M0(z ? 2131745148 : 2131745499, null), new hk1(chatActivityEnterView, jx1Var, (byte) 25), false);
                                }
                                if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                    I.b(R.drawable.input_notify_off, ii6.M0(2131745217, null), new hp1(jx1Var, (byte) 13), false);
                                }
                                I.b0();
                                chatActivityEnterView.M0.q(I);
                                chatActivityEnterView.M0.show();
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }
}
