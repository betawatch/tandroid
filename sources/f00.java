// default package

import android.os.Build;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class f00 extends zqd {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ f00(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override // zqd
    public final rqd b(rqd rqdVar) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (rqdVar == null || ((o00) obj).i(rqdVar)) {
                    return rqdVar;
                }
                int i = Build.VERSION.SDK_INT;
                hqd gqdVar = i >= 34 ? new gqd(rqdVar) : i >= 30 ? new fqd(rqdVar) : i >= 29 ? new eqd(rqdVar) : new dqd(rqdVar);
                gqdVar.c(8, b36.e);
                return gqdVar.b();
            default:
                return ((yx1) obj).X6(rqdVar);
        }
    }
}
