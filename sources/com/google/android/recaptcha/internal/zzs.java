package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
final class zzs extends gyb implements l05 {
    final /* synthetic */ zzu zza;
    final /* synthetic */ zzxn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzu zzuVar, zzxn zzxnVar, v03 v03Var) {
        super(2, v03Var);
        this.zza = zzuVar;
        this.zzb = zzxnVar;
    }

    @Override // jh0
    public final v03 create(Object obj, v03 v03Var) {
        return new zzs(this.zza, this.zzb, v03Var);
    }

    @Override // l05
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((zzhk) obj, (v03) obj2)).invokeSuspend(fsc.a);
    }

    @Override // jh0
    public final Object invokeSuspend(Object obj) {
        zzcz zzczVar;
        wjf.b(obj);
        zzu zzuVar = this.zza;
        zzczVar = zzuVar.zza;
        if (!zzczVar.zzb(zzu.zzl(zzuVar))) {
            return new du9(new cu9(new zzcg(zzce.zzb, zzcd.zzar, null, null, 12, null)));
        }
        zzxn zzxnVar = this.zzb;
        if (!zzxnVar.zzR() || zzxnVar.zzg().zzf().zzn()) {
            return new du9(new cu9(new zzcg(zzce.zzb, zzcd.zzaD, null, null, 12, null)));
        }
        zzuVar.zzb = zzxnVar.zzg().zzf().zzm();
        w06 w06Var = new w06();
        Application zzl = zzu.zzl(zzuVar);
        zzl.getClass();
        di4 di4Var = new di4(zzl, di4.s, yo.g, sa5.c);
        e2c b = f2c.b();
        b.c = new lf4[]{z4e.b};
        b.a = new zzb(w06Var, (byte) 17);
        b.d = (char) 34001;
        Task e = di4Var.e(0, b.a());
        e.getClass();
        zzuVar.zzc = zzdf.zza(e);
        return new du9(fsc.a);
    }
}
