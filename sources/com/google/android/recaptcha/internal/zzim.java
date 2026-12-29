package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzim extends lqb implements lx4 {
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

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, wy2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((rz2) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        a8f a8fVar = a8f.a;
        wzh.b(obj);
        if (i != 0) {
            return a8fVar;
        }
        rz2 rz2Var = (rz2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                i26 i26Var = (i26) rz2Var.c().get(lo7.b);
                if (!(i26Var != null ? i26Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    jwg.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    nn2.f(zzj, null, null, null, new xw4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // xw4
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
        return a8fVar;
    }
}
