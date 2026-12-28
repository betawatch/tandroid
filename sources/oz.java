// default package

import android.os.Build;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class oz extends o0g {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oz(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override // o0g
    public final g0g b(g0g g0gVar) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (g0gVar == null || ((xz) obj).i(g0gVar)) {
                    return g0gVar;
                }
                int i = Build.VERSION.SDK_INT;
                wzf vzfVar = i >= 34 ? new vzf(g0gVar) : i >= 30 ? new uzf(g0gVar) : i >= 29 ? new tzf(g0gVar) : new szf(g0gVar);
                vzfVar.c(8, dx5.e);
                return vzfVar.b();
            default:
                return ((yv1) obj).a7(g0gVar);
        }
    }
}
