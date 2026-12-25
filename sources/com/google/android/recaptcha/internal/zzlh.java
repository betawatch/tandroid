package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzlh extends bzb implements o15 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlh(zzly zzlyVar, zzxn zzxnVar, v13 v13Var) {
        super(2, v13Var);
        this.zzc = zzlyVar;
        this.zzd = zzxnVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        zzlh zzlhVar = new zzlh(this.zzc, this.zzd, v13Var);
        zzlhVar.zze = obj;
        return zzlhVar;
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlh) create((zzhk) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r7 != r3) goto L17;
     */
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        zzcr zzD;
        int i = this.zzb;
        r23 r23Var = r23.a;
        try {
        } catch (zzcg e) {
            ((mu2) this.zzc.zzz()).P(e);
        }
        if (i == 0) {
            blf.b(obj);
            zzhkVar = (zzhk) this.zze;
            zzib zzp = zzly.zzp(this.zzc);
            zzxn zzxnVar = this.zzd;
            this.zze = zzhkVar;
            this.zza = zzhkVar;
            this.zzb = 1;
            obj = zzp.zzc(zzxnVar, this);
            if (obj != r23Var) {
                zzhkVar2 = zzhkVar;
            }
            return r23Var;
        }
        if (i != 1) {
            zzhkVar = (zzhk) this.zze;
            blf.b(obj);
            zzly zzlyVar = this.zzc;
            zzD = zzlyVar.zzD();
            the.b(zzD.zzb(), new zzlg(zzlyVar, zzhkVar, (String) obj, null));
            return etc.a;
        }
        zzhk zzhkVar3 = (zzhk) this.zza;
        zzhk zzhkVar4 = (zzhk) this.zze;
        blf.b(obj);
        zzhkVar2 = zzhkVar3;
        zzhkVar = zzhkVar4;
        this.zze = zzhkVar;
        this.zza = null;
        this.zzb = 2;
        obj = ((zzhg) obj).zza(zzhkVar2, this);
    }
}
