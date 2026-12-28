package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzes extends dob implements kx4 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ zzye zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzes(zzfp zzfpVar, zzye zzyeVar, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzfpVar;
        this.zzc = zzyeVar;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzes(this.zzb, this.zzc, uy2Var);
    }

    @Override // kx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzes) create((zzgr) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        gwh.b(obj);
        if (i != 0) {
            return obj;
        }
        zzer zzerVar = new zzer(this.zzb, this.zzc, null);
        this.zza = 1;
        Object b = bfh.b(zzerVar, this);
        qz2 qz2Var = qz2.a;
        return b == qz2Var ? qz2Var : b;
    }
}
