package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzlh extends oib implements ft4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlh(zzly zzlyVar, zzxn zzxnVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.zzc = zzlyVar;
        this.zzd = zzxnVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        zzlh zzlhVar = new zzlh(this.zzc, this.zzd, ix2Var);
        zzlhVar.zze = obj;
        return zzlhVar;
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlh) create((zzhk) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r7 != r3) goto L17;
     */
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        zzcr zzD;
        int i = this.zzb;
        ey2 ey2Var = ey2.a;
        try {
        } catch (zzcg e) {
            ((eq2) this.zzc.zzz()).P(e);
        }
        if (i == 0) {
            k0f.b(obj);
            zzhkVar = (zzhk) this.zze;
            zzib zzp = zzly.zzp(this.zzc);
            zzxn zzxnVar = this.zzd;
            this.zze = zzhkVar;
            this.zza = zzhkVar;
            this.zzb = 1;
            obj = zzp.zzc(zzxnVar, this);
            if (obj != ey2Var) {
                zzhkVar2 = zzhkVar;
            }
            return ey2Var;
        }
        if (i != 1) {
            zzhkVar = (zzhk) this.zze;
            k0f.b(obj);
            zzly zzlyVar = this.zzc;
            zzD = zzlyVar.zzD();
            cxd.b(zzD.zzb(), new zzlg(zzlyVar, zzhkVar, (String) obj, null));
            return xbc.a;
        }
        zzhk zzhkVar3 = (zzhk) this.zza;
        zzhk zzhkVar4 = (zzhk) this.zze;
        k0f.b(obj);
        zzhkVar2 = zzhkVar3;
        zzhkVar = zzhkVar4;
        this.zze = zzhkVar;
        this.zza = null;
        this.zzb = 2;
        obj = ((zzhg) obj).zza(zzhkVar2, this);
    }
}
