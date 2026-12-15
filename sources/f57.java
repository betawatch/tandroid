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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class f57 implements q57, ew2, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, xcc, bs5, CallAudioDevice.SamplesCallback {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void a(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // ew2
    public final void accept(Object obj) {
        fp8 fp8Var = (fp8) obj;
        switch (this.a) {
            case 1:
                fp8Var.a0();
                break;
            case 2:
            case 5:
            case 7:
            case 11:
            default:
                fp8Var.stop();
                break;
            case 3:
                fp8Var.E();
                break;
            case 4:
                fp8Var.a();
                break;
            case 6:
                fp8Var.t();
                break;
            case 8:
                fp8Var.f();
                break;
            case 9:
                fp8Var.L0();
                break;
            case 10:
                fp8Var.S();
                break;
            case 12:
                fp8Var.K0();
                break;
            case 13:
                fp8Var.J0();
                break;
        }
    }

    @Override // xcc
    public final Object apply(Object obj) {
        bm7 bm7Var = (bm7) obj;
        bm7Var.getClass();
        t59 t59Var = l59.a;
        t59Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            t59Var.b(bm7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // bs5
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

    @Override // q57
    public final Object k(a47 a47Var, x27 x27Var, int i) {
        switch (this.a) {
            case 0:
                a47Var.getClass();
                throw new ClassCastException();
            case 2:
                a47Var.getClass();
                throw new ClassCastException();
            case 5:
                a47Var.getClass();
                throw new ClassCastException();
            case 7:
                a47Var.getClass();
                throw new ClassCastException();
            default:
                iuf iufVar = a47Var.e;
                a47Var.q(x27Var);
                iufVar.getClass();
                return dye.c(new jja(-6));
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    public /* synthetic */ f57(byte b) {
        this.a = b;
    }
}
