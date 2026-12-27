package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzax extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzba zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzax(zzba zzbaVar, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzbaVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzax zzaxVar = new zzax(this.zzb, p13Var);
        zzaxVar.zzc = obj;
        return zzaxVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzax) create((zzhk) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q5h.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaw zzawVar = new zzaw((zzhk) this.zzc, this.zzb, null);
        this.zza = 1;
        Object b = fng.b(zzawVar, this);
        l23 l23Var = l23.a;
        return b == l23Var ? l23Var : b;
    }
}
