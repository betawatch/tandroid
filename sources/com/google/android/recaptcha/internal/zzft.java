package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzft extends hnb implements vu4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, wy2 wy2Var) {
        super(1, wy2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // og0
    public final wy2 create(wy2 wy2Var) {
        return new zzft(this.zzb, this.zzc, wy2Var);
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((wy2) obj)).invokeSuspend(vgc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e6f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = t8f.a(j, zzfsVar, this);
            sz2 sz2Var = sz2.a;
            if (a == sz2Var) {
                return sz2Var;
            }
        }
        return vgc.a;
    }
}
