// default package

import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p30 b;
    public final /* synthetic */ g16 c;

    public /* synthetic */ k20(p30 p30Var, g16 g16Var, byte b) {
        this.a = b;
        this.b = p30Var;
        this.c = g16Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        g16 g16Var = this.c;
        p30 p30Var = this.b;
        switch (b) {
            case 0:
                g16Var.v();
                p30Var.F0(1);
                break;
            case 1:
                g16Var.v();
                p30Var.F0(2);
                break;
            case 2:
                g16Var.v();
                p30Var.F0(4);
                break;
            case 3:
                g16Var.v();
                p30Var.F0(7);
                break;
            default:
                p30Var.K0(true);
                xu2.u(null, 2131753898, new j41((FrameLayout) p30Var.b, p30Var.H0), R.raw.saved_messages, 36);
                g16Var.v();
                break;
        }
    }
}
