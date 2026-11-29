// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i06 extends zv1 {
    public final /* synthetic */ t06 Md;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i06(t06 t06Var) {
        super(null);
        this.Md = t06Var;
    }

    @Override // zv1
    public final boolean Y7() {
        return false;
    }

    @Override // zv1, j02
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e, ts5
    public final Activity getParentActivity() {
        return hm.W(this.Md.getContext());
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final wqb getResourceProvider() {
        return this.Md.G1;
    }

    @Override // zv1, j02
    public final TLRPC.User i() {
        return aec.h(this.currentAccount).f();
    }

    @Override // zv1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
