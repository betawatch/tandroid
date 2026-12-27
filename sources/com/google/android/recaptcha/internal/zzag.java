package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzag extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, p13Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q5h.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = fng.b(zzafVar, this);
        l23 l23Var = l23.a;
        return b == l23Var ? l23Var : b;
    }
}
