// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta2 implements td, ak7, hh6, xj7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ za2 b;

    public /* synthetic */ ta2(za2 za2Var, byte b) {
        this.a = b;
        this.b = za2Var;
    }

    @Override // hh6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        za2 za2Var = this.b;
        TLRPC.ChatFull chatFull = za2Var.y0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        za2Var.u0(false, true);
        za2Var.getMessagesController().e3(0, za2Var.w0, true);
    }

    @Override // xj7
    public final void i(boolean z) {
        boolean Q1 = ul.Q1();
        int i = yt7.s;
        za2 za2Var = this.b;
        if (Q1) {
            za2Var.getNotificationCenter().k(i, Long.valueOf(-za2Var.w0));
        } else {
            za2Var.getNotificationCenter().k(i, new Object[0]);
        }
        za2Var.finishFragment();
        za2Var.getNotificationCenter().k(yt7.L2, Long.valueOf(-za2Var.x0.id), null, za2Var.x0, Boolean.valueOf(z));
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        byte b = this.a;
        za2 za2Var = this.b;
        switch (b) {
            case 0:
                za2Var.o0();
                break;
            case 1:
                za2Var.finishFragment();
                break;
            case 2:
                za2Var.o0();
                break;
            default:
                za2Var.finishFragment();
                break;
        }
    }

    @Override // ak7
    public final void run(long j) {
        byte b = this.a;
        za2 za2Var = this.b;
        switch (b) {
            case 4:
                za2Var.y0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    za2Var.w0 = j;
                    za2Var.x0 = za2Var.getMessagesController().M0(Long.valueOf(j));
                    za2Var.O0 = false;
                    TLRPC.ChatFull chatFull = za2Var.y0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    za2Var.o0();
                    break;
                } else {
                    za2Var.O0 = false;
                    break;
                }
        }
    }
}
