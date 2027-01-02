// default package

import android.view.View;
import com.google.firebase.components.ComponentRegistrar;
import java.nio.charset.Charset;
import java.util.List;
import org.webrtc.JniCommon;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class an2 implements wjf, fq2, te, NativeLifecycleLock.NativeDisposer, r9f, t05, j96 {
    public final /* synthetic */ byte a;

    @Override // fq2
    public final List a(ComponentRegistrar componentRegistrar) {
        return componentRegistrar.getComponents();
    }

    @Override // r9f
    public final Object apply(Object obj) {
        x73.b.getClass();
        return lz2.a.X((jz2) obj).getBytes(Charset.forName("UTF-8"));
    }

    @Override // t05
    public final void d(kmf kmfVar) {
        dog.e("DebugViewShaderProgram", "Exception caught by errorListener.", kmfVar);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        JniCommon.nativeReleaseRef(j);
    }

    @Override // wjf
    public final Boolean f(zef zefVar, View view, Integer num, Float f, Float f2) {
        byte b = this.a;
        return Boolean.FALSE;
    }

    @Override // j96
    public final void invoke(Object obj) {
        dl dlVar = (dl) obj;
        switch (this.a) {
            case 21:
                dlVar.getClass();
                break;
            case 22:
                dlVar.getClass();
                break;
            case 23:
                dlVar.getClass();
                break;
            case 24:
                dlVar.getClass();
                break;
            case 25:
                dlVar.getClass();
                break;
            case 26:
                dlVar.getClass();
                break;
            case 27:
                dlVar.getClass();
                break;
            case 28:
                dlVar.getClass();
                break;
            default:
                dlVar.getClass();
                break;
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        bfVar.dismiss();
    }

    public /* synthetic */ an2(byte b) {
        this.a = b;
    }

    public /* synthetic */ an2(cl clVar, String str, long j, long j2) {
        this.a = (byte) 27;
    }
}
