package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
final class zzft extends ulb implements mu4 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzgb zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzft(long j, zzgb zzgbVar, wy2 wy2Var) {
        super(1, wy2Var);
        this.zzb = j;
        this.zzc = zzgbVar;
    }

    @Override // ng0
    public final wy2 create(wy2 wy2Var) {
        return new zzft(this.zzb, this.zzc, wy2Var);
    }

    @Override // mu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzft) create((wy2) obj)).invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        int i = this.zza;
        k4f.b(obj);
        if (i == 0) {
            long j = this.zzb;
            zzfs zzfsVar = new zzfs(this.zzc, null);
            this.zza = 1;
            Object a = c7f.a(j, zzfsVar, this);
            sz2 sz2Var = sz2.a;
            if (a == sz2Var) {
                return sz2Var;
            }
        }
        return gfc.a;
    }
}
