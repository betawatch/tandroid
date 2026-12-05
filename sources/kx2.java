// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kx2 implements nt7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kx2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nt7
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
                bub bubVar = (bub) obj;
                if (i == 265) {
                    bubVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((dy0) obj).invalidate();
                break;
            case 3:
                z69 z69Var = (z69) obj;
                if (objArr.length > 1 && objArr[1] == z69Var.k2) {
                    z69Var.y0();
                    break;
                }
                break;
            case 4:
                orb orbVar = (orb) obj;
                if (i == 259) {
                    pl.e3(new icb(orbVar, (byte) 23));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                f2d f2dVar = (f2d) obj;
                if (!f2dVar.r && (waVar = f2dVar.a) != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
        }
    }
}
