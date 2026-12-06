// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class g20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l30 b;
    public final /* synthetic */ sy5 c;

    public /* synthetic */ g20(l30 l30Var, sy5 sy5Var, byte b) {
        this.a = b;
        this.b = l30Var;
        this.c = sy5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sy5 sy5Var = this.c;
        l30 l30Var = this.b;
        switch (b) {
            case 0:
                sy5Var.v();
                l30Var.E0(1);
                break;
            case 1:
                sy5Var.v();
                l30Var.E0(2);
                break;
            case 2:
                sy5Var.v();
                l30Var.E0(4);
                break;
            case 3:
                sy5Var.v();
                l30Var.E0(7);
                break;
            default:
                l30Var.J0(true);
                gu2.u(null, 2131753897, new h41((FrameLayout) l30Var.b, l30Var.H0), R.raw.saved_messages, 36);
                sy5Var.v();
                break;
        }
    }
}
