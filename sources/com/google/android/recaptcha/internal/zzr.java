package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
final class zzr extends spb implements ew4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzr(this.zzb, this.zzc, qz2Var);
    }

    @Override // ew4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (qz2) obj2)).invokeSuspend(fjc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007d, code lost:
    
        if (r10 != r3) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c9, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0024, code lost:
    
        if (r10 != r3) goto L15;
     */
    @Override // yg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ng3 ng3Var;
        String str;
        int i = this.zza;
        m03 m03Var = m03.a;
        try {
            try {
                if (i == 0) {
                    q8f.b(obj);
                    ng3Var = this.zzb.zzc;
                    if (ng3Var == null) {
                        ng3Var = null;
                    }
                    this.zza = 1;
                    obj = ng3Var.await(this);
                } else {
                    if (i != 1) {
                        q8f.b(obj);
                        String str2 = ((j84) obj).a;
                        if (str2 == null) {
                            irb.b("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new zm9((zzxx) zzf.zzk());
                    }
                    q8f.b(obj);
                }
                i84 i84Var = new i84();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                i84Var.a = str;
                i84Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                ne4 ne4Var = new ne4(zzl, ne4.s, xo.g, z55.c);
                qtb b = rtb.b();
                b.c = new vb4[]{eud.a};
                b.a = new hle(i84Var);
                b.d = (char) 34002;
                Task e = ne4Var.e(0, b.a());
                e.getClass();
                ng3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new zm9(new xm9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new zm9(new xm9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
        }
    }
}
