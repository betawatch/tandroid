// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class oj7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ oj7(zk7 zk7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = zk7Var;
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
                ((zk7) obj).getMessagesController().L3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                break;
            default:
                o5b o5bVar = (o5b) obj;
                int i = o5bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        TLRPC.UserFull Y1 = li7.s1(i).Y1(j2);
                        if (Y1 != null && (peerSettings = Y1.settings) != null) {
                            peerSettings.flags &= -16385;
                            peerSettings.charge_paid_message_stars = 0L;
                        }
                        li7.s1(i).Z3.edit().putLong(xz6.n(j2, "dialog_bar_paying_"), 0L).apply();
                        li7.s1(i).i3(li7.s1(i).X1(Long.valueOf(j2)), li7.s1(i).M0(Long.valueOf(-j2)), true);
                        px2.r(i).D(true);
                        ru7.f(i).k(ru7.R3, Long.valueOf(j2));
                        break;
                    } else {
                        o5bVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ oj7(o5b o5bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = o5bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
