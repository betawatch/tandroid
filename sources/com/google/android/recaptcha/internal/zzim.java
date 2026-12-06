package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzim extends pnb implements ov4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, bz2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((wz2) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        chc chcVar = chc.a;
        i6f.b(obj);
        if (i != 0) {
            return chcVar;
        }
        wz2 wz2Var = (wz2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                rz5 rz5Var = (rz5) wz2Var.c().get(zj5.c);
                if (!(rz5Var != null ? rz5Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    l2e.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    nn2.f(zzj, null, null, null, new av4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // av4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    xz2 xz2Var = xz2.a;
                    if (zzh == xz2Var) {
                        return xz2Var;
                    }
                }
            } else {
                break;
            }
        }
        return chcVar;
    }
}
