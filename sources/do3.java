// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class do3 implements fkc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ do3(go3 go3Var, boolean[] zArr, long j, eo3 eo3Var) {
        this.c = go3Var;
        this.d = zArr;
        this.b = j;
        this.e = eo3Var;
    }

    @Override // fkc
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
                eo3 eo3Var = (eo3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((go3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        ul.f3(new aj3(eo3Var, tL_composedMessageWithAI, (byte) 12), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        break;
                    } else {
                        eo3Var.d(tL_error, null);
                        break;
                    }
                }
                break;
            case 1:
                yw6 yw6Var = (yw6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    if4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    yw6Var.k();
                    if (yw6.j((TL_aicompose.inputAiComposeStyle) yw6Var.r1.f(j), inputaicomposestyle)) {
                        yw6Var.G1(j, inputaicomposestyle2);
                        break;
                    }
                }
                break;
            case 2:
                m2b m2bVar = (m2b) obj4;
                wd wdVar = (wd) obj5;
                z05 z05Var = (z05) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    uw5 uw5Var = new uw5(m2bVar, new boolean[1], wdVar, z05Var, this.b, stargiftdepositpayload);
                    b4a b4aVar = new b4a((Object) new Runnable[]{c.D(m2bVar.a).j(stargiftdepositpayload, new ff7(b4aVar, uw5Var, (byte) 10))}, (Object) uw5Var, (byte) 28);
                    ul.f3(b4aVar, 5000L);
                    break;
                } else {
                    wdVar.dismiss();
                    new h41(z05Var.c, m2bVar.H0).g0(tL_error3, false);
                    break;
                }
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                af7 af7Var = (af7) obj4;
                f9d f9dVar = (f9d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    ul.r(af7Var);
                    if (tL_messages_botWidgetQueryAnswer == null) {
                        String str = tL_error4 != null ? tL_error4.text : "";
                        f9dVar.b("WIDGET_RESPONSE_TIMEOUT".equals(str) ? 1 : (str == null || !str.startsWith("FLOOD_WAIT")) ? 3 : 2, null, j);
                        break;
                    } else {
                        f9dVar.b(0, z8d.D(tL_messages_botWidgetQueryAnswer.result), j);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ do3(yw6 yw6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = yw6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public /* synthetic */ do3(m2b m2bVar, wd wdVar, z05 z05Var, long j) {
        this.c = m2bVar;
        this.d = wdVar;
        this.e = z05Var;
        this.b = j;
    }

    public /* synthetic */ do3(boolean[] zArr, af7 af7Var, f9d f9dVar, long j) {
        this.d = zArr;
        this.c = af7Var;
        this.e = f9dVar;
        this.b = j;
    }
}
