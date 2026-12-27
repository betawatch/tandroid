// default package

import java.util.List;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_ephemeral;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class sb7 implements dc7, ey2, bc7, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer {
    public final /* synthetic */ byte a;

    @Override // bc7
    public final void a(kw8 kw8Var, l97 l97Var, List list) {
        switch (this.a) {
            case 2:
                kw8Var.w0(list);
                break;
            default:
                kw8Var.w0(list);
                break;
        }
    }

    @Override // ey2
    public final void accept(Object obj) {
        kw8 kw8Var = (kw8) obj;
        switch (this.a) {
            case 1:
                kw8Var.I();
                break;
            case 2:
            case 3:
            case 4:
            case 6:
            case 9:
            case 11:
            case 15:
            default:
                kw8Var.stop();
                break;
            case 5:
                kw8Var.a0();
                break;
            case 7:
                kw8Var.E();
                break;
            case 8:
                kw8Var.d();
                break;
            case 10:
                kw8Var.t();
                break;
            case 12:
                kw8Var.b();
                break;
            case 13:
                kw8Var.L0();
                break;
            case 14:
                kw8Var.S();
                break;
            case 16:
                kw8Var.K0();
                break;
            case 17:
                kw8Var.J0();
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
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // dc7
    public final Object m(ma7 ma7Var, l97 l97Var, int i) {
        switch (this.a) {
            case 0:
                hoh hohVar = ma7Var.e;
                ma7Var.q(l97Var);
                hohVar.getClass();
                return wtg.c(new vra(-6));
            case 4:
                ma7Var.getClass();
                throw new ClassCastException();
            case 6:
                ma7Var.getClass();
                throw new ClassCastException();
            case 9:
                ma7Var.getClass();
                throw new ClassCastException();
            case 11:
                ma7Var.getClass();
                throw new ClassCastException();
            default:
                hoh hohVar2 = ma7Var.e;
                ma7Var.q(l97Var);
                hohVar2.getClass();
                return wtg.c(new vra(-6));
        }
    }

    public /* synthetic */ sb7(byte b) {
        this.a = b;
    }
}
