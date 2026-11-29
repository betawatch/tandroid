// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hn3 implements kfc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hn3(kn3 kn3Var, boolean[] zArr, long j, in3 in3Var) {
        this.c = kn3Var;
        this.d = zArr;
        this.b = j;
        this.e = in3Var;
    }

    @Override // kfc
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
                in3 in3Var = (in3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((kn3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        hm.d3(new ye3(in3Var, tL_composedMessageWithAI, (byte) 14), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        break;
                    } else {
                        in3Var.c(tL_error, null);
                        break;
                    }
                }
                break;
            case 1:
                iu6 iu6Var = (iu6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    fd4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    iu6Var.k();
                    if (iu6.j((TL_aicompose.inputAiComposeStyle) iu6Var.r1.f(j), inputaicomposestyle)) {
                        iu6Var.G1(j, inputaicomposestyle2);
                        break;
                    }
                }
                break;
            case 2:
                sxa sxaVar = (sxa) obj4;
                ie ieVar = (ie) obj5;
                uy4 uy4Var = (uy4) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    fu5 fu5Var = new fu5(sxaVar, new boolean[1], ieVar, uy4Var, this.b, stargiftdepositpayload);
                    naa naaVar = new naa((Object) new Runnable[]{c.C(sxaVar.a).j(stargiftdepositpayload, new yb7(naaVar, fu5Var, (byte) 11))}, (Object) fu5Var, (byte) 13);
                    hm.d3(naaVar, 5000L);
                    break;
                } else {
                    ieVar.dismiss();
                    new d41(uy4Var.c, sxaVar.J0).g0(tL_error3, false);
                    break;
                }
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                ic7 ic7Var = (ic7) obj4;
                y3d y3dVar = (y3d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    hm.r(ic7Var);
                    if (tL_messages_botWidgetQueryAnswer == null) {
                        String str = tL_error4 != null ? tL_error4.text : "";
                        y3dVar.b("WIDGET_RESPONSE_TIMEOUT".equals(str) ? 1 : (str == null || !str.startsWith("FLOOD_WAIT")) ? 3 : 2, null, j);
                        break;
                    } else {
                        y3dVar.b(0, r3d.D(tL_messages_botWidgetQueryAnswer.result), j);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hn3(iu6 iu6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = iu6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public /* synthetic */ hn3(sxa sxaVar, ie ieVar, uy4 uy4Var, long j) {
        this.c = sxaVar;
        this.d = ieVar;
        this.e = uy4Var;
        this.b = j;
    }

    public /* synthetic */ hn3(boolean[] zArr, ic7 ic7Var, y3d y3dVar, long j) {
        this.d = zArr;
        this.c = ic7Var;
        this.e = y3dVar;
        this.b = j;
    }
}
