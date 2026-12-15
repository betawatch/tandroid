// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rxc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vxc b;

    public /* synthetic */ rxc(vxc vxcVar, byte b) {
        this.a = b;
        this.b = vxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        vxc vxcVar;
        byte b = this.a;
        vxc vxcVar2 = this.b;
        switch (b) {
            case 0:
                if (!vxcVar2.Q && vxcVar2.V <= 0.0f && (vxcVar = ((fyc) vxcVar2.a.e).O) != null) {
                    bm.E2(vxcVar);
                    break;
                }
                break;
            default:
                if (vxcVar2.e0 == 8) {
                    vxcVar2.e0 = -1;
                    vxcVar2.invalidate();
                    try {
                        vxcVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    fyc fycVar = (fyc) vxcVar2.a.e;
                    String trim = fycVar.n.trim();
                    if (!trim.isEmpty()) {
                        byte b2 = 4;
                        if (fycVar.c == 4) {
                            c cVar = fycVar.b;
                            wxc wxcVar = new wxc(fycVar, b2);
                            vxc vxcVar3 = fycVar.O;
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            int i = ChatActivityEnterView.U7;
                            yxb yxbVar = chatActivityEnterView.K4;
                            gw1 gw1Var = chatActivityEnterView.E3;
                            jy1 jy1Var = chatActivityEnterView.K0;
                            if (jy1Var != null && jy1Var.getWidth() > 0) {
                                bd7 bd7Var = chatActivityEnterView.M0;
                                if (bd7Var != null) {
                                    bd7Var.f(false);
                                }
                                bm.r(chatActivityEnterView.o6);
                                fz1 fz1Var = new fz1(chatActivityEnterView, chatActivityEnterView.getContext(), yxbVar, vxcVar3);
                                chatActivityEnterView.M0 = fz1Var;
                                fz1Var.setOnDismissListener(new ix1(chatActivityEnterView, (byte) 0));
                                oy oyVar = vxcVar3 != null ? new oy(vxcVar3) : null;
                                boolean[] zArr = new boolean[1];
                                if (oyVar != null) {
                                    bd7 bd7Var2 = chatActivityEnterView.M0;
                                    vl4 vl4Var = new vl4();
                                    vl4Var.c = zArr;
                                    vl4Var.d = oyVar;
                                    vl4Var.b = new float[4];
                                    bd7Var2.m0 = vl4Var;
                                    bd7Var2.n0 = oyVar;
                                }
                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                tL_message.out = true;
                                tL_message.peer_id = lj7.s1(chatActivityEnterView.R).y1(chatActivityEnterView.F3);
                                tL_message.from_id = lj7.s1(chatActivityEnterView.R).y1(dlc.h(chatActivityEnterView.R).e());
                                CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                                ab7.d(charSequenceArr[0], true);
                                tL_message.entities.addAll(py6.d0(chatActivityEnterView.R).Y(charSequenceArr, true, true));
                                tL_message.message = charSequenceArr[0].toString();
                                ab7 ab7Var = chatActivityEnterView.I3;
                                if (ab7Var != null && !ab7Var.p) {
                                    TLRPC.TL_messageReplyHeader tL_messageReplyHeader = new TLRPC.TL_messageReplyHeader();
                                    ab7 ab7Var2 = chatActivityEnterView.J3;
                                    if (ab7Var2 != null) {
                                        tL_messageReplyHeader.flags |= 2;
                                        tL_messageReplyHeader.reply_to_top_id = ab7Var2.f1();
                                    }
                                    tL_messageReplyHeader.flags |= 16;
                                    tL_messageReplyHeader.reply_to_msg_id = chatActivityEnterView.I3.f1();
                                    tL_message.reply_to = tL_messageReplyHeader;
                                }
                                ab7 ab7Var3 = new ab7(chatActivityEnterView.R, tL_message, false, false);
                                ab7 ab7Var4 = chatActivityEnterView.I3;
                                if (ab7Var4 != null && !ab7Var4.p) {
                                    ab7Var3.C = ab7Var4;
                                }
                                ab7Var3.B0 = true;
                                ab7Var3.X2 = Boolean.TRUE;
                                ab7Var3.D = 0;
                                ab7Var3.n0(null);
                                ab7Var3.w1 = true;
                                chatActivityEnterView.M0.r(io4.t(ab7Var3));
                                jx1 jx1Var = new jx1(chatActivityEnterView, zArr, wxcVar, trim, (byte) 0);
                                chatActivityEnterView.M0.s(jy1Var, true, new x81(jx1Var, (byte) 11));
                                if (chatActivityEnterView.F3 >= 0) {
                                    chatActivityEnterView.M0.a(gw1Var);
                                    chatActivityEnterView.M0.p(chatActivityEnterView.l7);
                                }
                                s06 I = s06.I(chatActivityEnterView, yxbVar, jy1Var);
                                boolean z = gw1Var != null && rlc.D(gw1Var.h());
                                if (gw1Var != null && gw1Var.L4()) {
                                    I.b(R.drawable.msg_calendar2, hi6.M0(z ? 2131745148 : 2131745499, null), new hk1(chatActivityEnterView, jx1Var, (byte) 25), false);
                                }
                                if (!z && (chatActivityEnterView.H0 <= 0 || chatActivityEnterView.c())) {
                                    I.b(R.drawable.input_notify_off, hi6.M0(2131745217, null), new hp1(jx1Var, (byte) 13), false);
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
