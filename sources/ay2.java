// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ay2 implements tw7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ ay2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // tw7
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
                fzb fzbVar = (fzb) obj;
                if (i == 268) {
                    fzbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((jy0) obj).invalidate();
                break;
            case 3:
                hb9 hb9Var = (hb9) obj;
                if (objArr.length > 1 && objArr[1] == hb9Var.k2) {
                    hb9Var.y0();
                    break;
                }
                break;
            case 4:
                rwb rwbVar = (rwb) obj;
                if (i == 262) {
                    bm.g3(new mcb((Object) rwbVar, (byte) 28));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                m8d m8dVar = (m8d) obj;
                if (!m8dVar.r && (zaVar = m8dVar.a) != null) {
                    zaVar.g3.O(true);
                    break;
                }
                break;
        }
    }
}
