package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class zzft extends alb implements tt4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, dy2 dy2Var) {
        super(1, dy2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // ag0
    public final dy2 create(dy2 dy2Var) {
        return new zzft(this.zzb, this.zzc, dy2Var);
    }

    @Override // tt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((dy2) obj)).invokeSuspend(jec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        l3f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = c6f.a(j, zzfsVar, this);
            zy2 zy2Var = zy2.a;
            if (a == zy2Var) {
                return zy2Var;
            }
        }
        return jec.a;
    }
}
