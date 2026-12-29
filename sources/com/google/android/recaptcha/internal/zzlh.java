package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzlh extends lqb implements lx4 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzlh(zzly zzlyVar, zzxn zzxnVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzc = zzlyVar;
        this.zzd = zzxnVar;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzlh zzlhVar = new zzlh(this.zzc, this.zzd, wy2Var);
        zzlhVar.zze = obj;
        return zzlhVar;
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlh) create((zzhk) obj, (wy2) obj2)).invokeSuspend(a8f.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r7 != r3) goto L17;
     */
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        zzcr zzD;
        int i = this.zzb;
        sz2 sz2Var = sz2.a;
        try {
        } catch (zzcg e) {
            ((sr2) this.zzc.zzz()).P(e);
        }
        if (i == 0) {
            wzh.b(obj);
            zzhkVar = (zzhk) this.zze;
            zzib zzp = zzly.zzp(this.zzc);
            zzxn zzxnVar = this.zzd;
            this.zze = zzhkVar;
            this.zza = zzhkVar;
            this.zzb = 1;
            obj = zzp.zzc(zzxnVar, this);
            if (obj != sz2Var) {
                zzhkVar2 = zzhkVar;
            }
            return sz2Var;
        }
        if (i != 1) {
            zzhkVar = (zzhk) this.zze;
            wzh.b(obj);
            zzly zzlyVar = this.zzc;
            zzD = zzlyVar.zzD();
            uwg.b(zzD.zzb(), new zzlg(zzlyVar, zzhkVar, (String) obj, null));
            return a8f.a;
        }
        zzhk zzhkVar3 = (zzhk) this.zza;
        zzhk zzhkVar4 = (zzhk) this.zze;
        wzh.b(obj);
        zzhkVar2 = zzhkVar3;
        zzhkVar = zzhkVar4;
        this.zze = zzhkVar;
        this.zza = null;
        this.zzb = 2;
        obj = ((zzhg) obj).zza(zzhkVar2, this);
    }
}
