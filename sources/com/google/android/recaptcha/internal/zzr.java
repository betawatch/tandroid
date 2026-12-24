package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
final class zzr extends i0c implements q15 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, x13 x13Var) {
        super(2, x13Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // ki0
    public final x13 create(Object obj, x13 x13Var) {
        return new zzr(this.zzb, this.zzc, x13Var);
    }

    @Override // q15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (x13) obj2)).invokeSuspend(nuc.a);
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
        gk3 gk3Var;
        String str;
        int i = this.zza;
        t23 t23Var = t23.a;
        try {
            try {
                if (i == 0) {
                    jmf.b(obj);
                    gk3Var = this.zzb.zzc;
                    if (gk3Var == null) {
                        gk3Var = null;
                    }
                    this.zza = 1;
                    obj = gk3Var.await(this);
                } else {
                    if (i != 1) {
                        jmf.b(obj);
                        String str2 = ((pc4) obj).a;
                        if (str2 == null) {
                            w5c.h("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new uv9((zzxx) zzf.zzk());
                    }
                    jmf.b(obj);
                }
                oc4 oc4Var = new oc4();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                oc4Var.a = str;
                oc4Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                hj4 hj4Var = new hj4(zzl, hj4.s, yp.g, ac5.c);
                f4c b = g4c.b();
                b.c = new pg4[]{o7e.a};
                b.a = new vld(oc4Var, (byte) 9);
                b.d = (char) 34002;
                Task e = hj4Var.e(0, b.a());
                e.getClass();
                gk3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new uv9(new tv9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new uv9(new tv9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
