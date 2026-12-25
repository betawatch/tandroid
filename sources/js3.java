// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class js3 implements vwc {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ js3(ms3 ms3Var, boolean[] zArr, long j, ks3 ks3Var) {
        this.c = ms3Var;
        this.d = zArr;
        this.b = j;
        this.e = ks3Var;
    }

    @Override // vwc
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
                ks3 ks3Var = (ks3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((ms3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        cn.h3(new bk3(ks3Var, tL_composedMessageWithAI, (byte) 14), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        break;
                    } else {
                        ks3Var.d(tL_error, null);
                        break;
                    }
                }
                break;
            case 1:
                i57 i57Var = (i57) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    rk4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    i57Var.l();
                    if (i57.k((TL_aicompose.inputAiComposeStyle) i57Var.u1.f(j), inputaicomposestyle)) {
                        i57Var.H1(j, inputaicomposestyle2);
                        break;
                    }
                }
                break;
            case 2:
                ndb ndbVar = (ndb) obj4;
                ef efVar = (ef) obj5;
                e85 e85Var = (e85) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    g56 g56Var = new g56(ndbVar, new boolean[1], efVar, e85Var, this.b, stargiftdepositpayload);
                    yka ykaVar = new yka((Object) new Runnable[]{c.F(ndbVar.a).l(stargiftdepositpayload, new ym7(ykaVar, g56Var, (byte) 13))}, (Object) g56Var, (byte) 29);
                    cn.h3(ykaVar, 5000L);
                    break;
                } else {
                    efVar.dismiss();
                    new b61(e85Var.c, ndbVar.K0).g0(tL_error3, false);
                    break;
                }
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                dn7 dn7Var = (dn7) obj4;
                mnd mndVar = (mnd) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    cn.r(dn7Var);
                    if (tL_messages_botWidgetQueryAnswer == null) {
                        String str = tL_error4 != null ? tL_error4.text : "";
                        mndVar.b("WIDGET_RESPONSE_TIMEOUT".equals(str) ? 1 : (str == null || !str.startsWith("FLOOD_WAIT")) ? 3 : 2, null, j);
                        break;
                    } else {
                        mndVar.b(0, gnd.C(tL_messages_botWidgetQueryAnswer.result), j);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ js3(i57 i57Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = i57Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public /* synthetic */ js3(ndb ndbVar, ef efVar, e85 e85Var, long j) {
        this.c = ndbVar;
        this.d = efVar;
        this.e = e85Var;
        this.b = j;
    }

    public /* synthetic */ js3(boolean[] zArr, dn7 dn7Var, mnd mndVar, long j) {
        this.d = zArr;
        this.c = dn7Var;
        this.e = mndVar;
        this.b = j;
    }
}
