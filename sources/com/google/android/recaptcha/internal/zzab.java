package com.google.android.recaptcha.internal;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzab extends ulb implements bv4 {
    final /* synthetic */ zzxp zza;
    final /* synthetic */ zzad zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzab(zzxp zzxpVar, zzad zzadVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.zza = zzxpVar;
        this.zzb = zzadVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzab(this.zza, this.zzb, xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzab) create((zzhk) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        zzxp zzxpVar = this.zza;
        int length = zzxpVar.zzl().length();
        zzad zzadVar = this.zzb;
        if (length == 0) {
            zzadVar.zzj(false);
            throw new zzcg(zzce.zzb, zzcd.zzab, null, null, 12, null);
        }
        zzci zzb = zzad.zzb(zzadVar);
        Map singletonMap = Collections.singletonMap("_GRECAPTCHA_KC", zzxpVar.zzl());
        singletonMap.getClass();
        zzb.zzb(singletonMap);
        return gfc.a;
    }
}
