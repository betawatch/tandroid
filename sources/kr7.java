// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class kr7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ kr7(qs7 qs7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = qs7Var;
        this.b = j;
        this.d = z;
        this.f = inputPeer;
        this.c = j2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.PeerSettings peerSettings;
        byte b = this.a;
        TLObject tLObject = this.f;
        Object obj = this.e;
        switch (b) {
            case 0:
                ((qs7) obj).getMessagesController().Q3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                break;
            default:
                zfb zfbVar = (zfb) obj;
                int i = zfbVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        TLRPC.UserFull c2 = cq7.w1(i).c2(j2);
                        if (c2 != null && (peerSettings = c2.settings) != null) {
                            peerSettings.flags &= -16385;
                            peerSettings.charge_paid_message_stars = 0L;
                        }
                        cq7.w1(i).c4.edit().putLong(jz6.m(j2, "dialog_bar_paying_"), 0L).apply();
                        cq7.w1(i).n3(cq7.w1(i).b2(Long.valueOf(j2)), cq7.w1(i).O0(Long.valueOf(-j2)), true);
                        h03.r(i).D(true);
                        v28.f(i).k(v28.U3, Long.valueOf(j2));
                        break;
                    } else {
                        zfbVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ kr7(zfb zfbVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = zfbVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
