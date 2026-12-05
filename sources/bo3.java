// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ eac c;

    public /* synthetic */ bo3(boolean[] zArr, eac eacVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = eacVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                eac eacVar = this.c;
                mo3[] mo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    eacVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                eac eacVar2 = this.c;
                mo3[] mo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    eacVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
