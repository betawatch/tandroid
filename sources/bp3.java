// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ ycc c;

    public /* synthetic */ bp3(boolean[] zArr, ycc yccVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = yccVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                ycc yccVar = this.c;
                jp3[] jp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    yccVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                ycc yccVar2 = this.c;
                jp3[] jp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    yccVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
