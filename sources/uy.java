// default package

import android.os.Build;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class uy extends ibd {
    public final /* synthetic */ byte J;
    public final /* synthetic */ Object K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ uy(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.J = b;
        this.K = obj;
    }

    @Override // ibd
    public final zad b(zad zadVar) {
        byte b = this.J;
        Object obj = this.K;
        switch (b) {
            case 0:
                if (zadVar == null || ((cz) obj).i(zadVar)) {
                    return zadVar;
                }
                int i = Build.VERSION.SDK_INT;
                pad oadVar = i >= 34 ? new oad(zadVar) : i >= 30 ? new nad(zadVar) : i >= 29 ? new mad(zadVar) : new lad(zadVar);
                oadVar.c(8, uu5.e);
                return oadVar.b();
            default:
                return ((gw1) obj).Q6(zadVar);
        }
    }
}
