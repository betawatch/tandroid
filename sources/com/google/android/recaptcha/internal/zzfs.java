package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
final class zzfs extends blb implements gu4 {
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

    @Override // gu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((yy2) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        xq2 xq2Var;
        int i = this.zza;
        m3f.b(obj);
        if (i == 0) {
            xq2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((yq2) xq2Var).h(this);
            zy2 zy2Var = zy2.a;
            if (h == zy2Var) {
                return zy2Var;
            }
        }
        return lec.a;
    }
}
