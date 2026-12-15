// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class on2 extends ig9 {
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

    @Override // ig9
    public final int b() {
        switch (this.c) {
            case 0:
                return mn2.a().size();
            default:
                return ((bd7) this.f).N.size();
        }
    }

    @Override // ig9
    public final void t(eh9 eh9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                pn2 pn2Var = (pn2) eh9Var.a;
                mn2 mn2Var = (mn2) mn2.a().get(i);
                boolean z = i == pn2Var.s;
                pn2Var.setDrawable(new nn2(mn2Var, false));
                pn2Var.b(mn2Var.equals(((qn2) callback).b), z);
                pn2Var.s = i;
                break;
            default:
                bd7 bd7Var = (bd7) callback;
                ArrayList arrayList = bd7Var.N;
                ab7 ab7Var = (ab7) arrayList.get((b() - 1) - i);
                yd2 yd2Var = (yd2) eh9Var.a;
                va7 j = bd7Var.j(ab7Var);
                yd2Var.setInvalidatesParent(j != null);
                yd2Var.B3(ab7Var, j, false, false, false, false);
                if (!bd7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !ab7Var.r5()) {
                    bd7Var.Q = yd2Var;
                    Point point = bm.q;
                    yd2Var.D3(point.x, point.y);
                    bd7Var.R = ab7Var.f1();
                    break;
                }
                break;
        }
    }

    @Override // ig9
    public final eh9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                pn2 pn2Var = new pn2((Activity) context);
                pn2Var.setLayoutParams(new qg9(bm.M(46.0f), bm.M(56.0f)));
                pn2Var.setBackground(cyb.c0(553648127, 1, -1));
                return new nf9(pn2Var);
            default:
                bd7 bd7Var = (bd7) this.f;
                ad7 ad7Var = new ad7(bd7Var, context, bd7Var.c, (yxb) this.e);
                ad7Var.setDelegate(new zl5((byte) 22));
                return new nf9(ad7Var);
        }
    }

    @Override // ig9
    public final void y(eh9 eh9Var) {
        switch (this.c) {
            case 0:
                pn2 pn2Var = (pn2) eh9Var.a;
                ((oo4) this.e).a(pn2Var);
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

    @Override // ig9
    public final void z(eh9 eh9Var) {
        switch (this.c) {
            case 0:
                oo4 oo4Var = (oo4) this.e;
                oo4Var.d.remove((pn2) eh9Var.a);
                break;
        }
    }
}
