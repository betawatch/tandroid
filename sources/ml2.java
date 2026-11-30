// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ml2 extends xa9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ ml2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // xa9
    public final int b() {
        switch (this.c) {
            case 0:
                return kl2.a().size();
            default:
                return ((z87) this.f).N.size();
        }
    }

    @Override // xa9
    public final void t(ub9 ub9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                nl2 nl2Var = (nl2) ub9Var.a;
                kl2 kl2Var = (kl2) kl2.a().get(i);
                boolean z = i == nl2Var.s;
                nl2Var.setDrawable(new ll2(kl2Var, false));
                nl2Var.b(kl2Var.equals(((ol2) callback).b), z);
                nl2Var.s = i;
                break;
            default:
                z87 z87Var = (z87) callback;
                ArrayList arrayList = z87Var.N;
                a77 a77Var = (a77) arrayList.get((b() - 1) - i);
                fc2 fc2Var = (fc2) ub9Var.a;
                v67 j = z87Var.j(a77Var);
                fc2Var.setInvalidatesParent(j != null);
                fc2Var.z3(a77Var, j, false, false, false, false);
                if (!z87Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !a77Var.m5()) {
                    z87Var.Q = fc2Var;
                    Point point = hl.q;
                    fc2Var.B3(point.x, point.y);
                    z87Var.R = a77Var.e1();
                    break;
                }
                break;
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                nl2 nl2Var = new nl2((Activity) context);
                nl2Var.setLayoutParams(new gb9(hl.M(46.0f), hl.M(56.0f)));
                nl2Var.setBackground(xrb.f0(553648127, 1, -1));
                return new ba9(nl2Var);
            default:
                z87 z87Var = (z87) this.f;
                y87 y87Var = new y87(z87Var, context, z87Var.c, (trb) this.e);
                y87Var.setDelegate(new sh5((byte) 22));
                return new ba9(y87Var);
        }
    }

    @Override // xa9
    public final void y(ub9 ub9Var) {
        switch (this.c) {
            case 0:
                nl2 nl2Var = (nl2) ub9Var.a;
                ((sl4) this.e).a(nl2Var);
                int i = nl2Var.s;
                if (i >= 0 && i < kl2.a().size()) {
                    kl2 kl2Var = (kl2) kl2.a().get(nl2Var.s);
                    nl2Var.setDrawable(new ll2(kl2Var, false));
                    nl2Var.b(kl2Var.equals(((ol2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // xa9
    public final void z(ub9 ub9Var) {
        switch (this.c) {
            case 0:
                sl4 sl4Var = (sl4) this.e;
                sl4Var.d.remove((nl2) ub9Var.a);
                break;
        }
    }
}
