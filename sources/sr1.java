// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class sr1 extends u92 {
    public final /* synthetic */ cw1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sr1(cw1 cw1Var, Context context, cw1 cw1Var2, boolean z, stb stbVar) {
        super(context, cw1Var2, z, stbVar);
        this.B0 = cw1Var;
    }

    @Override // u92
    public final boolean a() {
        boolean z;
        cw1 cw1Var = this.B0;
        if (cw1Var.ob || cw1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) cw1Var).inBubbleMode;
        if (z || cw1Var.k0 == null || cw1Var.H3) {
            return false;
        }
        return !cw1Var.j8() || cw1Var.x4;
    }

    @Override // u92
    public final boolean d() {
        cw1 cw1Var = this.B0;
        TLRPC.User user = cw1Var.f;
        if (user != null && user.linked_community_id != 0) {
            cw1Var.showDialog(new oq2(cw1Var, cw1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = cw1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        cw1Var.showDialog(new oq2(cw1Var, cw1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // u92
    public final void f() {
        cw1 cw1Var = this.B0;
        cw1Var.Ba(cw1Var.i8() ? "" : null);
    }

    @Override // u92
    public final boolean o() {
        return this.B0.g4 == 3;
    }
}
