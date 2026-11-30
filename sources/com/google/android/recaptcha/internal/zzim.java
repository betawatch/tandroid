package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzim extends oib implements ft4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, ix2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((dy2) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        xbc xbcVar = xbc.a;
        k0f.b(obj);
        if (i != 0) {
            return xbcVar;
        }
        dy2 dy2Var = (dy2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                fw5 fw5Var = (fw5) dy2Var.c().get(og5.c);
                if (!(fw5Var != null ? fw5Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    jwd.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    bm2.f(zzj, null, null, null, new rs4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // rs4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    ey2 ey2Var = ey2.a;
                    if (zzh == ey2Var) {
                        return ey2Var;
                    }
                }
            } else {
                break;
            }
        }
        return xbcVar;
    }
}
