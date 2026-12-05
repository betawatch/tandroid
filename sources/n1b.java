// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class n1b extends k1b {
    public final boolean c;
    public final ImageReceiver d;

    public n1b(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        t6b.e1(imageReceiver, stargiftattributemodel.document, rt7.p2);
    }

    @Override // k1b
    public final void a() {
        if (this.c) {
            this.d.K();
        }
    }

    @Override // k1b
    public final boolean b() {
        return this.d.y() != null;
    }

    public n1b(bf0 bf0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = bf0Var.getImageReceiver();
    }
}
