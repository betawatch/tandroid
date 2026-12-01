// default package

import android.os.Build;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class ay extends o8d {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ay(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // o8d
    public final e8d b(e8d e8dVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (e8dVar == null || ((jy) obj).i(e8dVar)) {
                    return e8dVar;
                }
                int i = Build.VERSION.SDK_INT;
                u7d t7dVar = i >= 34 ? new t7d(e8dVar) : i >= 30 ? new s7d(e8dVar) : i >= 29 ? new r7d(e8dVar) : new q7d(e8dVar);
                t7dVar.c(8, lt5.e);
                return t7dVar.b();
            default:
                return ((ov1) obj).P6(e8dVar);
        }
    }
}
