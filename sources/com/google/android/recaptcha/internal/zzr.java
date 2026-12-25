package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzr extends bzb implements o15 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, v13 v13Var) {
        super(2, v13Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new zzr(this.zzb, this.zzc, v13Var);
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (v13) obj2)).invokeSuspend(etc.a);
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
    @Override // ki0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ek3 ek3Var;
        String str;
        int i = this.zza;
        r23 r23Var = r23.a;
        try {
            try {
                if (i == 0) {
                    blf.b(obj);
                    ek3Var = this.zzb.zzc;
                    if (ek3Var == null) {
                        ek3Var = null;
                    }
                    this.zza = 1;
                    obj = ek3Var.await(this);
                } else {
                    if (i != 1) {
                        blf.b(obj);
                        String str2 = ((nc4) obj).a;
                        if (str2 == null) {
                            qac.g("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new uu9((zzxx) zzf.zzk());
                    }
                    blf.b(obj);
                }
                mc4 mc4Var = new mc4();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                mc4Var.a = str;
                mc4Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                fj4 fj4Var = new fj4(zzl, fj4.s, yp.g, xb5.c);
                z2c b = a3c.b();
                b.c = new ng4[]{w8e.a};
                b.a = new mkd(mc4Var, (byte) 9);
                b.d = (char) 34002;
                Task e = fj4Var.e(0, b.a());
                e.getClass();
                ek3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new uu9(new tu9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new uu9(new tu9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
