package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzim extends dob implements kx4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, uy2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // kx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        j4f j4fVar = j4f.a;
        gwh.b(obj);
        if (i != 0) {
            return j4fVar;
        }
        pz2 pz2Var = (pz2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                h26 h26Var = (h26) pz2Var.c().get(gn7.b);
                if (!(h26Var != null ? h26Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    psg.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    mn2.f(zzj, null, null, null, new ww4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // ww4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    qz2 qz2Var = qz2.a;
                    if (zzh == qz2Var) {
                        return qz2Var;
                    }
                }
            } else {
                break;
            }
        }
        return j4fVar;
    }
}
