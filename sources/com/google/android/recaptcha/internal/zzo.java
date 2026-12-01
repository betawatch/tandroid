package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
final class zzo extends blb implements gu4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzo(zzq zzqVar, long j, zzxn zzxnVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzb = zzqVar;
        this.zzc = j;
        this.zzd = zzxnVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        zzo zzoVar = new zzo(this.zzb, this.zzc, this.zzd, dy2Var);
        zzoVar.zze = obj;
        return zzoVar;
    }

    @Override // gu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzo) create((zzgr) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        m3f.b(obj);
        if (i == 0) {
            zzn zznVar = new zzn(this.zzb, (zzgr) this.zze, this.zzc, this.zzd, null);
            this.zza = 1;
            Object b = jke.b(zznVar, this);
            zy2 zy2Var = zy2.a;
            if (b == zy2Var) {
                return zy2Var;
            }
        }
        return lec.a;
    }
}
