// default package

import android.util.Log;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float[] b;
    public final /* synthetic */ un3 c;
    public final /* synthetic */ x7c d;
    public final /* synthetic */ boolean[] e;

    public /* synthetic */ kn3(float[] fArr, un3 un3Var, x7c x7cVar, boolean[] zArr) {
        this.b = fArr;
        this.c = un3Var;
        this.d = x7cVar;
        this.e = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                final boolean[] zArr = this.e;
                final un3 un3Var = this.c;
                final x7c x7cVar = this.d;
                final float[] fArr = this.b;
                sn3[] sn3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (un3Var != null) {
                        sn3 sn3Var = (sn3) un3Var.b;
                        final Runnable[] runnableArr = {null};
                        if (!DictationAsr.B(sn3Var) && !DictationAsr.z(sn3Var) && !DictationAsr.Q(sn3Var)) {
                            jc7 jc7Var = new jc7(runnableArr, zArr, un3Var, x7cVar, ho3.t(un3Var.u()), new long[2]);
                            runnableArr[0] = jc7Var;
                            DictationAsr.i(jc7Var);
                        }
                        DictationAsr.l0(sn3Var, false, new tn3() { // from class: mn3
                            @Override // tn3
                            public final void a(boolean z) {
                                Runnable[] runnableArr2 = runnableArr;
                                x7c x7cVar2 = x7cVar;
                                boolean[] zArr2 = zArr;
                                un3 un3Var2 = un3Var;
                                float[] fArr2 = fArr;
                                sn3[] sn3VarArr2 = DictationAsr.a;
                                Runnable runnable = runnableArr2[0];
                                if (runnable != null) {
                                    DictationAsr.W(runnable);
                                    runnableArr2[0] = null;
                                    x7cVar2.b(false, null, 0L, 0L);
                                }
                                if (zArr2[0]) {
                                    return;
                                }
                                if (z) {
                                    new Thread(new kn3(fArr2, un3Var2, x7cVar2, zArr2), "DictationAsrFile").start();
                                    return;
                                }
                                if (!DictationAsr.Q((sn3) un3Var2.b)) {
                                    x7cVar2.a(null, null, true);
                                    return;
                                }
                                HashMap hashMap = z7c.U;
                                Integer num = x7cVar2.a;
                                hashMap.remove(num);
                                z7c.T.remove(num);
                                z7c.s(x7cVar2.b);
                            }
                        });
                        break;
                    } else {
                        z77 z77Var = x7cVar.b;
                        Integer valueOf = Integer.valueOf(z7c.v(z77Var));
                        int i = z77Var.K1;
                        z7c.q(valueOf);
                        z7c.T.remove(valueOf);
                        z7c.U.remove(valueOf);
                        HashMap hashMap = z7c.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (r11.a) {
                            zd4.b("local transcription of msg_id=" + z77Var.e1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = z77Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        z7c.u(z77Var);
                        or7 f = or7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(or7.A1, z77Var, null, null, bool, bool);
                        break;
                    }
                }
                break;
            default:
                float[] fArr2 = this.b;
                un3 un3Var2 = this.c;
                x7c x7cVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.g0(fArr2, un3Var2, x7cVar2, zArr2);
                    break;
                } catch (Throwable th) {
                    Log.e("Dictation", "tinyasr: transcription failed", th);
                    gl.d3(new jn3(zArr2, x7cVar2, (byte) 1));
                }
        }
    }

    public /* synthetic */ kn3(boolean[] zArr, un3 un3Var, x7c x7cVar, float[] fArr) {
        this.e = zArr;
        this.c = un3Var;
        this.d = x7cVar;
        this.b = fArr;
    }
}
