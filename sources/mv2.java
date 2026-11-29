// default package

import java.nio.charset.Charset;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class mv2 implements fe, NativeLifecycleLock.NativeDisposer, z5c, z96 {
    public final /* synthetic */ byte a;

    @Override // z5c
    public final Object apply(Object obj) {
        x93.b.getClass();
        return j13.a.P((h13) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // z96
    public final void invoke(Object obj) {
        vk vkVar = (vk) obj;
        switch (this.a) {
            case 17:
                vkVar.getClass();
                break;
            case 18:
                vkVar.getClass();
                break;
            case 19:
                vkVar.getClass();
                break;
            case 20:
                vkVar.getClass();
                break;
            case 21:
                vkVar.getClass();
                break;
            case 22:
                vkVar.getClass();
                break;
            case 23:
                vkVar.getClass();
                break;
            case 24:
                vkVar.getClass();
                break;
            case 25:
                vkVar.getClass();
                break;
            case 26:
                vkVar.getClass();
                break;
            case 27:
                vkVar.getClass();
                break;
            case 28:
                vkVar.getClass();
                break;
            default:
                vkVar.getClass();
                break;
        }
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        ieVar.dismiss();
    }

    public /* synthetic */ mv2(byte b) {
        this.a = b;
    }

    public /* synthetic */ mv2(uk ukVar, String str, long j, long j2) {
        this.a = (byte) 23;
    }
}
