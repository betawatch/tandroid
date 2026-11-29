package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzai extends yib implements kt4 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzaj zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzai(zzxn zzxnVar, zzaj zzajVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzb = zzxnVar;
        this.zzc = zzajVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        zzai zzaiVar = new zzai(this.zzb, this.zzc, fy2Var);
        zzaiVar.zzd = obj;
        return zzaiVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzai) create((zzhk) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w0f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzah zzahVar = new zzah(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = nhe.b(zzahVar, this);
        bz2 bz2Var = bz2.a;
        return b == bz2Var ? bz2Var : b;
    }
}
