// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fp0 implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ op0 b;

    public /* synthetic */ fp0(op0 op0Var, byte b) {
        this.a = b;
        this.b = op0Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        op0 op0Var = this.b;
        switch (b) {
            case 0:
                op0Var.V = (di1) obj;
                break;
            default:
                ul.e3(new c40(op0Var, (TL_stories.TL_premium_boostsStatus) obj, (byte) 14));
                break;
        }
    }
}
