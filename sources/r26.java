// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class r26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w26 b;
    public final /* synthetic */ TLRPC.TL_chatInviteJoinResultWebView c;
    public final /* synthetic */ long d;

    public /* synthetic */ r26(w26 w26Var, TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView, long j, byte b) {
        this.a = b;
        this.b = w26Var;
        this.c = tL_chatInviteJoinResultWebView;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.TL_chatInviteJoinResultWebView tL_chatInviteJoinResultWebView = this.c;
        w26 w26Var = this.b;
        switch (b) {
            case 0:
                mj7.s1(w26Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(w26Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                break;
            default:
                mj7.s1(w26Var.a).k4(tL_chatInviteJoinResultWebView.users, false);
                kr0.b(w26Var.a).c(this.d, tL_chatInviteJoinResultWebView.bot_id, tL_chatInviteJoinResultWebView.query_id, false);
                break;
        }
    }
}
