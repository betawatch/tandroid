// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c03 implements m28 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ c03(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // m28
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s50 s50Var = (s50) obj;
                if (i == 25) {
                    s50Var.o(false);
                    break;
                }
                break;
            case 1:
                wod wodVar = (wod) obj;
                if (i == 269) {
                    wodVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                bf5 bf5Var = (bf5) obj;
                if (bf5Var.p >= 0 && bf5Var.i()) {
                    bf5Var.r();
                    break;
                }
                break;
            case 3:
                ((vz0) obj).invalidate();
                break;
            case 4:
                wg9 wg9Var = (wg9) obj;
                if (objArr.length > 1 && objArr[1] == wg9Var.n2) {
                    wg9Var.y0();
                    break;
                }
                break;
            case 5:
                hmd hmdVar = (hmd) obj;
                if (i == 263) {
                    an.h3(new ptb(hmdVar, (byte) 9));
                    break;
                }
                break;
            case 6:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                vze vzeVar = (vze) obj;
                if (!vzeVar.r && (zaVar = vzeVar.a) != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
        }
    }
}
