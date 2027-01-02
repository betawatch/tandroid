package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
final class zzs extends sdb implements bt4 {
    final /* synthetic */ zzu zza;
    final /* synthetic */ zzxn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzu zzuVar, zzxn zzxnVar, iw2 iw2Var) {
        super(2, iw2Var);
        this.zza = zzuVar;
        this.zzb = zzxnVar;
    }

    @Override // hh0
    public final iw2 create(Object obj, iw2 iw2Var) {
        return new zzs(this.zza, this.zzb, iw2Var);
    }

    @Override // bt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((zzhk) obj, (iw2) obj2)).invokeSuspend(egf.a);
    }

    @Override // hh0
    public final Object invokeSuspend(Object obj) {
        zzcz zzczVar;
        d8i.b(obj);
        zzu zzuVar = this.zza;
        zzczVar = zzuVar.zza;
        if (!zzczVar.zzb(zzu.zzl(zzuVar))) {
            return new ue9(new te9(new zzcg(zzce.zzb, zzcd.zzar, null, null, 12, null)));
        }
        zzxn zzxnVar = this.zzb;
        if (!zzxnVar.zzR() || zzxnVar.zzg().zzf().zzn()) {
            return new ue9(new te9(new zzcg(zzce.zzb, zzcd.zzaD, null, null, 12, null)));
        }
        zzuVar.zzb = zzxnVar.zzg().zzf().zzm();
        zq5 zq5Var = new zq5();
        Application zzl = zzu.zzl(zzuVar);
        zzl.getClass();
        mb4 mb4Var = new mb4(zzl, mb4.s, lp.g, c35.c);
        bre b = cre.b();
        b.c = new a94[]{gxg.b};
        b.a = new abb(zq5Var, (byte) 19);
        b.d = (char) 34001;
        Task e = mb4Var.e(0, b.a());
        e.getClass();
        zzuVar.zzc = zzdf.zza(e);
        return new ue9(egf.a);
    }
}
