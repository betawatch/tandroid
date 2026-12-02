// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ci7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ ci7(pj7 pj7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = pj7Var;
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
                ((pj7) obj).getMessagesController().J3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                break;
            default:
                c3b c3bVar = (c3b) obj;
                int i = c3bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        TLRPC.UserFull Y1 = zg7.s1(i).Y1(j2);
                        if (Y1 != null && (peerSettings = Y1.settings) != null) {
                            peerSettings.flags &= -16385;
                            peerSettings.charge_paid_message_stars = 0L;
                        }
                        zg7.s1(i).X3.edit().putLong(ny6.n(j2, "dialog_bar_paying_"), 0L).apply();
                        zg7.s1(i).h3(zg7.s1(i).X1(Long.valueOf(j2)), zg7.s1(i).M0(Long.valueOf(-j2)), true);
                        ix2.r(i).D(true);
                        es7.f(i).k(es7.P3, Long.valueOf(j2));
                        break;
                    } else {
                        c3bVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ci7(c3b c3bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = c3bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
