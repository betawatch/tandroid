// default package

import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class do3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float[] b;
    public final /* synthetic */ oo3 c;
    public final /* synthetic */ q8c d;
    public final /* synthetic */ boolean[] e;

    public /* synthetic */ do3(float[] fArr, oo3 oo3Var, q8c q8cVar, boolean[] zArr) {
        this.b = fArr;
        this.c = oo3Var;
        this.d = q8cVar;
        this.e = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final oo3 oo3Var = this.c;
                final q8c q8cVar = this.d;
                final float[] fArr = this.b;
                mo3[] mo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (oo3Var != null) {
                        mo3 mo3Var = (mo3) oo3Var.b;
                        final Runnable[] runnableArr = {null};
                        if (!DictationAsr.D(mo3Var) && !DictationAsr.z(mo3Var) && !DictationAsr.V(mo3Var)) {
                            yc7 yc7Var = new yc7(runnableArr, zArr, oo3Var, q8cVar, dp3.t(oo3Var.t()), new long[2]);
                            runnableArr[0] = yc7Var;
                            DictationAsr.i(yc7Var);
                        }
                        DictationAsr.t0(mo3Var, false, new no3() { // from class: fo3
                            @Override // no3
                            public final void a(boolean z) {
                                Runnable[] runnableArr2 = runnableArr;
                                q8c q8cVar2 = q8cVar;
                                boolean[] zArr2 = zArr;
                                oo3 oo3Var2 = oo3Var;
                                float[] fArr2 = fArr;
                                mo3[] mo3VarArr2 = DictationAsr.a;
                                Runnable runnable = runnableArr2[0];
                                if (runnable != null) {
                                    DictationAsr.b0(runnable);
                                    runnableArr2[0] = null;
                                    q8cVar2.b(false, null, 0L, 0L);
                                }
                                if (zArr2[0]) {
                                    return;
                                }
                                if (z) {
                                    new Thread(new do3(fArr2, oo3Var2, q8cVar2, zArr2), "DictationAsrFile").start();
                                    return;
                                }
                                if (!DictationAsr.V((mo3) oo3Var2.b)) {
                                    q8cVar2.a(null, null, true);
                                    return;
                                }
                                String t = oo3Var2.t();
                                HashMap hashMap = s8c.U;
                                Integer num = q8cVar2.a;
                                hashMap.remove(num);
                                s8c.T.remove(num);
                                s8c.s(q8cVar2.b, t);
                            }
                        });
                        break;
                    } else {
                        u87 u87Var = q8cVar.b;
                        Integer valueOf = Integer.valueOf(s8c.v(u87Var));
                        int i = u87Var.K1;
                        s8c.q(valueOf);
                        s8c.T.remove(valueOf);
                        s8c.U.remove(valueOf);
                        HashMap hashMap = s8c.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (e21.a) {
                            ve4.b("local transcription of msg_id=" + u87Var.f1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = u87Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        s8c.u(u87Var);
                        es7 f = es7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(es7.A1, u87Var, null, null, bool, bool);
                        break;
                    }
                }
                break;
            default:
                float[] fArr2 = this.b;
                oo3 oo3Var2 = this.c;
                q8c q8cVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.n0(fArr2, oo3Var2, q8cVar2, zArr2);
                    break;
                } catch (Throwable th) {
                    ve4.e("Dictation: tinyasr: transcription failed", th);
                    pl.e3(new co3(zArr2, q8cVar2, (byte) 1));
                }
        }
    }

    public /* synthetic */ do3(boolean[] zArr, oo3 oo3Var, q8c q8cVar, float[] fArr) {
        this.e = zArr;
        this.c = oo3Var;
        this.d = q8cVar;
        this.b = fArr;
    }
}
