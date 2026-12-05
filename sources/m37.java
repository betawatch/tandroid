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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class m37 implements kv2, x37, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, kac, wp5, CallAudioDevice.SamplesCallback, lm0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ m37(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void b(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // wp5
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
        bn8 bn8Var = (bn8) obj;
        switch (this.a) {
            case 0:
                bn8Var.a0();
                break;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                bn8Var.stop();
                break;
            case 2:
                bn8Var.E();
                break;
            case 3:
                bn8Var.a();
                break;
            case 5:
                bn8Var.t();
                break;
            case 7:
                bn8Var.b();
                break;
            case 8:
                bn8Var.L0();
                break;
            case 9:
                bn8Var.S();
                break;
            case 11:
                bn8Var.K0();
                break;
            case 12:
                bn8Var.J0();
                break;
        }
    }

    @Override // kac
    public final Object apply(Object obj) {
        fk7 fk7Var = (fk7) obj;
        fk7Var.getClass();
        i39 i39Var = a39.a;
        i39Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            i39Var.b(fk7Var, byteArrayOutputStream);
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

    @Override // lm0
    public final int k(hvb hvbVar, boolean z) {
        boolean e = rc6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return x1e.m(f, lvb.v0(lvb.d6, hvbVar), lvb.v0(lvb.Ql, hvbVar));
    }

    @Override // x37
    public final Object l(g27 g27Var, f17 f17Var, int i) {
        switch (this.a) {
            case 1:
                g27Var.getClass();
                throw new ClassCastException();
            case 4:
                g27Var.getClass();
                throw new ClassCastException();
            case 6:
                g27Var.getClass();
                throw new ClassCastException();
            default:
                yrf yrfVar = g27Var.e;
                g27Var.q(f17Var);
                yrfVar.getClass();
                return tve.c(new aha(-6));
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }
}
