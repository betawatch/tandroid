package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzim extends hnb implements jv4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, wy2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        vgc vgcVar = vgc.a;
        e6f.b(obj);
        if (i != 0) {
            return vgcVar;
        }
        rz2 rz2Var = (rz2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                mz5 mz5Var = (mz5) rz2Var.c().get(tj5.c);
                if (!(mz5Var != null ? mz5Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    g2e.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    jn2.f(zzj, null, null, null, new vu4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // vu4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    sz2 sz2Var = sz2.a;
                    if (zzh == sz2Var) {
                        return sz2Var;
                    }
                }
            } else {
                break;
            }
        }
        return vgcVar;
    }
}
