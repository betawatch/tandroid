// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ks3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ t6e c;

    public /* synthetic */ ks3(boolean[] zArr, t6e t6eVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = t6eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                t6e t6eVar = this.c;
                ys3[] ys3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    t6eVar.a(null, null, true);
                    break;
                }
                break;
            case 1:
                boolean[] zArr2 = this.b;
                t6e t6eVar2 = this.c;
                ys3[] ys3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    t6eVar2.a(null, null, true);
                    break;
                }
                break;
            case 2:
                boolean[] zArr3 = this.b;
                t6e t6eVar3 = this.c;
                ys3[] ys3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    t6eVar3.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr4 = this.b;
                t6e t6eVar4 = this.c;
                ys3[] ys3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    t6eVar4.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
