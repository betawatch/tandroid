package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzr extends sdb implements bt4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, iw2 iw2Var) {
        super(2, iw2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        return new zzr(this.zzb, this.zzc, iw2Var);
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (iw2) obj2)).invokeSuspend(egf.a);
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
    @Override // hh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ie3 ie3Var;
        String str;
        int i = this.zza;
        dx2 dx2Var = dx2.a;
        try {
            try {
                if (i == 0) {
                    d8i.b(obj);
                    ie3Var = this.zzb.zzc;
                    if (ie3Var == null) {
                        ie3Var = null;
                    }
                    this.zza = 1;
                    obj = ie3Var.await(this);
                } else {
                    if (i != 1) {
                        d8i.b(obj);
                        String str2 = ((b54) obj).a;
                        if (str2 == null) {
                            fce.b("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new ue9((zzxx) zzf.zzk());
                    }
                    d8i.b(obj);
                }
                a54 a54Var = new a54();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                a54Var.a = str;
                a54Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                mb4 mb4Var = new mb4(zzl, mb4.s, lp.g, c35.c);
                bre b = cre.b();
                b.c = new a94[]{gxg.a};
                b.a = new pqf(a54Var, (byte) 11);
                b.d = (char) 34002;
                Task e = mb4Var.e(0, b.a());
                e.getClass();
                ie3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new ue9(new te9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new ue9(new te9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
