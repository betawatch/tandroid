// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dy2 implements ov7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ dy2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // ov7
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
                wwb wwbVar = (wwb) obj;
                if (i == 265) {
                    wwbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((ny0) obj).invalidate();
                break;
            case 3:
                k99 k99Var = (k99) obj;
                if (objArr.length > 1 && objArr[1] == k99Var.k2) {
                    k99Var.y0();
                    break;
                }
                break;
            case 4:
                jub jubVar = (jub) obj;
                if (i == 259) {
                    bm.f3(new fub(jubVar, b2));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                d5d d5dVar = (d5d) obj;
                if (!d5dVar.r && (zaVar = d5dVar.a) != null) {
                    zaVar.h3.O(true);
                    break;
                }
                break;
        }
    }
}
