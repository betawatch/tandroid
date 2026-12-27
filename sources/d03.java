// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class d03 implements a38 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d03(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // a38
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
                fqd fqdVar = (fqd) obj;
                if (i == 269) {
                    fqdVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                df5 df5Var = (df5) obj;
                if (df5Var.p >= 0 && df5Var.i()) {
                    df5Var.r();
                    break;
                }
                break;
            case 3:
                ((vz0) obj).invalidate();
                break;
            case 4:
                vh9 vh9Var = (vh9) obj;
                if (objArr.length > 1 && objArr[1] == vh9Var.n2) {
                    vh9Var.y0();
                    break;
                }
                break;
            case 5:
                qnd qndVar = (qnd) obj;
                if (i == 263) {
                    an.h3(new oub(qndVar, (byte) 9));
                    break;
                }
                break;
            case 6:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                k1f k1fVar = (k1f) obj;
                if (!k1fVar.r && (zaVar = k1fVar.a) != null) {
                    zaVar.j3.O(true);
                    break;
                }
                break;
        }
    }
}
