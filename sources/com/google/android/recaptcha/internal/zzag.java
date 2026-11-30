package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzag extends vjb implements kt4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, kx2 kx2Var) {
        super(2, kx2Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, kx2Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e2f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = yie.b(zzafVar, this);
        gy2 gy2Var = gy2.a;
        return b == gy2Var ? gy2Var : b;
    }
}
