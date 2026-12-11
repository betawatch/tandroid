// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float[] b;
    public final /* synthetic */ wo3 c;
    public final /* synthetic */ yac d;
    public final /* synthetic */ boolean[] e;

    public /* synthetic */ ko3(float[] fArr, wo3 wo3Var, yac yacVar, boolean[] zArr) {
        this.b = fArr;
        this.c = wo3Var;
        this.d = yacVar;
        this.e = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final wo3 wo3Var = this.c;
                final yac yacVar = this.d;
                final float[] fArr = this.b;
                uo3[] uo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (wo3Var != null) {
                        uo3 uo3Var = (uo3) wo3Var.b;
                        final Runnable[] runnableArr = {null};
                        if (!DictationAsr.F(uo3Var) && !DictationAsr.B(uo3Var) && !DictationAsr.Y(uo3Var)) {
                            ze7 ze7Var = new ze7(runnableArr, zArr, wo3Var, yacVar, kp3.t(wo3Var.t()), new long[2]);
                            runnableArr[0] = ze7Var;
                            DictationAsr.j(ze7Var);
                        }
                        DictationAsr.x0(uo3Var, false, new vo3() { // from class: no3
                            @Override // vo3
                            public final void a(boolean z) {
                                Runnable[] runnableArr2 = runnableArr;
                                yac yacVar2 = yacVar;
                                boolean[] zArr2 = zArr;
                                wo3 wo3Var2 = wo3Var;
                                float[] fArr2 = fArr;
                                uo3[] uo3VarArr2 = DictationAsr.a;
                                Runnable runnable = runnableArr2[0];
                                if (runnable != null) {
                                    DictationAsr.e0(runnable);
                                    runnableArr2[0] = null;
                                    yacVar2.b(false, null, 0L, 0L);
                                }
                                if (zArr2[0]) {
                                    return;
                                }
                                if (z) {
                                    new Thread(new ko3(fArr2, wo3Var2, yacVar2, zArr2), "DictationAsrFile").start();
                                    return;
                                }
                                if (!DictationAsr.Y((uo3) wo3Var2.b)) {
                                    yacVar2.a(null, null, true);
                                    return;
                                }
                                String t = wo3Var2.t();
                                HashMap hashMap = abc.U;
                                Integer num = yacVar2.a;
                                hashMap.remove(num);
                                abc.T.remove(num);
                                abc.s(yacVar2.b, t);
                            }
                        });
                        break;
                    } else {
                        ca7 ca7Var = yacVar.b;
                        Integer valueOf = Integer.valueOf(abc.v(ca7Var));
                        int i = ca7Var.K1;
                        abc.q(valueOf);
                        abc.T.remove(valueOf);
                        abc.U.remove(valueOf);
                        HashMap hashMap = abc.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (o21.a) {
                            lf4.b("local transcription of msg_id=" + ca7Var.f1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = ca7Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        abc.u(ca7Var);
                        ru7 f = ru7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(ru7.C1, ca7Var, null, null, bool, bool);
                        break;
                    }
                }
                break;
            default:
                float[] fArr2 = this.b;
                wo3 wo3Var2 = this.c;
                yac yacVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.r0(fArr2, wo3Var2, yacVar2, zArr2, true);
                    break;
                } catch (Throwable th) {
                    lf4.e("Dictation: tinyasr: transcription failed", th);
                    am.f3(new jo3(zArr2, yacVar2, (byte) 1));
                }
        }
    }

    public /* synthetic */ ko3(boolean[] zArr, wo3 wo3Var, yac yacVar, float[] fArr) {
        this.e = zArr;
        this.c = wo3Var;
        this.d = yacVar;
        this.b = fArr;
    }
}
