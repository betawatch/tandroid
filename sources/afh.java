// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class afh extends w0i {
    private static final afh zzg;
    private static volatile m9i zzh;
    private int zzc;
    private dfh zzd;
    private ffh zze;
    private u2i zzf = dai.d;

    static {
        afh afhVar = new afh();
        zzg = afhVar;
        w0i.g(afh.class, afhVar);
    }

    public static zeh l() {
        return (zeh) ((s0i) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object, m9i] */
    @Override // w0i
    public final Object d(int i) {
        m9i m9iVar;
        switch (xfh.a[i - 1]) {
            case 1:
                return new afh();
            case 2:
                return new zeh(zzg);
            case 3:
                return new bai(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", teh.class});
            case 4:
                return zzg;
            case 5:
                m9i m9iVar2 = zzh;
                if (m9iVar2 != null) {
                    return m9iVar2;
                }
                synchronized (afh.class) {
                    m9i m9iVar3 = zzh;
                    m9iVar = m9iVar3;
                    if (m9iVar3 == null) {
                        ?? r0iVar = new r0i();
                        zzh = r0iVar;
                        m9iVar = r0iVar;
                    }
                }
                return m9iVar;
            case 6:
                return (byte) 1;
            default:
                scg.a();
            case 7:
                return null;
        }
    }

    public final void j(dfh dfhVar) {
        this.zzd = dfhVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        u2i u2iVar = this.zzf;
        if (!u2iVar.zza()) {
            int size = u2iVar.size();
            this.zzf = u2iVar.zza(size == 0 ? 10 : size << 1);
        }
        zqh.a(arrayList, this.zzf);
    }
}
