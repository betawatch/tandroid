// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ pnc c;

    public /* synthetic */ qs3(boolean[] zArr, pnc pncVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = pncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                pnc pncVar = this.c;
                ft3[] ft3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    pncVar.a(null, null, true);
                    break;
                }
                break;
            case 1:
                boolean[] zArr2 = this.b;
                pnc pncVar2 = this.c;
                ft3[] ft3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    pncVar2.a(null, null, true);
                    break;
                }
                break;
            case 2:
                boolean[] zArr3 = this.b;
                pnc pncVar3 = this.c;
                ft3[] ft3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    pncVar3.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr4 = this.b;
                pnc pncVar4 = this.c;
                ft3[] ft3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    pncVar4.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
