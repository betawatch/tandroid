package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
final class zzaq extends yib implements kt4 {
    public zzaq(fy2 fy2Var) {
        super(2, fy2Var);
    }

    @Override // qg0
    public final fy2 create(Object obj, fy2 fy2Var) {
        return new zzaq(fy2Var);
    }

    @Override // kt4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaq) create((zzhk) obj, (fy2) obj2)).invokeSuspend(icc.a);
    }

    @Override // qg0
    public final Object invokeSuspend(Object obj) {
        w0f.b(obj);
        return icc.a;
    }
}
