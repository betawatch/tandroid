package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzm extends ulb implements bv4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ zzg zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzxn zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzm(zzgr zzgrVar, zzg zzgVar, long j, zzxn zzxnVar, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzc = zzgrVar;
        this.zzd = zzgVar;
        this.zze = j;
        this.zzf = zzxnVar;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzm(this.zzc, this.zzd, this.zze, this.zzf, xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzm) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhf) r11).zza(r0.zza(), r10) != r3) goto L16;
     */
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object rj9Var;
        zzgr zzgrVar;
        int i = this.zzb;
        tz2 tz2Var = tz2.a;
        try {
        } catch (zzcg e) {
            rj9Var = new rj9(e);
        }
        if (i == 0) {
            j4f.b(obj);
            zzgrVar = this.zzc;
            zzg zzgVar = this.zzd;
            long j = this.zze;
            zzxn zzxnVar = this.zzf;
            this.zza = zzgrVar;
            this.zzb = 1;
            zzhf zzhfVar = new zzhf(zzgVar.zzk(), new zzd(zzgVar, j, zzxnVar, null), null);
            if (zzhfVar != tz2Var) {
                obj = zzhfVar;
            }
            return tz2Var;
        }
        if (i != 1) {
            j4f.b(obj);
            rj9Var = gfc.a;
            return new sj9(rj9Var);
        }
        zzgrVar = (zzgr) this.zza;
        j4f.b(obj);
        this.zza = null;
        this.zzb = 2;
    }
}
