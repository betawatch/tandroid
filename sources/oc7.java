// default package

import java.util.List;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class oc7 implements zc7, ny2, xc7, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ oc7(String str, int i, int i2, u67 u67Var) {
        this.a = (byte) 4;
    }

    @Override // xc7
    public final void a(px8 px8Var, ha7 ha7Var, List list) {
        switch (this.a) {
            case 2:
                px8Var.w0(list);
                break;
            default:
                px8Var.w0(list);
                break;
        }
    }

    @Override // ny2
    public final void accept(Object obj) {
        px8 px8Var = (px8) obj;
        switch (this.a) {
            case 1:
                px8Var.I();
                break;
            case 2:
            case 3:
            case 4:
            case 6:
            case 9:
            case 11:
            case 15:
            default:
                px8Var.stop();
                break;
            case 5:
                px8Var.a0();
                break;
            case 7:
                px8Var.E();
                break;
            case 8:
                px8Var.d();
                break;
            case 10:
                px8Var.t();
                break;
            case 12:
                px8Var.a();
                break;
            case 13:
                px8Var.L0();
                break;
            case 14:
                px8Var.S();
                break;
            case 16:
                px8Var.K0();
                break;
            case 17:
                px8Var.J0();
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
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 26:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // zc7
    public final Object n(ib7 ib7Var, ha7 ha7Var, int i) {
        switch (this.a) {
            case 0:
                q6g q6gVar = ib7Var.e;
                ib7Var.q(ha7Var);
                q6gVar.getClass();
                return ybf.c(new cta(-6));
            case 4:
                ib7Var.getClass();
                throw new ClassCastException();
            case 6:
                ib7Var.getClass();
                throw new ClassCastException();
            case 9:
                ib7Var.getClass();
                throw new ClassCastException();
            case 11:
                ib7Var.getClass();
                throw new ClassCastException();
            default:
                q6g q6gVar2 = ib7Var.e;
                ib7Var.q(ha7Var);
                q6gVar2.getClass();
                return ybf.c(new cta(-6));
        }
    }

    public /* synthetic */ oc7(byte b, Object obj, String str) {
        this.a = b;
    }

    public /* synthetic */ oc7(Object obj, byte b) {
        this.a = b;
    }

    public /* synthetic */ oc7(byte b) {
        this.a = b;
    }
}
