// default package

import android.os.Build;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class d00 extends p8f {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d00(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override // p8f
    public final h8f b(h8f h8fVar) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (h8fVar == null || ((m00) obj).i(h8fVar)) {
                    return h8fVar;
                }
                int i = Build.VERSION.SDK_INT;
                x7f w7fVar = i >= 34 ? new w7f(h8fVar) : i >= 30 ? new v7f(h8fVar) : i >= 29 ? new u7f(h8fVar) : new t7f(h8fVar);
                w7fVar.c(8, r26.e);
                return w7fVar.b();
            default:
                return ((qx1) obj).a7(h8fVar);
        }
    }
}
