package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzax extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzba zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzax(zzba zzbaVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzbaVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzax zzaxVar = new zzax(this.zzb, v13Var);
        zzaxVar.zzc = obj;
        return zzaxVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzax) create((zzhk) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaw zzawVar = new zzaw((zzhk) this.zzc, this.zzb, null);
        this.zza = 1;
        Object b = q2f.b(zzawVar, this);
        r23 r23Var = r23.a;
        return b == r23Var ? r23Var : b;
    }
}
