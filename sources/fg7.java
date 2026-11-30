// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ fg7(uh7 uh7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = uh7Var;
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
                ((uh7) obj).getMessagesController().K3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                break;
            default:
                e1b e1bVar = (e1b) obj;
                int i = e1bVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        TLRPC.UserFull Y1 = ef7.s1(i).Y1(j2);
                        if (Y1 != null && (peerSettings = Y1.settings) != null) {
                            peerSettings.flags &= -16385;
                            peerSettings.charge_paid_message_stars = 0L;
                        }
                        ef7.s1(i).X3.edit().putLong(uv6.n(j2, "dialog_bar_paying_"), 0L).apply();
                        ef7.s1(i).i3(ef7.s1(i).X1(Long.valueOf(j2)), ef7.s1(i).M0(Long.valueOf(-j2)), true);
                        wv2.r(i).D(true);
                        lq7.f(i).k(lq7.P3, Long.valueOf(j2));
                        break;
                    } else {
                        e1bVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ fg7(e1b e1bVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = e1bVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
