package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzfs extends ajb implements vu4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzb = zzgbVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new zzfs(this.zzb, hx2Var);
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        bq2 bq2Var;
        int i = this.zza;
        x7i.b(obj);
        if (i == 0) {
            bq2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((cq2) bq2Var).h(this);
            dy2 dy2Var = dy2.a;
            if (h == dy2Var) {
                return dy2Var;
            }
        }
        return fgf.a;
    }
}
