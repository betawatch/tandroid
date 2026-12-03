// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class a0b extends xza {
    public final boolean c;
    public final ImageReceiver d;

    public a0b(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        f5b.e1(imageReceiver, stargiftattributemodel.document, es7.p2);
    }

    @Override // xza
    public final void a() {
        if (this.c) {
            this.d.K();
        }
    }

    @Override // xza
    public final boolean b() {
        return this.d.y() != null;
    }

    public a0b(bf0 bf0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = bf0Var.getImageReceiver();
    }
}
