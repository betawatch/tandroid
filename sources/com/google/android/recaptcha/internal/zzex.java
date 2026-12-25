package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzex extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzye zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzex(zzfp zzfpVar, long j, zzye zzyeVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzfpVar;
        this.zzc = j;
        this.zzd = zzyeVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzex zzexVar = new zzex(this.zzb, this.zzc, this.zzd, v13Var);
        zzexVar.zze = obj;
        return zzexVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzex) create((zzgr) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzgr zzgrVar = (zzgr) this.zze;
        zzfp zzfpVar = this.zzb;
        i23 c = zzfp.zzf(zzfpVar).zza().c();
        zzew zzewVar = new zzew(this.zzc, zzfpVar, zzgrVar, this.zzd, null);
        this.zza = 1;
        Object c2 = the.c(c, zzewVar, this);
        r23 r23Var = r23.a;
        return c2 == r23Var ? r23Var : c2;
    }
}
