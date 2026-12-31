package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzag extends ajb implements vu4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, hx2Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        x7i.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = arh.b(zzafVar, this);
        dy2 dy2Var = dy2.a;
        return b == dy2Var ? dy2Var : b;
    }
}
