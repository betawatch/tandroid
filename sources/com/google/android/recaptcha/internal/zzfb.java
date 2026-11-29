package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzfb extends yib implements kt4 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ zzxn zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfb(zzfp zzfpVar, zzxn zzxnVar, long j, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzb = zzfpVar;
        this.zzc = zzxnVar;
        this.zzd = j;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        zzfb zzfbVar = new zzfb(this.zzb, this.zzc, this.zzd, fy2Var);
        zzfbVar.zze = obj;
        return zzfbVar;
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfb) create((zzhk) obj, (fy2) obj2)).invokeSuspend(icc.a);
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
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        yaa children;
        zzhk zzhkVar;
        int i = this.zza;
        bz2 bz2Var = bz2.a;
        try {
            if (i == 0) {
                w0f.b(obj);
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
                        w0f.b(obj);
                        return icc.a;
                    }
                    zzcg zzcgVar = (zzcg) this.zze;
                    w0f.b(obj);
                    throw zzcgVar;
                }
                zzhkVar = (zzhk) this.zze;
                w0f.b(obj);
            }
            this.zze = null;
            this.zza = 2;
        } catch (zzcg e) {
            zzfp zzfpVar2 = this.zzb;
            ax5 ax5Var = (ax5) zzfp.zzf(zzfpVar2).zzd().c().get(jh5.c);
            if (ax5Var != null && (children = ax5Var.getChildren()) != null) {
                Iterator it = children.iterator();
                while (it.hasNext()) {
                    ((ax5) it.next()).cancel(null);
                }
            }
            List a = dba.a(qte.b(zzfp.zzf(zzfpVar2).zzd().c()).getChildren());
            this.zze = e;
            this.zza = 3;
            if (uvd.b(a, this) != bz2Var) {
                throw e;
            }
        }
    }
}
