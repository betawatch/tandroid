// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rw2 implements jr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rw2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // jr7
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
                trb trbVar = (trb) obj;
                if (i == 263) {
                    trbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((qx0) obj).invalidate();
                break;
            case 3:
                x49 x49Var = (x49) obj;
                if (objArr.length > 1 && objArr[1] == x49Var.k2) {
                    x49Var.y0();
                    break;
                }
                break;
            case 4:
                gpb gpbVar = (gpb) obj;
                if (i == 257) {
                    gl.d3(new ubb(gpbVar, (byte) 17));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                vzc vzcVar = (vzc) obj;
                if (!vzcVar.r && (vaVar = vzcVar.a) != null) {
                    vaVar.g3.O(true);
                    break;
                }
                break;
        }
    }
}
