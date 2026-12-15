// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class on2 extends fg9 {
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

    @Override // fg9
    public final int b() {
        switch (this.c) {
            case 0:
                return mn2.a().size();
            default:
                return ((yc7) this.f).N.size();
        }
    }

    @Override // fg9
    public final void t(bh9 bh9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                pn2 pn2Var = (pn2) bh9Var.a;
                mn2 mn2Var = (mn2) mn2.a().get(i);
                boolean z = i == pn2Var.s;
                pn2Var.setDrawable(new nn2(mn2Var, false));
                pn2Var.b(mn2Var.equals(((qn2) callback).b), z);
                pn2Var.s = i;
                break;
            default:
                yc7 yc7Var = (yc7) callback;
                ArrayList arrayList = yc7Var.N;
                xa7 xa7Var = (xa7) arrayList.get((b() - 1) - i);
                yd2 yd2Var = (yd2) bh9Var.a;
                sa7 j = yc7Var.j(xa7Var);
                yd2Var.setInvalidatesParent(j != null);
                yd2Var.A3(xa7Var, j, false, false, false, false);
                if (!yc7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !xa7Var.r5()) {
                    yc7Var.Q = yd2Var;
                    Point point = bm.q;
                    yd2Var.C3(point.x, point.y);
                    yc7Var.R = xa7Var.f1();
                    break;
                }
                break;
        }
    }

    @Override // fg9
    public final bh9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                pn2 pn2Var = new pn2((Activity) context);
                pn2Var.setLayoutParams(new ng9(bm.M(46.0f), bm.M(56.0f)));
                pn2Var.setBackground(vxb.c0(553648127, 1, -1));
                return new kf9(pn2Var);
            default:
                yc7 yc7Var = (yc7) this.f;
                xc7 xc7Var = new xc7(yc7Var, context, yc7Var.c, (rxb) this.e);
                xc7Var.setDelegate(new xl5((byte) 22));
                return new kf9(xc7Var);
        }
    }

    @Override // fg9
    public final void y(bh9 bh9Var) {
        switch (this.c) {
            case 0:
                pn2 pn2Var = (pn2) bh9Var.a;
                ((mo4) this.e).a(pn2Var);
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

    @Override // fg9
    public final void z(bh9 bh9Var) {
        switch (this.c) {
            case 0:
                mo4 mo4Var = (mo4) this.e;
                mo4Var.d.remove((pn2) bh9Var.a);
                break;
        }
    }
}
