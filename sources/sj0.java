// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ee[] b;

    public /* synthetic */ sj0(ee[] eeVarArr, byte b) {
        this.a = b;
        this.b = eeVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ee[] eeVarArr = this.b;
        switch (b) {
            case 0:
                ee eeVar = new ee(3, null, a.b);
                eeVarArr[0] = eeVar;
                eeVar.r(500L);
                break;
            case 1:
                ee eeVar2 = eeVarArr[0];
                if (eeVar2 != null) {
                    eeVar2.dismiss();
                    break;
                }
                break;
            case 2:
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                eeVarArr[0] = null;
                break;
            case 3:
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                eeVarArr[0] = null;
                break;
            case 4:
                cm.f3(new sj0(eeVarArr, (byte) 6));
                break;
            case 5:
                cm.f3(new sj0(eeVarArr, (byte) 7));
                break;
            case 6:
                eeVarArr[0].dismiss();
                break;
            case 7:
                eeVarArr[0].dismiss();
                break;
            case 8:
                ee eeVar3 = eeVarArr[0];
                if (eeVar3 != null) {
                    eeVar3.dismiss();
                    break;
                }
                break;
            case 9:
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                eeVarArr[0] = null;
                break;
            default:
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                eeVarArr[0] = null;
                break;
        }
    }
}
