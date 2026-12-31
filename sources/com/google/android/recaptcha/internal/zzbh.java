package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzbh extends ajb implements vu4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzbo zzc;
    final /* synthetic */ zzhk zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzbh(zzbo zzboVar, zzhk zzhkVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzc = zzboVar;
        this.zzd = zzhkVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new zzbh(this.zzc, this.zzd, hx2Var);
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbh) create((cy2) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0037, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r4).zza(r0, r3) != r2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003c, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if (r4 != r2) goto L9;
     */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        int i = this.zzb;
        dy2 dy2Var = dy2.a;
        if (i == 0) {
            x7i.b(obj);
            zzbo zzboVar = this.zzc;
            zzboVar.zzc = zzbp.zza;
            zzhkVar = this.zzd;
            this.zza = zzhkVar;
            this.zzb = 1;
            obj = zzboVar.zze(this);
        } else {
            if (i != 1) {
                x7i.b(obj);
                return fgf.a;
            }
            zzhkVar = (zzhk) this.zza;
            x7i.b(obj);
        }
        this.zza = null;
        this.zzb = 2;
    }
}
