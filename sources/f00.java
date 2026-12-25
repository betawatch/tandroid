// default package

import android.os.Build;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class f00 extends qpd {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f00(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override // qpd
    public final ipd b(ipd ipdVar) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (ipdVar == null || ((o00) obj).i(ipdVar)) {
                    return ipdVar;
                }
                int i = Build.VERSION.SDK_INT;
                yod xodVar = i >= 34 ? new xod(ipdVar) : i >= 30 ? new wod(ipdVar) : i >= 29 ? new vod(ipdVar) : new uod(ipdVar);
                xodVar.c(8, x26.e);
                return xodVar.b();
            default:
                return ((wx1) obj).X6(ipdVar);
        }
    }
}
