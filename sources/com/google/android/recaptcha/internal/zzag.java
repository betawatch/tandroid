package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
final class zzag extends blb implements gu4 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzag(zzaj zzajVar, String str, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, dy2Var);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // gu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        m3f.b(obj);
        if (i != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object b = jke.b(zzafVar, this);
        zy2 zy2Var = zy2.a;
        return b == zy2Var ? zy2Var : b;
    }
}
