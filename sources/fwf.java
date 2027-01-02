// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fwf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jwf b;

    public /* synthetic */ fwf(jwf jwfVar, byte b) {
        this.a = b;
        this.b = jwfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        jwf jwfVar;
        byte b = this.a;
        jwf jwfVar2 = this.b;
        switch (b) {
            case 0:
                if (!jwfVar2.T && jwfVar2.b0 <= 0.0f && (jwfVar = ((twf) jwfVar2.a.d).R) != null) {
                    pm.F2(jwfVar);
                    break;
                }
                break;
            default:
                if (jwfVar2.h0 == 8) {
                    jwfVar2.h0 = -1;
                    jwfVar2.invalidate();
                    try {
                        jwfVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    twf twfVar = (twf) jwfVar2.a.d;
                    String trim = twfVar.n.trim();
                    if (!trim.isEmpty()) {
                        byte b2 = 4;
                        if (twfVar.c == 4) {
                            c cVar = twfVar.b;
                            kwf kwfVar = new kwf(twfVar, b2);
                            jwf jwfVar3 = twfVar.R;
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            ave aveVar = chatActivityEnterView.N4;
                            ku1 ku1Var = chatActivityEnterView.H3;
                            qw1 qw1Var = chatActivityEnterView.N0;
                            if (qw1Var != null && qw1Var.getWidth() > 0) {
                                h77 h77Var = chatActivityEnterView.P0;
                                if (h77Var != null) {
                                    h77Var.f(false);
                                }
                                pm.r(chatActivityEnterView.r6);
                                mx1 mx1Var = new mx1(chatActivityEnterView, chatActivityEnterView.getContext(), aveVar, jwfVar3);
                                chatActivityEnterView.P0 = mx1Var;
                                mx1Var.setOnDismissListener(new pv1(chatActivityEnterView, (byte) 0));
                                xy xyVar = jwfVar3 != null ? new xy(jwfVar3) : null;
                                boolean[] zArr = new boolean[1];
                                if (xyVar != null) {
                                    h77 h77Var2 = chatActivityEnterView.P0;
                                    h77Var2.p0 = new mi4(zArr, xyVar);
                                    h77Var2.q0 = xyVar;
                                }
                                lgc lgcVar = new lgc();
                                lgcVar.out = true;
                                lgcVar.peer_id = rd7.w1(chatActivityEnterView.U).C1(chatActivityEnterView.I3);
                                lgcVar.from_id = rd7.w1(chatActivityEnterView.U).C1(yhf.h(chatActivityEnterView.U).e());
                                CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                                n57.d(charSequenceArr[0], true);
                                lgcVar.entities.addAll(ut6.e0(chatActivityEnterView.U).Z(charSequenceArr, true, true));
                                lgcVar.message = charSequenceArr[0].toString();
                                n57 n57Var = chatActivityEnterView.L3;
                                if (n57Var != null && !n57Var.p) {
                                    bgc bgcVar = new bgc();
                                    n57 n57Var2 = chatActivityEnterView.M3;
                                    if (n57Var2 != null) {
                                        bgcVar.flags |= 2;
                                        bgcVar.reply_to_top_id = n57Var2.j1();
                                    }
                                    bgcVar.flags |= 16;
                                    bgcVar.reply_to_msg_id = chatActivityEnterView.L3.j1();
                                    lgcVar.reply_to = bgcVar;
                                }
                                n57 n57Var3 = new n57(chatActivityEnterView.U, lgcVar, false, false);
                                n57 n57Var4 = chatActivityEnterView.L3;
                                if (n57Var4 != null && !n57Var4.p) {
                                    n57Var3.C = n57Var4;
                                }
                                n57Var3.B0 = true;
                                n57Var3.d3 = Boolean.TRUE;
                                n57Var3.D = 0;
                                n57Var3.o0(null);
                                n57Var3.w1 = true;
                                chatActivityEnterView.P0.r(tm6.u(n57Var3));
                                qv1 qv1Var = new qv1(chatActivityEnterView, zArr, kwfVar, trim, (byte) 0);
                                chatActivityEnterView.P0.s(qw1Var, true, new x71(qv1Var, (byte) 12));
                                if (chatActivityEnterView.I3 >= 0) {
                                    chatActivityEnterView.P0.a(ku1Var);
                                    chatActivityEnterView.P0.p(chatActivityEnterView.G8);
                                }
                                uv5 I = uv5.I(chatActivityEnterView, aveVar, qw1Var);
                                boolean z = ku1Var != null && hif.D(ku1Var.l());
                                if (ku1Var != null && ku1Var.T4()) {
                                    I.b(R.drawable.msg_calendar2, md6.M0(z ? 2131745037 : 2131745388, null), new qi1(chatActivityEnterView, qv1Var, (byte) 27), false);
                                }
                                if (!z && (chatActivityEnterView.K0 <= 0 || chatActivityEnterView.f())) {
                                    I.b(R.drawable.input_notify_off, md6.M0(2131745106, null), new ko1(qv1Var, (byte) 14), false);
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
