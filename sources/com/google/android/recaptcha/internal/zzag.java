package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
final class zzag extends lsb implements ow4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, nz2Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        icf.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = use.b(zzafVar, this);
        j03 j03Var = j03.a;
        return b == j03Var ? j03Var : b;
    }
}
