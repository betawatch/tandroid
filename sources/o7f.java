// default package

import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TurnCustomizer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class o7f implements te, cwe, dwe, o06, Vector.TLDeserializer, qcf, eq2, NativeLifecycleLock.NativeDisposer, wv4 {
    public final /* synthetic */ byte a;

    public /* synthetic */ o7f(byte b) {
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

    @Override // eq2
    public final Object G(ll2 ll2Var) {
        mcf lambda$getComponents$0;
        mcf lambda$getComponents$1;
        mcf lambda$getComponents$2;
        switch (this.a) {
            case 11:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(ll2Var);
                return lambda$getComponents$0;
            case 12:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(ll2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(ll2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // dwe
    public final void a(int i, View view) {
        c9f c9fVar = (c9f) view;
        ShapeDrawable shapeDrawable = c9fVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            c9fVar.m0.invalidateSelf();
        }
    }

    @Override // cwe
    public final int c(View view) {
        ShapeDrawable shapeDrawable = ((c9f) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 9:
                return boc.a(inputSerializedData, i, z);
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

    @Override // wv4
    public final Object j(Object obj) {
        int i = tgf.W1;
        return 0;
    }

    @Override // o06
    public final void k(Exception exc) {
        xc4.g(exc, true);
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        switch (this.a) {
            case 0:
                bfVar.dismiss();
                break;
            default:
                bfVar.dismiss();
                break;
        }
    }

    @Override // qcf
    public final void b(Exception exc) {
    }
}
