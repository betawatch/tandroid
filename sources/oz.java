// default package

import android.os.Build;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class oz extends j4g {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oz(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override // j4g
    public final b4g b(b4g b4gVar) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (b4gVar == null || ((xz) obj).i(b4gVar)) {
                    return b4gVar;
                }
                int i = Build.VERSION.SDK_INT;
                r3g q3gVar = i >= 34 ? new q3g(b4gVar) : i >= 30 ? new p3g(b4gVar) : i >= 29 ? new o3g(b4gVar) : new n3g(b4gVar);
                q3gVar.c(8, ex5.e);
                return q3gVar.b();
            default:
                return ((yv1) obj).a7(b4gVar);
        }
    }
}
