// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class sr7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ sr7(at7 at7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = at7Var;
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
                ((at7) obj).getMessagesController().R3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                break;
            default:
                sgb sgbVar = (sgb) obj;
                int i = sgbVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        TLRPC.UserFull c2 = kq7.w1(i).c2(j2);
                        if (c2 != null && (peerSettings = c2.settings) != null) {
                            peerSettings.flags &= -16385;
                            peerSettings.charge_paid_message_stars = 0L;
                        }
                        kq7.w1(i).c4.edit().putLong(qz6.m(j2, "dialog_bar_paying_"), 0L).apply();
                        kq7.w1(i).n3(kq7.w1(i).b2(Long.valueOf(j2)), kq7.w1(i).O0(Long.valueOf(-j2)), true);
                        b03.r(i).D(true);
                        e38.f(i).k(e38.U3, Long.valueOf(j2));
                        break;
                    } else {
                        sgbVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ sr7(sgb sgbVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = sgbVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
