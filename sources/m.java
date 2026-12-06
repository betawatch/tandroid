// default package

import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class m implements mkc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b1 b;
    public final /* synthetic */ a1 c;

    public /* synthetic */ m(b1 b1Var, a1 a1Var, byte b) {
        this.a = b;
        this.b = b1Var;
        this.c = a1Var;
    }

    @Override // mkc
    public final void a(Object obj) {
        byte b = this.a;
        a1 a1Var = this.c;
        b1 b1Var = this.b;
        switch (b) {
            case 0:
                if (b1Var.l2 != null) {
                    a1Var.c(0, true);
                    b1Var.l1(null);
                    break;
                }
                break;
            default:
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj;
                if (b1Var.l2 != aiComposeTone) {
                    a1Var.d(aiComposeTone, true);
                    b1Var.l1(aiComposeTone);
                    break;
                }
                break;
        }
    }
}
