// default package

import android.util.Log;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float[] b;
    public final /* synthetic */ wn3 c;
    public final /* synthetic */ t5c d;
    public final /* synthetic */ boolean[] e;

    public /* synthetic */ mn3(float[] fArr, wn3 wn3Var, t5c t5cVar, boolean[] zArr) {
        this.b = fArr;
        this.c = wn3Var;
        this.d = t5cVar;
        this.e = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.e;
                wn3 wn3Var = this.c;
                t5c t5cVar = this.d;
                float[] fArr = this.b;
                un3[] un3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (wn3Var != null) {
                        DictationAsr.k0((un3) wn3Var.b, false, new pn3(zArr, wn3Var, t5cVar, fArr));
                        break;
                    } else {
                        s67 s67Var = t5cVar.b;
                        Integer valueOf = Integer.valueOf(v5c.s(s67Var));
                        int i = s67Var.K1;
                        v5c.S.remove(valueOf);
                        v5c.T.remove(valueOf);
                        HashMap hashMap = v5c.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (f21.a) {
                            fd4.b("local transcription of msg_id=" + s67Var.e1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = s67Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        v5c.r(s67Var);
                        op7 f = op7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(op7.A1, s67Var, null, null, bool, bool);
                        break;
                    }
                }
                break;
            default:
                float[] fArr2 = this.b;
                wn3 wn3Var2 = this.c;
                t5c t5cVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.f0(fArr2, wn3Var2, t5cVar2, zArr2);
                    break;
                } catch (Throwable th) {
                    Log.e("Dictation", "tinyasr: transcription failed", th);
                    hm.c3(new ln3(zArr2, t5cVar2, (byte) 1));
                }
        }
    }

    public /* synthetic */ mn3(boolean[] zArr, wn3 wn3Var, t5c t5cVar, float[] fArr) {
        this.e = zArr;
        this.c = wn3Var;
        this.d = t5cVar;
        this.b = fArr;
    }
}
