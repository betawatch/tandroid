// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class hi0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hd[] b;

    public /* synthetic */ hi0(hd[] hdVarArr, byte b) {
        this.a = b;
        this.b = hdVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hd[] hdVarArr = this.b;
        switch (b) {
            case 0:
                hd hdVar = new hd(3, null, a.b);
                hdVarArr[0] = hdVar;
                hdVar.q(500L);
                break;
            case 1:
                hd hdVar2 = hdVarArr[0];
                if (hdVar2 != null) {
                    hdVar2.dismiss();
                    break;
                }
                break;
            case 2:
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                hdVarArr[0] = null;
                break;
            case 3:
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                hdVarArr[0] = null;
                break;
            case 4:
                gl.d3(new hi0(hdVarArr, (byte) 6));
                break;
            case 5:
                gl.d3(new hi0(hdVarArr, (byte) 7));
                break;
            case 6:
                hdVarArr[0].dismiss();
                break;
            case 7:
                hdVarArr[0].dismiss();
                break;
            case 8:
                hd hdVar3 = hdVarArr[0];
                if (hdVar3 != null) {
                    hdVar3.dismiss();
                    break;
                }
                break;
            case 9:
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                hdVarArr[0] = null;
                break;
            default:
                try {
                    hdVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                hdVarArr[0] = null;
                break;
        }
    }
}
