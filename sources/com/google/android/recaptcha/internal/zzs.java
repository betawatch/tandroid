package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
final class zzs extends dqb implements hw4 {
    final /* synthetic */ zzu zza;
    final /* synthetic */ zzxn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzu zzuVar, zzxn zzxnVar, qz2 qz2Var) {
        super(2, qz2Var);
        this.zza = zzuVar;
        this.zzb = zzxnVar;
    }

    @Override // yg0
    public final qz2 create(Object obj, qz2 qz2Var) {
        return new zzs(this.zza, this.zzb, qz2Var);
    }

    @Override // hw4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((zzhk) obj, (qz2) obj2)).invokeSuspend(ojc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        zzcz zzczVar;
        c9f.b(obj);
        zzu zzuVar = this.zza;
        zzczVar = zzuVar.zza;
        if (!zzczVar.zzb(zzu.zzl(zzuVar))) {
            return new dn9(new bn9(new zzcg(zzce.zzb, zzcd.zzar, null, null, 12, null)));
        }
        zzxn zzxnVar = this.zzb;
        if (!zzxnVar.zzR() || zzxnVar.zzg().zzf().zzn()) {
            return new dn9(new bn9(new zzcg(zzce.zzb, zzcd.zzaD, null, null, 12, null)));
        }
        zzuVar.zzb = zzxnVar.zzg().zzf().zzm();
        zv5 zv5Var = new zv5();
        Application zzl = zzu.zzl(zzuVar);
        zzl.getClass();
        qe4 qe4Var = new qe4(zzl, qe4.s, xo.g, c65.c);
        aub b = bub.b();
        b.c = new yb4[]{qud.b};
        b.a = new cjd(zv5Var, (byte) 8);
        b.d = (char) 34001;
        Task e = qe4Var.e(0, b.a());
        e.getClass();
        zzuVar.zzc = zzdf.zza(e);
        return new dn9(ojc.a);
    }
}
