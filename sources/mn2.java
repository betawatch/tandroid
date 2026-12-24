// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class mn2 extends gi9 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ mn2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // gi9
    public final int b() {
        switch (this.c) {
            case 0:
                return kn2.a().size();
            default:
                return ((fe7) this.f).N.size();
        }
    }

    @Override // gi9
    public final void t(cj9 cj9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                nn2 nn2Var = (nn2) cj9Var.a;
                kn2 kn2Var = (kn2) kn2.a().get(i);
                boolean z = i == nn2Var.s;
                nn2Var.setDrawable(new ln2(kn2Var, false));
                nn2Var.b(kn2Var.equals(((on2) callback).b), z);
                nn2Var.s = i;
                break;
            default:
                fe7 fe7Var = (fe7) callback;
                ArrayList arrayList = fe7Var.N;
                fc7 fc7Var = (fc7) arrayList.get((b() - 1) - i);
                yd2 yd2Var = (yd2) cj9Var.a;
                ac7 j = fe7Var.j(fc7Var);
                yd2Var.setInvalidatesParent(j != null);
                yd2Var.K3(fc7Var, j, false, false, false);
                if (!fe7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !fc7Var.z5()) {
                    fe7Var.Q = yd2Var;
                    Point point = bm.q;
                    yd2Var.N3(point.x, point.y);
                    fe7Var.R = fc7Var.i1();
                    break;
                }
                break;
        }
    }

    @Override // gi9
    public final cj9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                nn2 nn2Var = new nn2((Activity) context);
                nn2Var.setLayoutParams(new oi9(bm.M(46.0f), bm.M(56.0f)));
                nn2Var.setBackground(p0c.d0(553648127, 1, -1));
                return new lh9(nn2Var);
            default:
                fe7 fe7Var = (fe7) this.f;
                ee7 ee7Var = new ee7(fe7Var, context, fe7Var.c, (k0c) this.e);
                ee7Var.setDelegate(new nm5((byte) 22));
                return new lh9(ee7Var);
        }
    }

    @Override // gi9
    public final void y(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                nn2 nn2Var = (nn2) cj9Var.a;
                ((no4) this.e).a(nn2Var);
                int i = nn2Var.s;
                if (i >= 0 && i < kn2.a().size()) {
                    kn2 kn2Var = (kn2) kn2.a().get(nn2Var.s);
                    nn2Var.setDrawable(new ln2(kn2Var, false));
                    nn2Var.b(kn2Var.equals(((on2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // gi9
    public final void z(cj9 cj9Var) {
        switch (this.c) {
            case 0:
                no4 no4Var = (no4) this.e;
                no4Var.d.remove((nn2) cj9Var.a);
                break;
        }
    }
}
