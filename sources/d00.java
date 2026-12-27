// default package

import android.os.Build;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class d00 extends eaf {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ d00(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override // eaf
    public final w9f b(w9f w9fVar) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (w9fVar == null || ((m00) obj).i(w9fVar)) {
                    return w9fVar;
                }
                int i = Build.VERSION.SDK_INT;
                m9f l9fVar = i >= 34 ? new l9f(w9fVar) : i >= 30 ? new k9f(w9fVar) : i >= 29 ? new j9f(w9fVar) : new i9f(w9fVar);
                l9fVar.c(8, t26.e);
                return l9fVar.b();
            default:
                return ((rx1) obj).a7(w9fVar);
        }
    }
}
