// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iz2 implements r18 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ iz2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        za zaVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                u40 u40Var = (u40) obj;
                if (i == 25) {
                    u40Var.o(false);
                    break;
                }
                break;
            case 1:
                z4c z4cVar = (z4c) obj;
                if (i == 265) {
                    z4cVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((bz0) obj).invalidate();
                break;
            case 3:
                hg9 hg9Var = (hg9) obj;
                if (objArr.length > 1 && objArr[1] == hg9Var.n2) {
                    hg9Var.y0();
                    break;
                }
                break;
            case 4:
                k2c k2cVar = (k2c) obj;
                if (i == 259) {
                    cm.f3(new stb(k2cVar, (byte) 6));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                nfd nfdVar = (nfd) obj;
                if (!nfdVar.r && (zaVar = nfdVar.a) != null) {
                    zaVar.k3.O(true);
                    break;
                }
                break;
        }
    }
}
