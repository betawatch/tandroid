// default package

import android.location.Location;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j52 implements su2 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p52 b;

    public /* synthetic */ j52(p52 p52Var, byte b) {
        this.a = b;
        this.b = p52Var;
    }

    @Override // su2
    public final void accept(Object obj) {
        byte b = this.a;
        p52 p52Var = this.b;
        switch (b) {
            case 0:
                p52Var.h0((m35) obj);
                break;
            default:
                p52Var.o0((Location) obj);
                break;
        }
    }
}
