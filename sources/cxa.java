// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class cxa extends zwa {
    public final boolean c;
    public final ImageReceiver d;

    public cxa(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        h2b.e1(imageReceiver, stargiftattributemodel.document, op7.p2);
    }

    @Override // zwa
    public final void a() {
        if (this.c) {
            this.d.K();
        }
    }

    @Override // zwa
    public final boolean b() {
        return this.d.y() != null;
    }

    public cxa(df0 df0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = df0Var.getImageReceiver();
    }
}
