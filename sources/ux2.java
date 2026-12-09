// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ux2 implements zu7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ux2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                k40 k40Var = (k40) obj;
                if (i == 25) {
                    k40Var.o(false);
                    break;
                }
                break;
            case 1:
                evb evbVar = (evb) obj;
                if (i == 265) {
                    evbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((ny0) obj).invalidate();
                break;
            case 3:
                o89 o89Var = (o89) obj;
                if (objArr.length > 1 && objArr[1] == o89Var.k2) {
                    o89Var.y0();
                    break;
                }
                break;
            case 4:
                rsb rsbVar = (rsb) obj;
                if (i == 259) {
                    bm.f3(new n7b((Object) rsbVar, (byte) 29));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                i3d i3dVar = (i3d) obj;
                if (!i3dVar.r && (zaVar = i3dVar.a) != null) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
        }
    }
}
