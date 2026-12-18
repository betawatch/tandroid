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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bb7 implements mb7, kx2, kb7, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    public /* synthetic */ bb7(String str, int i, int i2, i57 i57Var) {
        this.a = (byte) 4;
    }

    @Override // kb7
    public final void a(cw8 cw8Var, v87 v87Var, List list) {
        switch (this.a) {
            case 2:
                cw8Var.w0(list);
                break;
            default:
                cw8Var.w0(list);
                break;
        }
    }

    @Override // kx2
    public final void accept(Object obj) {
        cw8 cw8Var = (cw8) obj;
        switch (this.a) {
            case 1:
                cw8Var.I();
                break;
            case 2:
            case 3:
            case 4:
            case 6:
            case 9:
            case 11:
            case 15:
            default:
                cw8Var.stop();
                break;
            case 5:
                cw8Var.a0();
                break;
            case 7:
                cw8Var.E();
                break;
            case 8:
                cw8Var.d();
                break;
            case 10:
                cw8Var.t();
                break;
            case 12:
                cw8Var.a();
                break;
            case 13:
                cw8Var.L0();
                break;
            case 14:
                cw8Var.S();
                break;
            case 16:
                cw8Var.K0();
                break;
            case 17:
                cw8Var.J0();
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

    @Override // mb7
    public final Object i(w97 w97Var, v87 v87Var, int i) {
        switch (this.a) {
            case 0:
                e4g e4gVar = w97Var.e;
                w97Var.q(v87Var);
                e4gVar.getClass();
                return l9f.c(new lra(-6));
            case 4:
                w97Var.getClass();
                throw new ClassCastException();
            case 6:
                w97Var.getClass();
                throw new ClassCastException();
            case 9:
                w97Var.getClass();
                throw new ClassCastException();
            case 11:
                w97Var.getClass();
                throw new ClassCastException();
            default:
                e4g e4gVar2 = w97Var.e;
                w97Var.q(v87Var);
                e4gVar2.getClass();
                return l9f.c(new lra(-6));
        }
    }

    public /* synthetic */ bb7(byte b, Object obj, String str) {
        this.a = b;
    }

    public /* synthetic */ bb7(Object obj, byte b) {
        this.a = b;
    }

    public /* synthetic */ bb7(byte b) {
        this.a = b;
    }
}
