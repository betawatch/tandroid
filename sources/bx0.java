// default package

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class bx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cy0 b;

    public /* synthetic */ bx0(cy0 cy0Var, byte b) {
        this.a = b;
        this.b = cy0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        cy0 cy0Var = this.b;
        switch (b) {
            case 0:
                cy0Var.q();
                break;
            case 1:
                if (!cy0Var.h0 && cy0Var.O != 0) {
                    zce zceVar = new zce();
                    zceVar.bot = gg7.w1(cy0Var.L).s1(cy0Var.M);
                    zceVar.peer = gg7.w1(cy0Var.L).n1(cy0Var.N);
                    zceVar.query_id = cy0Var.O;
                    zceVar.silent = false;
                    if (cy0Var.P != 0) {
                        hba.B(cy0Var.L);
                        int i = cy0Var.P;
                        n5c n5cVar = new n5c();
                        n5cVar.reply_to_msg_id = i;
                        zceVar.reply_to = n5cVar;
                        if (cy0Var.Q != 0) {
                            n5cVar.monoforum_peer_id = gg7.w1(cy0Var.L).n1(cy0Var.Q);
                            zceVar.reply_to.flags |= 32;
                        }
                    } else if (cy0Var.Q != 0) {
                        t5c t5cVar = new t5c();
                        zceVar.reply_to = t5cVar;
                        t5cVar.monoforum_peer_id = gg7.w1(cy0Var.L).n1(cy0Var.Q);
                    }
                    ConnectionsManager.getInstance(cy0Var.L).sendRequest(zceVar, new yw0(cy0Var, r2));
                    break;
                }
                break;
            case 2:
                cy0Var.I();
                break;
            case 3:
                cy0Var.x.requestLayout();
                break;
            case 4:
                if (!cy0Var.H.A()) {
                    cy0Var.v();
                    break;
                }
                break;
            case 5:
                cy0Var.C0 = true;
                cy0Var.m(true);
                break;
            case 6:
                cy0Var.w();
                break;
            case 7:
                tx0 tx0Var = cy0Var.x;
                float swipeOffsetY = tx0Var.getSwipeOffsetY();
                Paint paint = cy0Var.T;
                if (swipeOffsetY > 0.0f) {
                    paint.setAlpha((int) ((1.0f - o3i.a(tx0Var.getSwipeOffsetY() / tx0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                cy0Var.f.invalidate();
                cy0Var.H.l(false, false);
                if (cy0Var.d != null) {
                    float f = (1.0f - (Math.min(tx0Var.getTopActionBarOffsetY(), tx0Var.getTranslationY() - tx0Var.getTopActionBarOffsetY()) / tx0Var.getTopActionBarOffsetY()) <= 0.5f ? (byte) 0 : (byte) 1) * 100.0f;
                    ata ataVar = cy0Var.d;
                    bta btaVar = ataVar.m;
                    if (((float) btaVar.i) != f) {
                        btaVar.i = f;
                        ataVar.h();
                    }
                }
                if (cy0Var.i0) {
                    int i2 = cy0Var.n.bottom;
                } else {
                    tx0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                break;
            case 8:
                cy0Var.H.l(true, false);
                break;
            case 9:
                Activity activity = cy0Var.p0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).u0(wu1.ra(cy0Var.M));
                }
                cy0Var.m(true);
                break;
            case 10:
                ux0 ux0Var = cy0Var.H;
                ux0Var.getClass();
                ux0Var.T = System.currentTimeMillis();
                ux0Var.v("settings_button_pressed", null);
                break;
            case 11:
                cw6.e0(cy0Var.L).A0(cy0Var.M, cw6.i2 ? 1 : 0, null);
                break;
            case 12:
                j4h.u(cy0Var.getContext(), rf6.M0(2131752836, null));
                break;
            case 13:
                bg9.z0(cy0Var.L, cy0Var.getContext(), new j41(w21.a(cy0Var.getContext()), cy0Var.J), cy0Var.M);
                break;
            case 14:
                cy0.l(cy0Var.L, cy0Var.M, new bx0(cy0Var, (byte) 15));
                break;
            case 15:
                cy0Var.m(false);
                break;
            default:
                cy0Var.m(false);
                break;
        }
    }
}
