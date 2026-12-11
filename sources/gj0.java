// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class gj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ce[] b;

    public /* synthetic */ gj0(ce[] ceVarArr, byte b) {
        this.a = b;
        this.b = ceVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ce[] ceVarArr = this.b;
        switch (b) {
            case 0:
                ce ceVar = new ce(3, null, a.b);
                ceVarArr[0] = ceVar;
                ceVar.r(500L);
                break;
            case 1:
                ce ceVar2 = ceVarArr[0];
                if (ceVar2 != null) {
                    ceVar2.dismiss();
                    break;
                }
                break;
            case 2:
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                ceVarArr[0] = null;
                break;
            case 3:
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                ceVarArr[0] = null;
                break;
            case 4:
                am.f3(new gj0(ceVarArr, (byte) 6));
                break;
            case 5:
                am.f3(new gj0(ceVarArr, (byte) 7));
                break;
            case 6:
                ceVarArr[0].dismiss();
                break;
            case 7:
                ceVarArr[0].dismiss();
                break;
            case 8:
                ce ceVar3 = ceVarArr[0];
                if (ceVar3 != null) {
                    ceVar3.dismiss();
                    break;
                }
                break;
            case 9:
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                ceVarArr[0] = null;
                break;
            default:
                try {
                    ceVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                ceVarArr[0] = null;
                break;
        }
    }
}
