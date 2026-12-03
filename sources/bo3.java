// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class bo3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ q8c c;

    public /* synthetic */ bo3(boolean[] zArr, q8c q8cVar, byte b) {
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
                lo3[] lo3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    q8cVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                q8c q8cVar2 = this.c;
                lo3[] lo3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    q8cVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
