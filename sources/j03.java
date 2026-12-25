// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class j03 implements r28 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ j03(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // r28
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
                u5c u5cVar = (u5c) obj;
                if (i == 269) {
                    u5cVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((zz0) obj).invalidate();
                break;
            case 3:
                bh9 bh9Var = (bh9) obj;
                if (objArr.length > 1 && objArr[1] == bh9Var.n2) {
                    bh9Var.y0();
                    break;
                }
                break;
            case 4:
                f3c f3cVar = (f3c) obj;
                if (i == 263) {
                    cn.g3(new tsb(f3cVar, (byte) 11));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                tgd tgdVar = (tgd) obj;
                if (!tgdVar.r && (zaVar = tgdVar.a) != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
        }
    }
}
