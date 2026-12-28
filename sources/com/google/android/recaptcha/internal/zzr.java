package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzr extends dob implements kx4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, uy2 uy2Var) {
        super(2, uy2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzr(this.zzb, this.zzc, uy2Var);
    }

    @Override // kx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (uy2) obj2)).invokeSuspend(j4f.a);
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
    @Override // oh0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ch3 ch3Var;
        String str;
        int i = this.zza;
        qz2 qz2Var = qz2.a;
        try {
            try {
                if (i == 0) {
                    gwh.b(obj);
                    ch3Var = this.zzb.zzc;
                    if (ch3Var == null) {
                        ch3Var = null;
                    }
                    this.zza = 1;
                    obj = ch3Var.await(this);
                } else {
                    if (i != 1) {
                        gwh.b(obj);
                        String str2 = ((t84) obj).a;
                        if (str2 == null) {
                            vce.b("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new jm9((zzxx) zzf.zzk());
                    }
                    gwh.b(obj);
                }
                s84 s84Var = new s84();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                s84Var.a = str;
                s84Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                hf4 hf4Var = new hf4(zzl, hf4.s, jp.g, s75.c);
                xee b = yee.b();
                b.c = new sc4[]{fmg.a};
                b.a = new vrf(s84Var, (byte) 10);
                b.d = (char) 34002;
                Task e = hf4Var.e(0, b.a());
                e.getClass();
                ch3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new jm9(new im9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new jm9(new im9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
