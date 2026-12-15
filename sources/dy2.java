// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy2 implements qv7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dy2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // qv7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        za zaVar;
        byte b = this.a;
        byte b2 = 1;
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
                ywb ywbVar = (ywb) obj;
                if (i == 265) {
                    ywbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((ny0) obj).invalidate();
                break;
            case 3:
                m99 m99Var = (m99) obj;
                if (objArr.length > 1 && objArr[1] == m99Var.k2) {
                    m99Var.y0();
                    break;
                }
                break;
            case 4:
                lub lubVar = (lub) obj;
                if (i == 259) {
                    bm.f3(new wrb(lubVar, b2));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                f5d f5dVar = (f5d) obj;
                if (!f5dVar.r && (zaVar = f5dVar.a) != null) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
        }
    }
}
