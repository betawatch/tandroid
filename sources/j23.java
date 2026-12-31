// default package

import android.content.Context;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class j23 implements w19 {
    public final /* synthetic */ byte a;
    public final xt5 b;

    public /* synthetic */ j23(xt5 xt5Var, byte b) {
        this.a = b;
        this.b = xt5Var;
    }

    @Override // w19
    public final Object get() {
        byte b = this.a;
        xt5 xt5Var = this.b;
        switch (b) {
            case 0:
                return new oh2(xt5Var.a, (Object) new uxf(), (Object) new shf(), (byte) 5);
            default:
                return new iy9(iy9.d, (Context) xt5Var.a, "com.google.android.datatransport.events");
        }
    }
}
