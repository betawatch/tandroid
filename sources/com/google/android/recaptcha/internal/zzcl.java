package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
final class zzcl extends ulb implements av4 {
    public zzcl(wy2 wy2Var) {
        super(2, wy2Var);
    }

    @Override // ng0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzcl(wy2Var);
    }

    @Override // av4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcl) create((rz2) obj, (wy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // ng0
    public final Object invokeSuspend(Object obj) {
        k4f.b(obj);
        Thread.currentThread().setPriority(8);
        return gfc.a;
    }
}
