// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class qr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ llc c;

    public /* synthetic */ qr3(boolean[] zArr, llc llcVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = llcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                llc llcVar = this.c;
                yr3[] yr3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    llcVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                llc llcVar2 = this.c;
                yr3[] yr3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    llcVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
