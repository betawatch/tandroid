// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class rx2 implements nu7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rx2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        ya yaVar;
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
                avb avbVar = (avb) obj;
                if (i == 265) {
                    avbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((ny0) obj).invalidate();
                break;
            case 3:
                f89 f89Var = (f89) obj;
                if (objArr.length > 1 && objArr[1] == f89Var.k2) {
                    f89Var.y0();
                    break;
                }
                break;
            case 4:
                msb msbVar = (msb) obj;
                if (i == 259) {
                    am.f3(new lab((Object) msbVar, (byte) 27));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                x2d x2dVar = (x2d) obj;
                if (!x2dVar.r && (yaVar = x2dVar.a) != null) {
                    yaVar.h3.O(true);
                    break;
                }
                break;
        }
    }
}
