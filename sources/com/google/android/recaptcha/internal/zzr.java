package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
final class zzr extends pnb implements ov4 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzr(zzu zzuVar, String str, bz2 bz2Var) {
        super(2, bz2Var);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // tg0
    public final bz2 create(Object obj, bz2 bz2Var) {
        return new zzr(this.zzb, this.zzc, bz2Var);
    }

    @Override // ov4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (bz2) obj2)).invokeSuspend(chc.a);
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
    @Override // tg0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        xf3 xf3Var;
        String str;
        int i = this.zza;
        xz2 xz2Var = xz2.a;
        try {
            try {
                if (i == 0) {
                    i6f.b(obj);
                    xf3Var = this.zzb.zzc;
                    if (xf3Var == null) {
                        xf3Var = null;
                    }
                    this.zza = 1;
                    obj = xf3Var.await(this);
                } else {
                    if (i != 1) {
                        i6f.b(obj);
                        String str2 = ((s74) obj).a;
                        if (str2 == null) {
                            fpb.c("Required value was null.");
                            return null;
                        }
                        String str3 = this.zzc;
                        zzxw zzf = zzxx.zzf();
                        zzf.zze(str3);
                        zzxi zzf2 = zzxj.zzf();
                        zzf2.zze(str2);
                        zzf.zzf((zzxj) zzf2.zzk());
                        return new jl9((zzxx) zzf.zzk());
                    }
                    i6f.b(obj);
                }
                r74 r74Var = new r74();
                zzu zzuVar = this.zzb;
                str = zzuVar.zzb;
                if (str == null) {
                    str = null;
                }
                r74Var.a = str;
                r74Var.b = this.zzc;
                Application zzl = zzu.zzl(zzuVar);
                zzl.getClass();
                wd4 wd4Var = new wd4(zzl, wd4.s, po.g, f45.c);
                nrb b = orb.b();
                b.c = new eb4[]{bsd.a};
                b.a = new crd(r74Var);
                b.d = (char) 34002;
                Task e = wd4Var.e(0, b.a());
                e.getClass();
                xf3 zza = zzdf.zza(e);
                this.zza = 2;
                obj = zza.await(this);
            } catch (Exception unused) {
                return new jl9(new il9(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null)));
            }
        } catch (Exception unused2) {
            return new jl9(new il9(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null)));
        }
    }
}
