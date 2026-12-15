// default package

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.telegram.messenger.voip.CallAudioDevice;
import org.telegram.messenger.voip.NativeInstance;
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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j57 implements u57, ew2, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, gdc, es5, CallAudioDevice.SamplesCallback {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void a(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // ew2
    public final void accept(Object obj) {
        jp8 jp8Var = (jp8) obj;
        switch (this.a) {
            case 1:
                jp8Var.a0();
                break;
            case 2:
            case 5:
            case 7:
            case 11:
            default:
                jp8Var.stop();
                break;
            case 3:
                jp8Var.E();
                break;
            case 4:
                jp8Var.a();
                break;
            case 6:
                jp8Var.t();
                break;
            case 8:
                jp8Var.f();
                break;
            case 9:
                jp8Var.L0();
                break;
            case 10:
                jp8Var.S();
                break;
            case 12:
                jp8Var.K0();
                break;
            case 13:
                jp8Var.J0();
                break;
        }
    }

    @Override // gdc
    public final Object apply(Object obj) {
        fm7 fm7Var = (fm7) obj;
        fm7Var.getClass();
        x59 x59Var = p59.a;
        x59Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            x59Var.b(fm7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // es5
    public final boolean b(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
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
            case 16:
                lambda$state$1 = MediaSource.lambda$state$1(j);
                return lambda$state$1;
            case 17:
                lambda$getId$11 = MediaStream.lambda$getId$11(j);
                return lambda$getId$11;
            case 18:
                lambda$enabled$2 = MediaStreamTrack.lambda$enabled$2(j);
                return lambda$enabled$2;
            case 19:
                lambda$state$4 = MediaStreamTrack.lambda$state$4(j);
                return lambda$state$4;
            case 20:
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
            case 22:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // u57
    public final Object k(e47 e47Var, b37 b37Var, int i) {
        switch (this.a) {
            case 0:
                e47Var.getClass();
                throw new ClassCastException();
            case 2:
                e47Var.getClass();
                throw new ClassCastException();
            case 5:
                e47Var.getClass();
                throw new ClassCastException();
            case 7:
                e47Var.getClass();
                throw new ClassCastException();
            default:
                uuf uufVar = e47Var.e;
                e47Var.q(b37Var);
                uufVar.getClass();
                return pye.c(new nja(-6));
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    public /* synthetic */ j57(byte b) {
        this.a = b;
    }
}
