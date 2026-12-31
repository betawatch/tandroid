// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class jxa extends gxa {
    public final boolean c;
    public final ImageReceiver d;

    public jxa(View view, vwc vwcVar) {
        this.a = vwcVar.name;
        this.b = xbi.a(vwcVar);
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        n2b.n1(imageReceiver, vwcVar.document, ws7.p2);
    }

    @Override // gxa
    public final void a() {
        if (this.c) {
            this.d.J();
        }
    }

    @Override // gxa
    public final boolean b() {
        return this.d.x() != null;
    }

    public jxa(wf0 wf0Var, vwc vwcVar) {
        this.a = vwcVar.name;
        this.b = xbi.a(vwcVar);
        this.c = false;
        this.d = wf0Var.getImageReceiver();
    }
}
