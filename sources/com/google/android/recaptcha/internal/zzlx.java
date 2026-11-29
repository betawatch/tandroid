package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzlx extends yib implements kt4 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlx(zzly zzlyVar, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzb = zzlyVar;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        zzlx zzlxVar = new zzlx(this.zzb, fy2Var);
        zzlxVar.zzc = obj;
        return zzlxVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlx) create((zzgr) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        w0f.b(obj);
        if (i == 0) {
            zzlw zzlwVar = new zzlw(this.zzb, (zzgr) this.zzc, null);
            this.zza = 1;
            Object b = nhe.b(zzlwVar, this);
            bz2 bz2Var = bz2.a;
            if (b == bz2Var) {
                return bz2Var;
            }
        }
        return icc.a;
    }
}
