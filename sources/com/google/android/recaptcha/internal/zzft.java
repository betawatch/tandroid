package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzft extends ajb implements hu4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, hx2 hx2Var) {
        super(1, hx2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // ih0
    public final hx2 create(hx2 hx2Var) {
        return new zzft(this.zzb, this.zzc, hx2Var);
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((hx2) obj)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        x7i.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = wci.a(j, zzfsVar, this);
            dy2 dy2Var = dy2.a;
            if (a == dy2Var) {
                return dy2Var;
            }
        }
        return fgf.a;
    }
}
