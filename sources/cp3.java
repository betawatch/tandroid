// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cp3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float[] b;
    public final /* synthetic */ lp3 c;
    public final /* synthetic */ ycc d;
    public final /* synthetic */ boolean[] e;

    public /* synthetic */ cp3(float[] fArr, lp3 lp3Var, ycc yccVar, boolean[] zArr) {
        this.b = fArr;
        this.c = lp3Var;
        this.d = yccVar;
        this.e = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final lp3 lp3Var = this.c;
                final ycc yccVar = this.d;
                final float[] fArr = this.b;
                jp3[] jp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (lp3Var != null) {
                        jp3 jp3Var = (jp3) lp3Var.b;
                        final Runnable[] runnableArr = {null};
                        if (!DictationAsr.H(jp3Var) && !DictationAsr.C(jp3Var) && !DictationAsr.b0(jp3Var)) {
                            zf7 zf7Var = new zf7(runnableArr, zArr, lp3Var, yccVar, zp3.t(lp3Var.s()), new long[2]);
                            runnableArr[0] = zf7Var;
                            DictationAsr.j(zf7Var);
                        }
                        DictationAsr.B0(jp3Var, false, new kp3() { // from class: dp3
                            @Override // kp3
                            public final void a(boolean z) {
                                Runnable[] runnableArr2 = runnableArr;
                                ycc yccVar2 = yccVar;
                                boolean[] zArr2 = zArr;
                                lp3 lp3Var2 = lp3Var;
                                float[] fArr2 = fArr;
                                jp3[] jp3VarArr2 = DictationAsr.a;
                                Runnable runnable = runnableArr2[0];
                                if (runnable != null) {
                                    DictationAsr.h0(runnable);
                                    runnableArr2[0] = null;
                                    yccVar2.b(false, null, 0L, 0L);
                                }
                                if (zArr2[0]) {
                                    return;
                                }
                                if (z) {
                                    new Thread(new cp3(fArr2, lp3Var2, yccVar2, zArr2), "DictationAsrFile").start();
                                    return;
                                }
                                if (!DictationAsr.b0((jp3) lp3Var2.b)) {
                                    yccVar2.a(null, null, true);
                                    return;
                                }
                                String s = lp3Var2.s();
                                HashMap hashMap = adc.U;
                                Integer num = yccVar2.a;
                                hashMap.remove(num);
                                adc.T.remove(num);
                                adc.s(yccVar2.b, s);
                            }
                        });
                        break;
                    } else {
                        ab7 ab7Var = yccVar.b;
                        Integer valueOf = Integer.valueOf(adc.v(ab7Var));
                        int i = ab7Var.K1;
                        adc.q(valueOf);
                        adc.T.remove(valueOf);
                        adc.U.remove(valueOf);
                        HashMap hashMap = adc.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (o21.a) {
                            bg4.b("local transcription of msg_id=" + ab7Var.f1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = ab7Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        adc.u(ab7Var);
                        rv7 f = rv7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(rv7.C1, ab7Var, null, null, bool, bool);
                        break;
                    }
                }
                break;
            default:
                float[] fArr2 = this.b;
                lp3 lp3Var2 = this.c;
                ycc yccVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.v0(fArr2, lp3Var2, yccVar2, zArr2, true);
                    break;
                } catch (Throwable th) {
                    bg4.e("Dictation: tinyasr: transcription failed", th);
                    bm.f3(new bp3(zArr2, yccVar2, (byte) 1));
                }
        }
    }

    public /* synthetic */ cp3(boolean[] zArr, lp3 lp3Var, ycc yccVar, float[] fArr) {
        this.e = zArr;
        this.c = lp3Var;
        this.d = yccVar;
        this.b = fArr;
    }
}
