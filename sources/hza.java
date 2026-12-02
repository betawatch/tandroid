// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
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
