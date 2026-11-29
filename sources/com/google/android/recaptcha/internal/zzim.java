package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzim extends yib implements kt4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, fy2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((az2) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        icc iccVar = icc.a;
        w0f.b(obj);
        if (i != 0) {
            return iccVar;
        }
        az2 az2Var = (az2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                ax5 ax5Var = (ax5) az2Var.c().get(jh5.c);
                if (!(ax5Var != null ? ax5Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    zwd.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    zm2.f(zzj, null, null, null, new ws4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // ws4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    bz2 bz2Var = bz2.a;
                    if (zzh == bz2Var) {
                        return bz2Var;
                    }
                }
            } else {
                break;
            }
        }
        return iccVar;
    }
}
