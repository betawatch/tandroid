// default package

import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TurnCustomizer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class cze implements re, xme, yme, c66, Vector.TLDeserializer, i4f, qs2, NativeLifecycleLock.NativeDisposer, g05 {
    public final /* synthetic */ byte a;

    public /* synthetic */ cze(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void e() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void g(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void h(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void i(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void m(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override // yme
    public final void a(int i, View view) {
        r0f r0fVar = (r0f) view;
        ShapeDrawable shapeDrawable = r0fVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            r0fVar.m0.invalidateSelf();
        }
    }

    @Override // xme
    public final int b(View view) {
        ShapeDrawable shapeDrawable = ((r0f) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 9:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
            default:
                return Vector.Long.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        TurnCustomizer.lambda$dispose$0(j);
    }

    @Override // g05
    public final Object k(Object obj) {
        int i = r8f.W1;
        return 0;
    }

    @Override // c66
    public final void l(Exception exc) {
        ug4.g(exc, true);
    }

    @Override // qs2
    public final Object q0(vn2 vn2Var) {
        e4f lambda$getComponents$0;
        e4f lambda$getComponents$1;
        e4f lambda$getComponents$2;
        switch (this.a) {
            case 11:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(vn2Var);
                return lambda$getComponents$0;
            case 12:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(vn2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(vn2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        switch (this.a) {
            case 0:
                zeVar.dismiss();
                break;
            default:
                zeVar.dismiss();
                break;
        }
    }

    @Override // i4f
    public final void c(Exception exc) {
    }
}
