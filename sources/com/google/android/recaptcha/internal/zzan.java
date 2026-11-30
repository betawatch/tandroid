package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzan extends oib implements ft4 {
    int zza;
    final /* synthetic */ zzar zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzan(zzar zzarVar, String str, ix2 ix2Var) {
        super(2, ix2Var);
        this.zzb = zzarVar;
        this.zzc = str;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        zzan zzanVar = new zzan(this.zzb, this.zzc, ix2Var);
        zzanVar.zzd = obj;
        return zzanVar;
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzan) create((zzgr) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if (r5 != r2) goto L10;
     */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgr zzgrVar;
        int i = this.zza;
        ey2 ey2Var = ey2.a;
        if (i == 0) {
            k0f.b(obj);
            zzgrVar = (zzgr) this.zzd;
            zzar zzarVar = this.zzb;
            String str = this.zzc;
            this.zzd = zzgrVar;
            this.zza = 1;
            obj = zzarVar.zze(str, this);
        } else {
            if (i != 1) {
                k0f.b(obj);
                return obj;
            }
            zzgrVar = (zzgr) this.zzd;
            k0f.b(obj);
        }
        this.zzd = null;
        this.zza = 2;
        Object zza = ((zzhg) obj).zza(zzgrVar.zza(), this);
        return zza != ey2Var ? zza : ey2Var;
    }
}
