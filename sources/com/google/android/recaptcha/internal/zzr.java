package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
final class zzr extends lqb implements lx4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, wy2 wy2Var) {
        super(2, wy2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // oh0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzr(this.zzb, this.zzc, wy2Var);
    }

    @Override // lx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (wy2) obj2)).invokeSuspend(a8f.a);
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
        dh3 dh3Var;
        String str;
        int i = this.zza;
        sz2 sz2Var = sz2.a;
        try {
            try {
                if (i == 0) {
                    wzh.b(obj);
                    dh3Var = this.zzb.zzc;
                    if (dh3Var == null) {
                        dh3Var = null;
                    }
                    this.zza = 1;
                    obj = dh3Var.await(this);
                } else {
                    if (i != 1) {
                        wzh.b(obj);
                        String str2 = ((u84) obj).a;
                        if (str2 == null) {
                            rfe.b("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new co9((zzxx) zzf.zzk());
                    }
                    wzh.b(obj);
                }
                t84 t84Var = new t84();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                t84Var.a = str;
                t84Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                if4 if4Var = new if4(zzl, if4.s, jp.g, t75.c);
                the b = uhe.b();
                b.c = new tc4[]{ong.a};
                b.a = new ovf(t84Var, (byte) 10);
                b.d = (char) 34002;
                Task e = if4Var.e(0, b.a());
                e.getClass();
                dh3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new co9(new bo9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new co9(new bo9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
