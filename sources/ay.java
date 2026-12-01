// default package

import android.os.Build;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class ay extends p8d {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ay(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // p8d
    public final f8d b(f8d f8dVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (f8dVar == null || ((jy) obj).i(f8dVar)) {
                    return f8dVar;
                }
                int i = Build.VERSION.SDK_INT;
                v7d u7dVar = i >= 34 ? new u7d(f8dVar) : i >= 30 ? new t7d(f8dVar) : i >= 29 ? new s7d(f8dVar) : new r7d(f8dVar);
                u7dVar.c(8, kt5.e);
                return u7dVar.b();
            default:
                return ((ov1) obj).Q6(f8dVar);
        }
    }
}
