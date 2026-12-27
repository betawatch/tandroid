package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzhu extends b0c implements k15 {
    final /* synthetic */ zzib zza;
    final /* synthetic */ String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzhu(zzib zzibVar, String str, p13 p13Var) {
        super(2, p13Var);
        this.zza = zzibVar;
        this.zzb = str;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        return new zzhu(this.zza, this.zzb, p13Var);
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhu) create((zzgr) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        q5h.b(obj);
        return zzib.zzb(this.zza).zzb(this.zzb);
    }
}
