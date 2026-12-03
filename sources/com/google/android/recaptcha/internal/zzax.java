package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzax extends ulb implements bv4 {
    int zza;
    final /* synthetic */ zzba zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzax(zzba zzbaVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = zzbaVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        zzax zzaxVar = new zzax(this.zzb, xy2Var);
        zzaxVar.zzc = obj;
        return zzaxVar;
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzax) create((zzhk) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        j4f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaw zzawVar = new zzaw((zzhk) this.zzc, this.zzb, null);
        this.zza = 1;
        Object b = hle.b(zzawVar, this);
        tz2 tz2Var = tz2.a;
        return b == tz2Var ? tz2Var : b;
    }
}
