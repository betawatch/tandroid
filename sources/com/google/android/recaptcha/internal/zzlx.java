package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
final class zzlx extends spb implements ew4 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlx(zzly zzlyVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzlyVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzlx zzlxVar = new zzlx(this.zzb, qz2Var);
        zzlxVar.zzc = obj;
        return zzlxVar;
    }

    @Override // ew4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlx) create((zzgr) obj, (qz2) obj2)).invokeSuspend(fjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q8f.b(obj);
        if (i == 0) {
            zzlw zzlwVar = new zzlw(this.zzb, (zzgr) this.zzc, null);
            this.zza = 1;
            Object b = lpe.b(zzlwVar, this);
            m03 m03Var = m03.a;
            if (b == m03Var) {
                return m03Var;
            }
        }
        return fjc.a;
    }
}
