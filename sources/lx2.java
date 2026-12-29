// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class lx2 implements ax7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ lx2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ax7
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
                nke nkeVar = (nke) obj;
                if (i == 269) {
                    nkeVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                bb5 bb5Var = (bb5) obj;
                if (bb5Var.p >= 0 && bb5Var.i()) {
                    bb5Var.r();
                    break;
                }
                break;
            case 3:
                ((vy0) obj).invalidate();
                break;
            case 4:
                pa9 pa9Var = (pa9) obj;
                if (objArr.length > 1 && objArr[1] == pa9Var.n2) {
                    pa9Var.y0();
                    break;
                }
                break;
            case 5:
                zhe zheVar = (zhe) obj;
                if (i == 263) {
                    nm.h3(new vib(zheVar, (byte) 14));
                    break;
                }
                break;
            case 6:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                pvf pvfVar = (pvf) obj;
                if (!pvfVar.r && (xaVar = pvfVar.a) != null) {
                    xaVar.j3.O(true);
                    break;
                }
                break;
        }
    }
}
