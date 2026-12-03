// default package

import org.telegram.messenger.voip.VoIPPendingCall;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class kx2 implements as7 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ kx2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object[] objArr) {
        wa waVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                z30 z30Var = (z30) obj;
                if (i == 25) {
                    z30Var.o(false);
                    break;
                }
                break;
            case 1:
                osb osbVar = (osb) obj;
                if (i == 263) {
                    osbVar.getTextView().invalidate();
                    break;
                }
                break;
            case 2:
                ((cy0) obj).invalidate();
                break;
            case 3:
                q59 q59Var = (q59) obj;
                if (objArr.length > 1 && objArr[1] == q59Var.k2) {
                    q59Var.y0();
                    break;
                }
                break;
            case 4:
                bqb bqbVar = (bqb) obj;
                if (i == 257) {
                    ol.d3(new ocb(bqbVar, (byte) 17));
                    break;
                }
                break;
            case 5:
                ((VoIPPendingCall) obj).lambda$new$0(i, i2, objArr);
                break;
            default:
                s0d s0dVar = (s0d) obj;
                if (!s0dVar.r && (waVar = s0dVar.a) != null) {
                    waVar.g3.O(true);
                    break;
                }
                break;
        }
    }
}
