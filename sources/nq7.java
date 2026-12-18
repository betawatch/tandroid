// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nq7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ nq7(sr7 sr7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = sr7Var;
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
                ((sr7) obj).getMessagesController().L3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                break;
            default:
                afb afbVar = (afb) obj;
                int i = afbVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        TLRPC.UserFull Y1 = ep7.s1(i).Y1(j2);
                        if (Y1 != null && (peerSettings = Y1.settings) != null) {
                            peerSettings.flags &= -16385;
                            peerSettings.charge_paid_message_stars = 0L;
                        }
                        ep7.s1(i).c4.edit().putLong(ny6.l(j2, "dialog_bar_paying_"), 0L).apply();
                        ep7.s1(i).i3(ep7.s1(i).X1(Long.valueOf(j2)), ep7.s1(i).M0(Long.valueOf(-j2)), true);
                        gz2.r(i).D(true);
                        v18.f(i).k(v18.R3, Long.valueOf(j2));
                        break;
                    } else {
                        afbVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ nq7(afb afbVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = afbVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
