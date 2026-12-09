package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzr extends lob implements tv4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, gz2 gz2Var) {
        super(2, gz2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        return new zzr(this.zzb, this.zzc, gz2Var);
    }

    @Override // tv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x007e, code lost:
    
        if (r10 != r3) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00ca, code lost:
    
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
        bg3 bg3Var;
        String str;
        int i = this.zza;
        c03 c03Var = c03.a;
        try {
            try {
                if (i == 0) {
                    f7f.b(obj);
                    bg3Var = this.zzb.zzc;
                    if (bg3Var == null) {
                        bg3Var = null;
                    }
                    this.zza = 1;
                    obj = bg3Var.await(this);
                } else {
                    if (i != 1) {
                        f7f.b(obj);
                        String str2 = ((w74) obj).a;
                        if (str2 == null) {
                            bqb.d("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new dm9((zzxx) zzf.zzk());
                    }
                    f7f.b(obj);
                }
                v74 v74Var = new v74();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                v74Var.a = str;
                v74Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                ae4 ae4Var = new ae4(zzl, ae4.s, wo.g, j55.c);
                isb b = jsb.b();
                b.c = new ib4[]{tsd.a};
                b.a = new ehd(v74Var, (byte) 6);
                b.d = (char) 34002;
                Task e = ae4Var.e(0, b.a());
                e.getClass();
                bg3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new dm9(new cm9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new dm9(new cm9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
