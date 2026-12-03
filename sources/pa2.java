// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa2 implements nd, jj7, sg6, gj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ va2 b;

    public /* synthetic */ pa2(va2 va2Var, byte b) {
        this.a = b;
        this.b = va2Var;
    }

    @Override // sg6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        va2 va2Var = this.b;
        TLRPC.ChatFull chatFull = va2Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        va2Var.u0(false, true);
        va2Var.getMessagesController().e3(0, va2Var.w0, true);
    }

    @Override // gj7
    public final void i(boolean z) {
        boolean Q1 = pl.Q1();
        int i = es7.s;
        va2 va2Var = this.b;
        if (Q1) {
            va2Var.getNotificationCenter().k(i, Long.valueOf(-va2Var.w0));
        } else {
            va2Var.getNotificationCenter().k(i, new Object[0]);
        }
        va2Var.finishFragment();
        va2Var.getNotificationCenter().k(es7.J2, Long.valueOf(-va2Var.x0.id), null, va2Var.x0, Boolean.valueOf(z));
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                va2Var.o0();
                break;
            case 1:
                va2Var.finishFragment();
                break;
            case 2:
                va2Var.o0();
                break;
            default:
                va2Var.finishFragment();
                break;
        }
    }

    @Override // jj7
    public final void run(long j) {
        byte b = this.a;
        va2 va2Var = this.b;
        switch (b) {
            case 4:
                va2Var.y0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    va2Var.w0 = j;
                    va2Var.x0 = va2Var.getMessagesController().M0(Long.valueOf(j));
                    va2Var.O0 = false;
                    TLRPC.ChatFull chatFull = va2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    va2Var.o0();
                    break;
                } else {
                    va2Var.O0 = false;
                    break;
                }
        }
    }
}
