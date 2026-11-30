package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzim extends vjb implements kt4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, kx2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((fy2) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        edc edcVar = edc.a;
        e2f.b(obj);
        if (i != 0) {
            return edcVar;
        }
        fy2 fy2Var = (fy2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                ix5 ix5Var = (ix5) fy2Var.c().get(sh5.c);
                if (!(ix5Var != null ? ix5Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    jyd.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    cm2.f(zzj, null, null, null, new ws4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // ws4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    gy2 gy2Var = gy2.a;
                    if (zzh == gy2Var) {
                        return gy2Var;
                    }
                }
            } else {
                break;
            }
        }
        return edcVar;
    }
}
