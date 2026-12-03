package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzfs extends ulb implements bv4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = zzgbVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzfs(this.zzb, xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        lr2 lr2Var;
        int i = this.zza;
        j4f.b(obj);
        if (i == 0) {
            lr2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((mr2) lr2Var).h(this);
            tz2 tz2Var = tz2.a;
            if (h == tz2Var) {
                return tz2Var;
            }
        }
        return gfc.a;
    }
}
