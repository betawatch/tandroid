package com.google.android.recaptcha.internal;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzab extends pnb implements ov4 {
    final /* synthetic */ zzxp zza;
    final /* synthetic */ zzad zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzab(zzxp zzxpVar, zzad zzadVar, bz2 bz2Var) {
        super(2, bz2Var);
        this.zza = zzxpVar;
        this.zzb = zzadVar;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        return new zzab(this.zza, this.zzb, bz2Var);
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzab) create((zzhk) obj, (bz2) obj2)).invokeSuspend(chc.a);
    }

    @Override // tg0
    public final Object invokeSuspend(Object obj) {
        i6f.b(obj);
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
        return chc.a;
    }
}
