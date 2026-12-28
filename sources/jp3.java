// default package

import org.telegram.ui.Dictation.DictationAsr;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jp3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean[] b;
    public final /* synthetic */ vxe c;

    public /* synthetic */ jp3(boolean[] zArr, vxe vxeVar, byte b) {
        this.a = b;
        this.b = zArr;
        this.c = vxeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.a) {
            case 0:
                boolean[] zArr = this.b;
                vxe vxeVar = this.c;
                xp3[] xp3VarArr = DictationAsr.a;
                if (!zArr[0]) {
                    vxeVar.a(null, null, true);
                    break;
                }
                break;
            case 1:
                boolean[] zArr2 = this.b;
                vxe vxeVar2 = this.c;
                xp3[] xp3VarArr2 = DictationAsr.a;
                if (!zArr2[0]) {
                    vxeVar2.a(null, null, true);
                    break;
                }
                break;
            case 2:
                boolean[] zArr3 = this.b;
                vxe vxeVar3 = this.c;
                xp3[] xp3VarArr3 = DictationAsr.a;
                if (!zArr3[0]) {
                    vxeVar3.a(null, null, true);
                    break;
                }
                break;
            default:
                boolean[] zArr4 = this.b;
                vxe vxeVar4 = this.c;
                xp3[] xp3VarArr4 = DictationAsr.a;
                if (!zArr4[0]) {
                    vxeVar4.a(null, null, true);
                    break;
                }
                break;
        }
    }
}
