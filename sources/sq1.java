// default package

import android.content.Context;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class sq1 extends m82 {
    public final /* synthetic */ cv1 B0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sq1(cv1 cv1Var, Context context, cv1 cv1Var2, boolean z, trb trbVar) {
        super(context, cv1Var2, z, trbVar);
        this.B0 = cv1Var;
    }

    @Override // m82
    public final boolean a() {
        boolean z;
        cv1 cv1Var = this.B0;
        if (cv1Var.ob || cv1Var.isInPreviewMode()) {
            return false;
        }
        z = ((e) cv1Var).inBubbleMode;
        if (z || cv1Var.k0 == null || cv1Var.H3) {
            return false;
        }
        return !cv1Var.i8() || cv1Var.x4;
    }

    @Override // m82
    public final boolean d() {
        cv1 cv1Var = this.B0;
        TLRPC.User user = cv1Var.f;
        if (user != null && user.linked_community_id != 0) {
            cv1Var.showDialog(new hp2(cv1Var, cv1Var.f.linked_community_id, null, null));
            return true;
        }
        TLRPC.Chat chat = cv1Var.e;
        if (chat == null || chat.linked_community_id == 0) {
            return false;
        }
        cv1Var.showDialog(new hp2(cv1Var, cv1Var.e.linked_community_id, null, null));
        return true;
    }

    @Override // m82
    public final void f() {
        cv1 cv1Var = this.B0;
        cv1Var.Aa(cv1Var.h8() ? "" : null);
    }

    @Override // m82
    public final boolean o() {
        return this.B0.g4 == 3;
    }
}
