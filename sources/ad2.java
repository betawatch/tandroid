// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ad2 implements we, ks7, hs7, xp6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id2 b;

    public /* synthetic */ ad2(id2 id2Var, byte b) {
        this.a = b;
        this.b = id2Var;
    }

    @Override // xp6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        id2 id2Var = this.b;
        TLRPC.ChatFull chatFull = id2Var.C0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        id2Var.C0(false, true);
        id2Var.getMessagesController().j3(0, id2Var.A0, true);
    }

    @Override // hs7
    public final void p(boolean z) {
        boolean S1 = cn.S1();
        int i = v28.s;
        id2 id2Var = this.b;
        if (S1) {
            id2Var.getNotificationCenter().k(i, Long.valueOf(-id2Var.A0));
        } else {
            id2Var.getNotificationCenter().k(i, new Object[0]);
        }
        id2Var.finishFragment();
        id2Var.getNotificationCenter().k(v28.L2, Long.valueOf(-id2Var.B0.id), null, id2Var.B0, Boolean.valueOf(z));
    }

    @Override // ks7
    public final void run(long j) {
        byte b = this.a;
        id2 id2Var = this.b;
        switch (b) {
            case 4:
                id2Var.G0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    id2Var.A0 = j;
                    id2Var.B0 = id2Var.getMessagesController().O0(Long.valueOf(j));
                    id2Var.S0 = false;
                    TLRPC.ChatFull chatFull = id2Var.C0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    id2Var.w0();
                    break;
                } else {
                    id2Var.S0 = false;
                    break;
                }
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        id2 id2Var = this.b;
        switch (b) {
            case 0:
                id2Var.w0();
                break;
            case 1:
                id2Var.finishFragment();
                break;
            case 2:
                id2Var.w0();
                break;
            default:
                id2Var.finishFragment();
                break;
        }
    }
}
