// default package

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uw0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vx0 b;

    public /* synthetic */ uw0(vx0 vx0Var, byte b) {
        this.a = b;
        this.b = vx0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        vx0 vx0Var = this.b;
        switch (b) {
            case 0:
                vx0Var.q();
                break;
            case 1:
                if (!vx0Var.e0 && vx0Var.L != 0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = ah7.s1(vx0Var.I).o1(vx0Var.J);
                    tL_messages_prolongWebView.peer = ah7.s1(vx0Var.I).j1(vx0Var.K);
                    tL_messages_prolongWebView.query_id = vx0Var.L;
                    tL_messages_prolongWebView.silent = false;
                    if (vx0Var.M != 0) {
                        dda.B(vx0Var.I);
                        int i = vx0Var.M;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (vx0Var.N != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = ah7.s1(vx0Var.I).j1(vx0Var.N);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (vx0Var.N != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = ah7.s1(vx0Var.I).j1(vx0Var.N);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    ConnectionsManager.getInstance(vx0Var.I).sendRequest(tL_messages_prolongWebView, new rw0(vx0Var, b2));
                    break;
                }
                break;
            case 2:
                vx0Var.I();
                break;
            case 3:
                vx0Var.x.requestLayout();
                break;
            case 4:
                if (!vx0Var.E.A()) {
                    vx0Var.v();
                    break;
                }
                break;
            case 5:
                vx0Var.z0 = true;
                vx0Var.m(true);
                break;
            case 6:
                vx0Var.w();
                break;
            case 7:
                mx0 mx0Var = vx0Var.x;
                float swipeOffsetY = mx0Var.getSwipeOffsetY();
                Paint paint = vx0Var.Q;
                if (swipeOffsetY > 0.0f) {
                    paint.setAlpha((int) ((1.0f - yze.a(mx0Var.getSwipeOffsetY() / mx0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                vx0Var.f.invalidate();
                vx0Var.E.l(false, false);
                if (vx0Var.d != null) {
                    float f = (1.0f - (Math.min(mx0Var.getTopActionBarOffsetY(), mx0Var.getTranslationY() - mx0Var.getTopActionBarOffsetY()) / mx0Var.getTopActionBarOffsetY()) > 0.5f ? 1 : 0) * 100.0f;
                    nva nvaVar = vx0Var.d;
                    ova ovaVar = nvaVar.m;
                    if (((float) ovaVar.i) != f) {
                        ovaVar.i = f;
                        nvaVar.h();
                    }
                }
                if (vx0Var.f0) {
                    int i2 = vx0Var.n.bottom;
                } else {
                    mx0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                break;
            case 8:
                vx0Var.E.l(true, false);
                break;
            case 9:
                Activity activity = vx0Var.m0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).t0(cw1.ga(vx0Var.J));
                }
                vx0Var.m(true);
                break;
            case 10:
                nx0 nx0Var = vx0Var.E;
                nx0Var.getClass();
                nx0Var.Q = System.currentTimeMillis();
                nx0Var.v("settings_button_pressed", null);
                break;
            case 11:
                iw6.d0(vx0Var.I).z0(vx0Var.J, iw6.f2 ? 1 : 0, null);
                break;
            case 12:
                l11.u(vx0Var.getContext(), qf6.M0(2131752866, null));
                break;
            case 13:
                yg9.z0(vx0Var.I, vx0Var.getContext(), new c41(n21.a(vx0Var.getContext()), vx0Var.G), vx0Var.J);
                break;
            case 14:
                vx0.l(vx0Var.I, vx0Var.J, new uw0(vx0Var, (byte) 15));
                break;
            case 15:
                vx0Var.m(false);
                break;
            default:
                vx0Var.m(false);
                break;
        }
    }
}
