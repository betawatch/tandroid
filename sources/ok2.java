// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ok2 extends d89 {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Context d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ KeyEvent.Callback f;

    public /* synthetic */ ok2(KeyEvent.Callback callback, Context context, Object obj, byte b) {
        this.c = b;
        this.f = callback;
        this.d = context;
        this.e = obj;
    }

    @Override // d89
    public final int b() {
        switch (this.c) {
            case 0:
                return mk2.a().size();
            default:
                return ((h77) this.f).Q.size();
        }
    }

    @Override // d89
    public final void t(z89 z89Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                pk2 pk2Var = (pk2) z89Var.a;
                mk2 mk2Var = (mk2) mk2.a().get(i);
                boolean z = i == pk2Var.s;
                pk2Var.setDrawable(new nk2(mk2Var, false));
                pk2Var.b(mk2Var.equals(((qk2) callback).b), z);
                pk2Var.s = i;
                break;
            default:
                h77 h77Var = (h77) callback;
                ArrayList arrayList = h77Var.Q;
                n57 n57Var = (n57) arrayList.get((b() - 1) - i);
                nb2 nb2Var = (nb2) z89Var.a;
                i57 j = h77Var.j(n57Var);
                nb2Var.setInvalidatesParent(j != null);
                nb2Var.O3(n57Var, j, false, false, false);
                if (!h77Var.S.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !n57Var.D5()) {
                    h77Var.T = nb2Var;
                    Point point = pm.q;
                    nb2Var.R3(point.x, point.y);
                    h77Var.U = n57Var.j1();
                    break;
                }
                break;
        }
    }

    @Override // d89
    public final z89 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                pk2 pk2Var = new pk2((Activity) context);
                pk2Var.setLayoutParams(new l89(pm.M(46.0f), pm.M(56.0f)));
                pk2Var.setBackground(eve.d0(553648127, 1, -1));
                return new k79(pk2Var);
            default:
                h77 h77Var = (h77) this.f;
                g77 g77Var = new g77(h77Var, context, h77Var.c, (ave) this.e);
                g77Var.setDelegate(new kci((byte) 23));
                return new k79(g77Var);
        }
    }

    @Override // d89
    public final void y(z89 z89Var) {
        switch (this.c) {
            case 0:
                pk2 pk2Var = (pk2) z89Var.a;
                ((dl4) this.e).a(pk2Var);
                int i = pk2Var.s;
                if (i >= 0 && i < mk2.a().size()) {
                    mk2 mk2Var = (mk2) mk2.a().get(pk2Var.s);
                    pk2Var.setDrawable(new nk2(mk2Var, false));
                    pk2Var.b(mk2Var.equals(((qk2) this.f).b), false);
                    break;
                }
                break;
        }
    }

    @Override // d89
    public final void z(z89 z89Var) {
        switch (this.c) {
            case 0:
                dl4 dl4Var = (dl4) this.e;
                dl4Var.d.remove((pk2) z89Var.a);
                break;
        }
    }
}
