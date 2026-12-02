// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
