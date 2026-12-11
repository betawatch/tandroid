package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzfs extends hob implements rv4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzb = zzgbVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new zzfs(this.zzb, dz2Var);
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((yz2) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        tr2 tr2Var;
        int i = this.zza;
        w6f.b(obj);
        if (i == 0) {
            tr2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((ur2) tr2Var).h(this);
            zz2 zz2Var = zz2.a;
            if (h == zz2Var) {
                return zz2Var;
            }
        }
        return mhc.a;
    }
}
