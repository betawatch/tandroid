package com.google.android.recaptcha.internal;

import java.util.Timer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzbj extends ajb implements vu4 {
    final /* synthetic */ zzbo zza;
    private /* synthetic */ Object zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbj(zzbo zzboVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.zza = zzboVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        zzbj zzbjVar = new zzbj(this.zza, hx2Var);
        zzbjVar.zzb = obj;
        return zzbjVar;
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbj) create((zzhk) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    @Override // ih0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        x7i.b(obj);
        zzhk zzhkVar = (zzhk) this.zzb;
        zzbo zzboVar = this.zza;
        z = zzboVar.zzg;
        if (!z) {
            new Timer().schedule(new zzbi(zzboVar, zzhkVar), 28800000L, 28800000L);
            zzboVar.zzg = true;
        }
        return fgf.a;
    }
}
