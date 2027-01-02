// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class msa extends jsa {
    public final boolean c;
    public final ImageReceiver d;

    public msa(View view, swc swcVar) {
        this.a = swcVar.name;
        this.b = uci.a(swcVar);
        this.c = true;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.d = imageReceiver;
        oxa.m1(imageReceiver, swcVar.document, jq7.p2);
    }

    @Override // jsa
    public final void a() {
        if (this.c) {
            this.d.J();
        }
    }

    @Override // jsa
    public final boolean b() {
        return this.d.x() != null;
    }

    public msa(vf0 vf0Var, swc swcVar) {
        this.a = swcVar.name;
        this.b = uci.a(swcVar);
        this.c = false;
        this.d = vf0Var.getImageReceiver();
    }
}
