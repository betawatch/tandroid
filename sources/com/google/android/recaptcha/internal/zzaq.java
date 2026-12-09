package com.google.android.recaptcha.internal;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
final class zzaq extends lob implements tv4 {
    public zzaq(gz2 gz2Var) {
        super(2, gz2Var);
    }

    @Override // yg0
    public final gz2 create(Object obj, gz2 gz2Var) {
        return new zzaq(gz2Var);
    }

    @Override // tv4
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaq) create((zzhk) obj, (gz2) obj2)).invokeSuspend(whc.a);
    }

    @Override // yg0
    public final Object invokeSuspend(Object obj) {
        f7f.b(obj);
        return whc.a;
    }
}
