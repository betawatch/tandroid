// default package

import android.app.Activity;
import android.graphics.Paint;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ex0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fy0 b;

    public /* synthetic */ ex0(fy0 fy0Var, byte b) {
        this.a = b;
        this.b = fy0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        fy0 fy0Var = this.b;
        switch (b) {
            case 0:
                fy0Var.q();
                break;
            case 1:
                if (!fy0Var.e0 && fy0Var.L != 0) {
                    TLRPC.TL_messages_prolongWebView tL_messages_prolongWebView = new TLRPC.TL_messages_prolongWebView();
                    tL_messages_prolongWebView.bot = ij7.s1(fy0Var.I).o1(fy0Var.J);
                    tL_messages_prolongWebView.peer = ij7.s1(fy0Var.I).j1(fy0Var.K);
                    tL_messages_prolongWebView.query_id = fy0Var.L;
                    tL_messages_prolongWebView.silent = false;
                    if (fy0Var.M != 0) {
                        nga.B(fy0Var.I);
                        int i = fy0Var.M;
                        TLRPC.TL_inputReplyToMessage tL_inputReplyToMessage = new TLRPC.TL_inputReplyToMessage();
                        tL_inputReplyToMessage.reply_to_msg_id = i;
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMessage;
                        if (fy0Var.N != 0) {
                            tL_inputReplyToMessage.monoforum_peer_id = ij7.s1(fy0Var.I).j1(fy0Var.N);
                            tL_messages_prolongWebView.reply_to.flags |= 32;
                        }
                        tL_messages_prolongWebView.flags |= 1;
                    } else if (fy0Var.N != 0) {
                        TLRPC.TL_inputReplyToMonoForum tL_inputReplyToMonoForum = new TLRPC.TL_inputReplyToMonoForum();
                        tL_messages_prolongWebView.reply_to = tL_inputReplyToMonoForum;
                        tL_inputReplyToMonoForum.monoforum_peer_id = ij7.s1(fy0Var.I).j1(fy0Var.N);
                        tL_messages_prolongWebView.flags |= 1;
                    }
                    ConnectionsManager.getInstance(fy0Var.I).sendRequest(tL_messages_prolongWebView, new bx0(fy0Var, b2));
                    break;
                }
                break;
            case 2:
                fy0Var.I();
                break;
            case 3:
                fy0Var.x.requestLayout();
                break;
            case 4:
                if (!fy0Var.E.A()) {
                    fy0Var.v();
                    break;
                }
                break;
            case 5:
                fy0Var.z0 = true;
                fy0Var.m(true);
                break;
            case 6:
                fy0Var.w();
                break;
            case 7:
                wx0 wx0Var = fy0Var.x;
                float swipeOffsetY = wx0Var.getSwipeOffsetY();
                Paint paint = fy0Var.Q;
                if (swipeOffsetY > 0.0f) {
                    paint.setAlpha((int) ((1.0f - c4f.a(wx0Var.getSwipeOffsetY() / wx0Var.getHeight(), 0.0f, 1.0f)) * 64.0f));
                } else {
                    paint.setAlpha(64);
                }
                fy0Var.f.invalidate();
                fy0Var.E.l(false, false);
                if (fy0Var.d != null) {
                    float f = (1.0f - (Math.min(wx0Var.getTopActionBarOffsetY(), wx0Var.getTranslationY() - wx0Var.getTopActionBarOffsetY()) / wx0Var.getTopActionBarOffsetY()) > 0.5f ? 1 : 0) * 100.0f;
                    jza jzaVar = fy0Var.d;
                    kza kzaVar = jzaVar.m;
                    if (((float) kzaVar.i) != f) {
                        kzaVar.i = f;
                        jzaVar.h();
                    }
                }
                if (fy0Var.f0) {
                    int i2 = fy0Var.n.bottom;
                } else {
                    wx0Var.getSwipeOffsetY();
                }
                System.currentTimeMillis();
                break;
            case 8:
                fy0Var.E.l(true, false);
                break;
            case 9:
                Activity activity = fy0Var.m0;
                if (activity instanceof LaunchActivity) {
                    ((LaunchActivity) activity).t0(gw1.da(fy0Var.J));
                }
                fy0Var.m(true);
                break;
            case 10:
                xx0 xx0Var = fy0Var.E;
                xx0Var.getClass();
                xx0Var.Q = System.currentTimeMillis();
                xx0Var.v("settings_button_pressed", null);
                break;
            case 11:
                my6.d0(fy0Var.I).z0(fy0Var.J, my6.f2 ? 1 : 0, null);
                break;
            case 12:
                v11.u(fy0Var.getContext(), fi6.M0(2131752868, null));
                break;
            case 13:
                lk9.z0(fy0Var.I, fy0Var.getContext(), new m41(x21.a(fy0Var.getContext()), fy0Var.G), fy0Var.J);
                break;
            case 14:
                fy0.l(fy0Var.I, fy0Var.J, new ex0(fy0Var, (byte) 15));
                break;
            case 15:
                fy0Var.m(false);
                break;
            default:
                fy0Var.m(false);
                break;
        }
    }
}
