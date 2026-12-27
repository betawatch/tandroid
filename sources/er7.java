// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class er7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ TLObject f;

    public /* synthetic */ er7(ms7 ms7Var, long j, boolean z, TLRPC.InputPeer inputPeer, long j2) {
        this.e = ms7Var;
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
                ((ms7) obj).getMessagesController().R3(this.b, this.d, (TLRPC.InputPeer) tLObject, this.c);
                break;
            default:
                tfb tfbVar = (tfb) obj;
                int i = tfbVar.a;
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    long j = this.b;
                    long j2 = this.c;
                    if (j == 0) {
                        TLRPC.UserFull c2 = wp7.w1(i).c2(j2);
                        if (c2 != null && (peerSettings = c2.settings) != null) {
                            peerSettings.flags &= -16385;
                            peerSettings.charge_paid_message_stars = 0L;
                        }
                        wp7.w1(i).c4.edit().putLong(cz6.m(j2, "dialog_bar_paying_"), 0L).apply();
                        wp7.w1(i).n3(wp7.w1(i).b2(Long.valueOf(j2)), wp7.w1(i).O0(Long.valueOf(-j2)), true);
                        a03.r(i).D(true);
                        q28.f(i).k(q28.U3, Long.valueOf(j2));
                        break;
                    } else {
                        tfbVar.a0(-j, j2, this.d);
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ er7(tfb tfbVar, TLObject tLObject, long j, long j2, boolean z) {
        this.e = tfbVar;
        this.f = tLObject;
        this.b = j;
        this.c = j2;
        this.d = z;
    }
}
