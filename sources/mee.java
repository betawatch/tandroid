// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class mee extends l0f {
    private static final mee zzg;
    private static volatile a9f zzh;
    private int zzc;
    private pee zzd;
    private ree zze;
    private i2f zzf = r9f.d;

    static {
        mee meeVar = new mee();
        zzg = meeVar;
        l0f.g(mee.class, meeVar);
    }

    public static lee l() {
        return (lee) ((h0f) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [a9f, java.lang.Object] */
    @Override // l0f
    public final Object d(int i) {
        a9f a9fVar;
        switch (jfe.a[i - 1]) {
            case 1:
                return new mee();
            case 2:
                return new lee(zzg);
            case 3:
                return new p9f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", fee.class});
            case 4:
                return zzg;
            case 5:
                a9f a9fVar2 = zzh;
                if (a9fVar2 != null) {
                    return a9fVar2;
                }
                synchronized (mee.class) {
                    a9f a9fVar3 = zzh;
                    a9fVar = a9fVar3;
                    if (a9fVar3 == null) {
                        ?? g0fVar = new g0f();
                        zzh = g0fVar;
                        a9fVar = g0fVar;
                    }
                }
                return a9fVar;
            case 6:
                return (byte) 1;
            default:
                b8d.b();
            case 7:
                return null;
        }
    }

    public final void j(pee peeVar) {
        this.zzd = peeVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        i2f i2fVar = this.zzf;
        if (!i2fVar.zza()) {
            int size = i2fVar.size();
            this.zzf = i2fVar.zza(size == 0 ? 10 : size << 1);
        }
        nqe.a(arrayList, this.zzf);
    }
}
