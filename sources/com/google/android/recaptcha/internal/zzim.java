package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzim extends b0c implements k15 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, p13Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((k23) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        rde rdeVar = rde.a;
        q5h.b(obj);
        if (i != 0) {
            return rdeVar;
        }
        k23 k23Var = (k23) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                z76 z76Var = (z76) k23Var.c().get(ju7.b);
                if (!(z76Var != null ? z76Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    y1g.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    bq2.f(zzj, null, null, null, new w05(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // w05
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    l23 l23Var = l23.a;
                    if (zzh == l23Var) {
                        return l23Var;
                    }
                }
            } else {
                break;
            }
        }
        return rdeVar;
    }
}
