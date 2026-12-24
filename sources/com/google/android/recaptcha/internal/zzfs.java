package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
final class zzfs extends lsb implements ow4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzb = zzgbVar;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        return new zzfs(this.zzb, nz2Var);
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((i03) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        ds2 ds2Var;
        int i = this.zza;
        jcf.b(obj);
        if (i == 0) {
            ds2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((es2) ds2Var).h(this);
            j03 j03Var = j03.a;
            if (h == j03Var) {
                return j03Var;
            }
        }
        return emc.a;
    }
}
