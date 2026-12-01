package com.google.android.recaptcha.internal;

import java.util.Timer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class zzbj extends alb implements hu4 {
    final /* synthetic */ zzbo zza;
    private /* synthetic */ Object zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbj(zzbo zzboVar, dy2 dy2Var) {
        super(2, dy2Var);
        this.zza = zzboVar;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        zzbj zzbjVar = new zzbj(this.zza, dy2Var);
        zzbjVar.zzb = obj;
        return zzbjVar;
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbj) create((zzhk) obj, (dy2) obj2)).invokeSuspend(jec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        l3f.b(obj);
        zzhk zzhkVar = (zzhk) this.zzb;
        zzbo zzboVar = this.zza;
        z = zzboVar.zzg;
        if (!z) {
            new Timer().schedule(new zzbi(zzboVar, zzhkVar), 28800000L, 28800000L);
            zzboVar.zzg = true;
        }
        return jec.a;
    }
}
