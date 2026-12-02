// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u82 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j92 b;
    public final /* synthetic */ jl0 c;

    public /* synthetic */ u82(j92 j92Var, jl0 jl0Var, byte b) {
        this.a = b;
        this.b = j92Var;
        this.c = jl0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jl0 jl0Var = this.c;
        j92 j92Var = this.b;
        switch (b) {
            case 0:
                yn9 yn9Var = j92Var.K;
                View J1 = yn9Var.J1(jl0Var);
                if (!(J1 instanceof po9)) {
                    yn9Var.g3.O(false);
                    break;
                } else {
                    ((po9) J1).g(jl0Var, yn9Var.getMapDelegate());
                    break;
                }
            case 1:
                j92Var.K.g5(jl0Var, 0);
                break;
            case 2:
                j92Var.K.g5(jl0Var, 1);
                break;
            case 3:
                j92Var.K.g5(jl0Var, 2);
                break;
            case 4:
                j92Var.K.g5(jl0Var, 3);
                break;
            case 5:
                j92Var.K.f5(jl0Var, new TL_iv.pageBlockParagraph());
                break;
            case 6:
                yn9 yn9Var2 = j92Var.K;
                ArrayList arrayList = yn9.A4;
                TL_iv.pageBlockBlockquote pageblockblockquote = new TL_iv.pageBlockBlockquote();
                pageblockblockquote.caption = new TL_iv.textEmpty();
                yn9Var2.e5(this.c, pageblockblockquote, 0, 0, false, false);
                break;
            case 7:
                yn9 yn9Var3 = j92Var.K;
                ArrayList arrayList2 = yn9.A4;
                TL_iv.pageBlockPullquote pageblockpullquote = new TL_iv.pageBlockPullquote();
                pageblockpullquote.caption = new TL_iv.textEmpty();
                yn9Var3.e5(this.c, pageblockpullquote, 0, 0, false, false);
                break;
            case 8:
                j92Var.K.f5(jl0Var, new TL_iv.pageBlockPreformatted());
                break;
            default:
                j92Var.K.f5(jl0Var, new TL_iv.pageBlockFooter());
                break;
        }
    }
}
