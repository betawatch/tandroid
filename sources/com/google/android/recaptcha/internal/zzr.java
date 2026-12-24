package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
final class zzr extends lsb implements ow4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, nz2 nz2Var) {
        super(2, nz2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // yg0
    public final nz2 create(Object obj, nz2 nz2Var) {
        return new zzr(this.zzb, this.zzc, nz2Var);
    }

    @Override // ow4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (nz2) obj2)).invokeSuspend(emc.a);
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
        kg3 kg3Var;
        String str;
        int i = this.zza;
        j03 j03Var = j03.a;
        try {
            try {
                if (i == 0) {
                    jcf.b(obj);
                    kg3Var = this.zzb.zzc;
                    if (kg3Var == null) {
                        kg3Var = null;
                    }
                    this.zza = 1;
                    obj = kg3Var.await(this);
                } else {
                    if (i != 1) {
                        jcf.b(obj);
                        String str2 = ((j84) obj).a;
                        if (str2 == null) {
                            cub.b("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new bp9((zzxx) zzf.zzk());
                    }
                    jcf.b(obj);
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
                ne4 ne4Var = new ne4(zzl, ne4.s, xo.g, m65.c);
                kwb b = lwb.b();
                b.c = new vb4[]{vxd.a};
                b.a = new yfe(i84Var);
                b.d = (char) 34002;
                Task e = ne4Var.e(0, b.a());
                e.getClass();
                kg3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new bp9(new ap9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new bp9(new ap9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
        }
    }
}
