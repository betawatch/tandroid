package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
final class zzft extends blb implements st4 {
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

    @Override // st4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((dy2) obj)).invokeSuspend(lec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        m3f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = d6f.a(j, zzfsVar, this);
            zy2 zy2Var = zy2.a;
            if (a == zy2Var) {
                return zy2Var;
            }
        }
        return lec.a;
    }
}
