package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
final class zzim extends ulb implements av4 {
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

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, wy2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // av4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        gfc gfcVar = gfc.a;
        k4f.b(obj);
        if (i != 0) {
            return gfcVar;
        }
        rz2 rz2Var = (rz2) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                bz5 bz5Var = (bz5) rz2Var.c().get(kj5.c);
                if (!(bz5Var != null ? bz5Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    r0e.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    jn2.f(zzj, null, null, null, new mu4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // mu4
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
        return gfcVar;
    }
}
