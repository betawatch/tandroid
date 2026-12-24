package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
final class zzim extends lsb implements ow4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, nz2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((i03) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        emc emcVar = emc.a;
        jcf.b(obj);
        if (i != 0) {
            return emcVar;
        }
        i03 i03Var = (i03) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                f26 f26Var = (f26) i03Var.c().get(nm5.c);
                if (!(f26Var != null ? f26Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    c8e.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    co2.f(zzj, null, null, null, new aw4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // aw4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    j03 j03Var = j03.a;
                    if (zzh == j03Var) {
                        return j03Var;
                    }
                }
            } else {
                break;
            }
        }
        return emcVar;
    }
}
