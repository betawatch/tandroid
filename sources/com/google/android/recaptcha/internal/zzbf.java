package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzbf extends ajb implements vu4 {
    int zza;
    final /* synthetic */ zzbo zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbf(zzbo zzboVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzb = zzboVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new zzbf(this.zzb, hx2Var);
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbf) create((zzgr) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        x7i.b(obj);
        if (i == 0) {
            zzbe zzbeVar = new zzbe(this.zzb, null);
            this.zza = 1;
            Object b = arh.b(zzbeVar, this);
            dy2 dy2Var = dy2.a;
            if (b == dy2Var) {
                return dy2Var;
            }
        }
        return fgf.a;
    }
}
