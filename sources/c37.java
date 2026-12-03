// default package

import android.app.NotificationChannel;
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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class c37 implements lv2, n37, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, w8c, pp5, CallAudioDevice.SamplesCallback {
    public final /* synthetic */ byte a;

    public /* synthetic */ c37(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel b(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* synthetic */ void c(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // pp5
    public final boolean a(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // lv2
    public final void accept(Object obj) {
        ul8 ul8Var = (ul8) obj;
        switch (this.a) {
            case 0:
                ul8Var.a0();
                break;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                ul8Var.stop();
                break;
            case 2:
                ul8Var.E();
                break;
            case 3:
                ul8Var.a();
                break;
            case 5:
                ul8Var.t();
                break;
            case 7:
                ul8Var.b();
                break;
            case 8:
                ul8Var.L0();
                break;
            case 9:
                ul8Var.S();
                break;
            case 11:
                ul8Var.K0();
                break;
            case 12:
                ul8Var.J0();
                break;
        }
    }

    @Override // w8c
    public final Object apply(Object obj) {
        uj7 uj7Var = (uj7) obj;
        uj7Var.getClass();
        b29 b29Var = t19.a;
        b29Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            b29Var.b(uj7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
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

    @Override // n37
    public final Object l(w17 w17Var, u07 u07Var, int i) {
        switch (this.a) {
            case 1:
                w17Var.getClass();
                throw new ClassCastException();
            case 4:
                w17Var.getClass();
                throw new ClassCastException();
            case 6:
                w17Var.getClass();
                throw new ClassCastException();
            default:
                jqf jqfVar = w17Var.e;
                w17Var.q(u07Var);
                jqfVar.getClass();
                return due.c(new tfa(-6));
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }
}
