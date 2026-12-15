package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
final class zzl extends dqb implements hw4 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzl(zzq zzqVar, String str, long j, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = j;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzl zzlVar = new zzl(this.zzb, this.zzc, this.zzd, qz2Var);
        zzlVar.zze = obj;
        return zzlVar;
    }

    @Override // hw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzl) create((zzgr) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c9f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzk zzkVar = new zzk(this.zzb, this.zzc, (zzgr) this.zze, this.zzd, null);
        this.zza = 1;
        Object b = xpe.b(zzkVar, this);
        m03 m03Var = m03.a;
        return b == m03Var ? m03Var : b;
    }
}
