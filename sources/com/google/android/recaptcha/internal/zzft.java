package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzft extends lob implements fv4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, gz2 gz2Var) {
        super(1, gz2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // yg0
    public final gz2 create(gz2 gz2Var) {
        return new zzft(this.zzb, this.zzc, gz2Var);
    }

    @Override // fv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((gz2) obj)).invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        f7f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = v9f.a(j, zzfsVar, this);
            c03 c03Var = c03.a;
            if (a == c03Var) {
                return c03Var;
            }
        }
        return whc.a;
    }
}
