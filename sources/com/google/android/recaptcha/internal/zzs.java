package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
final class zzs extends vjb implements kt4 {
    final /* synthetic */ zzu zza;
    final /* synthetic */ zzxn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzu zzuVar, zzxn zzxnVar, kx2 kx2Var) {
        super(2, kx2Var);
        this.zza = zzuVar;
        this.zzb = zzxnVar;
    }

    @Override // qf0
    public final kx2 create(Object obj, kx2 kx2Var) {
        return new zzs(this.zza, this.zzb, kx2Var);
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((zzhk) obj, (kx2) obj2)).invokeSuspend(edc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        zzcz zzczVar;
        e2f.b(obj);
        zzu zzuVar = this.zza;
        zzczVar = zzuVar.zza;
        if (!zzczVar.zzb(zzu.zzl(zzuVar))) {
            return new yh9(new xh9(new zzcg(zzce.zzb, zzcd.zzar, null, null, 12, null)));
        }
        zzxn zzxnVar = this.zzb;
        if (!zzxnVar.zzR() || zzxnVar.zzg().zzf().zzn()) {
            return new yh9(new xh9(new zzcg(zzce.zzb, zzcd.zzaD, null, null, 12, null)));
        }
        zzuVar.zzb = zzxnVar.zzg().zzf().zzm();
        sr5 sr5Var = new sr5();
        Application zzl = zzu.zzl(zzuVar);
        zzl.getClass();
        sb4 sb4Var = new sb4(zzl, sb4.s, wn.g, x15.c);
        tnb b = unb.b();
        b.c = new l94[]{cod.b};
        b.a = new a8e(sr5Var, (byte) 2);
        b.d = (char) 34001;
        Task e = sb4Var.e(0, b.a());
        e.getClass();
        zzuVar.zzc = zzdf.zza(e);
        return new yh9(edc.a);
    }
}
