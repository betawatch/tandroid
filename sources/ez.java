// default package

import android.os.Build;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class ez extends kod {
    public final /* synthetic */ byte M;
    public final /* synthetic */ Object N;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ez(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override // kod
    public final cod b(cod codVar) {
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (codVar == null || ((mz) obj).i(codVar)) {
                    return codVar;
                }
                int i = Build.VERSION.SDK_INT;
                snd rndVar = i >= 34 ? new rnd(codVar) : i >= 30 ? new qnd(codVar) : i >= 29 ? new pnd(codVar) : new ond(codVar);
                rndVar.c(8, u16.e);
                return rndVar.b();
            default:
                return ((zw1) obj).W6(codVar);
        }
    }
}
