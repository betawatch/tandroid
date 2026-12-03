// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class tm2 extends sc9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ tm2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // sc9
    public final int b() {
        switch (this.c) {
            case 0:
                return rm2.a().size();
            default:
                return ((ta7) this.f).N.size();
        }
    }

    @Override // sc9
    public final void t(pd9 pd9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                um2 um2Var = (um2) pd9Var.a;
                rm2 rm2Var = (rm2) rm2.a().get(i);
                boolean z = i == um2Var.s;
                um2Var.setDrawable(new sm2(rm2Var, false));
                um2Var.b(rm2Var.equals(((vm2) callback).b), z);
                um2Var.s = i;
                break;
            default:
                ta7 ta7Var = (ta7) callback;
                ArrayList arrayList = ta7Var.N;
                t87 t87Var = (t87) arrayList.get((b() - 1) - i);
                ld2 ld2Var = (ld2) pd9Var.a;
                o87 j = ta7Var.j(t87Var);
                ld2Var.setInvalidatesParent(j != null);
                ld2Var.z3(t87Var, j, false, false, false, false);
                if (!ta7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !t87Var.n5()) {
                    ta7Var.Q = ld2Var;
                    Point point = ol.q;
                    ld2Var.B3(point.x, point.y);
                    ta7Var.R = t87Var.e1();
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
                um2 um2Var = new um2((Activity) context);
                um2Var.setLayoutParams(new bd9(ol.M(46.0f), ol.M(56.0f)));
                um2Var.setBackground(xtb.f0(553648127, 1, -1));
                return new wb9(um2Var);
            default:
                ta7 ta7Var = (ta7) this.f;
                sa7 sa7Var = new sa7(ta7Var, context, ta7Var.c, (stb) this.e);
                sa7Var.setDelegate(new kj5((byte) 22));
                return new wb9(sa7Var);
        }
    }

    @Override // sc9
    public final void y(pd9 pd9Var) {
        switch (this.c) {
            case 0:
                um2 um2Var = (um2) pd9Var.a;
                ((jn4) this.e).a(um2Var);
                int i = um2Var.s;
                if (i >= 0 && i < rm2.a().size()) {
                    rm2 rm2Var = (rm2) rm2.a().get(um2Var.s);
                    um2Var.setDrawable(new sm2(rm2Var, false));
                    um2Var.b(rm2Var.equals(((vm2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // sc9
    public final void z(pd9 pd9Var) {
        switch (this.c) {
            case 0:
                jn4 jn4Var = (jn4) this.e;
                jn4Var.d.remove((um2) pd9Var.a);
                break;
        }
    }
}
