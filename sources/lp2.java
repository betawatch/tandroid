// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class lp2 extends to9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ lp2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // to9
    public final int b() {
        switch (this.c) {
            case 0:
                return jp2.a().size();
            default:
                return ((vj7) this.f).Q.size();
        }
    }

    @Override // to9
    public final void t(pp9 pp9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                mp2 mp2Var = (mp2) pp9Var.a;
                jp2 jp2Var = (jp2) jp2.a().get(i);
                boolean z = i == mp2Var.s;
                mp2Var.setDrawable(new kp2(jp2Var, false));
                mp2Var.b(jp2Var.equals(((np2) callback).b), z);
                mp2Var.s = i;
                break;
            default:
                vj7 vj7Var = (vj7) callback;
                ArrayList arrayList = vj7Var.Q;
                vh7 vh7Var = (vh7) arrayList.get((b() - 1) - i);
                wf2 wf2Var = (wf2) pp9Var.a;
                qh7 j = vj7Var.j(vh7Var);
                wf2Var.setInvalidatesParent(j != null);
                wf2Var.M3(vh7Var, j, false, false, false);
                if (!vj7Var.S.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !vh7Var.B5()) {
                    vj7Var.T = wf2Var;
                    Point point = an.q;
                    wf2Var.P3(point.x, point.y);
                    vj7Var.U = vh7Var.i1();
                    break;
                }
                break;
        }
    }

    @Override // to9
    public final pp9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                mp2 mp2Var = new mp2((Activity) context);
                mp2Var.setLayoutParams(new bp9(an.M(46.0f), an.M(56.0f)));
                mp2Var.setBackground(ord.d0(553648127, 1, -1));
                return new yn9(mp2Var);
            default:
                vj7 vj7Var = (vj7) this.f;
                uj7 uj7Var = new uj7(vj7Var, context, vj7Var.c, (krd) this.e);
                uj7Var.setDelegate(new zn2((byte) 23));
                return new yn9(uj7Var);
        }
    }

    @Override // to9
    public final void y(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                mp2 mp2Var = (mp2) pp9Var.a;
                ((gt4) this.e).a(mp2Var);
                int i = mp2Var.s;
                if (i >= 0 && i < jp2.a().size()) {
                    jp2 jp2Var = (jp2) jp2.a().get(mp2Var.s);
                    mp2Var.setDrawable(new kp2(jp2Var, false));
                    mp2Var.b(jp2Var.equals(((np2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // to9
    public final void z(pp9 pp9Var) {
        switch (this.c) {
            case 0:
                gt4 gt4Var = (gt4) this.e;
                gt4Var.d.remove((mp2) pp9Var.a);
                break;
        }
    }
}
