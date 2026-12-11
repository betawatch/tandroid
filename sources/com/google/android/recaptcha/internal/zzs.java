package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
final class zzs extends hob implements rv4 {
    final /* synthetic */ zzu zza;
    final /* synthetic */ zzxn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzu zzuVar, zzxn zzxnVar, dz2 dz2Var) {
        super(2, dz2Var);
        this.zza = zzuVar;
        this.zzb = zzxnVar;
    }

    @Override // yg0
    public final dz2 create(Object obj, dz2 dz2Var) {
        return new zzs(this.zza, this.zzb, dz2Var);
    }

    @Override // rv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((zzhk) obj, (dz2) obj2)).invokeSuspend(mhc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        zzcz zzczVar;
        w6f.b(obj);
        zzu zzuVar = this.zza;
        zzczVar = zzuVar.zza;
        if (!zzczVar.zzb(zzu.zzl(zzuVar))) {
            return new vl9(new ul9(new zzcg(zzce.zzb, zzcd.zzar, null, null, 12, null)));
        }
        zzxn zzxnVar = this.zzb;
        if (!zzxnVar.zzR() || zzxnVar.zzg().zzf().zzn()) {
            return new vl9(new ul9(new zzcg(zzce.zzb, zzcd.zzaD, null, null, 12, null)));
        }
        zzuVar.zzb = zzxnVar.zzg().zzf().zzm();
        bv5 bv5Var = new bv5();
        Application zzl = zzu.zzl(zzuVar);
        zzl.getClass();
        zd4 zd4Var = new zd4(zzl, zd4.s, wo.g, j55.c);
        esb b = fsb.b();
        b.c = new hb4[]{nsd.b};
        b.a = new ykd(bv5Var, (byte) 6);
        b.d = (char) 34001;
        Task e = zd4Var.e(0, b.a());
        e.getClass();
        zzuVar.zzc = zzdf.zza(e);
        return new vl9(mhc.a);
    }
}
