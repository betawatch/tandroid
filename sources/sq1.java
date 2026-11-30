// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class sq1 extends l82 {
    public final /* synthetic */ cv1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq1(cv1 cv1Var, Context context, cv1 cv1Var2, boolean z, kqb kqbVar) {
        super(context, cv1Var2, z, kqbVar);
        this.B0 = cv1Var;
    }

    @Override // l82
    public final boolean a() {
        boolean z;
        cv1 cv1Var = this.B0;
        if (cv1Var.nb || cv1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) cv1Var).inBubbleMode;
        if (z || cv1Var.k0 == null || cv1Var.H3) {
            return false;
        }
        return !cv1Var.j8() || cv1Var.x4;
    }

    @Override // l82
    public final boolean d() {
        cv1 cv1Var = this.B0;
        TLRPC.User user = cv1Var.f;
        if (user != null && user.linked_community_id != 0) {
            cv1Var.showDialog(new gp2(cv1Var, cv1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = cv1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        cv1Var.showDialog(new gp2(cv1Var, cv1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // l82
    public final void f() {
        cv1 cv1Var = this.B0;
        cv1Var.Ba(cv1Var.i8() ? "" : null);
    }

    @Override // l82
    public final boolean o() {
        return this.B0.g4 == 3;
    }
}
