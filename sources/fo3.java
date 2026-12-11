// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class fo3 implements qkc {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ fo3(io3 io3Var, boolean[] zArr, long j, go3 go3Var) {
        this.c = io3Var;
        this.d = zArr;
        this.b = j;
        this.e = go3Var;
    }

    @Override // qkc
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        byte b = this.a;
        long j = this.b;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj5;
                go3 go3Var = (go3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((io3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        am.g3(new fg3(go3Var, tL_composedMessageWithAI, (byte) 13), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        break;
                    } else {
                        go3Var.d(tL_error, null);
                        break;
                    }
                }
                break;
            case 1:
                rx6 rx6Var = (rx6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    lf4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    rx6Var.k();
                    if (rx6.j((TL_aicompose.inputAiComposeStyle) rx6Var.r1.f(j), inputaicomposestyle)) {
                        rx6Var.G1(j, inputaicomposestyle2);
                        break;
                    }
                }
                break;
            case 2:
                d3b d3bVar = (d3b) obj4;
                ce ceVar = (ce) obj5;
                d25 d25Var = (d25) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    xx5 xx5Var = new xx5(d3bVar, new boolean[1], ceVar, d25Var, this.b, stargiftdepositpayload);
                    zpa zpaVar = new zpa((Object) new Runnable[]{c.D(d3bVar.a).j(stargiftdepositpayload, new yf7(zpaVar, xx5Var, (byte) 11))}, (Object) xx5Var, (byte) 7);
                    am.g3(zpaVar, 5000L);
                    break;
                } else {
                    ceVar.dismiss();
                    new m41(d25Var.c, d3bVar.H0).g0(tL_error3, false);
                    break;
                }
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                tf7 tf7Var = (tf7) obj4;
                q9d q9dVar = (q9d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    am.r(tf7Var);
                    if (tL_messages_botWidgetQueryAnswer == null) {
                        String str = tL_error4 != null ? tL_error4.text : "";
                        q9dVar.b("WIDGET_RESPONSE_TIMEOUT".equals(str) ? 1 : (str == null || !str.startsWith("FLOOD_WAIT")) ? 3 : 2, null, j);
                        break;
                    } else {
                        q9dVar.b(0, j9d.D(tL_messages_botWidgetQueryAnswer.result), j);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fo3(rx6 rx6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = rx6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public /* synthetic */ fo3(d3b d3bVar, ce ceVar, d25 d25Var, long j) {
        this.c = d3bVar;
        this.d = ceVar;
        this.e = d25Var;
        this.b = j;
    }

    public /* synthetic */ fo3(boolean[] zArr, tf7 tf7Var, q9d q9dVar, long j) {
        this.d = zArr;
        this.c = tf7Var;
        this.e = q9dVar;
        this.b = j;
    }
}
