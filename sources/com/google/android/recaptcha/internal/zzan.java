package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzan extends gyb implements l05 {
    int zza;
    final /* synthetic */ zzar zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzan(zzar zzarVar, String str, v03 v03Var) {
        super(2, v03Var);
        this.zzb = zzarVar;
        this.zzc = str;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        zzan zzanVar = new zzan(this.zzb, this.zzc, v03Var);
        zzanVar.zzd = obj;
        return zzanVar;
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzan) create((zzgr) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if (r5 != r2) goto L10;
     */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgr zzgrVar;
        int i = this.zza;
        r13 r13Var = r13.a;
        if (i == 0) {
            wjf.b(obj);
            zzgrVar = (zzgr) this.zzd;
            zzar zzarVar = this.zzb;
            String str = this.zzc;
            this.zzd = zzgrVar;
            this.zza = 1;
            obj = zzarVar.zze(str, this);
        } else {
            if (i != 1) {
                wjf.b(obj);
                return obj;
            }
            zzgrVar = (zzgr) this.zzd;
            wjf.b(obj);
        }
        this.zzd = null;
        this.zza = 2;
        Object zza = ((zzhg) obj).zza(zzgrVar.zza(), this);
        return zza != r13Var ? zza : r13Var;
    }
}
