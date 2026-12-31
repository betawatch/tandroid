// default package

import android.text.SpannableStringBuilder;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;
import org.telegram.ui.Components.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hwf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lwf b;

    public /* synthetic */ hwf(lwf lwfVar, byte b) {
        this.a = b;
        this.b = lwfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        lwf lwfVar;
        byte b = this.a;
        lwf lwfVar2 = this.b;
        switch (b) {
            case 0:
                if (!lwfVar2.T && lwfVar2.b0 <= 0.0f && (lwfVar = ((vwf) lwfVar2.a.d).R) != null) {
                    pm.F2(lwfVar);
                    break;
                }
                break;
            default:
                if (lwfVar2.h0 == 8) {
                    lwfVar2.h0 = -1;
                    lwfVar2.invalidate();
                    try {
                        lwfVar2.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    vwf vwfVar = (vwf) lwfVar2.a.d;
                    String trim = vwfVar.n.trim();
                    if (!trim.isEmpty()) {
                        byte b2 = 4;
                        if (vwfVar.c == 4) {
                            c cVar = vwfVar.b;
                            mwf mwfVar = new mwf(vwfVar, b2);
                            lwf lwfVar3 = vwfVar.R;
                            ChatActivityEnterView chatActivityEnterView = cVar.a;
                            float f = ChatActivityEnterView.s9;
                            wue wueVar = chatActivityEnterView.N4;
                            wu1 wu1Var = chatActivityEnterView.H3;
                            cx1 cx1Var = chatActivityEnterView.N0;
                            if (cx1Var != null && cx1Var.getWidth() > 0) {
                                w97 w97Var = chatActivityEnterView.P0;
                                if (w97Var != null) {
                                    w97Var.f(false);
                                }
                                pm.r(chatActivityEnterView.r6);
                                zx1 zx1Var = new zx1(chatActivityEnterView, chatActivityEnterView.getContext(), wueVar, lwfVar3);
                                chatActivityEnterView.P0 = zx1Var;
                                zx1Var.setOnDismissListener(new bw1(chatActivityEnterView, (byte) 0));
                                yy yyVar = lwfVar3 != null ? new yy(lwfVar3) : null;
                                boolean[] zArr = new boolean[1];
                                if (yyVar != null) {
                                    w97 w97Var2 = chatActivityEnterView.P0;
                                    w97Var2.p0 = new gk4(zArr, yyVar);
                                    w97Var2.q0 = yyVar;
                                }
                                thc thcVar = new thc();
                                thcVar.out = true;
                                thcVar.peer_id = gg7.w1(chatActivityEnterView.U).C1(chatActivityEnterView.I3);
                                thcVar.from_id = gg7.w1(chatActivityEnterView.U).C1(zhf.h(chatActivityEnterView.U).e());
                                CharSequence[] charSequenceArr = {new SpannableStringBuilder(trim)};
                                z77.d(charSequenceArr[0], true);
                                thcVar.entities.addAll(cw6.e0(chatActivityEnterView.U).Z(charSequenceArr, true, true));
                                thcVar.message = charSequenceArr[0].toString();
                                z77 z77Var = chatActivityEnterView.L3;
                                if (z77Var != null && !z77Var.p) {
                                    jhc jhcVar = new jhc();
                                    z77 z77Var2 = chatActivityEnterView.M3;
                                    if (z77Var2 != null) {
                                        jhcVar.flags |= 2;
                                        jhcVar.reply_to_top_id = z77Var2.j1();
                                    }
                                    jhcVar.flags |= 16;
                                    jhcVar.reply_to_msg_id = chatActivityEnterView.L3.j1();
                                    thcVar.reply_to = jhcVar;
                                }
                                z77 z77Var3 = new z77(chatActivityEnterView.U, thcVar, false, false);
                                z77 z77Var4 = chatActivityEnterView.L3;
                                if (z77Var4 != null && !z77Var4.p) {
                                    z77Var3.C = z77Var4;
                                }
                                z77Var3.B0 = true;
                                z77Var3.d3 = Boolean.TRUE;
                                z77Var3.D = 0;
                                z77Var3.o0(null);
                                z77Var3.w1 = true;
                                chatActivityEnterView.P0.r(zo6.t(z77Var3));
                                cw1 cw1Var = new cw1(chatActivityEnterView, zArr, mwfVar, trim, (byte) 0);
                                chatActivityEnterView.P0.s(cx1Var, true, new d81(cw1Var, (byte) 12));
                                if (chatActivityEnterView.I3 >= 0) {
                                    chatActivityEnterView.P0.a(wu1Var);
                                    chatActivityEnterView.P0.p(chatActivityEnterView.G8);
                                }
                                wx5 I = wx5.I(chatActivityEnterView, wueVar, cx1Var);
                                boolean z = wu1Var != null && iif.D(wu1Var.h());
                                if (wu1Var != null && wu1Var.T4()) {
                                    I.b(R.drawable.msg_calendar2, rf6.M0(z ? 2131745037 : 2131745388, null), new xi1(chatActivityEnterView, cw1Var, (byte) 27), false);
                                }
                                if (!z && (chatActivityEnterView.K0 <= 0 || chatActivityEnterView.e())) {
                                    I.b(R.drawable.input_notify_off, rf6.M0(2131745106, null), new ro1(cw1Var, (byte) 14), false);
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
