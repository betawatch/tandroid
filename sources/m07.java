// default package

import java.util.List;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.Vector;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class m07 implements x07, ct2, v07, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    @Override // v07
    public final void a(ej8 ej8Var, ey6 ey6Var, List list) {
        switch (this.a) {
            case 2:
                ej8Var.w0(list);
                break;
            default:
                ej8Var.w0(list);
                break;
        }
    }

    @Override // ct2
    public final void accept(Object obj) {
        ej8 ej8Var = (ej8) obj;
        switch (this.a) {
            case 1:
                ej8Var.I();
                break;
            case 2:
            case 3:
            case 4:
            case 6:
            case 9:
            case 11:
            case 15:
            default:
                ej8Var.stop();
                break;
            case 5:
                ej8Var.a0();
                break;
            case 7:
                ej8Var.E();
                break;
            case 8:
                ej8Var.a();
                break;
            case 10:
                ej8Var.t();
                break;
            case 12:
                ej8Var.b();
                break;
            case 13:
                ej8Var.L0();
                break;
            case 14:
                ej8Var.S();
                break;
            case 16:
                ej8Var.K0();
                break;
            case 17:
                ej8Var.J0();
                break;
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativePointerCallable
    public final Object call(long j) {
        MediaSource.State lambda$state$1;
        String lambda$getId$11;
        Boolean lambda$enabled$2;
        MediaStreamTrack.State lambda$state$4;
        String lambda$kind$1;
        String lambda$id$0;
        switch (this.a) {
            case 20:
                lambda$state$1 = MediaSource.lambda$state$1(j);
                return lambda$state$1;
            case 21:
                lambda$getId$11 = MediaStream.lambda$getId$11(j);
                return lambda$getId$11;
            case 22:
                lambda$enabled$2 = MediaStreamTrack.lambda$enabled$2(j);
                return lambda$enabled$2;
            case 23:
                lambda$state$4 = MediaStreamTrack.lambda$state$4(j);
                return lambda$state$4;
            case 24:
                lambda$kind$1 = MediaStreamTrack.lambda$kind$1(j);
                return lambda$kind$1;
            default:
                lambda$id$0 = MediaStreamTrack.lambda$id$0(j);
                return lambda$id$0;
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 26:
                return ylc.a(inputSerializedData, i, z);
            case 27:
                return tfd.a(inputSerializedData, i, z);
            case 28:
                return wcc.a(inputSerializedData, i, z);
            default:
                return xub.a(inputSerializedData, i, z);
        }
    }

    @Override // x07
    public final Object k(gz6 gz6Var, ey6 ey6Var, int i) {
        switch (this.a) {
            case 0:
                qh7 qh7Var = gz6Var.e;
                gz6Var.q(ey6Var);
                qh7Var.getClass();
                return fyh.c(new l9a(-6));
            case 4:
                gz6Var.getClass();
                throw new ClassCastException();
            case 6:
                gz6Var.getClass();
                throw new ClassCastException();
            case 9:
                gz6Var.getClass();
                throw new ClassCastException();
            case 11:
                gz6Var.getClass();
                throw new ClassCastException();
            default:
                qh7 qh7Var2 = gz6Var.e;
                gz6Var.q(ey6Var);
                qh7Var2.getClass();
                return fyh.c(new l9a(-6));
        }
    }

    public /* synthetic */ m07(byte b) {
        this.a = b;
    }
}
