package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzlh extends ajb implements vu4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlh(zzly zzlyVar, zzxn zzxnVar, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzc = zzlyVar;
        this.zzd = zzxnVar;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        zzlh zzlhVar = new zzlh(this.zzc, this.zzd, hx2Var);
        zzlhVar.zze = obj;
        return zzlhVar;
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlh) create((zzhk) obj, (hx2) obj2)).invokeSuspend(fgf.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r7 != r3) goto L17;
     */
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        zzcr zzD;
        int i = this.zzb;
        dy2 dy2Var = dy2.a;
        try {
        } catch (zzcg e) {
            ((cq2) this.zzc.zzz()).P(e);
        }
        if (i == 0) {
            x7i.b(obj);
            zzhkVar = (zzhk) this.zze;
            zzib zzp = zzly.zzp(this.zzc);
            zzxn zzxnVar = this.zzd;
            this.zze = zzhkVar;
            this.zza = zzhkVar;
            this.zzb = 1;
            obj = zzp.zzc(zzxnVar, this);
            if (obj != dy2Var) {
                zzhkVar2 = zzhkVar;
            }
            return dy2Var;
        }
        if (i != 1) {
            zzhkVar = (zzhk) this.zze;
            x7i.b(obj);
            zzly zzlyVar = this.zzc;
            zzD = zzlyVar.zzD();
            w4h.b(zzD.zzb(), new zzlg(zzlyVar, zzhkVar, (String) obj, null));
            return fgf.a;
        }
        zzhk zzhkVar3 = (zzhk) this.zza;
        zzhk zzhkVar4 = (zzhk) this.zze;
        x7i.b(obj);
        zzhkVar2 = zzhkVar3;
        zzhkVar = zzhkVar4;
        this.zze = zzhkVar;
        this.zza = null;
        this.zzb = 2;
        obj = ((zzhg) obj).zza(zzhkVar2, this);
    }
}
