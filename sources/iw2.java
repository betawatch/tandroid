// default package

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class iw2 implements td, NativeLifecycleLock.NativeDisposer, qac, pc6 {
    public final /* synthetic */ byte a;

    @Override // qac
    public final Object apply(Object obj) {
        ta3.b.getClass();
        return f23.a.z((d23) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // pc6
    public final void invoke(Object obj) {
        jk jkVar = (jk) obj;
        switch (this.a) {
            case 17:
                jkVar.getClass();
                break;
            case 18:
                jkVar.getClass();
                break;
            case 19:
                jkVar.getClass();
                break;
            case 20:
                jkVar.getClass();
                break;
            case 21:
                jkVar.getClass();
                break;
            case 22:
                jkVar.getClass();
                break;
            case 23:
                jkVar.getClass();
                break;
            case 24:
                jkVar.getClass();
                break;
            case 25:
                jkVar.getClass();
                break;
            case 26:
                jkVar.getClass();
                break;
            case 27:
                jkVar.getClass();
                break;
            case 28:
                jkVar.getClass();
                break;
            default:
                jkVar.getClass();
                break;
        }
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        wdVar.dismiss();
    }

    public /* synthetic */ iw2(byte b) {
        this.a = b;
    }

    public /* synthetic */ iw2(ik ikVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
