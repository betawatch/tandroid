// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class qdb extends ndb {
    public final boolean c;
    public final ImageReceiver d;

    public qdb(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        wib.m1(imageReceiver, stargiftattributemodel.document, e38.p2);
    }

    @Override // ndb
    public final void a() {
        if (this.c) {
            this.d.J();
        }
    }

    @Override // ndb
    public final boolean b() {
        return this.d.x() != null;
    }

    public qdb(vg0 vg0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = vg0Var.getImageReceiver();
    }
}
