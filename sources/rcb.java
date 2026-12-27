// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class rcb extends ocb {
    public final boolean c;
    public final ImageReceiver d;

    public rcb(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        xhb.m1(imageReceiver, stargiftattributemodel.document, q28.p2);
    }

    @Override // ocb
    public final void a() {
        if (this.c) {
            this.d.J();
        }
    }

    @Override // ocb
    public final boolean b() {
        return this.d.x() != null;
    }

    public rcb(vg0 vg0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = vg0Var.getImageReceiver();
    }
}
