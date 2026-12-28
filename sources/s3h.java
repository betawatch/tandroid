// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class s3h extends oph {
    private static final s3h zzg;
    private static volatile eyh zzh;
    private int zzc;
    private v3h zzd;
    private x3h zze;
    private mrh zzf = wyh.d;

    static {
        s3h s3hVar = new s3h();
        zzg = s3hVar;
        oph.g(s3h.class, s3hVar);
    }

    public static r3h l() {
        return (r3h) ((kph) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [eyh, java.lang.Object] */
    @Override // oph
    public final Object d(int i) {
        eyh eyhVar;
        switch (p4h.a[i - 1]) {
            case 1:
                return new s3h();
            case 2:
                return new r3h(zzg);
            case 3:
                return new tyh(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", l3h.class});
            case 4:
                return zzg;
            case 5:
                eyh eyhVar2 = zzh;
                if (eyhVar2 != null) {
                    return eyhVar2;
                }
                synchronized (s3h.class) {
                    eyh eyhVar3 = zzh;
                    eyhVar = eyhVar3;
                    if (eyhVar3 == null) {
                        ?? jphVar = new jph();
                        zzh = jphVar;
                        eyhVar = jphVar;
                    }
                }
                return eyhVar;
            case 6:
                return (byte) 1;
            default:
                i1g.a();
            case 7:
                return null;
        }
    }

    public final void j(v3h v3hVar) {
        this.zzd = v3hVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        mrh mrhVar = this.zzf;
        if (!mrhVar.zza()) {
            int size = mrhVar.size();
            this.zzf = mrhVar.zza(size == 0 ? 10 : size << 1);
        }
        rfh.a(arrayList, this.zzf);
    }
}
