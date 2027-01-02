package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzfb extends sdb implements bt4 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ zzxn zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfb(zzfp zzfpVar, zzxn zzxnVar, long j, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzb = zzfpVar;
        this.zzc = zzxnVar;
        this.zzd = j;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        zzfb zzfbVar = new zzfb(this.zzb, this.zzc, this.zzd, iw2Var);
        zzfbVar.zze = obj;
        return zzfbVar;
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfb) create((zzhk) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004f, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhf) r9).zza(r0, r8) != r4) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00ac, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0043, code lost:
    
        if (r9 != r4) goto L15;
     */
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        i7a children;
        zzhk zzhkVar;
        int i = this.zza;
        dx2 dx2Var = dx2.a;
        try {
            if (i == 0) {
                d8i.b(obj);
                zzhkVar = (zzhk) this.zze;
                zzfp zzfpVar = this.zzb;
                zzxn zzxnVar = this.zzc;
                zzfp.zzv(zzxnVar.zzP());
                zzq zzb = zzfp.zzb(zzfpVar);
                long j = this.zzd;
                this.zze = zzhkVar;
                this.zza = 1;
                obj = zzb.zzc(j, zzxnVar, this);
            } else {
                if (i != 1) {
                    if (i == 2) {
                        d8i.b(obj);
                        return egf.a;
                    }
                    zzcg zzcgVar = (zzcg) this.zze;
                    d8i.b(obj);
                    throw zzcgVar;
                }
                zzhkVar = (zzhk) this.zze;
                d8i.b(obj);
            }
            this.zze = null;
            this.zza = 2;
        } catch (zzcg e) {
            zzfp zzfpVar2 = this.zzb;
            vw5 vw5Var = (vw5) zzfp.zzf(zzfpVar2).zzd().c().get(qh7.c);
            if (vw5Var != null && (children = vw5Var.getChildren()) != null) {
                Iterator it = children.iterator();
                while (it.hasNext()) {
                    ((vw5) it.next()).cancel(null);
                }
            }
            List a = q7a.a(r1i.b(zzfp.zzf(zzfpVar2).zzd().c()).getChildren());
            this.zze = e;
            this.zza = 3;
            if (b2h.b(a, this) != dx2Var) {
                throw e;
            }
        }
    }
}
