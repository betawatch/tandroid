package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzex extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzye zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzex(zzfp zzfpVar, long j, zzye zzyeVar, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzfpVar;
        this.zzc = j;
        this.zzd = zzyeVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzex zzexVar = new zzex(this.zzb, this.zzc, this.zzd, p13Var);
        zzexVar.zze = obj;
        return zzexVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzex) create((zzgr) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q5h.b(obj);
        if (i != 0) {
            return obj;
        }
        zzgr zzgrVar = (zzgr) this.zze;
        zzfp zzfpVar = this.zzb;
        c23 c = zzfp.zzf(zzfpVar).zza().c();
        zzew zzewVar = new zzew(this.zzc, zzfpVar, zzgrVar, this.zzd, null);
        this.zza = 1;
        Object c2 = i2g.c(c, zzewVar, this);
        l23 l23Var = l23.a;
        return c2 == l23Var ? l23Var : c2;
    }
}
