// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jx2 implements uv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ jx2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // uv7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        xa xaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                d50 d50Var = (d50) obj;
                if (i == 25) {
                    d50Var.o(false);
                    break;
                }
                break;
            case 1:
                rhe rheVar = (rhe) obj;
                if (i == 269) {
                    rheVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                za5 za5Var = (za5) obj;
                if (za5Var.p >= 0 && za5Var.i()) {
                    za5Var.r();
                    break;
                }
                break;
            case 3:
                ((vy0) obj).invalidate();
                break;
            case 4:
                w89 w89Var = (w89) obj;
                if (objArr.length > 1 && objArr[1] == w89Var.n2) {
                    w89Var.y0();
                    break;
                }
                break;
            case 5:
                dfe dfeVar = (dfe) obj;
                if (i == 263) {
                    nm.h3(new ghb(dfeVar, (byte) 12));
                    break;
                }
                break;
            case 6:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                wrf wrfVar = (wrf) obj;
                if (!wrfVar.r && (xaVar = wrfVar.a) != null) {
                    xaVar.j3.O(true);
                    break;
                }
                break;
        }
    }
}
