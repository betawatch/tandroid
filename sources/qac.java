// default package

import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
import org.webrtc.TurnCustomizer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class qac implements NativeLifecycleLock.NativeDisposer, we, c8c, d8c, dc6, Vector.TLDeserializer, gpc, kv2, j45 {
    public final /* synthetic */ byte a;

    public /* synthetic */ qac(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void e() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void g(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void h(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void i(StringBuilder sb, Object obj) {
        sb.append(obj);
        throw new IllegalStateException(sb.toString());
    }

    public static /* synthetic */ void k(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void n() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void o(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    @Override // d8c
    public final void a(int i, View view) {
        amc amcVar = (amc) view;
        ShapeDrawable shapeDrawable = amcVar.m0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            amcVar.m0.invalidateSelf();
        }
    }

    @Override // c8c
    public final int d(View view) {
        ShapeDrawable shapeDrawable = ((amc) view).m0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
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
        switch (this.a) {
            case 2:
                TimestampAligner.lambda$dispose$1(j);
                break;
            default:
                TurnCustomizer.lambda$dispose$0(j);
                break;
        }
    }

    @Override // dc6
    public final void j(Exception exc) {
        rk4.g(exc, true);
    }

    @Override // j45
    public final Object l(Object obj) {
        int i = vtc.W1;
        return 0;
    }

    @Override // kv2
    public final Object w(pq2 pq2Var) {
        cpc lambda$getComponents$0;
        cpc lambda$getComponents$1;
        cpc lambda$getComponents$2;
        switch (this.a) {
            case 11:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(pq2Var);
                return lambda$getComponents$0;
            case 12:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(pq2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(pq2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // we
    public final void y(ef efVar, int i) {
        switch (this.a) {
            case 3:
                efVar.dismiss();
                break;
            case 4:
                efVar.dismiss();
                break;
            default:
                efVar.dismiss();
                break;
        }
    }

    @Override // gpc
    public final void c(Exception exc) {
    }
}
