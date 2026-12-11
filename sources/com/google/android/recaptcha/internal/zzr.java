package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzr extends hob implements rv4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, dz2 dz2Var) {
        super(2, dz2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new zzr(this.zzb, this.zzc, dz2Var);
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0080, code lost:
    
        if (r10 != r3) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00cc, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0025, code lost:
    
        if (r10 != r3) goto L15;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ag3 ag3Var;
        String str;
        int i = this.zza;
        zz2 zz2Var = zz2.a;
        try {
            try {
                if (i == 0) {
                    w6f.b(obj);
                    ag3Var = this.zzb.zzc;
                    if (ag3Var == null) {
                        ag3Var = null;
                    }
                    this.zza = 1;
                    obj = ag3Var.await(this);
                } else {
                    if (i != 1) {
                        w6f.b(obj);
                        String str2 = ((v74) obj).a;
                        if (str2 == null) {
                            xpb.d("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new vl9((zzxx) zzf.zzk());
                    }
                    w6f.b(obj);
                }
                u74 u74Var = new u74();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                u74Var.a = str;
                u74Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                zd4 zd4Var = new zd4(zzl, zd4.s, wo.g, j55.c);
                esb b = fsb.b();
                b.c = new hb4[]{nsd.a};
                b.a = new r6d(u74Var, (byte) 9);
                b.d = (char) 34002;
                Task e = zd4Var.e(0, b.a());
                e.getClass();
                ag3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new vl9(new ul9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new vl9(new ul9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
