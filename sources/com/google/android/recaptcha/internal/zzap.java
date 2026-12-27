package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzap extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzar zzb;
    final /* synthetic */ zzxp zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzap(zzar zzarVar, zzxp zzxpVar, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzarVar;
        this.zzc = zzxpVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzap zzapVar = new zzap(this.zzb, this.zzc, p13Var);
        zzapVar.zzd = obj;
        return zzapVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzap) create((zzgr) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r5).zza(r0.zza(), r4) != r2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if (r5 != r2) goto L9;
     */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgr zzgrVar;
        int i = this.zza;
        l23 l23Var = l23.a;
        if (i == 0) {
            q5h.b(obj);
            zzgrVar = (zzgr) this.zzd;
            zzar zzarVar = this.zzb;
            zzxp zzxpVar = this.zzc;
            this.zzd = zzgrVar;
            this.zza = 1;
            obj = zzarVar.zzf(zzxpVar, this);
        } else {
            if (i != 1) {
                q5h.b(obj);
                return rde.a;
            }
            zzgrVar = (zzgr) this.zzd;
            q5h.b(obj);
        }
        this.zzd = null;
        this.zza = 2;
    }
}
