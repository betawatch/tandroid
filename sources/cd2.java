// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cd2 implements we, ys7, vs7, aq6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jd2 b;

    public /* synthetic */ cd2(jd2 jd2Var, byte b) {
        this.a = b;
        this.b = jd2Var;
    }

    @Override // aq6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        TLRPC.TL_channelLocation tL_channelLocation = new TLRPC.TL_channelLocation();
        tL_channelLocation.address = messageMedia.address;
        tL_channelLocation.geo_point = messageMedia.geo;
        jd2 jd2Var = this.b;
        TLRPC.ChatFull chatFull = jd2Var.C0;
        chatFull.location = tL_channelLocation;
        chatFull.flags |= 32768;
        jd2Var.C0(false, true);
        jd2Var.getMessagesController().i3(0, jd2Var.A0, true);
    }

    @Override // vs7
    public final void p(boolean z) {
        boolean S1 = cn.S1();
        int i = j38.s;
        jd2 jd2Var = this.b;
        if (S1) {
            jd2Var.getNotificationCenter().k(i, Long.valueOf(-jd2Var.A0));
        } else {
            jd2Var.getNotificationCenter().k(i, new Object[0]);
        }
        jd2Var.finishFragment();
        jd2Var.getNotificationCenter().k(j38.L2, Long.valueOf(-jd2Var.B0.id), null, jd2Var.B0, Boolean.valueOf(z));
    }

    @Override // ys7
    public final void run(long j) {
        byte b = this.a;
        jd2 jd2Var = this.b;
        switch (b) {
            case 4:
                jd2Var.G0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    jd2Var.A0 = j;
                    jd2Var.B0 = jd2Var.getMessagesController().N0(Long.valueOf(j));
                    jd2Var.S0 = false;
                    TLRPC.ChatFull chatFull = jd2Var.C0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    jd2Var.w0();
                    break;
                } else {
                    jd2Var.S0 = false;
                    break;
                }
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        byte b = this.a;
        jd2 jd2Var = this.b;
        switch (b) {
            case 0:
                jd2Var.w0();
                break;
            case 1:
                jd2Var.finishFragment();
                break;
            case 2:
                jd2Var.w0();
                break;
            default:
                jd2Var.finishFragment();
                break;
        }
    }
}
