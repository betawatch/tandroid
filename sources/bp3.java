// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ adc c;

    public /* synthetic */ bp3(boolean[] zArr, adc adcVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = adcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                adc adcVar = this.c;
                jp3[] jp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    adcVar.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr2 = this.b;
                adc adcVar2 = this.c;
                jp3[] jp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    adcVar2.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
