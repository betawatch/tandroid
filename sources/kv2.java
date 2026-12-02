// default package

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes.dex */
public final /* synthetic */ class kv2 implements ed, NativeLifecycleLock.NativeDisposer, d8c, fb6 {
    public final /* synthetic */ byte a;

    @Override // d8c
    public final Object apply(Object obj) {
        v93.b.getClass();
        return h13.a.N((f13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // fb6
    public final void invoke(Object obj) {
        uj ujVar = (uj) obj;
        switch (this.a) {
            case 17:
                ujVar.getClass();
                break;
            case 18:
                ujVar.getClass();
                break;
            case 19:
                ujVar.getClass();
                break;
            case 20:
                ujVar.getClass();
                break;
            case 21:
                ujVar.getClass();
                break;
            case 22:
                ujVar.getClass();
                break;
            case 23:
                ujVar.getClass();
                break;
            case 24:
                ujVar.getClass();
                break;
            case 25:
                ujVar.getClass();
                break;
            case 26:
                ujVar.getClass();
                break;
            case 27:
                ujVar.getClass();
                break;
            case 28:
                ujVar.getClass();
                break;
            default:
                ujVar.getClass();
                break;
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        hdVar.dismiss();
    }

    public /* synthetic */ kv2(byte b) {
        this.a = b;
    }

    public /* synthetic */ kv2(tj tjVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
