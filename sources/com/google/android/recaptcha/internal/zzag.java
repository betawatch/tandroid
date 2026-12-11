package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzag extends hob implements rv4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, dz2Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w6f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = nne.b(zzafVar, this);
        zz2 zz2Var = zz2.a;
        return b == zz2Var ? zz2Var : b;
    }
}
