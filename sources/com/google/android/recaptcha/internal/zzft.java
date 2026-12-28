package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzft extends dob implements ww4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, uy2 uy2Var) {
        super(1, uy2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // oh0
    public final uy2 create(uy2 uy2Var) {
        return new zzft(this.zzb, this.zzc, uy2Var);
    }

    @Override // ww4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((uy2) obj)).invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        gwh.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = i0i.a(j, zzfsVar, this);
            qz2 qz2Var = qz2.a;
            if (a == qz2Var) {
                return qz2Var;
            }
        }
        return j4f.a;
    }
}
