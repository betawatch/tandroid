// default package

import android.graphics.drawable.ShapeDrawable;
import android.media.AudioRecordingConfiguration;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import java.io.InputStream;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TurnCustomizer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class nhc implements wd, j7c, k7c, ya6, Vector.TLDeserializer, joc, ju2, NativeLifecycleLock.NativeDisposer, h35, wgd {
    public final /* synthetic */ byte a;

    public /* synthetic */ nhc(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ AudioRecordingConfiguration b(Object obj) {
        return (AudioRecordingConfiguration) obj;
    }

    public static /* synthetic */ void g() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void i(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void k(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void l(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void n(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void q(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override // wgd
    public final InputStream a() {
        return a.b.getResources().openRawResource(R.raw.default_pattern);
    }

    @Override // k7c
    public final void d(int i, View view) {
        elc elcVar = (elc) view;
        ShapeDrawable shapeDrawable = elcVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            elcVar.m0.invalidateSelf();
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 6:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            default:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        TurnCustomizer.lambda$dispose$0(j);
    }

    @Override // j7c
    public final int f(View view) {
        ShapeDrawable shapeDrawable = ((elc) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // ya6
    public final void j(Exception exc) {
        pj4.g(exc, true);
    }

    @Override // h35
    public final Object m(Object obj) {
        int i = wsc.W1;
        return 0;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        switch (this.a) {
            case 0:
                eeVar.dismiss();
                break;
            case 1:
                eeVar.dismiss();
                break;
            case 22:
                eeVar.dismiss();
                break;
            default:
                eeVar.dismiss();
                break;
        }
    }

    @Override // ju2
    public final Object x(pp2 pp2Var) {
        foc lambda$getComponents$0;
        foc lambda$getComponents$1;
        foc lambda$getComponents$2;
        switch (this.a) {
            case 8:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(pp2Var);
                return lambda$getComponents$0;
            case 9:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(pp2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(pp2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // joc
    public final void c(Exception exc) {
    }
}
