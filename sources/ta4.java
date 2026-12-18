// default package

import android.content.Context;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class ta4 implements tc9 {
    public final /* synthetic */ byte a;
    public final x16 b;

    public /* synthetic */ ta4(x16 x16Var, byte b) {
        this.a = b;
        this.b = x16Var;
    }

    @Override // uc9
    public final Object get() {
        byte b = this.a;
        x16 x16Var = this.b;
        switch (b) {
            case 0:
                return new sa4((vc9) x16Var.a);
            default:
                return new zm6((Context) x16Var.a);
        }
    }
}
