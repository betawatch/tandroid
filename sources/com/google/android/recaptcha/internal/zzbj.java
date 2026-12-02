package com.google.android.recaptcha.internal;

import java.util.Timer;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
final class zzbj extends blb implements gu4 {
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

    @Override // gu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbj) create((zzhk) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        boolean z;
        m3f.b(obj);
        zzhk zzhkVar = (zzhk) this.zzb;
        zzbo zzboVar = this.zza;
        z = zzboVar.zzg;
        if (!z) {
            new Timer().schedule(new zzbi(zzboVar, zzhkVar), 28800000L, 28800000L);
            zzboVar.zzg = true;
        }
        return lec.a;
    }
}
