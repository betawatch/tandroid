// default package

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class my0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nz0 b;

    public /* synthetic */ my0(nz0 nz0Var, byte b) {
        this.a = b;
        this.b = nz0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nz0 nz0Var = this.b;
        switch (b) {
            case 0:
                nz0Var.q();
                break;
            case 1:
                if (!nz0Var.h0 && nz0Var.O != 0) {
                    d9d d9dVar = new d9d();
                    d9dVar.bot = kq7.w1(nz0Var.L).s1(nz0Var.M);
                    d9dVar.peer = kq7.w1(nz0Var.L).n1(nz0Var.N);
                    d9dVar.query_id = nz0Var.O;
                    d9dVar.silent = false;
                    if (nz0Var.P != 0) {
                        wpa.B(nz0Var.L);
                        int i = nz0Var.P;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        d9dVar.reply_to = tL_inputReplyToMessage;
                        if (nz0Var.Q != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = kq7.w1(nz0Var.L).n1(nz0Var.Q);
                            d9dVar.reply_to.flags |= 32;
                        }
                    } else if (nz0Var.Q != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        d9dVar.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = kq7.w1(nz0Var.L).n1(nz0Var.Q);
                    }
                    ConnectionsManager.getInstance(nz0Var.L).sendRequest(d9dVar, new jy0(nz0Var, r2));
                    break;
                }
                break;
            case 2:
                nz0Var.I();
                break;
            case 3:
                nz0Var.x.requestLayout();
                break;
            case 4:
                if (!nz0Var.H.A()) {
                    nz0Var.v();
                    break;
                }
                break;
            case 5:
                nz0Var.C0 = true;
                nz0Var.m(true);
                break;
            case 6:
                nz0Var.w();
                break;
            case 7:
                ez0 ez0Var = nz0Var.x;
                float swipeOffsetY = ez0Var.getSwipeOffsetY();
                Paint paint = nz0Var.T;
                if (swipeOffsetY > 0.0f) {
                    paint.setAlpha((int) ((1.0f - x0h.a(ez0Var.getSwipeOffsetY() / ez0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                nz0Var.f.invalidate();
                nz0Var.H.l(false, false);
                if (nz0Var.d != null) {
                    float f = (1.0f - (Math.min(ez0Var.getTopActionBarOffsetY(), ez0Var.getTranslationY() - ez0Var.getTopActionBarOffsetY()) / ez0Var.getTopActionBarOffsetY()) <= 0.5f ? (byte) 0 : (byte) 1) * 100.0f;
                    z8b z8bVar = nz0Var.d;
                    a9b a9bVar = z8bVar.m;
                    if (((float) a9bVar.i) != f) {
                        a9bVar.i = f;
                        z8bVar.h();
                    }
                }
                if (nz0Var.i0) {
                    int i2 = nz0Var.n.bottom;
                } else {
                    ez0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                break;
            case 8:
                nz0Var.H.l(true, false);
                break;
            case 9:
                Activity activity = nz0Var.p0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).u0(rx1.ra(nz0Var.M));
                }
                nz0Var.m(true);
                break;
            case 10:
                fz0 fz0Var = nz0Var.H;
                fz0Var.getClass();
                fz0Var.T = System.currentTimeMillis();
                fz0Var.v("settings_button_pressed", null);
                break;
            case 11:
                q57.e0(nz0Var.L).A0(nz0Var.M, q57.i2 ? 1 : 0, null);
                break;
            case 12:
                g31.u(nz0Var.getContext(), qo6.M0(2131752836, null));
                break;
            case 13:
                zs9.A0(nz0Var.L, nz0Var.getContext(), new x51(j41.a(nz0Var.getContext()), nz0Var.J), nz0Var.M);
                break;
            case 14:
                nz0.l(nz0Var.L, nz0Var.M, new my0(nz0Var, (byte) 15));
                break;
            case 15:
                nz0Var.m(false);
                break;
            default:
                nz0Var.m(false);
                break;
        }
    }
}
