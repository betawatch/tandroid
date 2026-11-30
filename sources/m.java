// default package

import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m implements ngc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b1 b;
    public final /* synthetic */ a1 c;

    public /* synthetic */ m(b1 b1Var, a1 a1Var, byte b) {
        this.a = b;
        this.b = b1Var;
        this.c = a1Var;
    }

    @Override // ngc
    public final void a(Object obj) {
        byte b = this.a;
        a1 a1Var = this.c;
        b1 b1Var = this.b;
        switch (b) {
            case 0:
                if (b1Var.p2 != null) {
                    a1Var.c(0, true);
                    b1Var.r1(null);
                    break;
                }
                break;
            default:
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj;
                if (b1Var.p2 != aiComposeTone) {
                    a1Var.d(aiComposeTone, true);
                    b1Var.r1(aiComposeTone);
                    break;
                }
                break;
        }
    }
}
