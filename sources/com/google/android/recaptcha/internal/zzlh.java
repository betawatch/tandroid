package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzlh extends b0c implements k15 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlh(zzly zzlyVar, zzxn zzxnVar, p13 p13Var) {
        super(2, p13Var);
        this.zzc = zzlyVar;
        this.zzd = zzxnVar;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        zzlh zzlhVar = new zzlh(this.zzc, this.zzd, p13Var);
        zzlhVar.zze = obj;
        return zzlhVar;
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlh) create((zzhk) obj, (p13) obj2)).invokeSuspend(rde.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r7 != r3) goto L17;
     */
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        zzcr zzD;
        int i = this.zzb;
        l23 l23Var = l23.a;
        try {
        } catch (zzcg e) {
            ((gu2) this.zzc.zzz()).P(e);
        }
        if (i == 0) {
            q5h.b(obj);
            zzhkVar = (zzhk) this.zze;
            zzib zzp = zzly.zzp(this.zzc);
            zzxn zzxnVar = this.zzd;
            this.zze = zzhkVar;
            this.zza = zzhkVar;
            this.zzb = 1;
            obj = zzp.zzc(zzxnVar, this);
            if (obj != l23Var) {
                zzhkVar2 = zzhkVar;
            }
            return l23Var;
        }
        if (i != 1) {
            zzhkVar = (zzhk) this.zze;
            q5h.b(obj);
            zzly zzlyVar = this.zzc;
            zzD = zzlyVar.zzD();
            i2g.b(zzD.zzb(), new zzlg(zzlyVar, zzhkVar, (String) obj, null));
            return rde.a;
        }
        zzhk zzhkVar3 = (zzhk) this.zza;
        zzhk zzhkVar4 = (zzhk) this.zze;
        q5h.b(obj);
        zzhkVar2 = zzhkVar3;
        zzhkVar = zzhkVar4;
        this.zze = zzhkVar;
        this.zza = null;
        this.zzb = 2;
        obj = ((zzhg) obj).zza(zzhkVar2, this);
    }
}
