// default package

import android.os.Build;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class oy extends o9d {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // o9d
    public final e9d b(e9d e9dVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (e9dVar == null || ((wy) obj).i(e9dVar)) {
                    return e9dVar;
                }
                int i = Build.VERSION.SDK_INT;
                u8d t8dVar = i >= 34 ? new t8d(e9dVar) : i >= 30 ? new s8d(e9dVar) : i >= 29 ? new r8d(e9dVar) : new q8d(e9dVar);
                t8dVar.c(8, fu5.e);
                return t8dVar.b();
            default:
                return ((bw1) obj).Q6(e9dVar);
        }
    }
}
