package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzag extends dob implements kx4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, uy2Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // kx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        gwh.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = bfh.b(zzafVar, this);
        qz2 qz2Var = qz2.a;
        return b == qz2Var ? qz2Var : b;
    }
}
