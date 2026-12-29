package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzft extends lqb implements xw4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, wy2 wy2Var) {
        super(1, wy2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // oh0
    public final wy2 create(wy2 wy2Var) {
        return new zzft(this.zzb, this.zzc, wy2Var);
    }

    @Override // xw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((wy2) obj)).invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wzh.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = z3i.a(j, zzfsVar, this);
            sz2 sz2Var = sz2.a;
            if (a == sz2Var) {
                return sz2Var;
            }
        }
        return a8f.a;
    }
}
