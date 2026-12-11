package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzax extends hob implements rv4 {
    int zza;
    final /* synthetic */ zzba zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzax(zzba zzbaVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzb = zzbaVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        zzax zzaxVar = new zzax(this.zzb, dz2Var);
        zzaxVar.zzc = obj;
        return zzaxVar;
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzax) create((zzhk) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w6f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaw zzawVar = new zzaw((zzhk) this.zzc, this.zzb, null);
        this.zza = 1;
        Object b = nne.b(zzawVar, this);
        zz2 zz2Var = zz2.a;
        return b == zz2Var ? zz2Var : b;
    }
}
