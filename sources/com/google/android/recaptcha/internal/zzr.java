package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
final class zzr extends fqb implements jw4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, qz2 qz2Var) {
        super(2, qz2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzr(this.zzb, this.zzc, qz2Var);
    }

    @Override // jw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (qz2) obj2)).invokeSuspend(qjc.a);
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
        ng3 ng3Var;
        String str;
        int i = this.zza;
        m03 m03Var = m03.a;
        try {
            try {
                if (i == 0) {
                    e9f.b(obj);
                    ng3Var = this.zzb.zzc;
                    if (ng3Var == null) {
                        ng3Var = null;
                    }
                    this.zza = 1;
                    obj = ng3Var.await(this);
                } else {
                    if (i != 1) {
                        e9f.b(obj);
                        String str2 = ((m84) obj).a;
                        if (str2 == null) {
                            vrb.b("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new fn9((zzxx) zzf.zzk());
                    }
                    e9f.b(obj);
                }
                l84 l84Var = new l84();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                l84Var.a = str;
                l84Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                qe4 qe4Var = new qe4(zzl, qe4.s, xo.g, e65.c);
                dub b = eub.b();
                b.c = new yb4[]{sud.a};
                b.a = new vle(l84Var);
                b.d = (char) 34002;
                Task e = qe4Var.e(0, b.a());
                e.getClass();
                ng3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new fn9(new dn9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new fn9(new dn9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
        }
    }
}
