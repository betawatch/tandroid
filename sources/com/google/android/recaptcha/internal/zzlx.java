package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzlx extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlx(zzly zzlyVar, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzlyVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzlx zzlxVar = new zzlx(this.zzb, p13Var);
        zzlxVar.zzc = obj;
        return zzlxVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlx) create((zzgr) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        q5h.b(obj);
        if (i == 0) {
            zzlw zzlwVar = new zzlw(this.zzb, (zzgr) this.zzc, null);
            this.zza = 1;
            Object b = fng.b(zzlwVar, this);
            l23 l23Var = l23.a;
            if (b == l23Var) {
                return l23Var;
            }
        }
        return rde.a;
    }
}
