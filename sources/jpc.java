// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class jpc extends lo9 {
    public final /* synthetic */ byte a = 0;
    public int b;
    public final /* synthetic */ Object c;

    public jpc(zp0 zp0Var, int i) {
        this.c = zp0Var;
        this.b = i;
    }

    @Override // lo9
    public final void a(RecyclerView recyclerView, int i) {
        ufd ufdVar;
        switch (this.a) {
            case 0:
                if (i == 0) {
                    this.b = 0;
                    break;
                }
                break;
            default:
                if (i == 1 && (ufdVar = ((ycd) ((zp0) this.c).c).r0) != null) {
                    ufdVar.a();
                    break;
                }
                break;
        }
    }

    @Override // lo9
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                mpc mpcVar = (mpc) obj;
                aqc aqcVar = mpcVar.m1;
                this.b += i2;
                if (recyclerView.getScrollState() == 1 && Math.abs(this.b) > cn.M(96.0f)) {
                    View findFocus = aqcVar.findFocus();
                    if (findFocus == null) {
                        findFocus = aqcVar;
                    }
                    cn.x1(findFocus);
                }
                if (i2 != 0 && aqcVar.c()) {
                    mpcVar.n1 = aqcVar.getContentTopOffset();
                    mpcVar.b.invalidate();
                    break;
                }
                break;
            default:
                int i3 = this.b;
                ycd ycdVar = (ycd) ((zp0) obj).c;
                if (i3 != 0) {
                    recyclerView.post(new gbd(ycdVar, (byte) 9));
                    break;
                } else {
                    ycdVar.S0();
                    break;
                }
        }
    }

    public jpc(mpc mpcVar) {
        this.c = mpcVar;
    }
}
