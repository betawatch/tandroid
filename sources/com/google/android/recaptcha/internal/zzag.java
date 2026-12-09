package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzag extends lob implements tv4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, gz2 gz2Var) {
        super(2, gz2Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, gz2Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // tv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        f7f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = vne.b(zzafVar, this);
        c03 c03Var = c03.a;
        return b == c03Var ? c03Var : b;
    }
}
