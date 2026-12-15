// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy2 implements nv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dy2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        za zaVar;
        byte b = this.a;
        byte b2 = 0;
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
                uwb uwbVar = (uwb) obj;
                if (i == 265) {
                    uwbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((ny0) obj).invalidate();
                break;
            case 3:
                j99 j99Var = (j99) obj;
                if (objArr.length > 1 && objArr[1] == j99Var.k2) {
                    j99Var.y0();
                    break;
                }
                break;
            case 4:
                hub hubVar = (hub) obj;
                if (i == 259) {
                    bm.f3(new cub(hubVar, b2));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                b5d b5dVar = (b5d) obj;
                if (!b5dVar.r && (zaVar = b5dVar.a) != null) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
        }
    }
}
