// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tc2 implements ve, gs7, ds7, rp6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bd2 b;

    public /* synthetic */ tc2(bd2 bd2Var, byte b) {
        this.a = b;
        this.b = bd2Var;
    }

    @Override // rp6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        u0c u0cVar = new u0c();
        u0cVar.address = messageMedia.address;
        u0cVar.geo_point = messageMedia.geo;
        bd2 bd2Var = this.b;
        TLRPC.ChatFull chatFull = bd2Var.C0;
        chatFull.location = u0cVar;
        chatFull.flags |= 32768;
        bd2Var.C0(false, true);
        bd2Var.getMessagesController().j3(0, bd2Var.A0, true);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        bd2 bd2Var = this.b;
        switch (b) {
            case 0:
                bd2Var.w0();
                break;
            case 1:
                bd2Var.finishFragment();
                break;
            case 2:
                bd2Var.w0();
                break;
            default:
                bd2Var.finishFragment();
                break;
        }
    }

    @Override // ds7
    public final void p(boolean z) {
        boolean S1 = an.S1();
        int i = q28.s;
        bd2 bd2Var = this.b;
        if (S1) {
            bd2Var.getNotificationCenter().k(i, Long.valueOf(-bd2Var.A0));
        } else {
            bd2Var.getNotificationCenter().k(i, new Object[0]);
        }
        bd2Var.finishFragment();
        bd2Var.getNotificationCenter().k(q28.L2, Long.valueOf(-bd2Var.B0.id), null, bd2Var.B0, Boolean.valueOf(z));
    }

    @Override // gs7
    public final void run(long j) {
        byte b = this.a;
        bd2 bd2Var = this.b;
        switch (b) {
            case 4:
                bd2Var.G0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    bd2Var.A0 = j;
                    bd2Var.B0 = bd2Var.getMessagesController().O0(Long.valueOf(j));
                    bd2Var.S0 = false;
                    TLRPC.ChatFull chatFull = bd2Var.C0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    bd2Var.w0();
                    break;
                } else {
                    bd2Var.S0 = false;
                    break;
                }
        }
    }
}
