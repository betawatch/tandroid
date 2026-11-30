package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
final class zzs extends oib implements ft4 {
    final /* synthetic */ zzu zza;
    final /* synthetic */ zzxn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzu zzuVar, zzxn zzxnVar, ix2 ix2Var) {
        super(2, ix2Var);
        this.zza = zzuVar;
        this.zzb = zzxnVar;
    }

    @Override // qf0
    public final ix2 create(Object obj, ix2 ix2Var) {
        return new zzs(this.zza, this.zzb, ix2Var);
    }

    @Override // ft4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((zzhk) obj, (ix2) obj2)).invokeSuspend(xbc.a);
    }

    @Override // qf0
    public final Object invokeSuspend(Object obj) {
        zzcz zzczVar;
        k0f.b(obj);
        zzu zzuVar = this.zza;
        zzczVar = zzuVar.zza;
        if (!zzczVar.zzb(zzu.zzl(zzuVar))) {
            return new rg9(new qg9(new zzcg(zzce.zzb, zzcd.zzar, null, null, 12, null)));
        }
        zzxn zzxnVar = this.zzb;
        if (!zzxnVar.zzR() || zzxnVar.zzg().zzf().zzn()) {
            return new rg9(new qg9(new zzcg(zzce.zzb, zzcd.zzaD, null, null, 12, null)));
        }
        zzuVar.zzb = zzxnVar.zzg().zzf().zzm();
        oq5 oq5Var = new oq5();
        Application zzl = zzu.zzl(zzuVar);
        zzl.getClass();
        mb4 mb4Var = new mb4(zzl, mb4.s, vn.g, d15.c);
        lmb b = mmb.b();
        b.c = new j94[]{dmd.b};
        b.a = new rde(oq5Var, (byte) 1);
        b.d = (char) 34001;
        Task e = mb4Var.e(0, b.a());
        e.getClass();
        zzuVar.zzc = zzdf.zza(e);
        return new rg9(xbc.a);
    }
}
