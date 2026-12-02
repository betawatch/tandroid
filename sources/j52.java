// default package

import android.location.Location;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
