// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class m2b extends j2b {
    public final boolean c;
    public final ImageReceiver d;

    public m2b(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        t7b.f1(imageReceiver, stargiftattributemodel.document, ru7.p2);
    }

    @Override // j2b
    public final void a() {
        if (this.c) {
            this.d.K();
        }
    }

    @Override // j2b
    public final boolean b() {
        return this.d.y() != null;
    }

    public m2b(lf0 lf0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = lf0Var.getImageReceiver();
    }
}
