package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzim extends uyb implements j15 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, o13Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        fce fceVar = fce.a;
        c4h.b(obj);
        if (i != 0) {
            return fceVar;
        }
        j23 j23Var = (j23) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                x76 x76Var = (x76) j23Var.c().get(vt7.b);
                if (!(x76Var != null ? x76Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    o0g.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    aq2.g(zzj, null, null, null, new v05(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // v05
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    k23 k23Var = k23.a;
                    if (zzh == k23Var) {
                        return k23Var;
                    }
                }
            } else {
                break;
            }
        }
        return fceVar;
    }
}
