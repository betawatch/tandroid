package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
final class zzim extends zpb implements gw4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, qz2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // gw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((l03) obj, (qz2) obj2)).invokeSuspend(mjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        mjc mjcVar = mjc.a;
        a9f.b(obj);
        if (i != 0) {
            return mjcVar;
        }
        l03 l03Var = (l03) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                r16 r16Var = (r16) l03Var.c().get(zl5.c);
                if (!(r16Var != null ? r16Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    z4e.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    eo2.f(zzj, null, null, null, new sv4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // sv4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    m03 m03Var = m03.a;
                    if (zzh == m03Var) {
                        return m03Var;
                    }
                }
            } else {
                break;
            }
        }
        return mjcVar;
    }
}
