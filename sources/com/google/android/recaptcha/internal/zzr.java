package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzr extends yib implements kt4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, fy2 fy2Var) {
        super(2, fy2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        return new zzr(this.zzb, this.zzc, fy2Var);
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (fy2) obj2)).invokeSuspend(icc.a);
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
    @Override // qg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        bf3 bf3Var;
        String str;
        int i = this.zza;
        bz2 bz2Var = bz2.a;
        try {
            try {
                if (i == 0) {
                    w0f.b(obj);
                    bf3Var = this.zzb.zzc;
                    if (bf3Var == null) {
                        bf3Var = null;
                    }
                    this.zza = 1;
                    obj = bf3Var.await(this);
                } else {
                    if (i != 1) {
                        w0f.b(obj);
                        String str2 = ((r64) obj).a;
                        if (str2 == null) {
                            okb.g("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new bh9((zzxx) zzf.zzk());
                    }
                    w0f.b(obj);
                }
                q64 q64Var = new q64();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                q64Var.a = str;
                q64Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                tb4 tb4Var = new tb4(zzl, tb4.s, xo.g, y15.c);
                xmb b = ymb.b();
                b.c = new da4[]{qmd.a};
                b.a = new ha9(q64Var, (byte) 29);
                b.d = (char) 34002;
                Task e = tb4Var.e(0, b.a());
                e.getClass();
                bf3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new bh9(new ah9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new bh9(new ah9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
