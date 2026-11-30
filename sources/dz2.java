// default package

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class dz2 implements NativeLifecycleLock.NativeDisposer, p5c, e96 {
    public final /* synthetic */ byte a;

    @Override // p5c
    public final Object apply(Object obj) {
        y83.b.getClass();
        return n03.a.O((l03) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // e96
    public final void invoke(Object obj) {
        uj ujVar = (uj) obj;
        switch (this.a) {
            case 15:
                ujVar.getClass();
                break;
            case 16:
                ujVar.getClass();
                break;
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

    public /* synthetic */ dz2(tj tjVar, int i, byte b) {
        this.a = b;
    }

    public /* synthetic */ dz2(byte b) {
        this.a = b;
    }

    public /* synthetic */ dz2(tj tjVar, String str, long j, long j2) {
        this.a = (byte) 21;
    }
}
