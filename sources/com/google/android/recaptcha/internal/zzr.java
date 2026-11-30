package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzr extends vjb implements kt4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, kx2 kx2Var) {
        super(2, kx2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        return new zzr(this.zzb, this.zzc, kx2Var);
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (kx2) obj2)).invokeSuspend(edc.a);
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
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        de3 de3Var;
        String str;
        int i = this.zza;
        gy2 gy2Var = gy2.a;
        try {
            try {
                if (i == 0) {
                    e2f.b(obj);
                    de3Var = this.zzb.zzc;
                    if (de3Var == null) {
                        de3Var = null;
                    }
                    this.zza = 1;
                    obj = de3Var.await(this);
                } else {
                    if (i != 1) {
                        e2f.b(obj);
                        String str2 = ((y54) obj).a;
                        if (str2 == null) {
                            llb.g("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new yh9((zzxx) zzf.zzk());
                    }
                    e2f.b(obj);
                }
                x54 x54Var = new x54();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                x54Var.a = str;
                x54Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                sb4 sb4Var = new sb4(zzl, sb4.s, wn.g, x15.c);
                tnb b = unb.b();
                b.c = new l94[]{cod.a};
                b.a = new eb9(x54Var, (byte) 29);
                b.d = (char) 34002;
                Task e = sb4Var.e(0, b.a());
                e.getClass();
                de3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new yh9(new xh9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new yh9(new xh9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
