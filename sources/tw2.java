// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tw2 implements kp7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ tw2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        wa waVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                c40 c40Var = (c40) obj;
                if (i == 25) {
                    c40Var.o(false);
                    break;
                }
                break;
            case 1:
                rpb rpbVar = (rpb) obj;
                if (i == 263) {
                    rpbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((ey0) obj).invalidate();
                break;
            case 3:
                w29 w29Var = (w29) obj;
                if (objArr.length > 1 && objArr[1] == w29Var.k2) {
                    w29Var.y0();
                    break;
                }
                break;
            case 4:
                enb enbVar = (enb) obj;
                if (i == 257) {
                    hm.c3(new bab(enbVar, (byte) 16));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                rxc rxcVar = (rxc) obj;
                if (!rxcVar.r && (waVar = rxcVar.a) != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
        }
    }
}
