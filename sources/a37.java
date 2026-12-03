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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class a37 implements kv2, l37, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, v8c, np5, CallAudioDevice.SamplesCallback {
    public final /* synthetic */ byte a;

    public /* synthetic */ a37(byte b) {
        this.a = b;
    }

    public static /* bridge */ /* synthetic */ NotificationChannel b(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* synthetic */ void c(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // np5
    public final boolean a(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // kv2
    public final void accept(Object obj) {
        tl8 tl8Var = (tl8) obj;
        switch (this.a) {
            case 0:
                tl8Var.a0();
                break;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                tl8Var.stop();
                break;
            case 2:
                tl8Var.E();
                break;
            case 3:
                tl8Var.a();
                break;
            case 5:
                tl8Var.t();
                break;
            case 7:
                tl8Var.b();
                break;
            case 8:
                tl8Var.L0();
                break;
            case 9:
                tl8Var.S();
                break;
            case 11:
                tl8Var.K0();
                break;
            case 12:
                tl8Var.J0();
                break;
        }
    }

    @Override // v8c
    public final Object apply(Object obj) {
        tj7 tj7Var = (tj7) obj;
        tj7Var.getClass();
        a29 a29Var = s19.a;
        a29Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            a29Var.b(tj7Var, byteArrayOutputStream);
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

    @Override // l37
    public final Object l(u17 u17Var, t07 t07Var, int i) {
        switch (this.a) {
            case 1:
                u17Var.getClass();
                throw new ClassCastException();
            case 4:
                u17Var.getClass();
                throw new ClassCastException();
            case 6:
                u17Var.getClass();
                throw new ClassCastException();
            default:
                jqf jqfVar = u17Var.e;
                u17Var.q(t07Var);
                jqfVar.getClass();
                return due.c(new sfa(-6));
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }
}
