// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class un3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ i9f c;

    public /* synthetic */ un3(boolean[] zArr, i9f i9fVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = i9fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                i9f i9fVar = this.c;
                io3[] io3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    i9fVar.a(null, null, true);
                    break;
                }
                break;
            case 1:
                boolean[] zArr2 = this.b;
                i9f i9fVar2 = this.c;
                io3[] io3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    i9fVar2.a(null, null, true);
                    break;
                }
                break;
            case 2:
                boolean[] zArr3 = this.b;
                i9f i9fVar3 = this.c;
                io3[] io3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    i9fVar3.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr4 = this.b;
                i9f i9fVar4 = this.c;
                io3[] io3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    i9fVar4.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
