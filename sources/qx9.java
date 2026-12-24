// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class qx9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ly9 b;
    public final /* synthetic */ nn0 c;

    public /* synthetic */ qx9(ly9 ly9Var, nn0 nn0Var, byte b) {
        this.a = b;
        this.b = ly9Var;
        this.c = nn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nn0 nn0Var = this.c;
        ly9 ly9Var = this.b;
        switch (b) {
            case 0:
                View K1 = ly9Var.T.K1(nn0Var);
                boolean z = K1 instanceof s0a;
                b0a b0aVar = ly9Var.T;
                if (!z) {
                    b0aVar.j3.O(false);
                    break;
                } else {
                    ((s0a) K1).h(nn0Var, b0aVar.getMapDelegate());
                    break;
                }
            case 1:
                b0a b0aVar2 = ly9Var.T;
                ArrayList arrayList = b0a.D4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                b0aVar2.f5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 2:
                ly9Var.T.g5(nn0Var, new TL_iv.pageBlockPreformatted());
                break;
            case 3:
                ly9Var.T.g5(nn0Var, new TL_iv.pageBlockFooter());
                break;
            case 4:
                ly9Var.T.g5(nn0Var, new TL_iv.pageBlockParagraph());
                break;
            case 5:
                b0a b0aVar3 = ly9Var.T;
                ArrayList arrayList2 = b0a.D4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                b0aVar3.f5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 6:
                ly9Var.T.h5(nn0Var, 0);
                break;
            case 7:
                ly9Var.T.h5(nn0Var, 1);
                break;
            case 8:
                ly9Var.T.h5(nn0Var, 2);
                break;
            default:
                ly9Var.T.h5(nn0Var, 3);
                break;
        }
    }
}
