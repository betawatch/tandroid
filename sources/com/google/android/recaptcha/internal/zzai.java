package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzai extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzaj zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzai(zzxn zzxnVar, zzaj zzajVar, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzxnVar;
        this.zzc = zzajVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzai zzaiVar = new zzai(this.zzb, this.zzc, p13Var);
        zzaiVar.zzd = obj;
        return zzaiVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzai) create((zzhk) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q5h.b(obj);
        if (i != 0) {
            return obj;
        }
        zzah zzahVar = new zzah(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = fng.b(zzahVar, this);
        l23 l23Var = l23.a;
        return b == l23Var ? l23Var : b;
    }
}
