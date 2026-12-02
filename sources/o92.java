// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class o92 extends kcb {
    public final /* synthetic */ byte S = 1;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o92(vgc vgcVar) {
        super(null, false);
        this.T = vgcVar;
    }

    @Override // kcb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                p92 p92Var = (p92) view;
                p92Var.I.getOrCreateStoryViewer().H(p92Var.getContext(), j, new re1(this, (byte) 21));
                break;
            case 1:
                ((n89) view).b(j);
                break;
            default:
                vgc vgcVar = (vgc) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(vgcVar.getContext(), j, fcb.a((mc9) vgcVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o92(n89 n89Var, stb stbVar) {
        super(stbVar, false);
        this.T = n89Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o92(p92 p92Var) {
        super(null, true);
        this.T = p92Var;
    }
}
