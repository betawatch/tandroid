// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class gj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ de[] b;

    public /* synthetic */ gj0(de[] deVarArr, byte b) {
        this.a = b;
        this.b = deVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        de[] deVarArr = this.b;
        switch (b) {
            case 0:
                de deVar = new de(3, null, a.b);
                deVarArr[0] = deVar;
                deVar.r(500L);
                break;
            case 1:
                de deVar2 = deVarArr[0];
                if (deVar2 != null) {
                    deVar2.dismiss();
                    break;
                }
                break;
            case 2:
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                break;
            case 3:
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                deVarArr[0] = null;
                break;
            case 4:
                bm.f3(new gj0(deVarArr, (byte) 6));
                break;
            case 5:
                bm.f3(new gj0(deVarArr, (byte) 7));
                break;
            case 6:
                deVarArr[0].dismiss();
                break;
            case 7:
                deVarArr[0].dismiss();
                break;
            case 8:
                de deVar3 = deVarArr[0];
                if (deVar3 != null) {
                    deVar3.dismiss();
                    break;
                }
                break;
            case 9:
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                deVarArr[0] = null;
                break;
            default:
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                deVarArr[0] = null;
                break;
        }
    }
}
