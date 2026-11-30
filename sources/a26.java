// default package

import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class a26 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cv1 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ TLRPC.Chat d;

    public /* synthetic */ a26(cv1 cv1Var, long j, TLRPC.Chat chat, byte b) {
        this.a = b;
        this.b = cv1Var;
        this.c = j;
        this.d = chat;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLRPC.Chat chat = this.d;
        long j = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                String str = LaunchActivity.C1;
                e31.b0(cv1Var).I(R.raw.stars_send, sc6.M0(2131744643, null), gl.T2(sc6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
            default:
                e31.b0(cv1Var).I(R.raw.stars_send, sc6.M0(2131744643, null), gl.T2(sc6.G((int) j, "StarsSubscriptionCompletedText", chat.title))).k(true);
                break;
        }
    }
}
