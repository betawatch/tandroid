// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class js3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ h5e c;

    public /* synthetic */ js3(boolean[] zArr, h5e h5eVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = h5eVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                h5e h5eVar = this.c;
                xs3[] xs3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    h5eVar.a(null, null, true);
                    break;
                }
                break;
            case 1:
                boolean[] zArr2 = this.b;
                h5e h5eVar2 = this.c;
                xs3[] xs3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    h5eVar2.a(null, null, true);
                    break;
                }
                break;
            case 2:
                boolean[] zArr3 = this.b;
                h5e h5eVar3 = this.c;
                xs3[] xs3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    h5eVar3.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr4 = this.b;
                h5e h5eVar4 = this.c;
                xs3[] xs3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    h5eVar4.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
