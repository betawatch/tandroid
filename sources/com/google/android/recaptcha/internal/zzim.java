package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzim extends i0c implements q15 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, x13 x13Var) {
        super(2, x13Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, x13Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((s23) obj, (x13) obj2)).invokeSuspend(nuc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        nuc nucVar = nuc.a;
        jmf.b(obj);
        if (i != 0) {
            return nucVar;
        }
        s23 s23Var = (s23) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                h86 h86Var = (h86) s23Var.c().get(nu7.b);
                if (!(h86Var != null ? h86Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    rie.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    jq2.f(zzj, null, null, null, new c15(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // c15
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    t23 t23Var = t23.a;
                    if (zzh == t23Var) {
                        return t23Var;
                    }
                }
            } else {
                break;
            }
        }
        return nucVar;
    }
}
