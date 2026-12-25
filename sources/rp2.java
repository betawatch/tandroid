// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class rp2 extends zn9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ rp2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // zn9
    public final int b() {
        switch (this.c) {
            case 0:
                return pp2.a().size();
            default:
                return ((qj7) this.f).Q.size();
        }
    }

    @Override // zn9
    public final void t(vo9 vo9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                sp2 sp2Var = (sp2) vo9Var.a;
                pp2 pp2Var = (pp2) pp2.a().get(i);
                boolean z = i == sp2Var.s;
                sp2Var.setDrawable(new qp2(pp2Var, false));
                sp2Var.b(pp2Var.equals(((tp2) callback).b), z);
                sp2Var.s = i;
                break;
            default:
                qj7 qj7Var = (qj7) callback;
                ArrayList arrayList = qj7Var.Q;
                qh7 qh7Var = (qh7) arrayList.get((b() - 1) - i);
                dg2 dg2Var = (dg2) vo9Var.a;
                lh7 j = qj7Var.j(qh7Var);
                dg2Var.setInvalidatesParent(j != null);
                dg2Var.L3(qh7Var, j, false, false, false);
                if (!qj7Var.S.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !qh7Var.B5()) {
                    qj7Var.T = dg2Var;
                    Point point = cn.q;
                    dg2Var.O3(point.x, point.y);
                    qj7Var.U = qh7Var.i1();
                    break;
                }
                break;
        }
    }

    @Override // zn9
    public final vo9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                sp2 sp2Var = new sp2((Activity) context);
                sp2Var.setLayoutParams(new ho9(cn.M(46.0f), cn.M(56.0f)));
                sp2Var.setBackground(d7c.d0(553648127, 1, -1));
                return new en9(sp2Var);
            default:
                qj7 qj7Var = (qj7) this.f;
                pj7 pj7Var = new pj7(qj7Var, context, qj7Var.c, (z6c) this.e);
                pj7Var.setDelegate(new fo2((byte) 23));
                return new en9(pj7Var);
        }
    }

    @Override // zn9
    public final void y(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                sp2 sp2Var = (sp2) vo9Var.a;
                ((lt4) this.e).a(sp2Var);
                int i = sp2Var.s;
                if (i >= 0 && i < pp2.a().size()) {
                    pp2 pp2Var = (pp2) pp2.a().get(sp2Var.s);
                    sp2Var.setDrawable(new qp2(pp2Var, false));
                    sp2Var.b(pp2Var.equals(((tp2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // zn9
    public final void z(vo9 vo9Var) {
        switch (this.c) {
            case 0:
                lt4 lt4Var = (lt4) this.e;
                lt4Var.d.remove((sp2) vo9Var.a);
                break;
        }
    }
}
