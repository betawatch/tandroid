package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzim extends ajb implements vu4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, hx2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        fgf fgfVar = fgf.a;
        x7i.b(obj);
        if (i != 0) {
            return fgfVar;
        }
        cy2 cy2Var = (cy2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                xy5 xy5Var = (xy5) cy2Var.c().get(fk7.c);
                if (!(xy5Var != null ? xy5Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    i4h.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    zl2.f(zzj, null, null, null, new hu4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // hu4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    dy2 dy2Var = dy2.a;
                    if (zzh == dy2Var) {
                        return dy2Var;
                    }
                }
            } else {
                break;
            }
        }
        return fgfVar;
    }
}
