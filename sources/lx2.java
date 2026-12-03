// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx2 implements as7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lx2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        wa waVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                a40 a40Var = (a40) obj;
                if (i == 25) {
                    a40Var.o(false);
                    break;
                }
                break;
            case 1:
                osb osbVar = (osb) obj;
                if (i == 263) {
                    osbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((dy0) obj).invalidate();
                break;
            case 3:
                q59 q59Var = (q59) obj;
                if (objArr.length > 1 && objArr[1] == q59Var.k2) {
                    q59Var.y0();
                    break;
                }
                break;
            case 4:
                bqb bqbVar = (bqb) obj;
                if (i == 257) {
                    pl.e3(new jcb(bqbVar, (byte) 18));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                s0d s0dVar = (s0d) obj;
                if (!s0dVar.r && (waVar = s0dVar.a) != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
        }
    }
}
