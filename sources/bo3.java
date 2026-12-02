// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
