// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class cn2 extends mf9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ cn2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // mf9
    public final int b() {
        switch (this.c) {
            case 0:
                return an2.a().size();
            default:
                return ((pc7) this.f).N.size();
        }
    }

    @Override // mf9
    public final void t(ig9 ig9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                dn2 dn2Var = (dn2) ig9Var.a;
                an2 an2Var = (an2) an2.a().get(i);
                boolean z = i == dn2Var.s;
                dn2Var.setDrawable(new bn2(an2Var, false));
                dn2Var.b(an2Var.equals(((en2) callback).b), z);
                dn2Var.s = i;
                break;
            default:
                pc7 pc7Var = (pc7) callback;
                ArrayList arrayList = pc7Var.N;
                pa7 pa7Var = (pa7) arrayList.get((b() - 1) - i);
                vd2 vd2Var = (vd2) ig9Var.a;
                ka7 j = pc7Var.j(pa7Var);
                vd2Var.setInvalidatesParent(j != null);
                vd2Var.w3(pa7Var, j, false, false, false, false);
                if (!pc7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !pa7Var.o5()) {
                    pc7Var.Q = vd2Var;
                    Point point = bm.q;
                    vd2Var.y3(point.x, point.y);
                    pc7Var.R = pa7Var.f1();
                    break;
                }
                break;
        }
    }

    @Override // mf9
    public final ig9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                dn2 dn2Var = new dn2((Activity) context);
                dn2Var.setLayoutParams(new uf9(bm.M(46.0f), bm.M(56.0f)));
                dn2Var.setBackground(nwb.f0(553648127, 1, -1));
                return new re9(dn2Var);
            default:
                pc7 pc7Var = (pc7) this.f;
                oc7 oc7Var = new oc7(pc7Var, context, pc7Var.c, (iwb) this.e);
                oc7Var.setDelegate(new dl5((byte) 22));
                return new re9(oc7Var);
        }
    }

    @Override // mf9
    public final void y(ig9 ig9Var) {
        switch (this.c) {
            case 0:
                dn2 dn2Var = (dn2) ig9Var.a;
                ((zn4) this.e).a(dn2Var);
                int i = dn2Var.s;
                if (i >= 0 && i < an2.a().size()) {
                    an2 an2Var = (an2) an2.a().get(dn2Var.s);
                    dn2Var.setDrawable(new bn2(an2Var, false));
                    dn2Var.b(an2Var.equals(((en2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // mf9
    public final void z(ig9 ig9Var) {
        switch (this.c) {
            case 0:
                zn4 zn4Var = (zn4) this.e;
                zn4Var.d.remove((dn2) ig9Var.a);
                break;
        }
    }
}
