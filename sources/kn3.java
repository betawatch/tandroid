// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ v7c c;

    public /* synthetic */ kn3(boolean[] zArr, v7c v7cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = v7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                v7c v7cVar = this.c;
                tn3[] tn3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    v7cVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                v7c v7cVar2 = this.c;
                tn3[] tn3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    v7cVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
