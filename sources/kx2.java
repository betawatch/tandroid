// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kx2 implements zr7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kx2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zr7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        wa waVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                z30 z30Var = (z30) obj;
                if (i == 25) {
                    z30Var.o(false);
                    break;
                }
                break;
            case 1:
                nsb nsbVar = (nsb) obj;
                if (i == 263) {
                    nsbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((cy0) obj).invalidate();
                break;
            case 3:
                p59 p59Var = (p59) obj;
                if (objArr.length > 1 && objArr[1] == p59Var.k2) {
                    p59Var.y0();
                    break;
                }
                break;
            case 4:
                aqb aqbVar = (aqb) obj;
                if (i == 257) {
                    ol.d3(new ncb(aqbVar, (byte) 17));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                r0d r0dVar = (r0d) obj;
                if (!r0dVar.r && (waVar = r0dVar.a) != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
        }
    }
}
