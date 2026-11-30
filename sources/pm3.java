// default package

import android.util.Log;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pm3 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ float[] b;
    public final /* synthetic */ zm3 c;
    public final /* synthetic */ j5c d;
    public final /* synthetic */ boolean[] e;

    public /* synthetic */ pm3(float[] fArr, zm3 zm3Var, j5c j5cVar, boolean[] zArr) {
        this.b = fArr;
        this.c = zm3Var;
        this.d = j5cVar;
        this.e = zArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.e;
                zm3 zm3Var = this.c;
                j5c j5cVar = this.d;
                float[] fArr = this.b;
                xm3[] xm3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    if (zm3Var != null) {
                        DictationAsr.k0((xm3) zm3Var.b, false, new sm3(zArr, zm3Var, j5cVar, fArr));
                        break;
                    } else {
                        y57 y57Var = j5cVar.b;
                        Integer valueOf = Integer.valueOf(l5c.s(y57Var));
                        int i = y57Var.K1;
                        l5c.S.remove(valueOf);
                        l5c.T.remove(valueOf);
                        HashMap hashMap = l5c.Q;
                        if (hashMap != null) {
                            hashMap.remove(valueOf);
                        }
                        if (g11.a) {
                            yc4.b("local transcription of msg_id=" + y57Var.e1() + ": unknown language, no words");
                        }
                        TLRPC.Message message = y57Var.k;
                        message.voiceTranscription = "";
                        message.voiceTranscriptionWords = null;
                        message.voiceTranscriptionLocal = true;
                        message.voiceTranscriptionFinal = true;
                        message.voiceTranscriptionOpen = true;
                        message.voiceTranscriptionId = 0L;
                        l5c.r(y57Var);
                        ep7 f = ep7.f(i);
                        Boolean bool = Boolean.TRUE;
                        f.k(ep7.A1, y57Var, null, null, bool, bool);
                        break;
                    }
                }
                break;
            default:
                float[] fArr2 = this.b;
                zm3 zm3Var2 = this.c;
                j5c j5cVar2 = this.d;
                boolean[] zArr2 = this.e;
                try {
                    DictationAsr.f0(fArr2, zm3Var2, j5cVar2, zArr2);
                    break;
                } catch (Throwable th) {
                    Log.e("Dictation", "tinyasr: transcription failed", th);
                    gl.d3(new om3(zArr2, j5cVar2, (byte) 1));
                }
        }
    }

    public /* synthetic */ pm3(boolean[] zArr, zm3 zm3Var, j5c j5cVar, float[] fArr) {
        this.e = zArr;
        this.c = zm3Var;
        this.d = j5cVar;
        this.b = fArr;
    }
}
