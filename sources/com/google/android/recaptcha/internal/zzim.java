package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzim extends bzb implements o15 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, v13Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((q23) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        etc etcVar = etc.a;
        blf.b(obj);
        if (i != 0) {
            return etcVar;
        }
        q23 q23Var = (q23) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                e86 e86Var = (e86) q23Var.c().get(zt7.b);
                if (!(e86Var != null ? e86Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    jhe.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    hq2.f(zzj, null, null, null, new a15(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // a15
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    r23 r23Var = r23.a;
                    if (zzh == r23Var) {
                        return r23Var;
                    }
                }
            } else {
                break;
            }
        }
        return etcVar;
    }
}
