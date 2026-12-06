// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class aj0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd[] b;

    public /* synthetic */ aj0(wd[] wdVarArr, byte b) {
        this.a = b;
        this.b = wdVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wd[] wdVarArr = this.b;
        switch (b) {
            case 0:
                wd wdVar = new wd(3, null, a.b);
                wdVarArr[0] = wdVar;
                wdVar.t(500L);
                break;
            case 1:
                wd wdVar2 = wdVarArr[0];
                if (wdVar2 != null) {
                    wdVar2.dismiss();
                    break;
                }
                break;
            case 2:
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                wdVarArr[0] = null;
                break;
            case 3:
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                wdVarArr[0] = null;
                break;
            case 4:
                ul.e3(new aj0(wdVarArr, (byte) 6));
                break;
            case 5:
                ul.e3(new aj0(wdVarArr, (byte) 7));
                break;
            case 6:
                wdVarArr[0].dismiss();
                break;
            case 7:
                wdVarArr[0].dismiss();
                break;
            case 8:
                wd wdVar3 = wdVarArr[0];
                if (wdVar3 != null) {
                    wdVar3.dismiss();
                    break;
                }
                break;
            case 9:
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                wdVarArr[0] = null;
                break;
            default:
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                wdVarArr[0] = null;
                break;
        }
    }
}
