// default package

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class meh extends p0i {
    private static final meh zzl;
    private static volatile g9i zzm;
    private int zzc;
    private String zzd = "";
    private String zze = "";
    private n2i zzf;
    private int zzg;
    private String zzh;
    private long zzi;
    private long zzj;
    private n2i zzk;

    static {
        meh mehVar = new meh();
        zzl = mehVar;
        p0i.g(meh.class, mehVar);
    }

    public meh() {
        x9i x9iVar = x9i.d;
        this.zzf = x9iVar;
        this.zzh = "";
        this.zzk = x9iVar;
    }

    public static leh m() {
        return (leh) ((l0i) zzl.d(5));
    }

    /* JADX WARN: Type inference failed for: r2v12, types: [g9i, java.lang.Object] */
    @Override // p0i
    public final Object d(int i) {
        g9i g9iVar;
        switch (qfh.a[i - 1]) {
            case 1:
                return new meh();
            case 2:
                return new leh(zzl);
            case 3:
                return new v9i(zzl, "\u0001\b\u0000\u0001\u0001\b\b\u0000\u0002\u0000\u0001ဈ\u0000\u0002ဈ\u0001\u0003\u001a\u0004ဌ\u0002\u0005ဈ\u0003\u0006ဂ\u0004\u0007ဂ\u0005\b\u001b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", ggh.c, "zzh", "zzi", "zzj", "zzk", afh.class});
            case 4:
                return zzl;
            case 5:
                g9i g9iVar2 = zzm;
                if (g9iVar2 != null) {
                    return g9iVar2;
                }
                synchronized (meh.class) {
                    g9i g9iVar3 = zzm;
                    g9iVar = g9iVar3;
                    if (g9iVar3 == null) {
                        ?? k0iVar = new k0i();
                        zzm = k0iVar;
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

    public final void j(long j) {
        this.zzc |= 16;
        this.zzi = j;
    }

    public final void k(List list) {
        n2i n2iVar = this.zzk;
        if (!n2iVar.zza()) {
            int size = n2iVar.size();
            this.zzk = n2iVar.zza(size == 0 ? 10 : size << 1);
        }
        sqh.a(list, this.zzk);
    }

    public final void l(String str) {
        str.getClass();
        this.zzc |= 1;
        this.zzd = str;
    }

    public final void n(long j) {
        this.zzc |= 32;
        this.zzj = j;
    }
}
