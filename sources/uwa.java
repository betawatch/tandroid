// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class uwa extends rwa {
    public final boolean c;
    public final ImageReceiver d;

    public uwa(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        b2b.d1(imageReceiver, stargiftattributemodel.document, ep7.p2);
    }

    @Override // rwa
    public final void a() {
        if (this.c) {
            this.d.K();
        }
    }

    @Override // rwa
    public final boolean b() {
        return this.d.y() != null;
    }

    public uwa(de0 de0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = de0Var.getImageReceiver();
    }
}
