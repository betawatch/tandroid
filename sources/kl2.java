// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class kl2 extends vb9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ kl2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // vb9
    public final int b() {
        switch (this.c) {
            case 0:
                return il2.a().size();
            default:
                return ((w97) this.f).Q.size();
        }
    }

    @Override // vb9
    public final void t(rc9 rc9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                ll2 ll2Var = (ll2) rc9Var.a;
                il2 il2Var = (il2) il2.a().get(i);
                boolean z = i == ll2Var.s;
                ll2Var.setDrawable(new jl2(il2Var, false));
                ll2Var.b(il2Var.equals(((ml2) callback).b), z);
                ll2Var.s = i;
                break;
            default:
                w97 w97Var = (w97) callback;
                ArrayList arrayList = w97Var.Q;
                z77 z77Var = (z77) arrayList.get((b() - 1) - i);
                hc2 hc2Var = (hc2) rc9Var.a;
                u77 j = w97Var.j(z77Var);
                hc2Var.setInvalidatesParent(j != null);
                hc2Var.O3(z77Var, j, false, false, false);
                if (!w97Var.S.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !z77Var.D5()) {
                    w97Var.T = hc2Var;
                    Point point = pm.q;
                    hc2Var.R3(point.x, point.y);
                    w97Var.U = z77Var.j1();
                    break;
                }
                break;
        }
    }

    @Override // vb9
    public final rc9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                ll2 ll2Var = new ll2((Activity) context);
                ll2Var.setLayoutParams(new dc9(pm.M(46.0f), pm.M(56.0f)));
                ll2Var.setBackground(ave.d0(553648127, 1, -1));
                return new bb9(ll2Var);
            default:
                w97 w97Var = (w97) this.f;
                v97 v97Var = new v97(w97Var, context, w97Var.c, (wue) this.e);
                v97Var.setDelegate(new qci((byte) 23));
                return new bb9(v97Var);
        }
    }

    @Override // vb9
    public final void y(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                ll2 ll2Var = (ll2) rc9Var.a;
                ((xm4) this.e).a(ll2Var);
                int i = ll2Var.s;
                if (i >= 0 && i < il2.a().size()) {
                    il2 il2Var = (il2) il2.a().get(ll2Var.s);
                    ll2Var.setDrawable(new jl2(il2Var, false));
                    ll2Var.b(il2Var.equals(((ml2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // vb9
    public final void z(rc9 rc9Var) {
        switch (this.c) {
            case 0:
                xm4 xm4Var = (xm4) this.e;
                xm4Var.d.remove((ll2) rc9Var.a);
                break;
        }
    }
}
