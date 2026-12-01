package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class zzim extends alb implements hu4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, dy2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((yy2) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        jec jecVar = jec.a;
        l3f.b(obj);
        if (i != 0) {
            return jecVar;
        }
        yy2 yy2Var = (yy2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                hy5 hy5Var = (hy5) yy2Var.c().get(qi5.c);
                if (!(hy5Var != null ? hy5Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    qzd.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    vm2.f(zzj, null, null, null, new tt4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // tt4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    zy2 zy2Var = zy2.a;
                    if (zzh == zy2Var) {
                        return zy2Var;
                    }
                }
            } else {
                break;
            }
        }
        return jecVar;
    }
}
