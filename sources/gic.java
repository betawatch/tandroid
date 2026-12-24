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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class gic implements jic, ct2, NativeLifecycleLock.NativeDisposer, kz4, Vector.TLDeserializer, vd, v9d {
    public final /* synthetic */ byte a;

    public /* synthetic */ gic(byte b) {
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

    public static /* synthetic */ void l(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override // ct2
    public final Object K(ko2 ko2Var) {
        eic lambda$getComponents$0;
        eic lambda$getComponents$1;
        eic lambda$getComponents$2;
        switch (this.a) {
            case 1:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(ko2Var);
                return lambda$getComponents$0;
            case 2:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(ko2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(ko2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // v9d
    public final InputStream a() {
        return a.b.getResources().openRawResource(R.raw.default_pattern);
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 10:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
            default:
                return Vector.Long.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        TurnCustomizer.lambda$dispose$0(j);
    }

    @Override // kz4
    public final Object k(Object obj) {
        int i = wmc.T1;
        return 0;
    }

    @Override // vd
    public final void u(de deVar, int i) {
        switch (this.a) {
            case 16:
                deVar.dismiss();
                break;
            default:
                deVar.dismiss();
                break;
        }
    }

    @Override // jic
    public final void c(Exception exc) {
    }
}
