// default package

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class ew2 implements nd, NativeLifecycleLock.NativeDisposer, w8c, ac6 {
    public final /* synthetic */ byte a;

    @Override // w8c
    public final Object apply(Object obj) {
        pa3.b.getClass();
        return b23.a.P((z13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // ac6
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

    public /* synthetic */ ew2(byte b) {
        this.a = b;
    }

    public /* synthetic */ ew2(ck ckVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
