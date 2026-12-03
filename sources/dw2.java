// default package

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class dw2 implements md, NativeLifecycleLock.NativeDisposer, v8c, yb6 {
    public final /* synthetic */ byte a;

    @Override // v8c
    public final Object apply(Object obj) {
        oa3.b.getClass();
        return a23.a.P((y13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // yb6
    public final void invoke(Object obj) {
        ck ckVar = (ck) obj;
        switch (this.a) {
            case 17:
                ckVar.getClass();
                break;
            case 18:
                ckVar.getClass();
                break;
            case 19:
                ckVar.getClass();
                break;
            case 20:
                ckVar.getClass();
                break;
            case 21:
                ckVar.getClass();
                break;
            case 22:
                ckVar.getClass();
                break;
            case 23:
                ckVar.getClass();
                break;
            case 24:
                ckVar.getClass();
                break;
            case 25:
                ckVar.getClass();
                break;
            case 26:
                ckVar.getClass();
                break;
            case 27:
                ckVar.getClass();
                break;
            case 28:
                ckVar.getClass();
                break;
            default:
                ckVar.getClass();
                break;
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        pdVar.dismiss();
    }

    public /* synthetic */ dw2(byte b) {
        this.a = b;
    }

    public /* synthetic */ dw2(bk bkVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
