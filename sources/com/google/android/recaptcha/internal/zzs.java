package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
final class zzs extends uyb implements j15 {
    final /* synthetic */ zzu zza;
    final /* synthetic */ zzxn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzs(zzu zzuVar, zzxn zzxnVar, o13 o13Var) {
        super(2, o13Var);
        this.zza = zzuVar;
        this.zzb = zzxnVar;
    }

    @Override // hi0
    public final o13 create(Object obj, o13 o13Var) {
        return new zzs(this.zza, this.zzb, o13Var);
    }

    @Override // j15
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((zzhk) obj, (o13) obj2)).invokeSuspend(fce.a);
    }

    @Override // hi0
    public final Object invokeSuspend(Object obj) {
        zzcz zzczVar;
        c4h.b(obj);
        zzu zzuVar = this.zza;
        zzczVar = zzuVar.zza;
        if (!zzczVar.zzb(zzu.zzl(zzuVar))) {
            return new qu9(new pu9(new zzcg(zzce.zzb, zzcd.zzar, null, null, 12, null)));
        }
        zzxn zzxnVar = this.zzb;
        if (!zzxnVar.zzR() || zzxnVar.zzg().zzf().zzn()) {
            return new qu9(new pu9(new zzcg(zzce.zzb, zzcd.zzaD, null, null, 12, null)));
        }
        zzuVar.zzb = zzxnVar.zzg().zzf().zzm();
        t16 t16Var = new t16();
        Application zzl = zzu.zzl(zzuVar);
        zzl.getClass();
        zi4 zi4Var = new zi4(zzl, zi4.s, wp.g, tb5.c);
        bmd b = cmd.b();
        b.c = new hg4[]{juf.b};
        b.a = new hde(t16Var, (byte) 13);
        b.d = (char) 34001;
        Task e = zi4Var.e(0, b.a());
        e.getClass();
        zzuVar.zzc = zzdf.zza(e);
        return new qu9(fce.a);
    }
}
