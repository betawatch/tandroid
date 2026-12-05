// default package

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class dw2 implements nd, NativeLifecycleLock.NativeDisposer, kac, kc6 {
    public final /* synthetic */ byte a;

    @Override // kac
    public final Object apply(Object obj) {
        oa3.b.getClass();
        return a23.a.i((y13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // kc6
    public final void invoke(Object obj) {
        dk dkVar = (dk) obj;
        switch (this.a) {
            case 17:
                dkVar.getClass();
                break;
            case 18:
                dkVar.getClass();
                break;
            case 19:
                dkVar.getClass();
                break;
            case 20:
                dkVar.getClass();
                break;
            case 21:
                dkVar.getClass();
                break;
            case 22:
                dkVar.getClass();
                break;
            case 23:
                dkVar.getClass();
                break;
            case 24:
                dkVar.getClass();
                break;
            case 25:
                dkVar.getClass();
                break;
            case 26:
                dkVar.getClass();
                break;
            case 27:
                dkVar.getClass();
                break;
            case 28:
                dkVar.getClass();
                break;
            default:
                dkVar.getClass();
                break;
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        qdVar.dismiss();
    }

    public /* synthetic */ dw2(byte b) {
        this.a = b;
    }

    public /* synthetic */ dw2(ck ckVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
