// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class l03 implements f38 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l03(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // f38
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                u50 u50Var = (u50) obj;
                if (i == 25) {
                    u50Var.o(false);
                    break;
                }
                break;
            case 1:
                b7c b7cVar = (b7c) obj;
                if (i == 269) {
                    b7cVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((a01) obj).invalidate();
                break;
            case 3:
                bi9 bi9Var = (bi9) obj;
                if (objArr.length > 1 && objArr[1] == bi9Var.n2) {
                    bi9Var.y0();
                    break;
                }
                break;
            case 4:
                l4c l4cVar = (l4c) obj;
                if (i == 263) {
                    cn.g3(new vub(l4cVar, (byte) 9));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                cid cidVar = (cid) obj;
                if (!cidVar.r && (zaVar = cidVar.a) != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
        }
    }
}
