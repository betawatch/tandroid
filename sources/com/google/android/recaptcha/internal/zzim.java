package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzim extends gyb implements l05 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, v03 v03Var) {
        super(2, v03Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, v03Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((q13) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        fsc fscVar = fsc.a;
        wjf.b(obj);
        if (i != 0) {
            return fscVar;
        }
        q13 q13Var = (q13) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                z66 z66Var = (z66) q13Var.c().get(bt7.b);
                if (!(z66Var != null ? z66Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    bge.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    hp2.f(zzj, null, null, null, new xz4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // xz4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    r13 r13Var = r13.a;
                    if (zzh == r13Var) {
                        return r13Var;
                    }
                }
            } else {
                break;
            }
        }
        return fscVar;
    }
}
