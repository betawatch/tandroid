package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzfn extends sdb implements bt4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ zzfp zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfn(zzgr zzgrVar, zzfp zzfpVar, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzc = zzgrVar;
        this.zzd = zzfpVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        return new zzfn(this.zzc, this.zzd, iw2Var);
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfn) create((cx2) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003c, code lost:
    
        if (r5 != r3) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0041, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r5 != r3) goto L9;
     */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgr zzgrVar;
        int i = this.zzb;
        dx2 dx2Var = dx2.a;
        if (i == 0) {
            d8i.b(obj);
            zzgrVar = this.zzc;
            zzfp zzfpVar = this.zzd;
            this.zza = zzgrVar;
            this.zzb = 1;
            obj = new zzhg(new zzez(zzfpVar, null));
        } else {
            if (i != 1) {
                d8i.b(obj);
                return (zzxn) obj;
            }
            zzgrVar = (zzgr) this.zza;
            d8i.b(obj);
        }
        this.zza = null;
        this.zzb = 2;
        obj = ((zzhg) obj).zza(zzgrVar.zza(), this);
    }
}
