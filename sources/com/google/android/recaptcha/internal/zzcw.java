package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzcw extends uyb implements j15 {
    int zza;
    final /* synthetic */ v05 zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcw(int i, long j, long j2, double d, v05 v05Var, o13 o13Var) {
        super(2, o13Var);
        this.zzb = v05Var;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new zzcw(20, 100L, 1000L, 2.0d, this.zzb, o13Var);
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcw) create((j23) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        c4h.b(obj);
        if (i != 0) {
            return obj;
        }
        v05 v05Var = this.zzb;
        zzcx zzcxVar = zzcx.zza;
        this.zza = 1;
        Object zza = zzcxVar.zza(20, 100L, 1000L, 2.0d, v05Var, this);
        k23 k23Var = k23.a;
        return zza == k23Var ? k23Var : zza;
    }
}
