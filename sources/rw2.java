// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw2 implements kr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rw2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        va vaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                m30 m30Var = (m30) obj;
                if (i == 25) {
                    m30Var.o(false);
                    break;
                }
                break;
            case 1:
                vrb vrbVar = (vrb) obj;
                if (i == 263) {
                    vrbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((qx0) obj).invalidate();
                break;
            case 3:
                z49 z49Var = (z49) obj;
                if (objArr.length > 1 && objArr[1] == z49Var.k2) {
                    z49Var.y0();
                    break;
                }
                break;
            case 4:
                ipb ipbVar = (ipb) obj;
                if (i == 257) {
                    gl.d3(new pbb(ipbVar, (byte) 19));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                xzc xzcVar = (xzc) obj;
                if (!xzcVar.r && (vaVar = xzcVar.a) != null) {
                    vaVar.g3.O(true);
                    break;
                }
                break;
        }
    }
}
