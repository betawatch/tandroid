package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class zzag extends alb implements hu4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, dy2Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        l3f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = ike.b(zzafVar, this);
        zy2 zy2Var = zy2.a;
        return b == zy2Var ? zy2Var : b;
    }
}
