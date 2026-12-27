package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzr extends uyb implements j15 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, o13 o13Var) {
        super(2, o13Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new zzr(this.zzb, this.zzc, o13Var);
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (o13) obj2)).invokeSuspend(fce.a);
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
        wj3 wj3Var;
        String str;
        int i = this.zza;
        k23 k23Var = k23.a;
        try {
            try {
                if (i == 0) {
                    c4h.b(obj);
                    wj3Var = this.zzb.zzc;
                    if (wj3Var == null) {
                        wj3Var = null;
                    }
                    this.zza = 1;
                    obj = wj3Var.await(this);
                } else {
                    if (i != 1) {
                        c4h.b(obj);
                        String str2 = ((hc4) obj).a;
                        if (str2 == null) {
                            ujd.b("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new qu9((zzxx) zzf.zzk());
                    }
                    c4h.b(obj);
                }
                gc4 gc4Var = new gc4();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                gc4Var.a = str;
                gc4Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                zi4 zi4Var = new zi4(zzl, zi4.s, wp.g, tb5.c);
                bmd b = cmd.b();
                b.c = new hg4[]{juf.a};
                b.a = new h8a(gc4Var, (byte) 25);
                b.d = (char) 34002;
                Task e = zi4Var.e(0, b.a());
                e.getClass();
                wj3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new qu9(new pu9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new qu9(new pu9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
