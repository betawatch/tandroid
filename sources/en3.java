// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class en3 implements ohc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ en3(hn3 hn3Var, boolean[] zArr, long j, fn3 fn3Var) {
        this.c = hn3Var;
        this.d = zArr;
        this.b = j;
        this.e = fn3Var;
    }

    @Override // ohc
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
                fn3 fn3Var = (fn3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((hn3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        gl.e3(new bi3(fn3Var, tL_composedMessageWithAI, (byte) 12), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        break;
                    } else {
                        fn3Var.c(tL_error, null);
                        break;
                    }
                }
                break;
            case 1:
                nv6 nv6Var = (nv6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    zd4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    nv6Var.k();
                    if (nv6.j((TL_aicompose.inputAiComposeStyle) nv6Var.r1.f(j), inputaicomposestyle)) {
                        nv6Var.G1(j, inputaicomposestyle2);
                        break;
                    }
                }
                break;
            case 2:
                xza xzaVar = (xza) obj4;
                hd hdVar = (hd) obj5;
                pz4 pz4Var = (pz4) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    lv5 lv5Var = new lv5(xzaVar, new boolean[1], hdVar, pz4Var, this.b, stargiftdepositpayload);
                    vba vbaVar = new vba((Object) new Runnable[]{c.D(xzaVar.a).j(stargiftdepositpayload, new td7(vbaVar, lv5Var, (byte) 10))}, (Object) lv5Var, (byte) 17);
                    gl.e3(vbaVar, 5000L);
                    break;
                } else {
                    hdVar.dismiss();
                    new p31(pz4Var.c, xzaVar.H0).g0(tL_error3, false);
                    break;
                }
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                od7 od7Var = (od7) obj4;
                k6d k6dVar = (k6d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    gl.r(od7Var);
                    if (tL_messages_botWidgetQueryAnswer == null) {
                        String str = tL_error4 != null ? tL_error4.text : "";
                        k6dVar.b("WIDGET_RESPONSE_TIMEOUT".equals(str) ? 1 : (str == null || !str.startsWith("FLOOD_WAIT")) ? 3 : 2, null, j);
                        break;
                    } else {
                        k6dVar.b(0, e6d.D(tL_messages_botWidgetQueryAnswer.result), j);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ en3(nv6 nv6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = nv6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public /* synthetic */ en3(xza xzaVar, hd hdVar, pz4 pz4Var, long j) {
        this.c = xzaVar;
        this.d = hdVar;
        this.e = pz4Var;
        this.b = j;
    }

    public /* synthetic */ en3(boolean[] zArr, od7 od7Var, k6d k6dVar, long j) {
        this.d = zArr;
        this.c = od7Var;
        this.e = k6dVar;
        this.b = j;
    }
}
