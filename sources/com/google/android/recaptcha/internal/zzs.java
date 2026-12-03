package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
final class zzs extends ulb implements av4 {
    final /* synthetic */ zzu zza;
    final /* synthetic */ zzxn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzu zzuVar, zzxn zzxnVar, wy2 wy2Var) {
        super(2, wy2Var);
        this.zza = zzuVar;
        this.zzb = zzxnVar;
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzs(this.zza, this.zzb, wy2Var);
    }

    @Override // av4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((zzhk) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        zzcz zzczVar;
        k4f.b(obj);
        zzu zzuVar = this.zza;
        zzczVar = zzuVar.zza;
        if (!zzczVar.zzb(zzu.zzl(zzuVar))) {
            return new sj9(new rj9(new zzcg(zzce.zzb, zzcd.zzar, null, null, 12, null)));
        }
        zzxn zzxnVar = this.zzb;
        if (!zzxnVar.zzR() || zzxnVar.zzg().zzf().zzn()) {
            return new sj9(new rj9(new zzcg(zzce.zzb, zzcd.zzaD, null, null, 12, null)));
        }
        zzuVar.zzb = zzxnVar.zzg().zzf().zzm();
        jt5 jt5Var = new jt5();
        Application zzl = zzu.zzl(zzuVar);
        zzl.getClass();
        jd4 jd4Var = new jd4(zzl, jd4.s, jo.g, q35.c);
        tpb b = upb.b();
        b.c = new bb4[]{hqd.b};
        b.a = new nhe(jt5Var, (byte) 1);
        b.d = (char) 34001;
        Task e = jd4Var.e(0, b.a());
        e.getClass();
        zzuVar.zzc = zzdf.zza(e);
        return new sj9(gfc.a);
    }
}
