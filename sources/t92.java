// default package

import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class t92 extends jeb {
    public final /* synthetic */ byte S = 1;
    public final /* synthetic */ View T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t92(ric ricVar) {
        super(null, false);
        this.T = ricVar;
    }

    @Override // jeb
    public final void f(long j) {
        byte b = this.S;
        View view = this.T;
        switch (b) {
            case 0:
                u92 u92Var = (u92) view;
                u92Var.I.getOrCreateStoryViewer().H(u92Var.getContext(), j, new gf1(this, (byte) 20));
                break;
            case 1:
                ((fa9) view).b(j);
                break;
            default:
                ric ricVar = (ric) view;
                e Q = LaunchActivity.Q();
                if (Q != null) {
                    Q.getOrCreateStoryViewer().getClass();
                    Q.getOrCreateStoryViewer().H(ricVar.getContext(), j, deb.a((ce9) ricVar.getParent()));
                    break;
                }
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t92(fa9 fa9Var, nvb nvbVar) {
        super(nvbVar, false);
        this.T = fa9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t92(u92 u92Var) {
        super(null, true);
        this.T = u92Var;
    }
}
