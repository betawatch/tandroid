// default package

import android.media.AudioRecordingConfiguration;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TurnCustomizer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class odc implements ss2, NativeLifecycleLock.NativeDisposer, Vector.TLDeserializer, ud, h4d {
    public final /* synthetic */ byte a;

    public /* synthetic */ odc(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioRecordingConfiguration b(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static /* synthetic */ void d() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void e(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void f(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void g(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void h(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void j(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override // h4d
    public final InputStream a() {
        return a.b.getResources().openRawResource(R.raw.default_pattern);
    }

    @Override // ss2
    public final Object d0(ao2 ao2Var) {
        ldc lambda$getComponents$2;
        lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(ao2Var);
        return lambda$getComponents$2;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.Int.TLDeserialize(inputSerializedData, i, z);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        TurnCustomizer.lambda$dispose$0(j);
    }

    @Override // ud
    public final void p(ce ceVar, int i) {
        switch (this.a) {
            case 11:
                ceVar.dismiss();
                break;
            default:
                ceVar.dismiss();
                break;
        }
    }
}
