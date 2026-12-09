// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class r2b extends o2b {
    public final boolean c;
    public final ImageReceiver d;

    public r2b(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        y7b.e1(imageReceiver, stargiftattributemodel.document, dv7.p2);
    }

    @Override // o2b
    public final void a() {
        if (this.c) {
            this.d.K();
        }
    }

    @Override // o2b
    public final boolean b() {
        return this.d.y() != null;
    }

    public r2b(lf0 lf0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = lf0Var.getImageReceiver();
    }
}
