package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzlx extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlx(zzly zzlyVar, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzlyVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzlx zzlxVar = new zzlx(this.zzb, v13Var);
        zzlxVar.zzc = obj;
        return zzlxVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlx) create((zzgr) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        blf.b(obj);
        if (i == 0) {
            zzlw zzlwVar = new zzlw(this.zzb, (zzgr) this.zzc, null);
            this.zza = 1;
            Object b = q2f.b(zzlwVar, this);
            r23 r23Var = r23.a;
            if (b == r23Var) {
                return r23Var;
            }
        }
        return etc.a;
    }
}
