package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzbf extends hnb implements jv4 {
    int zza;
    final /* synthetic */ zzbo zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbf(zzbo zzboVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzboVar;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzbf(this.zzb, wy2Var);
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbf) create((zzgr) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        e6f.b(obj);
        if (i == 0) {
            zzbe zzbeVar = new zzbe(this.zzb, null);
            this.zza = 1;
            Object b = wme.b(zzbeVar, this);
            sz2 sz2Var = sz2.a;
            if (b == sz2Var) {
                return sz2Var;
            }
        }
        return vgc.a;
    }
}
