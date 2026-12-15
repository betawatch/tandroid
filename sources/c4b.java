// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class c4b extends z3b {
    public final boolean c;
    public final ImageReceiver d;

    public c4b(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        k9b.f1(imageReceiver, stargiftattributemodel.document, sv7.p2);
    }

    @Override // z3b
    public final void a() {
        if (this.c) {
            this.d.K();
        }
    }

    @Override // z3b
    public final boolean b() {
        return this.d.y() != null;
    }

    public c4b(mf0 mf0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = mf0Var.getImageReceiver();
    }
}
