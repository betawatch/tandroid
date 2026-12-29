package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzag extends lqb implements lx4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, wy2Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        wzh.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = pih.b(zzafVar, this);
        sz2 sz2Var = sz2.a;
        return b == sz2Var ? sz2Var : b;
    }
}
