// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class os3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ hmc c;

    public /* synthetic */ os3(boolean[] zArr, hmc hmcVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = hmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                hmc hmcVar = this.c;
                dt3[] dt3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    hmcVar.a(null, null, true);
                    break;
                }
                break;
            case 1:
                boolean[] zArr2 = this.b;
                hmc hmcVar2 = this.c;
                dt3[] dt3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    hmcVar2.a(null, null, true);
                    break;
                }
                break;
            case 2:
                boolean[] zArr3 = this.b;
                hmc hmcVar3 = this.c;
                dt3[] dt3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    hmcVar3.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr4 = this.b;
                hmc hmcVar4 = this.c;
                dt3[] dt3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    hmcVar4.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
