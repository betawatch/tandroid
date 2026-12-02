// default package

import android.graphics.Bitmap;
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

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final /* synthetic */ class h27 implements ru2, s27, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, d8c, jk0, to5, CallAudioDevice.SamplesCallback {
    public final /* synthetic */ byte a;

    public /* synthetic */ h27(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void c(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // jk0
    public final Object a(Bitmap bitmap) {
        return bitmap.getConfig() == Bitmap.Config.ALPHA_8 ? bitmap : bitmap.extractAlpha();
    }

    @Override // ru2
    public final void accept(Object obj) {
        el8 el8Var = (el8) obj;
        switch (this.a) {
            case 0:
                el8Var.a0();
                break;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                el8Var.stop();
                break;
            case 2:
                el8Var.E();
                break;
            case 3:
                el8Var.a();
                break;
            case 5:
                el8Var.t();
                break;
            case 7:
                el8Var.b();
                break;
            case 8:
                el8Var.L0();
                break;
            case 9:
                el8Var.S();
                break;
            case 11:
                el8Var.K0();
                break;
            case 12:
                el8Var.J0();
                break;
        }
    }

    @Override // d8c
    public final Object apply(Object obj) {
        aj7 aj7Var = (aj7) obj;
        aj7Var.getClass();
        k19 k19Var = c19.a;
        k19Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            k19Var.b(aj7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // to5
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
            case 15:
                lambda$state$1 = MediaSource.lambda$state$1(j);
                return lambda$state$1;
            case 16:
                lambda$getId$11 = MediaStream.lambda$getId$11(j);
                return lambda$getId$11;
            case 17:
                lambda$enabled$2 = MediaStreamTrack.lambda$enabled$2(j);
                return lambda$enabled$2;
            case 18:
                lambda$state$4 = MediaStreamTrack.lambda$state$4(j);
                return lambda$state$4;
            case 19:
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
            case 21:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // s27
    public final Object m(b17 b17Var, a07 a07Var, int i) {
        switch (this.a) {
            case 1:
                b17Var.getClass();
                throw new ClassCastException();
            case 4:
                b17Var.getClass();
                throw new ClassCastException();
            case 6:
                b17Var.getClass();
                throw new ClassCastException();
            default:
                kpf kpfVar = b17Var.e;
                b17Var.q(a07Var);
                kpfVar.getClass();
                return fte.c(new efa(-6));
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }
}
