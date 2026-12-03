package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzlx extends ulb implements bv4 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlx(zzly zzlyVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = zzlyVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        zzlx zzlxVar = new zzlx(this.zzb, xy2Var);
        zzlxVar.zzc = obj;
        return zzlxVar;
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlx) create((zzgr) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        j4f.b(obj);
        if (i == 0) {
            zzlw zzlwVar = new zzlw(this.zzb, (zzgr) this.zzc, null);
            this.zza = 1;
            Object b = hle.b(zzlwVar, this);
            tz2 tz2Var = tz2.a;
            if (b == tz2Var) {
                return tz2Var;
            }
        }
        return gfc.a;
    }
}
