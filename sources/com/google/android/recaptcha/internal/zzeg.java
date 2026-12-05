package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzeg extends hnb implements jv4 {
    final /* synthetic */ zzeq zza;
    final /* synthetic */ String zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzeg(zzeq zzeqVar, String str, wy2 wy2Var) {
        super(2, wy2Var);
        this.zza = zzeqVar;
        this.zzb = str;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzeg(this.zza, this.zzb, wy2Var);
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeg) create((zzgr) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        e6f.b(obj);
        zzeq zzeqVar = this.zza;
        if (yv5.a(zzeqVar.zzc(), this.zzb)) {
            return zzeqVar;
        }
        throw new zzcg(zzce.zzd, zzcd.zzam, null, null, 12, null);
    }
}
