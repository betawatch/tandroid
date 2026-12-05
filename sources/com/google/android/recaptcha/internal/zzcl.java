package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
final class zzcl extends hnb implements jv4 {
    public zzcl(wy2 wy2Var) {
        super(2, wy2Var);
    }

    @Override // og0
    public final wy2 create(Object obj, wy2 wy2Var) {
        return new zzcl(wy2Var);
    }

    @Override // jv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcl) create((rz2) obj, (wy2) obj2)).invokeSuspend(vgc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        e6f.b(obj);
        Thread.currentThread().setPriority(8);
        return vgc.a;
    }
}
