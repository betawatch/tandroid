// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba2 implements ed, pi7, wf6, mi7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ha2 b;

    public /* synthetic */ ba2(ha2 ha2Var, byte b) {
        this.a = b;
        this.b = ha2Var;
    }

    @Override // wf6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        ha2 ha2Var = this.b;
        TLRPC.ChatFull chatFull = ha2Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        ha2Var.u0(false, true);
        ha2Var.getMessagesController().e3(0, ha2Var.w0, true);
    }

    @Override // mi7
    public final void i(boolean z) {
        boolean P1 = gl.P1();
        int i = or7.s;
        ha2 ha2Var = this.b;
        if (P1) {
            ha2Var.getNotificationCenter().k(i, Long.valueOf(-ha2Var.w0));
        } else {
            ha2Var.getNotificationCenter().k(i, new Object[0]);
        }
        ha2Var.finishFragment();
        ha2Var.getNotificationCenter().k(or7.J2, Long.valueOf(-ha2Var.x0.id), null, ha2Var.x0, Boolean.valueOf(z));
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        ha2 ha2Var = this.b;
        switch (b) {
            case 0:
                ha2Var.o0();
                break;
            case 1:
                ha2Var.finishFragment();
                break;
            case 2:
                ha2Var.o0();
                break;
            default:
                ha2Var.finishFragment();
                break;
        }
    }

    @Override // pi7
    public final void run(long j) {
        byte b = this.a;
        ha2 ha2Var = this.b;
        switch (b) {
            case 4:
                ha2Var.y0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    ha2Var.w0 = j;
                    ha2Var.x0 = ha2Var.getMessagesController().M0(Long.valueOf(j));
                    ha2Var.O0 = false;
                    TLRPC.ChatFull chatFull = ha2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    ha2Var.o0();
                    break;
                } else {
                    ha2Var.O0 = false;
                    break;
                }
        }
    }
}
