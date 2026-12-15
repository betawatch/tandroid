// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ cdc c;

    public /* synthetic */ bp3(boolean[] zArr, cdc cdcVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = cdcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                cdc cdcVar = this.c;
                jp3[] jp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    cdcVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                cdc cdcVar2 = this.c;
                jp3[] jp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    cdcVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
