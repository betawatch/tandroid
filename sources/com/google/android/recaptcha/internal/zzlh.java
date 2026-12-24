package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
final class zzlh extends lsb implements ow4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlh(zzly zzlyVar, zzxn zzxnVar, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzc = zzlyVar;
        this.zzd = zzxnVar;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        zzlh zzlhVar = new zzlh(this.zzc, this.zzd, nz2Var);
        zzlhVar.zze = obj;
        return zzlhVar;
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlh) create((zzhk) obj, (nz2) obj2)).invokeSuspend(emc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r7 != r3) goto L17;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        zzcr zzD;
        int i = this.zzb;
        j03 j03Var = j03.a;
        try {
        } catch (zzcg e) {
            ((es2) this.zzc.zzz()).P(e);
        }
        if (i == 0) {
            jcf.b(obj);
            zzhkVar = (zzhk) this.zze;
            zzib zzp = zzly.zzp(this.zzc);
            zzxn zzxnVar = this.zzd;
            this.zze = zzhkVar;
            this.zza = zzhkVar;
            this.zzb = 1;
            obj = zzp.zzc(zzxnVar, this);
            if (obj != j03Var) {
                zzhkVar2 = zzhkVar;
            }
            return j03Var;
        }
        if (i != 1) {
            zzhkVar = (zzhk) this.zze;
            jcf.b(obj);
            zzly zzlyVar = this.zzc;
            zzD = zzlyVar.zzD();
            y8e.b(zzD.zzb(), new zzlg(zzlyVar, zzhkVar, (String) obj, null));
            return emc.a;
        }
        zzhk zzhkVar3 = (zzhk) this.zza;
        zzhk zzhkVar4 = (zzhk) this.zze;
        jcf.b(obj);
        zzhkVar2 = zzhkVar3;
        zzhkVar = zzhkVar4;
        this.zze = zzhkVar;
        this.zza = null;
        this.zzb = 2;
        obj = ((zzhg) obj).zza(zzhkVar2, this);
    }
}
