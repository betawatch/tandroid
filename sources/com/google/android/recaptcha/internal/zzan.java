package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
final class zzan extends dqb implements hw4 {
    int zza;
    final /* synthetic */ zzar zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzan(zzar zzarVar, String str, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzarVar;
        this.zzc = str;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzan zzanVar = new zzan(this.zzb, this.zzc, qz2Var);
        zzanVar.zzd = obj;
        return zzanVar;
    }

    @Override // hw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzan) create((zzgr) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0029, code lost:
    
        if (r5 != r2) goto L10;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgr zzgrVar;
        int i = this.zza;
        m03 m03Var = m03.a;
        if (i == 0) {
            c9f.b(obj);
            zzgrVar = (zzgr) this.zzd;
            zzar zzarVar = this.zzb;
            String str = this.zzc;
            this.zzd = zzgrVar;
            this.zza = 1;
            obj = zzarVar.zze(str, this);
        } else {
            if (i != 1) {
                c9f.b(obj);
                return obj;
            }
            zzgrVar = (zzgr) this.zzd;
            c9f.b(obj);
        }
        this.zzd = null;
        this.zza = 2;
        Object zza = ((zzhg) obj).zza(zzgrVar.zza(), this);
        return zza != m03Var ? zza : m03Var;
    }
}
