package com.google.android.recaptcha.internal;

import java.util.Timer;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzbj extends ulb implements bv4 {
    final /* synthetic */ zzbo zza;
    private /* synthetic */ Object zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbj(zzbo zzboVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.zza = zzboVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        zzbj zzbjVar = new zzbj(this.zza, xy2Var);
        zzbjVar.zzb = obj;
        return zzbjVar;
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbj) create((zzhk) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        j4f.b(obj);
        zzhk zzhkVar = (zzhk) this.zzb;
        zzbo zzboVar = this.zza;
        z = zzboVar.zzg;
        if (!z) {
            new Timer().schedule(new zzbi(zzboVar, zzhkVar), 28800000L, 28800000L);
            zzboVar.zzg = true;
        }
        return gfc.a;
    }
}
