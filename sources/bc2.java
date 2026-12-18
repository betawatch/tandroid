// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bc2 implements wd, mr7, ro6, jr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ic2 b;

    public /* synthetic */ bc2(ic2 ic2Var, byte b) {
        this.a = b;
        this.b = ic2Var;
    }

    @Override // ro6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        ic2 ic2Var = this.b;
        TLRPC.ChatFull chatFull = ic2Var.B0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        ic2Var.C0(false, true);
        ic2Var.getMessagesController().e3(0, ic2Var.z0, true);
    }

    @Override // jr7
    public final void m(boolean z) {
        boolean R1 = cm.R1();
        int i = v18.s;
        ic2 ic2Var = this.b;
        if (R1) {
            ic2Var.getNotificationCenter().k(i, Long.valueOf(-ic2Var.z0));
        } else {
            ic2Var.getNotificationCenter().k(i, new Object[0]);
        }
        ic2Var.finishFragment();
        ic2Var.getNotificationCenter().k(v18.L2, Long.valueOf(-ic2Var.A0.id), null, ic2Var.A0, Boolean.valueOf(z));
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        ic2 ic2Var = this.b;
        switch (b) {
            case 0:
                ic2Var.v0();
                break;
            case 1:
                ic2Var.finishFragment();
                break;
            case 2:
                ic2Var.v0();
                break;
            default:
                ic2Var.finishFragment();
                break;
        }
    }

    @Override // mr7
    public final void run(long j) {
        byte b = this.a;
        ic2 ic2Var = this.b;
        switch (b) {
            case 4:
                ic2Var.G0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    ic2Var.z0 = j;
                    ic2Var.A0 = ic2Var.getMessagesController().M0(Long.valueOf(j));
                    ic2Var.R0 = false;
                    TLRPC.ChatFull chatFull = ic2Var.B0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    ic2Var.v0();
                    break;
                } else {
                    ic2Var.R0 = false;
                    break;
                }
        }
    }
}
