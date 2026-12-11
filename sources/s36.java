// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s36 implements m8, tkc {
    public final /* synthetic */ l46 a;

    public /* synthetic */ s36(l46 l46Var) {
        this.a = l46Var;
    }

    @Override // m8
    public final void h(KeyEvent keyEvent) {
        l46 l46Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (l46Var = this.a).r1) != null && o8Var.isShowing()) {
            l46Var.r1.d(true);
        }
    }

    @Override // tkc
    public final void k(Object obj, TLRPC.Document document, Boolean bool) {
        b46 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }
}
