// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef[] b;

    public /* synthetic */ sk0(ef[] efVarArr, byte b) {
        this.a = b;
        this.b = efVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ef[] efVarArr = this.b;
        switch (b) {
            case 0:
                ef efVar = new ef(3, null, a.b);
                efVarArr[0] = efVar;
                efVar.r(500L);
                break;
            case 1:
                ef efVar2 = efVarArr[0];
                if (efVar2 != null) {
                    efVar2.dismiss();
                    break;
                }
                break;
            case 2:
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                efVarArr[0] = null;
                break;
            case 3:
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                efVarArr[0] = null;
                break;
            case 4:
                cn.g3(new sk0(efVarArr, (byte) 6));
                break;
            case 5:
                cn.g3(new sk0(efVarArr, (byte) 7));
                break;
            case 6:
                efVarArr[0].dismiss();
                break;
            case 7:
                efVarArr[0].dismiss();
                break;
            case 8:
                ef efVar3 = efVarArr[0];
                if (efVar3 != null) {
                    efVar3.dismiss();
                    break;
                }
                break;
            case 9:
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                efVarArr[0] = null;
                break;
            default:
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                efVarArr[0] = null;
                break;
        }
    }
}
