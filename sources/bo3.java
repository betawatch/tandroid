// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ p8c c;

    public /* synthetic */ bo3(boolean[] zArr, p8c p8cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = p8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                p8c p8cVar = this.c;
                lo3[] lo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    p8cVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                p8c p8cVar2 = this.c;
                lo3[] lo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    p8cVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
