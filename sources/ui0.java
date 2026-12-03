// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class ui0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pd[] b;

    public /* synthetic */ ui0(pd[] pdVarArr, byte b) {
        this.a = b;
        this.b = pdVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pd[] pdVarArr = this.b;
        switch (b) {
            case 0:
                pd pdVar = new pd(3, null, a.b);
                pdVarArr[0] = pdVar;
                pdVar.q(500L);
                break;
            case 1:
                pd pdVar2 = pdVarArr[0];
                if (pdVar2 != null) {
                    pdVar2.dismiss();
                    break;
                }
                break;
            case 2:
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                pdVarArr[0] = null;
                break;
            case 3:
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                pdVarArr[0] = null;
                break;
            case 4:
                ol.d3(new ui0(pdVarArr, (byte) 6));
                break;
            case 5:
                ol.d3(new ui0(pdVarArr, (byte) 7));
                break;
            case 6:
                pdVarArr[0].dismiss();
                break;
            case 7:
                pdVarArr[0].dismiss();
                break;
            case 8:
                pd pdVar3 = pdVarArr[0];
                if (pdVar3 != null) {
                    pdVar3.dismiss();
                    break;
                }
                break;
            case 9:
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                pdVarArr[0] = null;
                break;
            default:
                try {
                    pdVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                pdVarArr[0] = null;
                break;
        }
    }
}
