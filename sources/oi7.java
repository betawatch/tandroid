// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class oi7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ oi7(ak7 ak7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = ak7Var;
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
                ((ak7) obj).getMessagesController().L3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                break;
            default:
                o4b o4bVar = (o4b) obj;
                int i = o4bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        TLRPC.UserFull Y1 = kh7.s1(i).Y1(j2);
                        if (Y1 != null && (peerSettings = Y1.settings) != null) {
                            peerSettings.flags &= -16385;
                            peerSettings.charge_paid_message_stars = 0L;
                        }
                        kh7.s1(i).Z3.edit().putLong(wx6.n(j2, "dialog_bar_paying_"), 0L).apply();
                        kh7.s1(i).i3(kh7.s1(i).X1(Long.valueOf(j2)), kh7.s1(i).M0(Long.valueOf(-j2)), true);
                        ix2.r(i).D(true);
                        rt7.f(i).k(rt7.R3, Long.valueOf(j2));
                        break;
                    } else {
                        o4bVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ oi7(o4b o4bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = o4bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
