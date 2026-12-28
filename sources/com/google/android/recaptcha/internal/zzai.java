package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzai extends dob implements kx4 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzaj zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzai(zzxn zzxnVar, zzaj zzajVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzxnVar;
        this.zzc = zzajVar;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        zzai zzaiVar = new zzai(this.zzb, this.zzc, uy2Var);
        zzaiVar.zzd = obj;
        return zzaiVar;
    }

    @Override // kx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzai) create((zzhk) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        gwh.b(obj);
        if (i != 0) {
            return obj;
        }
        zzah zzahVar = new zzah(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = bfh.b(zzahVar, this);
        qz2 qz2Var = qz2.a;
        return b == qz2Var ? qz2Var : b;
    }
}
