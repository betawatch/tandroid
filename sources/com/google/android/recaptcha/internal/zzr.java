package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
final class zzr extends ajb implements vu4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, hx2 hx2Var) {
        super(2, hx2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // ih0
    public final hx2 create(Object obj, hx2 hx2Var) {
        return new zzr(this.zzb, this.zzc, hx2Var);
    }

    @Override // vu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (hx2) obj2)).invokeSuspend(fgf.a);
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
    @Override // ih0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        mf3 mf3Var;
        String str;
        int i = this.zza;
        dy2 dy2Var = dy2.a;
        try {
            try {
                if (i == 0) {
                    x7i.b(obj);
                    mf3Var = this.zzb.zzc;
                    if (mf3Var == null) {
                        mf3Var = null;
                    }
                    this.zza = 1;
                    obj = mf3Var.await(this);
                } else {
                    if (i != 1) {
                        x7i.b(obj);
                        String str2 = ((t64) obj).a;
                        if (str2 == null) {
                            une.b("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new pi9((zzxx) zzf.zzk());
                    }
                    x7i.b(obj);
                }
                s64 s64Var = new s64();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                s64Var.a = str;
                s64Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                fd4 fd4Var = new fd4(zzl, fd4.s, lp.g, y45.c);
                wqe b = xqe.b();
                b.c = new sa4[]{nxg.a};
                b.a = new w6b(s64Var, (byte) 18);
                b.d = (char) 34002;
                Task e = fd4Var.e(0, b.a());
                e.getClass();
                mf3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new pi9(new oi9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new pi9(new oi9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
        }
    }
}
