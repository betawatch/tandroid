package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzim extends hob implements rv4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, dz2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        mhc mhcVar = mhc.a;
        w6f.b(obj);
        if (i != 0) {
            return mhcVar;
        }
        yz2 yz2Var = (yz2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                t06 t06Var = (t06) yz2Var.c().get(cl5.c);
                if (!(t06Var != null ? t06Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    x2e.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    sn2.f(zzj, null, null, null, new dv4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // dv4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    zz2 zz2Var = zz2.a;
                    if (zzh == zz2Var) {
                        return zz2Var;
                    }
                }
            } else {
                break;
            }
        }
        return mhcVar;
    }
}
