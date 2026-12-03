// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oa2 implements md, ij7, qg6, fj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ua2 b;

    public /* synthetic */ oa2(ua2 ua2Var, byte b) {
        this.a = b;
        this.b = ua2Var;
    }

    @Override // qg6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        ua2 ua2Var = this.b;
        TLRPC.ChatFull chatFull = ua2Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        ua2Var.u0(false, true);
        ua2Var.getMessagesController().d3(0, ua2Var.w0, true);
    }

    @Override // fj7
    public final void i(boolean z) {
        boolean P1 = ol.P1();
        int i = ds7.s;
        ua2 ua2Var = this.b;
        if (P1) {
            ua2Var.getNotificationCenter().k(i, Long.valueOf(-ua2Var.w0));
        } else {
            ua2Var.getNotificationCenter().k(i, new Object[0]);
        }
        ua2Var.finishFragment();
        ua2Var.getNotificationCenter().k(ds7.J2, Long.valueOf(-ua2Var.x0.id), null, ua2Var.x0, Boolean.valueOf(z));
    }

    @Override // md
    public final void n(pd pdVar, int i) {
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

    @Override // ij7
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
