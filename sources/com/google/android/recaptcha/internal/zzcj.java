package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
final class zzcj extends ulb implements bv4 {
    public zzcj(xy2 xy2Var) {
        super(2, xy2Var);
    }

    @Override // og0
    public final xy2 create(Object obj, xy2 xy2Var) {
        return new zzcj(xy2Var);
    }

    @Override // bv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcj) create((sz2) obj, (xy2) obj2)).invokeSuspend(gfc.a);
    }

    @Override // og0
    public final Object invokeSuspend(Object obj) {
        j4f.b(obj);
        Thread.currentThread().setPriority(8);
        return gfc.a;
    }
}
