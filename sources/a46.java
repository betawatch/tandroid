// default package

import android.app.Activity;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class a46 extends hw1 {
    public final /* synthetic */ l46 Zd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a46(l46 l46Var) {
        super(null);
        this.Zd = l46Var;
    }

    @Override // hw1
    public final boolean Y7() {
        return false;
    }

    @Override // hw1, r02
    public final long a() {
        return 0L;
    }

    @Override // org.telegram.ui.ActionBar.e, jw5
    public final Activity getParentActivity() {
        return am.X(this.Zd.getContext());
    }

    @Override // hw1, org.telegram.ui.ActionBar.e
    public final ewb getResourceProvider() {
        return this.Zd.q1;
    }

    @Override // hw1, r02
    public final TLRPC.User i() {
        return djc.h(this.currentAccount).f();
    }

    @Override // hw1, org.telegram.ui.ActionBar.e
    public final boolean isLightStatusBar() {
        return false;
    }
}
