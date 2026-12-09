// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ko3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ebc c;

    public /* synthetic */ ko3(boolean[] zArr, ebc ebcVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = ebcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                ebc ebcVar = this.c;
                vo3[] vo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    ebcVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                ebc ebcVar2 = this.c;
                vo3[] vo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    ebcVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
