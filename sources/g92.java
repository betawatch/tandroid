// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g92 implements ed, mg7, ud6, jg7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m92 b;

    public /* synthetic */ g92(m92 m92Var, byte b) {
        this.a = b;
        this.b = m92Var;
    }

    @Override // jg7
    public final void A(boolean z) {
        boolean P1 = gl.P1();
        int i = ep7.s;
        m92 m92Var = this.b;
        if (P1) {
            m92Var.getNotificationCenter().k(i, Long.valueOf(-m92Var.w0));
        } else {
            m92Var.getNotificationCenter().k(i, new Object[0]);
        }
        m92Var.finishFragment();
        m92Var.getNotificationCenter().k(ep7.K2, Long.valueOf(-m92Var.x0.id), null, m92Var.x0, Boolean.valueOf(z));
    }

    @Override // ud6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        m92 m92Var = this.b;
        TLRPC.ChatFull chatFull = m92Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        m92Var.s0(false, true);
        m92Var.getMessagesController().e3(0, m92Var.w0, true);
    }

    @Override // mg7
    public final void run(long j) {
        byte b = this.a;
        m92 m92Var = this.b;
        switch (b) {
            case 4:
                m92Var.x0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    m92Var.w0 = j;
                    m92Var.x0 = m92Var.getMessagesController().M0(Long.valueOf(j));
                    m92Var.O0 = false;
                    TLRPC.ChatFull chatFull = m92Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    m92Var.m0();
                    break;
                } else {
                    m92Var.O0 = false;
                    break;
                }
        }
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        byte b = this.a;
        m92 m92Var = this.b;
        switch (b) {
            case 0:
                m92Var.m0();
                break;
            case 1:
                m92Var.finishFragment();
                break;
            case 2:
                m92Var.m0();
                break;
            default:
                m92Var.finishFragment();
                break;
        }
    }
}
