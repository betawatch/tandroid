// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class b9e extends bve {
    private static final b9e zzg;
    private static volatile r3f zzh;
    private int zzc;
    private e9e zzd;
    private g9e zze;
    private ywe zzf = i4f.d;

    static {
        b9e b9eVar = new b9e();
        zzg = b9eVar;
        bve.g(b9e.class, b9eVar);
    }

    public static a9e l() {
        return (a9e) ((xue) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, r3f] */
    @Override // bve
    public final Object d(int i) {
        r3f r3fVar;
        switch (y9e.a[i - 1]) {
            case 1:
                return new b9e();
            case 2:
                return new a9e(zzg);
            case 3:
                return new g4f(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", u8e.class});
            case 4:
                return zzg;
            case 5:
                r3f r3fVar2 = zzh;
                if (r3fVar2 != null) {
                    return r3fVar2;
                }
                synchronized (b9e.class) {
                    r3f r3fVar3 = zzh;
                    r3fVar = r3fVar3;
                    if (r3fVar3 == null) {
                        ?? wueVar = new wue();
                        zzh = wueVar;
                        r3fVar = wueVar;
                    }
                }
                return r3fVar;
            case 6:
                return (byte) 1;
            default:
                m6d.a();
            case 7:
                return null;
        }
    }

    public final void j(e9e e9eVar) {
        this.zzd = e9eVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        ywe yweVar = this.zzf;
        if (!yweVar.zza()) {
            int size = yweVar.size();
            this.zzf = yweVar.zza(size == 0 ? 10 : size << 1);
        }
        ele.a(arrayList, this.zzf);
    }
}
