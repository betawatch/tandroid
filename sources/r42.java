// default package

import android.location.Location;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class r42 implements au2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x42 b;

    public /* synthetic */ r42(x42 x42Var, byte b) {
        this.a = b;
        this.b = x42Var;
    }

    @Override // au2
    public final void accept(Object obj) {
        byte b = this.a;
        x42 x42Var = this.b;
        switch (b) {
            case 0:
                x42Var.h0((p55) obj);
                break;
            default:
                x42Var.o0((Location) obj);
                break;
        }
    }
}
