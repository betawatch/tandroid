// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class gb6 extends rx1 {
    public final /* synthetic */ rb6 je;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gb6(rb6 rb6Var) {
        super(null);
        this.je = rb6Var;
    }

    @Override // rx1, j22
    public final long a() {
        return 0L;
    }

    @Override // rx1
    public final boolean g8() {
        return false;
    }

    @Override // org.telegram.ui.ActionBar.e
    public final Activity getParentActivity() {
        return an.X(this.je.getContext());
    }

    @Override // rx1, org.telegram.ui.ActionBar.e
    public final krd getResourceProvider() {
        return this.je.v1;
    }

    @Override // rx1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }

    @Override // rx1, j22
    public final TLRPC.User j() {
        return mfe.h(this.currentAccount).f();
    }
}
