// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class b4b extends y3b {
    public final boolean c;
    public final ImageReceiver d;

    public b4b(View view, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        j9b.f1(imageReceiver, stargiftattributemodel.document, rv7.p2);
    }

    @Override // y3b
    public final void a() {
        if (this.c) {
            this.d.K();
        }
    }

    @Override // y3b
    public final boolean b() {
        return this.d.y() != null;
    }

    public b4b(mf0 mf0Var, TL_stars.starGiftAttributeModel stargiftattributemodel) {
        this.a = stargiftattributemodel.name;
        this.b = stargiftattributemodel.getRarityPermille();
        this.c = false;
        this.d = mf0Var.getImageReceiver();
    }
}
