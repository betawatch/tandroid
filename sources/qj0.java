// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class qj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf[] b;

    public /* synthetic */ qj0(bf[] bfVarArr, byte b) {
        this.a = b;
        this.b = bfVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bf[] bfVarArr = this.b;
        switch (b) {
            case 0:
                bf bfVar = new bf(3, null, a.b);
                bfVarArr[0] = bfVar;
                bfVar.r(500L);
                break;
            case 1:
                bf bfVar2 = bfVarArr[0];
                if (bfVar2 != null) {
                    bfVar2.dismiss();
                    break;
                }
                break;
            case 2:
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                bfVarArr[0] = null;
                break;
            case 3:
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                bfVarArr[0] = null;
                break;
            case 4:
                pm.h3(new qj0(bfVarArr, (byte) 6));
                break;
            case 5:
                pm.h3(new qj0(bfVarArr, (byte) 7));
                break;
            case 6:
                bfVarArr[0].dismiss();
                break;
            case 7:
                bfVarArr[0].dismiss();
                break;
            case 8:
                bf bfVar3 = bfVarArr[0];
                if (bfVar3 != null) {
                    bfVar3.dismiss();
                    break;
                }
                break;
            case 9:
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                bfVarArr[0] = null;
                break;
            default:
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                bfVarArr[0] = null;
                break;
        }
    }
}
