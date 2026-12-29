package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzfb extends lqb implements lx4 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ zzxn zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfb(zzfp zzfpVar, zzxn zzxnVar, long j, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzfpVar;
        this.zzc = zzxnVar;
        this.zzd = j;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        zzfb zzfbVar = new zzfb(this.zzb, this.zzc, this.zzd, wy2Var);
        zzfbVar.zze = obj;
        return zzfbVar;
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfb) create((zzhk) obj, (wy2) obj2)).invokeSuspend(a8f.a);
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
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        cia children;
        zzhk zzhkVar;
        int i = this.zza;
        sz2 sz2Var = sz2.a;
        try {
            if (i == 0) {
                wzh.b(obj);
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
                        wzh.b(obj);
                        return a8f.a;
                    }
                    zzcg zzcgVar = (zzcg) this.zze;
                    wzh.b(obj);
                    throw zzcgVar;
                }
                zzhkVar = (zzhk) this.zze;
                wzh.b(obj);
            }
            this.zze = null;
            this.zza = 2;
        } catch (zzcg e) {
            zzfp zzfpVar2 = this.zzb;
            i26 i26Var = (i26) zzfp.zzf(zzfpVar2).zzd().c().get(lo7.b);
            if (i26Var != null && (children = i26Var.getChildren()) != null) {
                Iterator it = children.iterator();
                while (it.hasNext()) {
                    ((i26) it.next()).cancel(null);
                }
            }
            List a = kia.a(mth.b(zzfp.zzf(zzfpVar2).zzd().c()).getChildren());
            this.zze = e;
            this.zza = 3;
            if (qug.b(a, this) != sz2Var) {
                throw e;
            }
        }
    }
}
