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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class pfc implements sfc, et2, NativeLifecycleLock.NativeDisposer, Vector.TLDeserializer, vd, m6d {
    public final /* synthetic */ byte a;

    public /* synthetic */ pfc(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioRecordingConfiguration b(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static /* synthetic */ void e() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void g(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void h(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void i(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        nfc lambda$getComponents$0;
        nfc lambda$getComponents$1;
        nfc lambda$getComponents$2;
        switch (this.a) {
            case 1:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(mo2Var);
                return lambda$getComponents$0;
            case 2:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(mo2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(mo2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // m6d
    public final InputStream a() {
        return a.b.getResources().openRawResource(R.raw.default_pattern);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        return Vector.Int.TLDeserialize(inputSerializedData, i, z);
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        TurnCustomizer.lambda$dispose$0(j);
    }

    @Override // vd
    public final void o(de deVar, int i) {
        switch (this.a) {
            case 14:
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                break;
        }
    }

    @Override // sfc
    public final void d(Exception exc) {
    }
}
