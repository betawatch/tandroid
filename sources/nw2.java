// default package

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class nw2 implements vd, NativeLifecycleLock.NativeDisposer, kbc, ud6 {
    public final /* synthetic */ byte a;

    @Override // kbc
    public final Object apply(Object obj) {
        ya3.b.getClass();
        return k23.a.v((i23) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // ud6
    public final void invoke(Object obj) {
        pk pkVar = (pk) obj;
        switch (this.a) {
            case 17:
                pkVar.getClass();
                break;
            case 18:
                pkVar.getClass();
                break;
            case 19:
                pkVar.getClass();
                break;
            case 20:
                pkVar.getClass();
                break;
            case 21:
                pkVar.getClass();
                break;
            case 22:
                pkVar.getClass();
                break;
            case 23:
                pkVar.getClass();
                break;
            case 24:
                pkVar.getClass();
                break;
            case 25:
                pkVar.getClass();
                break;
            case 26:
                pkVar.getClass();
                break;
            case 27:
                pkVar.getClass();
                break;
            case 28:
                pkVar.getClass();
                break;
            default:
                pkVar.getClass();
                break;
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        deVar.dismiss();
    }

    public /* synthetic */ nw2(byte b) {
        this.a = b;
    }

    public /* synthetic */ nw2(ok okVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
