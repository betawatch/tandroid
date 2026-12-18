package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzr extends gyb implements l05 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, v03 v03Var) {
        super(2, v03Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        return new zzr(this.zzb, this.zzc, v03Var);
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (v03) obj2)).invokeSuspend(fsc.a);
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
    @Override // jh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        bj3 bj3Var;
        String str;
        int i = this.zza;
        r13 r13Var = r13.a;
        try {
            try {
                if (i == 0) {
                    wjf.b(obj);
                    bj3Var = this.zzb.zzc;
                    if (bj3Var == null) {
                        bj3Var = null;
                    }
                    this.zza = 1;
                    obj = bj3Var.await(this);
                } else {
                    if (i != 1) {
                        wjf.b(obj);
                        String str2 = ((jb4) obj).a;
                        if (str2 == null) {
                            wzb.b("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new du9((zzxx) zzf.zzk());
                    }
                    wjf.b(obj);
                }
                ib4 ib4Var = new ib4();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                ib4Var.a = str;
                ib4Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                di4 di4Var = new di4(zzl, di4.s, yo.g, sa5.c);
                e2c b = f2c.b();
                b.c = new lf4[]{z4e.a};
                b.a = new grd(ib4Var, (byte) 8);
                b.d = (char) 34002;
                Task e = di4Var.e(0, b.a());
                e.getClass();
                bj3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new du9(new cu9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new du9(new cu9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
