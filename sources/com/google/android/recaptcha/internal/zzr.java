package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
final class zzr extends alb implements hu4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, dy2 dy2Var) {
        super(2, dy2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new zzr(this.zzb, this.zzc, dy2Var);
    }

    @Override // hu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (dy2) obj2)).invokeSuspend(jec.a);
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
    @Override // ag0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ye3 ye3Var;
        String str;
        int i = this.zza;
        zy2 zy2Var = zy2.a;
        try {
            try {
                if (i == 0) {
                    l3f.b(obj);
                    ye3Var = this.zzb.zzc;
                    if (ye3Var == null) {
                        ye3Var = null;
                    }
                    this.zza = 1;
                    obj = ye3Var.await(this);
                } else {
                    if (i != 1) {
                        l3f.b(obj);
                        String str2 = ((u64) obj).a;
                        if (str2 == null) {
                            qmb.g("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new cj9((zzxx) zzf.zzk());
                    }
                    l3f.b(obj);
                }
                t64 t64Var = new t64();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                t64Var.a = str;
                t64Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                oc4 oc4Var = new oc4(zzl, oc4.s, vn.g, w25.c);
                zob b = apb.b();
                b.c = new ha4[]{gpd.a};
                b.a = new jge(t64Var);
                b.d = (char) 34002;
                Task e = oc4Var.e(0, b.a());
                e.getClass();
                ye3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new cj9(new bj9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new cj9(new bj9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
        }
    }
}
