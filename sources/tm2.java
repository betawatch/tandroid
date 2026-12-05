// default package

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.ViewGroup;
import java.util.ArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class tm2 extends yd9 {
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

    @Override // yd9
    public final int b() {
        switch (this.c) {
            case 0:
                return rm2.a().size();
            default:
                return ((eb7) this.f).N.size();
        }
    }

    @Override // yd9
    public final void t(ue9 ue9Var, int i) {
        byte b = this.c;
        KeyEvent.Callback callback = this.f;
        int i2 = 0;
        switch (b) {
            case 0:
                um2 um2Var = (um2) ue9Var.a;
                rm2 rm2Var = (rm2) rm2.a().get(i);
                boolean z = i == um2Var.s;
                um2Var.setDrawable(new sm2(rm2Var, false));
                um2Var.b(rm2Var.equals(((vm2) callback).b), z);
                um2Var.s = i;
                break;
            default:
                eb7 eb7Var = (eb7) callback;
                ArrayList arrayList = eb7Var.N;
                e97 e97Var = (e97) arrayList.get((b() - 1) - i);
                ld2 ld2Var = (ld2) ue9Var.a;
                z87 j = eb7Var.j(e97Var);
                ld2Var.setInvalidatesParent(j != null);
                ld2Var.z3(e97Var, j, false, false, false, false);
                if (!eb7Var.P.i() && arrayList.size() >= 10) {
                    i2 = arrayList.size() % 10;
                }
                if (i == i2 && !e97Var.o5()) {
                    eb7Var.Q = ld2Var;
                    Point point = pl.q;
                    ld2Var.B3(point.x, point.y);
                    eb7Var.R = e97Var.f1();
                    break;
                }
                break;
        }
    }

    @Override // yd9
    public final ue9 x(ViewGroup viewGroup, int i) {
        byte b = this.c;
        Context context = this.d;
        switch (b) {
            case 0:
                um2 um2Var = new um2((Activity) context);
                um2Var.setLayoutParams(new ge9(pl.M(46.0f), pl.M(56.0f)));
                um2Var.setBackground(lvb.f0(553648127, 1, -1));
                return new dd9(um2Var);
            default:
                eb7 eb7Var = (eb7) this.f;
                db7 db7Var = new db7(eb7Var, context, eb7Var.c, (hvb) this.e);
                db7Var.setDelegate(new tj5((byte) 22));
                return new dd9(db7Var);
        }
    }

    @Override // yd9
    public final void y(ue9 ue9Var) {
        switch (this.c) {
            case 0:
                um2 um2Var = (um2) ue9Var.a;
                ((tn4) this.e).a(um2Var);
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

    @Override // yd9
    public final void z(ue9 ue9Var) {
        switch (this.c) {
            case 0:
                tn4 tn4Var = (tn4) this.e;
                tn4Var.d.remove((um2) ue9Var.a);
                break;
        }
    }
}
