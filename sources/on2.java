// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class on2 extends jg9 {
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

    @Override // jg9
    public final int b() {
        switch (this.c) {
            case 0:
                return mn2.a().size();
            default:
                return ((cd7) this.f).N.size();
        }
    }

    @Override // jg9
    public final void t(fh9 fh9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                pn2 pn2Var = (pn2) fh9Var.a;
                mn2 mn2Var = (mn2) mn2.a().get(i);
                boolean z = i == pn2Var.s;
                pn2Var.setDrawable(new nn2(mn2Var, false));
                pn2Var.b(mn2Var.equals(((qn2) callback).b), z);
                pn2Var.s = i;
                break;
            default:
                cd7 cd7Var = (cd7) callback;
                ArrayList arrayList = cd7Var.N;
                bb7 bb7Var = (bb7) arrayList.get((b() - 1) - i);
                yd2 yd2Var = (yd2) fh9Var.a;
                wa7 j = cd7Var.j(bb7Var);
                yd2Var.setInvalidatesParent(j != null);
                yd2Var.B3(bb7Var, j, false, false, false, false);
                if (!cd7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !bb7Var.r5()) {
                    cd7Var.Q = yd2Var;
                    Point point = bm.q;
                    yd2Var.D3(point.x, point.y);
                    cd7Var.R = bb7Var.f1();
                    break;
                }
                break;
        }
    }

    @Override // jg9
    public final fh9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                pn2 pn2Var = new pn2((Activity) context);
                pn2Var.setLayoutParams(new rg9(bm.M(46.0f), bm.M(56.0f)));
                pn2Var.setBackground(eyb.c0(553648127, 1, -1));
                return new of9(pn2Var);
            default:
                cd7 cd7Var = (cd7) this.f;
                bd7 bd7Var = new bd7(cd7Var, context, cd7Var.c, (ayb) this.e);
                bd7Var.setDelegate(new am5((byte) 22));
                return new of9(bd7Var);
        }
    }

    @Override // jg9
    public final void y(fh9 fh9Var) {
        switch (this.c) {
            case 0:
                pn2 pn2Var = (pn2) fh9Var.a;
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

    @Override // jg9
    public final void z(fh9 fh9Var) {
        switch (this.c) {
            case 0:
                po4 po4Var = (po4) this.e;
                po4Var.d.remove((pn2) fh9Var.a);
                break;
        }
    }
}
