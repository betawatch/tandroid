// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

    public a0b(af0 af0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = af0Var.getImageReceiver();
    }
}
