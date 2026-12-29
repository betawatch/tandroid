package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzax extends lqb implements lx4 {
    int zza;
    final /* synthetic */ zzba zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzax(zzba zzbaVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzbaVar;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzax zzaxVar = new zzax(this.zzb, wy2Var);
        zzaxVar.zzc = obj;
        return zzaxVar;
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzax) create((zzhk) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wzh.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaw zzawVar = new zzaw((zzhk) this.zzc, this.zzb, null);
        this.zza = 1;
        Object b = pih.b(zzawVar, this);
        sz2 sz2Var = sz2.a;
        return b == sz2Var ? sz2Var : b;
    }
}
