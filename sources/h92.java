// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h92 implements fd, ph7, ze6, mh7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ n92 b;

    public /* synthetic */ h92(n92 n92Var, byte b) {
        this.a = b;
        this.b = n92Var;
    }

    @Override // mh7
    public final void A(boolean z) {
        boolean P1 = hl.P1();
        int i = lq7.s;
        n92 n92Var = this.b;
        if (P1) {
            n92Var.getNotificationCenter().k(i, Long.valueOf(-n92Var.w0));
        } else {
            n92Var.getNotificationCenter().k(i, new Object[0]);
        }
        n92Var.finishFragment();
        n92Var.getNotificationCenter().k(lq7.J2, Long.valueOf(-n92Var.x0.id), null, n92Var.x0, Boolean.valueOf(z));
    }

    @Override // ze6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        n92 n92Var = this.b;
        TLRPC.ChatFull chatFull = n92Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        n92Var.t0(false, true);
        n92Var.getMessagesController().e3(0, n92Var.w0, true);
    }

    @Override // ph7
    public final void run(long j) {
        byte b = this.a;
        n92 n92Var = this.b;
        switch (b) {
            case 4:
                n92Var.x0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    n92Var.w0 = j;
                    n92Var.x0 = n92Var.getMessagesController().M0(Long.valueOf(j));
                    n92Var.O0 = false;
                    TLRPC.ChatFull chatFull = n92Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    n92Var.n0();
                    break;
                } else {
                    n92Var.O0 = false;
                    break;
                }
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        byte b = this.a;
        n92 n92Var = this.b;
        switch (b) {
            case 0:
                n92Var.n0();
                break;
            case 1:
                n92Var.finishFragment();
                break;
            case 2:
                n92Var.n0();
                break;
            default:
                n92Var.finishFragment();
                break;
        }
    }
}
