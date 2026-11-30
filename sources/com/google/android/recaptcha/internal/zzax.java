package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzax extends vjb implements kt4 {
    int zza;
    final /* synthetic */ zzba zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzax(zzba zzbaVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.zzb = zzbaVar;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        zzax zzaxVar = new zzax(this.zzb, kx2Var);
        zzaxVar.zzc = obj;
        return zzaxVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzax) create((zzhk) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e2f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaw zzawVar = new zzaw((zzhk) this.zzc, this.zzb, null);
        this.zza = 1;
        Object b = yie.b(zzawVar, this);
        gy2 gy2Var = gy2.a;
        return b == gy2Var ? gy2Var : b;
    }
}
