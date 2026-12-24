// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class tp2 extends zo9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ tp2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // zo9
    public final int b() {
        switch (this.c) {
            case 0:
                return rp2.a().size();
            default:
                return ((fk7) this.f).Q.size();
        }
    }

    @Override // zo9
    public final void t(vp9 vp9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                up2 up2Var = (up2) vp9Var.a;
                rp2 rp2Var = (rp2) rp2.a().get(i);
                boolean z = i == up2Var.s;
                up2Var.setDrawable(new sp2(rp2Var, false));
                up2Var.b(rp2Var.equals(((vp2) callback).b), z);
                up2Var.s = i;
                break;
            default:
                fk7 fk7Var = (fk7) callback;
                ArrayList arrayList = fk7Var.Q;
                fi7 fi7Var = (fi7) arrayList.get((b() - 1) - i);
                eg2 eg2Var = (eg2) vp9Var.a;
                ai7 j = fk7Var.j(fi7Var);
                eg2Var.setInvalidatesParent(j != null);
                eg2Var.L3(fi7Var, j, false, false, false);
                if (!fk7Var.S.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !fi7Var.B5()) {
                    fk7Var.T = eg2Var;
                    Point point = cn.q;
                    eg2Var.O3(point.x, point.y);
                    fk7Var.U = fi7Var.i1();
                    break;
                }
                break;
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                up2 up2Var = new up2((Activity) context);
                up2Var.setLayoutParams(new hp9(cn.M(46.0f), cn.M(56.0f)));
                up2Var.setBackground(l8c.d0(553648127, 1, -1));
                return new eo9(up2Var);
            default:
                fk7 fk7Var = (fk7) this.f;
                ek7 ek7Var = new ek7(fk7Var, context, fk7Var.c, (h8c) this.e);
                ek7Var.setDelegate(new ho2((byte) 23));
                return new eo9(ek7Var);
        }
    }

    @Override // zo9
    public final void y(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                up2 up2Var = (up2) vp9Var.a;
                ((nt4) this.e).a(up2Var);
                int i = up2Var.s;
                if (i >= 0 && i < rp2.a().size()) {
                    rp2 rp2Var = (rp2) rp2.a().get(up2Var.s);
                    up2Var.setDrawable(new sp2(rp2Var, false));
                    up2Var.b(rp2Var.equals(((vp2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // zo9
    public final void z(vp9 vp9Var) {
        switch (this.c) {
            case 0:
                nt4 nt4Var = (nt4) this.e;
                nt4Var.d.remove((up2) vp9Var.a);
                break;
        }
    }
}
