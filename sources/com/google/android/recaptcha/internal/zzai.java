package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzai extends ulb implements bv4 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzaj zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzai(zzxn zzxnVar, zzaj zzajVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = zzxnVar;
        this.zzc = zzajVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        zzai zzaiVar = new zzai(this.zzb, this.zzc, xy2Var);
        zzaiVar.zzd = obj;
        return zzaiVar;
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzai) create((zzhk) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        j4f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzah zzahVar = new zzah(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = hle.b(zzahVar, this);
        tz2 tz2Var = tz2.a;
        return b == tz2Var ? tz2Var : b;
    }
}
