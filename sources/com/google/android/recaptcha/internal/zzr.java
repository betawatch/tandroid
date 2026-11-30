package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzr extends oib implements ft4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, ix2 ix2Var) {
        super(2, ix2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        return new zzr(this.zzb, this.zzc, ix2Var);
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (ix2) obj2)).invokeSuspend(xbc.a);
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
    @Override // qf0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ae3 ae3Var;
        String str;
        int i = this.zza;
        ey2 ey2Var = ey2.a;
        try {
            try {
                if (i == 0) {
                    k0f.b(obj);
                    ae3Var = this.zzb.zzc;
                    if (ae3Var == null) {
                        ae3Var = null;
                    }
                    this.zza = 1;
                    obj = ae3Var.await(this);
                } else {
                    if (i != 1) {
                        k0f.b(obj);
                        String str2 = ((w54) obj).a;
                        if (str2 == null) {
                            wtb.i("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new rg9((zzxx) zzf.zzk());
                    }
                    k0f.b(obj);
                }
                v54 v54Var = new v54();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                v54Var.a = str;
                v54Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                mb4 mb4Var = new mb4(zzl, mb4.s, vn.g, d15.c);
                lmb b = mmb.b();
                b.c = new j94[]{dmd.a};
                b.a = new ltd(v54Var);
                b.d = (char) 34002;
                Task e = mb4Var.e(0, b.a());
                e.getClass();
                ae3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new rg9(new qg9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new rg9(new qg9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
        }
    }
}
