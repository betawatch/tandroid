package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
final class zzfs extends ulb implements av4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzgbVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzfs(this.zzb, wy2Var);
    }

    @Override // av4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        kr2 kr2Var;
        int i = this.zza;
        k4f.b(obj);
        if (i == 0) {
            kr2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((lr2) kr2Var).h(this);
            sz2 sz2Var = sz2.a;
            if (h == sz2Var) {
                return sz2Var;
            }
        }
        return gfc.a;
    }
}
