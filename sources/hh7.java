// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class hh7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ hh7(vi7 vi7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = vi7Var;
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
                ((vi7) obj).getMessagesController().K3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                break;
            default:
                i2b i2bVar = (i2b) obj;
                int i = i2bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        TLRPC.UserFull Y1 = fg7.s1(i).Y1(j2);
                        if (Y1 != null && (peerSettings = Y1.settings) != null) {
                            peerSettings.flags &= -16385;
                            peerSettings.charge_paid_message_stars = 0L;
                        }
                        fg7.s1(i).X3.edit().putLong(sw6.n(j2, "dialog_bar_paying_"), 0L).apply();
                        fg7.s1(i).i3(fg7.s1(i).X1(Long.valueOf(j2)), fg7.s1(i).M0(Long.valueOf(-j2)), true);
                        pw2.r(i).D(true);
                        nr7.f(i).k(nr7.P3, Long.valueOf(j2));
                        break;
                    } else {
                        i2bVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ hh7(i2b i2bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = i2bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
