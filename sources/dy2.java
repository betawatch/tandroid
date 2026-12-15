// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy2 implements kv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dy2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // kv7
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
                nwb nwbVar = (nwb) obj;
                if (i == 265) {
                    nwbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((ny0) obj).invalidate();
                break;
            case 3:
                g99 g99Var = (g99) obj;
                if (objArr.length > 1 && objArr[1] == g99Var.k2) {
                    g99Var.y0();
                    break;
                }
                break;
            case 4:
                aub aubVar = (aub) obj;
                if (i == 259) {
                    bm.f3(new vtb(aubVar, b2));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                r4d r4dVar = (r4d) obj;
                if (!r4dVar.r && (zaVar = r4dVar.a) != null) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
        }
    }
}
