// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa2 implements nd, uj7, ch6, rj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua2 b;

    public /* synthetic */ oa2(ua2 ua2Var, byte b) {
        this.a = b;
        this.b = ua2Var;
    }

    @Override // ch6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        ua2 ua2Var = this.b;
        TLRPC.ChatFull chatFull = ua2Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        ua2Var.u0(false, true);
        ua2Var.getMessagesController().e3(0, ua2Var.w0, true);
    }

    @Override // rj7
    public final void g(boolean z) {
        boolean Q1 = pl.Q1();
        int i = rt7.s;
        ua2 ua2Var = this.b;
        if (Q1) {
            ua2Var.getNotificationCenter().k(i, Long.valueOf(-ua2Var.w0));
        } else {
            ua2Var.getNotificationCenter().k(i, new Object[0]);
        }
        ua2Var.finishFragment();
        ua2Var.getNotificationCenter().k(rt7.L2, Long.valueOf(-ua2Var.x0.id), null, ua2Var.x0, Boolean.valueOf(z));
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        ua2 ua2Var = this.b;
        switch (b) {
            case 0:
                ua2Var.o0();
                break;
            case 1:
                ua2Var.finishFragment();
                break;
            case 2:
                ua2Var.o0();
                break;
            default:
                ua2Var.finishFragment();
                break;
        }
    }

    @Override // uj7
    public final void run(long j) {
        byte b = this.a;
        ua2 ua2Var = this.b;
        switch (b) {
            case 4:
                ua2Var.y0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    ua2Var.w0 = j;
                    ua2Var.x0 = ua2Var.getMessagesController().M0(Long.valueOf(j));
                    ua2Var.O0 = false;
                    TLRPC.ChatFull chatFull = ua2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    ua2Var.o0();
                    break;
                } else {
                    ua2Var.O0 = false;
                    break;
                }
        }
    }
}
