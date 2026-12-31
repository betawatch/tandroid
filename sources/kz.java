// default package

import android.os.Build;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kz extends ybg {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kz(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override // ybg
    public final qbg b(qbg qbgVar) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (qbgVar == null || ((tz) obj).i(qbgVar)) {
                    return qbgVar;
                }
                int i = Build.VERSION.SDK_INT;
                gbg fbgVar = i >= 34 ? new fbg(qbgVar) : i >= 30 ? new ebg(qbgVar) : i >= 29 ? new dbg(qbgVar) : new cbg(qbgVar);
                fbgVar.c(8, ut5.e);
                return fbgVar.b();
            default:
                return ((wu1) obj).a7(qbgVar);
        }
    }
}
