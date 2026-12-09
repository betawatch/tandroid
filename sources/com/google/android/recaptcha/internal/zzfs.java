package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzfs extends lob implements tv4 {
    int zza;
    final /* synthetic */ zzgb zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfs(zzgb zzgbVar, gz2 gz2Var) {
        super(2, gz2Var);
        this.zzb = zzgbVar;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        return new zzfs(this.zzb, gz2Var);
    }

    @Override // tv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfs) create((b03) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        ur2 ur2Var;
        int i = this.zza;
        f7f.b(obj);
        if (i == 0) {
            ur2Var = this.zzb.zzb;
            this.zza = 1;
            Object h = ((vr2) ur2Var).h(this);
            c03 c03Var = c03.a;
            if (h == c03Var) {
                return c03Var;
            }
        }
        return whc.a;
    }
}
