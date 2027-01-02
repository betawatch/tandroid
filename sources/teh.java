// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class teh extends p0i {
    private static final teh zzg;
    private static volatile g9i zzh;
    private int zzc;
    private weh zzd;
    private yeh zze;
    private n2i zzf = x9i.d;

    static {
        teh tehVar = new teh();
        zzg = tehVar;
        p0i.g(teh.class, tehVar);
    }

    public static seh l() {
        return (seh) ((l0i) zzg.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g9i, java.lang.Object] */
    @Override // p0i
    public final Object d(int i) {
        g9i g9iVar;
        switch (qfh.a[i - 1]) {
            case 1:
                return new teh();
            case 2:
                return new seh(zzg);
            case 3:
                return new v9i(zzg, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", meh.class});
            case 4:
                return zzg;
            case 5:
                g9i g9iVar2 = zzh;
                if (g9iVar2 != null) {
                    return g9iVar2;
                }
                synchronized (teh.class) {
                    g9i g9iVar3 = zzh;
                    g9iVar = g9iVar3;
                    if (g9iVar3 == null) {
                        ?? k0iVar = new k0i();
                        zzh = k0iVar;
                        g9iVar = k0iVar;
                    }
                }
                return g9iVar;
            case 6:
                return (byte) 1;
            default:
                tag.b();
            case 7:
                return null;
        }
    }

    public final void j(weh wehVar) {
        this.zzd = wehVar;
        this.zzc |= 1;
    }

    public final void k(ArrayList arrayList) {
        n2i n2iVar = this.zzf;
        if (!n2iVar.zza()) {
            int size = n2iVar.size();
            this.zzf = n2iVar.zza(size == 0 ? 10 : size << 1);
        }
        sqh.a(arrayList, this.zzf);
    }
}
