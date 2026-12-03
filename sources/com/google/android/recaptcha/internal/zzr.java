package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
final class zzr extends ulb implements bv4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, xy2 xy2Var) {
        super(2, xy2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzr(this.zzb, this.zzc, xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (xy2) obj2)).invokeSuspend(gfc.a);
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
        sf3 sf3Var;
        String str;
        int i = this.zza;
        tz2 tz2Var = tz2.a;
        try {
            try {
                if (i == 0) {
                    j4f.b(obj);
                    sf3Var = this.zzb.zzc;
                    if (sf3Var == null) {
                        sf3Var = null;
                    }
                    this.zza = 1;
                    obj = sf3Var.await(this);
                } else {
                    if (i != 1) {
                        j4f.b(obj);
                        String str2 = ((p74) obj).a;
                        if (str2 == null) {
                            knb.g("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new sj9((zzxx) zzf.zzk());
                    }
                    j4f.b(obj);
                }
                o74 o74Var = new o74();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                o74Var.a = str;
                o74Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                jd4 jd4Var = new jd4(zzl, jd4.s, ko.g, r35.c);
                tpb b = upb.b();
                b.c = new bb4[]{gqd.a};
                b.a = new gxd(o74Var);
                b.d = (char) 34002;
                Task e = jd4Var.e(0, b.a());
                e.getClass();
                sf3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new sj9(new rj9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new sj9(new rj9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
        }
    }
}
