// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class on2 extends lg9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ on2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // lg9
    public final int b() {
        switch (this.c) {
            case 0:
                return mn2.a().size();
            default:
                return ((ed7) this.f).N.size();
        }
    }

    @Override // lg9
    public final void t(hh9 hh9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                pn2 pn2Var = (pn2) hh9Var.a;
                mn2 mn2Var = (mn2) mn2.a().get(i);
                boolean z = i == pn2Var.s;
                pn2Var.setDrawable(new nn2(mn2Var, false));
                pn2Var.b(mn2Var.equals(((qn2) callback).b), z);
                pn2Var.s = i;
                break;
            default:
                ed7 ed7Var = (ed7) callback;
                ArrayList arrayList = ed7Var.N;
                db7 db7Var = (db7) arrayList.get((b() - 1) - i);
                yd2 yd2Var = (yd2) hh9Var.a;
                ya7 j = ed7Var.j(db7Var);
                yd2Var.setInvalidatesParent(j != null);
                yd2Var.B3(db7Var, j, false, false, false, false);
                if (!ed7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !db7Var.r5()) {
                    ed7Var.Q = yd2Var;
                    Point point = bm.q;
                    yd2Var.D3(point.x, point.y);
                    ed7Var.R = db7Var.f1();
                    break;
                }
                break;
        }
    }

    @Override // lg9
    public final hh9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                pn2 pn2Var = new pn2((Activity) context);
                pn2Var.setLayoutParams(new tg9(bm.M(46.0f), bm.M(56.0f)));
                pn2Var.setBackground(gyb.c0(553648127, 1, -1));
                return new qf9(pn2Var);
            default:
                ed7 ed7Var = (ed7) this.f;
                dd7 dd7Var = new dd7(ed7Var, context, ed7Var.c, (cyb) this.e);
                dd7Var.setDelegate(new cm5((byte) 22));
                return new qf9(dd7Var);
        }
    }

    @Override // lg9
    public final void y(hh9 hh9Var) {
        switch (this.c) {
            case 0:
                pn2 pn2Var = (pn2) hh9Var.a;
                ((po4) this.e).a(pn2Var);
                int i = pn2Var.s;
                if (i >= 0 && i < mn2.a().size()) {
                    mn2 mn2Var = (mn2) mn2.a().get(pn2Var.s);
                    pn2Var.setDrawable(new nn2(mn2Var, false));
                    pn2Var.b(mn2Var.equals(((qn2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // lg9
    public final void z(hh9 hh9Var) {
        switch (this.c) {
            case 0:
                po4 po4Var = (po4) this.e;
                po4Var.d.remove((pn2) hh9Var.a);
                break;
        }
    }
}
