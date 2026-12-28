package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
final class zzaq extends dob implements kx4 {
    public zzaq(uy2 uy2Var) {
        super(2, uy2Var);
    }

    @Override // oh0
    public final uy2 create(Object obj, uy2 uy2Var) {
        return new zzaq(uy2Var);
    }

    @Override // kx4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaq) create((zzhk) obj, (uy2) obj2)).invokeSuspend(j4f.a);
    }

    @Override // oh0
    public final Object invokeSuspend(Object obj) {
        gwh.b(obj);
        return j4f.a;
    }
}
