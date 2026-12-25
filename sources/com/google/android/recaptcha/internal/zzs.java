package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
final class zzs extends bzb implements o15 {
    final /* synthetic */ zzu zza;
    final /* synthetic */ zzxn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzu zzuVar, zzxn zzxnVar, v13 v13Var) {
        super(2, v13Var);
        this.zza = zzuVar;
        this.zzb = zzxnVar;
    }

    @Override // ki0
    public final v13 create(Object obj, v13 v13Var) {
        return new zzs(this.zza, this.zzb, v13Var);
    }

    @Override // o15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((zzhk) obj, (v13) obj2)).invokeSuspend(etc.a);
    }

    @Override // ki0
    public final Object invokeSuspend(Object obj) {
        zzcz zzczVar;
        blf.b(obj);
        zzu zzuVar = this.zza;
        zzczVar = zzuVar.zza;
        if (!zzczVar.zzb(zzu.zzl(zzuVar))) {
            return new uu9(new tu9(new zzcg(zzce.zzb, zzcd.zzar, null, null, 12, null)));
        }
        zzxn zzxnVar = this.zzb;
        if (!zzxnVar.zzR() || zzxnVar.zzg().zzf().zzn()) {
            return new uu9(new tu9(new zzcg(zzce.zzb, zzcd.zzaD, null, null, 12, null)));
        }
        zzuVar.zzb = zzxnVar.zzg().zzf().zzm();
        z16 z16Var = new z16();
        Application zzl = zzu.zzl(zzuVar);
        zzl.getClass();
        fj4 fj4Var = new fj4(zzl, fj4.s, yp.g, xb5.c);
        z2c b = a3c.b();
        b.c = new ng4[]{w8e.b};
        b.a = new awd(z16Var, (byte) 7);
        b.d = (char) 34001;
        Task e = fj4Var.e(0, b.a());
        e.getClass();
        zzuVar.zzc = zzdf.zza(e);
        return new uu9(etc.a);
    }
}
