// default package

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class mx0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ny0 b;

    public /* synthetic */ mx0(ny0 ny0Var, byte b) {
        this.a = b;
        this.b = ny0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ny0 ny0Var = this.b;
        switch (b) {
            case 0:
                ny0Var.q();
                break;
            case 1:
                if (!ny0Var.h0 && ny0Var.O != 0) {
                    b1e b1eVar = new b1e();
                    b1eVar.bot = gj7.w1(ny0Var.L).s1(ny0Var.M);
                    b1eVar.peer = gj7.w1(ny0Var.L).n1(ny0Var.N);
                    b1eVar.query_id = ny0Var.O;
                    b1eVar.silent = false;
                    if (ny0Var.P != 0) {
                        vfa.B(ny0Var.L);
                        int i = ny0Var.P;
                        v6c v6cVar = new v6c();
                        v6cVar.reply_to_msg_id = i;
                        b1eVar.reply_to = v6cVar;
                        if (ny0Var.Q != 0) {
                            v6cVar.monoforum_peer_id = gj7.w1(ny0Var.L).n1(ny0Var.Q);
                            b1eVar.reply_to.flags |= 32;
                        }
                    } else if (ny0Var.Q != 0) {
                        b7c b7cVar = new b7c();
                        b1eVar.reply_to = b7cVar;
                        b7cVar.monoforum_peer_id = gj7.w1(ny0Var.L).n1(ny0Var.Q);
                    }
                    ConnectionsManager.getInstance(ny0Var.L).sendRequest(b1eVar, new jx0(ny0Var, r2));
                    break;
                }
                break;
            case 2:
                ny0Var.I();
                break;
            case 3:
                ny0Var.x.requestLayout();
                break;
            case 4:
                if (!ny0Var.H.A()) {
                    ny0Var.v();
                    break;
                }
                break;
            case 5:
                ny0Var.C0 = true;
                ny0Var.m(true);
                break;
            case 6:
                ny0Var.w();
                break;
            case 7:
                ey0 ey0Var = ny0Var.x;
                float swipeOffsetY = ey0Var.getSwipeOffsetY();
                Paint paint = ny0Var.T;
                if (swipeOffsetY > 0.0f) {
                    paint.setAlpha((int) ((1.0f - trh.a(ey0Var.getSwipeOffsetY() / ey0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                ny0Var.f.invalidate();
                ny0Var.H.l(false, false);
                if (ny0Var.d != null) {
                    float f = (1.0f - (Math.min(ey0Var.getTopActionBarOffsetY(), ey0Var.getTranslationY() - ey0Var.getTopActionBarOffsetY()) / ey0Var.getTopActionBarOffsetY()) <= 0.5f ? (byte) 0 : (byte) 1) * 100.0f;
                    xxa xxaVar = ny0Var.d;
                    yxa yxaVar = xxaVar.m;
                    if (((float) yxaVar.i) != f) {
                        yxaVar.i = f;
                        xxaVar.h();
                    }
                }
                if (ny0Var.i0) {
                    int i2 = ny0Var.n.bottom;
                } else {
                    ey0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                break;
            case 8:
                ny0Var.H.l(true, false);
                break;
            case 9:
                Activity activity = ny0Var.p0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).u0(yv1.ra(ny0Var.M));
                }
                ny0Var.m(true);
                break;
            case 10:
                fy0 fy0Var = ny0Var.H;
                fy0Var.getClass();
                fy0Var.T = System.currentTimeMillis();
                fy0Var.v("settings_button_pressed", null);
                break;
            case 11:
                sy6.e0(ny0Var.L).A0(ny0Var.M, sy6.i2 ? 1 : 0, null);
                break;
            case 12:
                e21.u(ny0Var.getContext(), ki6.M0(2131752836, null));
                break;
            case 13:
                uj9.A0(ny0Var.L, ny0Var.getContext(), new u41(h31.a(ny0Var.getContext()), ny0Var.J), ny0Var.M);
                break;
            case 14:
                ny0.l(ny0Var.L, ny0Var.M, new mx0(ny0Var, (byte) 15));
                break;
            case 15:
                ny0Var.m(false);
                break;
            default:
                ny0Var.m(false);
                break;
        }
    }
}
