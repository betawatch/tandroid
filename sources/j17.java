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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class j17 implements xt2, u17, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, w6c, yj0, wn5, CallAudioDevice.SamplesCallback {
    public final /* synthetic */ byte a;

    public /* synthetic */ j17(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void c(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // yj0
    public final Object a(Bitmap bitmap) {
        return bitmap.getConfig() == Bitmap.Config.ALPHA_8 ? bitmap : bitmap.extractAlpha();
    }

    @Override // xt2
    public final void accept(Object obj) {
        yj8 yj8Var = (yj8) obj;
        switch (this.a) {
            case 0:
                yj8Var.a0();
                break;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                yj8Var.stop();
                break;
            case 2:
                yj8Var.E();
                break;
            case 3:
                yj8Var.a();
                break;
            case 5:
                yj8Var.t();
                break;
            case 7:
                yj8Var.b();
                break;
            case 8:
                yj8Var.L0();
                break;
            case 9:
                yj8Var.S();
                break;
            case 11:
                yj8Var.K0();
                break;
            case 12:
                yj8Var.J0();
                break;
        }
    }

    @Override // w6c
    public final Object apply(Object obj) {
        zh7 zh7Var = (zh7) obj;
        zh7Var.getClass();
        g09 g09Var = yz8.a;
        g09Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            g09Var.b(zh7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // wn5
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

    @Override // u17
    public final Object l(d07 d07Var, cz6 cz6Var, int i) {
        switch (this.a) {
            case 1:
                d07Var.getClass();
                throw new ClassCastException();
            case 4:
                d07Var.getClass();
                throw new ClassCastException();
            case 6:
                d07Var.getClass();
                throw new ClassCastException();
            default:
                hof hofVar = d07Var.e;
                d07Var.q(cz6Var);
                hofVar.getClass();
                return zre.c(new zda(-6));
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }
}
