// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class um2 extends sc9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ um2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // sc9
    public final int b() {
        switch (this.c) {
            case 0:
                return sm2.a().size();
            default:
                return ((ua7) this.f).N.size();
        }
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                vm2 vm2Var = (vm2) pd9Var.a;
                sm2 sm2Var = (sm2) sm2.a().get(i);
                boolean z = i == vm2Var.s;
                vm2Var.setDrawable(new tm2(sm2Var, false));
                vm2Var.b(sm2Var.equals(((wm2) callback).b), z);
                vm2Var.s = i;
                break;
            default:
                ua7 ua7Var = (ua7) callback;
                ArrayList arrayList = ua7Var.N;
                u87 u87Var = (u87) arrayList.get((b() - 1) - i);
                md2 md2Var = (md2) pd9Var.a;
                p87 j = ua7Var.j(u87Var);
                md2Var.setInvalidatesParent(j != null);
                md2Var.z3(u87Var, j, false, false, false, false);
                if (!ua7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !u87Var.o5()) {
                    ua7Var.Q = md2Var;
                    Point point = pl.q;
                    md2Var.B3(point.x, point.y);
                    ua7Var.R = u87Var.f1();
                    break;
                }
                break;
        }
    }

    @Override // sc9
    public final pd9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                vm2 vm2Var = new vm2((Activity) context);
                vm2Var.setLayoutParams(new bd9(pl.M(46.0f), pl.M(56.0f)));
                vm2Var.setBackground(wtb.f0(553648127, 1, -1));
                return new wb9(vm2Var);
            default:
                ua7 ua7Var = (ua7) this.f;
                ta7 ta7Var = new ta7(ua7Var, context, ua7Var.c, (stb) this.e);
                ta7Var.setDelegate(new lj5((byte) 22));
                return new wb9(ta7Var);
        }
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        switch (this.c) {
            case 0:
                vm2 vm2Var = (vm2) pd9Var.a;
                ((kn4) this.e).a(vm2Var);
                int i = vm2Var.s;
                if (i >= 0 && i < sm2.a().size()) {
                    sm2 sm2Var = (sm2) sm2.a().get(vm2Var.s);
                    vm2Var.setDrawable(new tm2(sm2Var, false));
                    vm2Var.b(sm2Var.equals(((wm2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // sc9
    public final void z(pd9 pd9Var) {
        switch (this.c) {
            case 0:
                kn4 kn4Var = (kn4) this.e;
                kn4Var.d.remove((vm2) pd9Var.a);
                break;
        }
    }
}
