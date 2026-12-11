// default package

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class lw2 implements ud, NativeLifecycleLock.NativeDisposer, ebc, td6 {
    public final /* synthetic */ byte a;

    @Override // ebc
    public final Object apply(Object obj) {
        wa3.b.getClass();
        return i23.a.k((g23) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // td6
    public final void invoke(Object obj) {
        ok okVar = (ok) obj;
        switch (this.a) {
            case 17:
                okVar.getClass();
                break;
            case 18:
                okVar.getClass();
                break;
            case 19:
                okVar.getClass();
                break;
            case 20:
                okVar.getClass();
                break;
            case 21:
                okVar.getClass();
                break;
            case 22:
                okVar.getClass();
                break;
            case 23:
                okVar.getClass();
                break;
            case 24:
                okVar.getClass();
                break;
            case 25:
                okVar.getClass();
                break;
            case 26:
                okVar.getClass();
                break;
            case 27:
                okVar.getClass();
                break;
            case 28:
                okVar.getClass();
                break;
            default:
                okVar.getClass();
                break;
        }
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        ceVar.dismiss();
    }

    public /* synthetic */ lw2(byte b) {
        this.a = b;
    }

    public /* synthetic */ lw2(nk nkVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
