package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzfs extends dob implements kx4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzgbVar;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzfs(this.zzb, uy2Var);
    }

    @Override // kx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((pz2) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        qr2 qr2Var;
        int i = this.zza;
        gwh.b(obj);
        if (i == 0) {
            qr2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((rr2) qr2Var).h(this);
            qz2 qz2Var = qz2.a;
            if (h == qz2Var) {
                return qz2Var;
            }
        }
        return j4f.a;
    }
}
