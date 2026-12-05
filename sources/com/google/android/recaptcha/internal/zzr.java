package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzr extends hnb implements jv4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzr(this.zzb, this.zzc, wy2Var);
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (wy2) obj2)).invokeSuspend(vgc.a);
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
    @Override // og0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        rf3 rf3Var;
        String str;
        int i = this.zza;
        sz2 sz2Var = sz2.a;
        try {
            try {
                if (i == 0) {
                    e6f.b(obj);
                    rf3Var = this.zzb.zzc;
                    if (rf3Var == null) {
                        rf3Var = null;
                    }
                    this.zza = 1;
                    obj = rf3Var.await(this);
                } else {
                    if (i != 1) {
                        e6f.b(obj);
                        String str2 = ((o74) obj).a;
                        if (str2 == null) {
                            xob.c("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new yk9((zzxx) zzf.zzk());
                    }
                    e6f.b(obj);
                }
                n74 n74Var = new n74();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                n74Var.a = str;
                n74Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                sd4 sd4Var = new sd4(zzl, sd4.s, ko.g, z35.c);
                grb b = hrb.b();
                b.c = new ab4[]{wrd.a};
                b.a = new wyd(n74Var);
                b.d = (char) 34002;
                Task e = sd4Var.e(0, b.a());
                e.getClass();
                rf3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new yk9(new xk9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new yk9(new xk9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
        }
    }
}
