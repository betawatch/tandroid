// default package

import org.telegram.messenger.a;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pk0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ df[] b;

    public /* synthetic */ pk0(df[] dfVarArr, byte b) {
        this.a = b;
        this.b = dfVarArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        df[] dfVarArr = this.b;
        switch (b) {
            case 0:
                df dfVar = new df(3, null, a.b);
                dfVarArr[0] = dfVar;
                dfVar.r(500L);
                break;
            case 1:
                df dfVar2 = dfVarArr[0];
                if (dfVar2 != null) {
                    dfVar2.dismiss();
                    break;
                }
                break;
            case 2:
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                dfVarArr[0] = null;
                break;
            case 3:
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused2) {
                }
                dfVarArr[0] = null;
                break;
            case 4:
                an.h3(new pk0(dfVarArr, (byte) 6));
                break;
            case 5:
                an.h3(new pk0(dfVarArr, (byte) 7));
                break;
            case 6:
                dfVarArr[0].dismiss();
                break;
            case 7:
                dfVarArr[0].dismiss();
                break;
            case 8:
                df dfVar3 = dfVarArr[0];
                if (dfVar3 != null) {
                    dfVar3.dismiss();
                    break;
                }
                break;
            case 9:
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused3) {
                }
                dfVarArr[0] = null;
                break;
            default:
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused4) {
                }
                dfVarArr[0] = null;
                break;
        }
    }
}
