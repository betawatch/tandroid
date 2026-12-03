package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
final class zzao extends tlb implements zu4 {
    int zza;
    final /* synthetic */ zzar zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzao(zzar zzarVar, String str, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzarVar;
        this.zzc = str;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzao zzaoVar = new zzao(this.zzb, this.zzc, wy2Var);
        zzaoVar.zzd = obj;
        return zzaoVar;
    }

    @Override // zu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzao) create((zzhk) obj, (wy2) obj2)).invokeSuspend(ffc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (r8 != r2) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0047, code lost:
    
        if (r8 != r2) goto L17;
     */
    @Override // ng0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        sz2 sz2Var = sz2.a;
        try {
        } catch (Exception e) {
            zzar zzarVar = this.zzb;
            this.zza = 2;
            obj = zzarVar.zzg(e, this);
        }
        if (i == 0) {
            j4f.b(obj);
            zzhk zzhkVar = (zzhk) this.zzd;
            zzar zzarVar2 = this.zzb;
            int zza = zzarVar2.zza();
            zzan zzanVar = new zzan(zzarVar2, this.zzc, null);
            this.zza = 1;
            obj = new zzhf(37, zzanVar, new Integer(zza)).zza(zzhkVar, this);
        } else {
            if (i != 1) {
                j4f.b(obj);
                return (zzat) obj;
            }
            j4f.b(obj);
        }
        return (zzat) obj;
    }
}
