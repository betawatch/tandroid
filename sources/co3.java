// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class co3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ q8c c;

    public /* synthetic */ co3(boolean[] zArr, q8c q8cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = q8cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                q8c q8cVar = this.c;
                mo3[] mo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    q8cVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                q8c q8cVar2 = this.c;
                mo3[] mo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    q8cVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
