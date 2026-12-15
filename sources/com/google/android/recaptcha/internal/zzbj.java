package com.google.android.recaptcha.internal;

import java.util.Timer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
final class zzbj extends zpb implements gw4 {
    final /* synthetic */ zzbo zza;
    private /* synthetic */ Object zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbj(zzbo zzboVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zza = zzboVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzbj zzbjVar = new zzbj(this.zza, qz2Var);
        zzbjVar.zzb = obj;
        return zzbjVar;
    }

    @Override // gw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbj) create((zzhk) obj, (qz2) obj2)).invokeSuspend(mjc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        a9f.b(obj);
        zzhk zzhkVar = (zzhk) this.zzb;
        zzbo zzboVar = this.zza;
        z = zzboVar.zzg;
        if (!z) {
            new Timer().schedule(new zzbi(zzboVar, zzhkVar), 28800000L, 28800000L);
            zzboVar.zzg = true;
        }
        return mjc.a;
    }
}
