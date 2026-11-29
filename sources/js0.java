// default package

import android.widget.FrameLayout;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class js0 extends nz0 {
    public final int S1;
    public final String T1;
    public ncc U1;

    public js0(e eVar, String str, zf2 zf2Var) {
        super(eVar, true, false, eVar.getResourceProvider());
        new FrameLayout(getContext());
        new ImageView(getContext());
        this.S1 = eVar.getCurrentAccount();
        this.T1 = str;
        X0();
        this.u1 = 0.6f;
        this.x1 = true;
        this.y1 = true;
        J();
        U0();
        u99 u99Var = this.n1;
        int i = this.u0;
        u99Var.setPadding(i, 0, i, 0);
        this.n1.setOnItemClickListener(new l0(this, zf2Var, (byte) 3));
    }

    @Override // nz0
    public final t99 H0(u99 u99Var) {
        ncc nccVar = new ncc(u99Var, getContext(), this.S1, 0, false, new pq0(this, (byte) 1), this.J0);
        this.U1 = nccVar;
        nccVar.r = false;
        return nccVar;
    }

    @Override // nz0
    public final CharSequence K0() {
        return this.T1;
    }
}
