// default package

import android.view.KeyEvent;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class p26 implements m8, ikc {
    public final /* synthetic */ i36 a;

    public /* synthetic */ p26(i36 i36Var) {
        this.a = i36Var;
    }

    @Override // ikc
    public final void g(Object obj, TLRPC.Document document, Boolean bool) {
        y26 Y = this.a.Y(obj, document, true);
        if (bool.booleanValue()) {
            Y.setScale(1.5f);
        }
    }

    @Override // m8
    public final void l(KeyEvent keyEvent) {
        i36 i36Var;
        o8 o8Var;
        if (keyEvent.getKeyCode() == 4 && keyEvent.getRepeatCount() == 0 && (o8Var = (i36Var = this.a).r1) != null && o8Var.isShowing()) {
            i36Var.r1.d(true);
        }
    }
}
