// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class qu extends t8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ qu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // t8f
    public final void a(boolean z) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (z) {
                    oVar.i0.h(false);
                    break;
                }
                break;
            default:
                qy0 qy0Var = oVar.J;
                if (qy0Var != null) {
                    qy0Var.C0 = z;
                    break;
                }
                break;
        }
    }

    @Override // t8f
    public final void b() {
        switch (this.a) {
            case 0:
                if (ul.E3()) {
                    new h41(this.b.h0, null).i(fg6.M0(2131743789, null)).j();
                    break;
                }
                break;
        }
    }
}
