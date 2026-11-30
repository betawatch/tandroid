// default package

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ru2 implements fd, NativeLifecycleLock.NativeDisposer, w6c, ha6 {
    public final /* synthetic */ byte a;

    @Override // w6c
    public final Object apply(Object obj) {
        b93.b.getClass();
        return o03.a.R((m03) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // ha6
    public final void invoke(Object obj) {
        vj vjVar = (vj) obj;
        switch (this.a) {
            case 17:
                vjVar.getClass();
                break;
            case 18:
                vjVar.getClass();
                break;
            case 19:
                vjVar.getClass();
                break;
            case 20:
                vjVar.getClass();
                break;
            case 21:
                vjVar.getClass();
                break;
            case 22:
                vjVar.getClass();
                break;
            case 23:
                vjVar.getClass();
                break;
            case 24:
                vjVar.getClass();
                break;
            case 25:
                vjVar.getClass();
                break;
            case 26:
                vjVar.getClass();
                break;
            case 27:
                vjVar.getClass();
                break;
            case 28:
                vjVar.getClass();
                break;
            default:
                vjVar.getClass();
                break;
        }
    }

    @Override // fd
    public final void u(id idVar, int i) {
        idVar.dismiss();
    }

    public /* synthetic */ ru2(byte b) {
        this.a = b;
    }

    public /* synthetic */ ru2(uj ujVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
