package com.google.android.recaptcha.internal;

import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class zzfb extends fqb implements jw4 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ zzxn zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfb(zzfp zzfpVar, zzxn zzxnVar, long j, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzfpVar;
        this.zzc = zzxnVar;
        this.zzd = j;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        zzfb zzfbVar = new zzfb(this.zzb, this.zzc, this.zzd, qz2Var);
        zzfbVar.zze = obj;
        return zzfbVar;
    }

    @Override // jw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfb) create((zzhk) obj, (qz2) obj2)).invokeSuspend(qjc.a);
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
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        iha children;
        zzhk zzhkVar;
        int i = this.zza;
        m03 m03Var = m03.a;
        try {
            if (i == 0) {
                e9f.b(obj);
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
                        e9f.b(obj);
                        return qjc.a;
                    }
                    zzcg zzcgVar = (zzcg) this.zze;
                    e9f.b(obj);
                    throw zzcgVar;
                }
                zzhkVar = (zzhk) this.zze;
                e9f.b(obj);
            }
            this.zze = null;
            this.zza = 2;
        } catch (zzcg e) {
            zzfp zzfpVar2 = this.zzb;
            u16 u16Var = (u16) zzfp.zzf(zzfpVar2).zzd().c().get(cm5.c);
            if (u16Var != null && (children = u16Var.getChildren()) != null) {
                Iterator it = children.iterator();
                while (it.hasNext()) {
                    ((u16) it.next()).cancel(null);
                }
            }
            List a = nha.a(w1f.b(zzfp.zzf(zzfpVar2).zzd().c()).getChildren());
            this.zze = e;
            this.zza = 3;
            if (q3e.b(a, this) != m03Var) {
                throw e;
            }
        }
    }
}
