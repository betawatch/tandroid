// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc2 implements ve, us7, rs7, tp6 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cd2 b;

    public /* synthetic */ uc2(cd2 cd2Var, byte b) {
        this.a = b;
        this.b = cd2Var;
    }

    @Override // tp6
    public final void b(TLRPC.MessageMedia messageMedia, int i, boolean z, int i2, long j) {
        b2c b2cVar = new b2c();
        b2cVar.address = messageMedia.address;
        b2cVar.geo_point = messageMedia.geo;
        cd2 cd2Var = this.b;
        TLRPC.ChatFull chatFull = cd2Var.C0;
        chatFull.location = b2cVar;
        chatFull.flags |= 32768;
        cd2Var.C0(false, true);
        cd2Var.getMessagesController().j3(0, cd2Var.A0, true);
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        cd2 cd2Var = this.b;
        switch (b) {
            case 0:
                cd2Var.w0();
                break;
            case 1:
                cd2Var.finishFragment();
                break;
            case 2:
                cd2Var.w0();
                break;
            default:
                cd2Var.finishFragment();
                break;
        }
    }

    @Override // rs7
    public final void p(boolean z) {
        boolean S1 = an.S1();
        int i = e38.s;
        cd2 cd2Var = this.b;
        if (S1) {
            cd2Var.getNotificationCenter().k(i, Long.valueOf(-cd2Var.A0));
        } else {
            cd2Var.getNotificationCenter().k(i, new Object[0]);
        }
        cd2Var.finishFragment();
        cd2Var.getNotificationCenter().k(e38.L2, Long.valueOf(-cd2Var.B0.id), null, cd2Var.B0, Boolean.valueOf(z));
    }

    @Override // us7
    public final void run(long j) {
        byte b = this.a;
        cd2 cd2Var = this.b;
        switch (b) {
            case 4:
                cd2Var.G0(Long.valueOf(j));
                break;
            default:
                if (j != 0) {
                    cd2Var.A0 = j;
                    cd2Var.B0 = cd2Var.getMessagesController().O0(Long.valueOf(j));
                    cd2Var.S0 = false;
                    TLRPC.ChatFull chatFull = cd2Var.C0;
                    if (chatFull != null) {
                        chatFull.hidden_prehistory = true;
                    }
                    cd2Var.w0();
                    break;
                } else {
                    cd2Var.S0 = false;
                    break;
                }
        }
    }
}
