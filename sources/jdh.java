// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class jdh extends zoh {
    private static final jdh zzb;
    private int zzd;
    private int zze;
    private boolean zzf;
    private int zzg;
    private boolean zzh;
    private hph zzi;
    private hph zzj;
    private String zzk;

    static {
        jdh jdhVar = new jdh();
        zzb = jdhVar;
        zoh.e(jdh.class, jdhVar);
    }

    public jdh() {
        vqh vqhVar = vqh.d;
        this.zzi = vqhVar;
        this.zzj = vqhVar;
        this.zzk = "";
    }

    @Override // zoh
    public final Object h(int i, zoh zohVar) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return new wqh(zzb, "\u0001\u0007\u0000\u0001\u0001\t\u0007\u0000\u0002\u0000\u0001᠌\u0000\u0002ဇ\u0001\u0003᠌\u0002\u0004ဇ\u0003\u0007\u001b\b\u001b\tဈ\u0004", new Object[]{"zzd", "zze", m9h.n, "zzf", "zzg", vt7.n, "zzh", "zzi", bjh.class, "zzj", bjh.class, "zzk"});
        }
        if (i2 == 3) {
            return new jdh();
        }
        if (i2 == 4) {
            return new ajg(zzb);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
