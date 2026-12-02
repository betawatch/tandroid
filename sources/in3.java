// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class in3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ x7c c;

    public /* synthetic */ in3(boolean[] zArr, x7c x7cVar, byte b) {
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
