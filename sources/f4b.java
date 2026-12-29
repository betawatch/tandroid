// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class f4b extends c4b {
    public final boolean c;
    public final ImageReceiver d;

    public f4b(View view, lsc lscVar) {
        this.a = lscVar.name;
        this.b = h3i.a(lscVar);
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        l9b.m1(imageReceiver, lscVar.document, ex7.p2);
    }

    @Override // c4b
    public final void a() {
        if (this.c) {
            this.d.J();
        }
    }

    @Override // c4b
    public final boolean b() {
        return this.d.x() != null;
    }

    public f4b(cg0 cg0Var, lsc lscVar) {
        this.a = lscVar.name;
        this.b = h3i.a(lscVar);
        this.c = false;
        this.d = cg0Var.getImageReceiver();
    }
}
