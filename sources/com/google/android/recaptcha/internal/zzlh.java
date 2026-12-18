package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzlh extends gyb implements l05 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlh(zzly zzlyVar, zzxn zzxnVar, v03 v03Var) {
        super(2, v03Var);
        this.zzc = zzlyVar;
        this.zzd = zzxnVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        zzlh zzlhVar = new zzlh(this.zzc, this.zzd, v03Var);
        zzlhVar.zze = obj;
        return zzlhVar;
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlh) create((zzhk) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r7 != r3) goto L17;
     */
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        zzcr zzD;
        int i = this.zzb;
        r13 r13Var = r13.a;
        try {
        } catch (zzcg e) {
            ((lt2) this.zzc.zzz()).P(e);
        }
        if (i == 0) {
            wjf.b(obj);
            zzhkVar = (zzhk) this.zze;
            zzib zzp = zzly.zzp(this.zzc);
            zzxn zzxnVar = this.zzd;
            this.zze = zzhkVar;
            this.zza = zzhkVar;
            this.zzb = 1;
            obj = zzp.zzc(zzxnVar, this);
            if (obj != r13Var) {
                zzhkVar2 = zzhkVar;
            }
            return r13Var;
        }
        if (i != 1) {
            zzhkVar = (zzhk) this.zze;
            wjf.b(obj);
            zzly zzlyVar = this.zzc;
            zzD = zzlyVar.zzD();
            lge.b(zzD.zzb(), new zzlg(zzlyVar, zzhkVar, (String) obj, null));
            return fsc.a;
        }
        zzhk zzhkVar3 = (zzhk) this.zza;
        zzhk zzhkVar4 = (zzhk) this.zze;
        wjf.b(obj);
        zzhkVar2 = zzhkVar3;
        zzhkVar = zzhkVar4;
        this.zze = zzhkVar;
        this.zza = null;
        this.zzb = 2;
        obj = ((zzhg) obj).zza(zzhkVar2, this);
    }
}
