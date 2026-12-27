package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzlx extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlx(zzly zzlyVar, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzlyVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        zzlx zzlxVar = new zzlx(this.zzb, o13Var);
        zzlxVar.zzc = obj;
        return zzlxVar;
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlx) create((zzgr) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c4h.b(obj);
        if (i == 0) {
            zzlw zzlwVar = new zzlw(this.zzb, (zzgr) this.zzc, null);
            this.zza = 1;
            Object b = amg.b(zzlwVar, this);
            k23 k23Var = k23.a;
            if (b == k23Var) {
                return k23Var;
            }
        }
        return fce.a;
    }
}
