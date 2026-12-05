package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzfs extends hnb implements jv4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzgbVar;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzfs(this.zzb, wy2Var);
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        lr2 lr2Var;
        int i = this.zza;
        e6f.b(obj);
        if (i == 0) {
            lr2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((mr2) lr2Var).h(this);
            sz2 sz2Var = sz2.a;
            if (h == sz2Var) {
                return sz2Var;
            }
        }
        return vgc.a;
    }
}
