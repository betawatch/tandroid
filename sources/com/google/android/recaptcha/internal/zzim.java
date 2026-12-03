package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzim extends ulb implements bv4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, xy2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        gfc gfcVar = gfc.a;
        j4f.b(obj);
        if (i != 0) {
            return gfcVar;
        }
        sz2 sz2Var = (sz2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                cz5 cz5Var = (cz5) sz2Var.c().get(lj5.c);
                if (!(cz5Var != null ? cz5Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    q0e.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    kn2.f(zzj, null, null, null, new nu4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // nu4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    tz2 tz2Var = tz2.a;
                    if (zzh == tz2Var) {
                        return tz2Var;
                    }
                }
            } else {
                break;
            }
        }
        return gfcVar;
    }
}
