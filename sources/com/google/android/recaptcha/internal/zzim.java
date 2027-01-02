package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzim extends sdb implements bt4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, iw2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((cx2) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        egf egfVar = egf.a;
        d8i.b(obj);
        if (i != 0) {
            return egfVar;
        }
        cx2 cx2Var = (cx2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                vw5 vw5Var = (vw5) cx2Var.c().get(qh7.c);
                if (!(vw5Var != null ? vw5Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    c4h.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    dl2.f(zzj, null, null, null, new ns4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // ns4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    dx2 dx2Var = dx2.a;
                    if (zzh == dx2Var) {
                        return dx2Var;
                    }
                }
            } else {
                break;
            }
        }
        return egfVar;
    }
}
