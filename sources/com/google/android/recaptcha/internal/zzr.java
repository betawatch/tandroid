package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
final class zzr extends b0c implements k15 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, p13 p13Var) {
        super(2, p13Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // hi0
    public final p13 create(Object obj, p13 p13Var) {
        return new zzr(this.zzb, this.zzc, p13Var);
    }

    @Override // k15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (p13) obj2)).invokeSuspend(rde.a);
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
    @Override // hi0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        xj3 xj3Var;
        String str;
        int i = this.zza;
        l23 l23Var = l23.a;
        try {
            try {
                if (i == 0) {
                    q5h.b(obj);
                    xj3Var = this.zzb.zzc;
                    if (xj3Var == null) {
                        xj3Var = null;
                    }
                    this.zza = 1;
                    obj = xj3Var.await(this);
                } else {
                    if (i != 1) {
                        q5h.b(obj);
                        String str2 = ((ic4) obj).a;
                        if (str2 == null) {
                            dld.b("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new pv9((zzxx) zzf.zzk());
                    }
                    q5h.b(obj);
                }
                hc4 hc4Var = new hc4();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                hc4Var.a = str;
                hc4Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                aj4 aj4Var = new aj4(zzl, aj4.s, wp.g, ub5.c);
                knd b = lnd.b();
                b.c = new ig4[]{mtf.a};
                b.a = new g9a(hc4Var, (byte) 25);
                b.d = (char) 34002;
                Task e = aj4Var.e(0, b.a());
                e.getClass();
                xj3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new pv9(new ov9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new pv9(new ov9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
