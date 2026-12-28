// default package

import java.util.List;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class j57 implements u57, nv2, s57, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    @Override // s57
    public final void a(ap8 ap8Var, c37 c37Var, List list) {
        switch (this.a) {
            case 2:
                ap8Var.w0(list);
                break;
            default:
                ap8Var.w0(list);
                break;
        }
    }

    @Override // nv2
    public final void accept(Object obj) {
        ap8 ap8Var = (ap8) obj;
        switch (this.a) {
            case 1:
                ap8Var.I();
                break;
            case 2:
            case 3:
            case 4:
            case 6:
            case 9:
            case 11:
            case 15:
            default:
                ap8Var.stop();
                break;
            case 5:
                ap8Var.a0();
                break;
            case 7:
                ap8Var.E();
                break;
            case 8:
                ap8Var.a();
                break;
            case 10:
                ap8Var.t();
                break;
            case 12:
                ap8Var.b();
                break;
            case 13:
                ap8Var.L0();
                break;
            case 14:
                ap8Var.S();
                break;
            case 16:
                ap8Var.K0();
                break;
            case 17:
                ap8Var.J0();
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
                return cic.a(inputSerializedData, i, z);
            case 27:
                return u4d.a(inputSerializedData, i, z);
            case 28:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return tzb.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // u57
    public final Object h(d47 d47Var, c37 c37Var, int i) {
        switch (this.a) {
            case 0:
                dm5 dm5Var = d47Var.e;
                d47Var.q(c37Var);
                dm5Var.getClass();
                return bmh.c(new mia(-6));
            case 4:
                d47Var.getClass();
                throw new ClassCastException();
            case 6:
                d47Var.getClass();
                throw new ClassCastException();
            case 9:
                d47Var.getClass();
                throw new ClassCastException();
            case 11:
                d47Var.getClass();
                throw new ClassCastException();
            default:
                dm5 dm5Var2 = d47Var.e;
                d47Var.q(c37Var);
                dm5Var2.getClass();
                return bmh.c(new mia(-6));
        }
    }

    public /* synthetic */ j57(byte b) {
        this.a = b;
    }
}
