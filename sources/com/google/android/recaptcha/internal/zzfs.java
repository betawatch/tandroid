package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class zzfs extends alb implements hu4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzb = zzgbVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new zzfs(this.zzb, dy2Var);
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((yy2) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        xq2 xq2Var;
        int i = this.zza;
        l3f.b(obj);
        if (i == 0) {
            xq2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((yq2) xq2Var).h(this);
            zy2 zy2Var = zy2.a;
            if (h == zy2Var) {
                return zy2Var;
            }
        }
        return jec.a;
    }
}
