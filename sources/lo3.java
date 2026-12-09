// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lo3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float[] b;
    public final /* synthetic */ xo3 c;
    public final /* synthetic */ ebc d;
    public final /* synthetic */ boolean[] e;

    public /* synthetic */ lo3(float[] fArr, xo3 xo3Var, ebc ebcVar, boolean[] zArr) {
        this.b = fArr;
        this.c = xo3Var;
        this.d = ebcVar;
        this.e = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final xo3 xo3Var = this.c;
                final ebc ebcVar = this.d;
                final float[] fArr = this.b;
                vo3[] vo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (xo3Var != null) {
                        vo3 vo3Var = (vo3) xo3Var.b;
                        final Runnable[] runnableArr = {null};
                        if (!DictationAsr.F(vo3Var) && !DictationAsr.B(vo3Var) && !DictationAsr.Y(vo3Var)) {
                            lf7 lf7Var = new lf7(runnableArr, zArr, xo3Var, ebcVar, lp3.t(xo3Var.t()), new long[2]);
                            runnableArr[0] = lf7Var;
                            DictationAsr.j(lf7Var);
                        }
                        DictationAsr.x0(vo3Var, false, new wo3() { // from class: oo3
                            @Override // wo3
                            public final void a(boolean z) {
                                Runnable[] runnableArr2 = runnableArr;
                                ebc ebcVar2 = ebcVar;
                                boolean[] zArr2 = zArr;
                                xo3 xo3Var2 = xo3Var;
                                float[] fArr2 = fArr;
                                vo3[] vo3VarArr2 = DictationAsr.a;
                                Runnable runnable = runnableArr2[0];
                                if (runnable != null) {
                                    DictationAsr.e0(runnable);
                                    runnableArr2[0] = null;
                                    ebcVar2.b(false, null, 0L, 0L);
                                }
                                if (zArr2[0]) {
                                    return;
                                }
                                if (z) {
                                    new Thread(new lo3(fArr2, xo3Var2, ebcVar2, zArr2), "DictationAsrFile").start();
                                    return;
                                }
                                if (!DictationAsr.Y((vo3) xo3Var2.b)) {
                                    ebcVar2.a(null, null, true);
                                    return;
                                }
                                String t = xo3Var2.t();
                                HashMap hashMap = gbc.U;
                                Integer num = ebcVar2.a;
                                hashMap.remove(num);
                                gbc.T.remove(num);
                                gbc.s(ebcVar2.b, t);
                            }
                        });
                        break;
                    } else {
                        pa7 pa7Var = ebcVar.b;
                        Integer valueOf = Integer.valueOf(gbc.v(pa7Var));
                        int i = pa7Var.K1;
                        gbc.q(valueOf);
                        gbc.T.remove(valueOf);
                        gbc.U.remove(valueOf);
                        HashMap hashMap = gbc.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (o21.a) {
                            mf4.b("local transcription of msg_id=" + pa7Var.f1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = pa7Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        gbc.u(pa7Var);
                        dv7 f = dv7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(dv7.C1, pa7Var, null, null, bool, bool);
                        break;
                    }
                }
                break;
            default:
                float[] fArr2 = this.b;
                xo3 xo3Var2 = this.c;
                ebc ebcVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.r0(fArr2, xo3Var2, ebcVar2, zArr2, true);
                    break;
                } catch (Throwable th) {
                    mf4.e("Dictation: tinyasr: transcription failed", th);
                    bm.f3(new ko3(zArr2, ebcVar2, (byte) 1));
                }
        }
    }

    public /* synthetic */ lo3(boolean[] zArr, xo3 xo3Var, ebc ebcVar, float[] fArr) {
        this.e = zArr;
        this.c = xo3Var;
        this.d = ebcVar;
        this.b = fArr;
    }
}
