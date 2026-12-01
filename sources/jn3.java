// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ x7c c;

    public /* synthetic */ jn3(boolean[] zArr, x7c x7cVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = x7cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                x7c x7cVar = this.c;
                sn3[] sn3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    x7cVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                x7c x7cVar2 = this.c;
                sn3[] sn3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    x7cVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
