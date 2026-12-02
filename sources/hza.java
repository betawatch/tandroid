// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hza extends eza {
    public final boolean c;
    public final ImageReceiver d;

    public hza(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        m4b.e1(imageReceiver, stargiftattributemodel.document, or7.p2);
    }

    @Override // eza
    public final void a() {
        if (this.c) {
            this.d.K();
        }
    }

    @Override // eza
    public final boolean b() {
        return this.d.y() != null;
    }

    public hza(ne0 ne0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = ne0Var.getImageReceiver();
    }
}
