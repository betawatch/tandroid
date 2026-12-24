// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class gc7 extends fc7 {
    public final /* synthetic */ byte B3;
    public final /* synthetic */ jc7 C3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public gc7(jc7 jc7Var, int i, TLRPC.TL_message tL_message, int i2) {
        super(i, tL_message, true, false);
        this.C3 = jc7Var;
        this.B3 = i2;
    }

    @Override // fc7
    public final void o0(TLRPC.User user) {
        super.o0(user);
        if (this.B3 == 2) {
            this.C3.b(this);
        }
    }

    @Override // fc7
    public final boolean z5() {
        if (this.C3.k) {
            return false;
        }
        return super.z5();
    }
}
