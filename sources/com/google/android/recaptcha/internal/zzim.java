package com.google.android.recaptcha.internal;

import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class zzim extends fqb implements jw4 {
    public static final /* synthetic */ int zze = 0;
    int zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ List zzc;
    final /* synthetic */ zzip zzd;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzim(zziz zzizVar, List list, zzip zzipVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzizVar;
        this.zzc = list;
        this.zzd = zzipVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzim zzimVar = new zzim(this.zzb, this.zzc, this.zzd, qz2Var);
        zzimVar.zzf = obj;
        return zzimVar;
    }

    @Override // jw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzim) create((l03) obj, (qz2) obj2)).invokeSuspend(qjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        Object zzh;
        int i = this.zza;
        qjc qjcVar = qjc.a;
        e9f.b(obj);
        if (i != 0) {
            return qjcVar;
        }
        l03 l03Var = (l03) this.zzf;
        while (true) {
            zziz zzizVar = this.zzb;
            if (zzizVar.zza() < 0) {
                break;
            }
            List list = this.zzc;
            if (zzizVar.zza() < list.size()) {
                u16 u16Var = (u16) l03Var.c().get(cm5.c);
                if (!(u16Var != null ? u16Var.isActive() : true)) {
                    break;
                }
                zzzu zzzuVar = (zzzu) list.get(zzizVar.zza());
                try {
                    zzip.zzf(this.zzd, zzzuVar, zzizVar);
                } catch (Exception e) {
                    zzzuVar.zzk();
                    d5e.a(zzzuVar.zzg());
                    List zzj = zzzuVar.zzj();
                    final zzip zzipVar = this.zzd;
                    eo2.f(zzj, null, null, null, new vv4(zzipVar) { // from class: com.google.android.recaptcha.internal.zzil
                        @Override // vv4
                        public final Object invoke(Object obj2) {
                            ((zzzt) obj2).getClass();
                            return "";
                        }
                    }, 31);
                    zziz zzizVar2 = this.zzb;
                    this.zza = 1;
                    zzh = zzipVar.zzh(e, zzizVar2, this);
                    m03 m03Var = m03.a;
                    if (zzh == m03Var) {
                        return m03Var;
                    }
                }
            } else {
                break;
            }
        }
        return qjcVar;
    }
}
