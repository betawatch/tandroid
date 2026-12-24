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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class o67 implements z67, cw2, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, xfc, rs5, CallAudioDevice.SamplesCallback {
    public final /* synthetic */ byte a;

    public static /* synthetic */ void b(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // rs5
    public final boolean a(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // cw2
    public final void accept(Object obj) {
        br8 br8Var = (br8) obj;
        switch (this.a) {
            case 1:
                br8Var.a0();
                break;
            case 2:
            case 5:
            case 7:
            case 11:
            default:
                br8Var.stop();
                break;
            case 3:
                br8Var.E();
                break;
            case 4:
                br8Var.a();
                break;
            case 6:
                br8Var.t();
                break;
            case 8:
                br8Var.c();
                break;
            case 9:
                br8Var.L0();
                break;
            case 10:
                br8Var.S();
                break;
            case 12:
                br8Var.K0();
                break;
            case 13:
                br8Var.J0();
                break;
        }
    }

    @Override // xfc
    public final Object apply(Object obj) {
        jn7 jn7Var = (jn7) obj;
        jn7Var.getClass();
        t79 t79Var = l79.a;
        t79Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            t79Var.b(jn7Var, byteArrayOutputStream);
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

    @Override // z67
    public final Object m(i57 i57Var, g47 g47Var, int i) {
        switch (this.a) {
            case 0:
                i57Var.getClass();
                throw new ClassCastException();
            case 2:
                i57Var.getClass();
                throw new ClassCastException();
            case 5:
                i57Var.getClass();
                throw new ClassCastException();
            case 7:
                i57Var.getClass();
                throw new ClassCastException();
            default:
                eyf eyfVar = i57Var.e;
                i57Var.q(g47Var);
                eyfVar.getClass();
                return v1f.c(new mla(-6));
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    public /* synthetic */ o67(byte b) {
        this.a = b;
    }
}
