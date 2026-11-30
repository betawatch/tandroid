// default package

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_aicompose;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mm3 implements ggc {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ mm3(pm3 pm3Var, boolean[] zArr, long j, nm3 nm3Var) {
        this.c = pm3Var;
        this.d = zArr;
        this.b = j;
        this.e = nm3Var;
    }

    @Override // ggc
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
                nm3 nm3Var = (nm3) obj3;
                TLRPC.TL_composedMessageWithAI tL_composedMessageWithAI = (TLRPC.TL_composedMessageWithAI) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((pm3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (tL_composedMessageWithAI != null && (tL_textWithEntities = tL_composedMessageWithAI.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        hl.e3(new ie3(nm3Var, tL_composedMessageWithAI, (byte) 13), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        break;
                    } else {
                        nm3Var.c(tL_error, null);
                        break;
                    }
                }
                break;
            case 1:
                qu6 qu6Var = (qu6) obj4;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle = (TL_aicompose.inputAiComposeStyle) obj5;
                TL_aicompose.inputAiComposeStyle inputaicomposestyle2 = (TL_aicompose.inputAiComposeStyle) obj3;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    ed4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    qu6Var.k();
                    if (qu6.j((TL_aicompose.inputAiComposeStyle) qu6Var.r1.f(j), inputaicomposestyle)) {
                        qu6Var.G1(j, inputaicomposestyle2);
                        break;
                    }
                }
                break;
            case 2:
                sya syaVar = (sya) obj4;
                id idVar = (id) obj5;
                ty4 ty4Var = (ty4) obj3;
                TL_stars.starGiftDepositPayload stargiftdepositpayload = (TL_stars.starGiftDepositPayload) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (stargiftdepositpayload != null) {
                    nu5 nu5Var = new nu5(syaVar, new boolean[1], idVar, ty4Var, this.b, stargiftdepositpayload);
                    yaa yaaVar = new yaa((Object) new Runnable[]{c.D(syaVar.a).j(stargiftdepositpayload, new sc7(yaaVar, nu5Var, (byte) 10))}, (Object) nu5Var, (byte) 16);
                    hl.e3(yaaVar, 5000L);
                    break;
                } else {
                    idVar.dismiss();
                    new e31(ty4Var.c, syaVar.J0).g0(tL_error3, false);
                    break;
                }
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                nc7 nc7Var = (nc7) obj4;
                f5d f5dVar = (f5d) obj3;
                TLRPC.TL_messages_botWidgetQueryAnswer tL_messages_botWidgetQueryAnswer = (TLRPC.TL_messages_botWidgetQueryAnswer) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    hl.r(nc7Var);
                    if (tL_messages_botWidgetQueryAnswer == null) {
                        String str = tL_error4 != null ? tL_error4.text : "";
                        f5dVar.b("WIDGET_RESPONSE_TIMEOUT".equals(str) ? 1 : (str == null || !str.startsWith("FLOOD_WAIT")) ? 3 : 2, null, j);
                        break;
                    } else {
                        f5dVar.b(0, z4d.D(tL_messages_botWidgetQueryAnswer.result), j);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ mm3(qu6 qu6Var, long j, TL_aicompose.inputAiComposeStyle inputaicomposestyle, TL_aicompose.inputAiComposeStyle inputaicomposestyle2) {
        this.c = qu6Var;
        this.b = j;
        this.d = inputaicomposestyle;
        this.e = inputaicomposestyle2;
    }

    public /* synthetic */ mm3(sya syaVar, id idVar, ty4 ty4Var, long j) {
        this.c = syaVar;
        this.d = idVar;
        this.e = ty4Var;
        this.b = j;
    }

    public /* synthetic */ mm3(boolean[] zArr, nc7 nc7Var, f5d f5dVar, long j) {
        this.d = zArr;
        this.c = nc7Var;
        this.e = f5dVar;
        this.b = j;
    }
}
