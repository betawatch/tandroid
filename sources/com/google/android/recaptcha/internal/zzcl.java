package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
final class zzcl extends blb implements gu4 {
    public zzcl(dy2 dy2Var) {
        super(2, dy2Var);
    }

    @Override // ag0
    public final dy2 create(Object obj, dy2 dy2Var) {
        return new zzcl(dy2Var);
    }

    @Override // gu4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzcl) create((yy2) obj, (dy2) obj2)).invokeSuspend(lec.a);
    }

    @Override // ag0
    public final Object invokeSuspend(Object obj) {
        m3f.b(obj);
        Thread.currentThread().setPriority(8);
        return lec.a;
    }
}
