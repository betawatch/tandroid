package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzcl extends lob implements tv4 {
    public zzcl(gz2 gz2Var) {
        super(2, gz2Var);
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        return new zzcl(gz2Var);
    }

    @Override // tv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcl) create((b03) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        f7f.b(obj);
        Thread.currentThread().setPriority(8);
        return whc.a;
    }
}
