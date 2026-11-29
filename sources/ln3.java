// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ln3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ t5c c;

    public /* synthetic */ ln3(boolean[] zArr, t5c t5cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = t5cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                t5c t5cVar = this.c;
                un3[] un3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    t5cVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                t5c t5cVar2 = this.c;
                un3[] un3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    t5cVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
