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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class s37 implements ov2, d47, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, qac, dq5, CallAudioDevice.SamplesCallback, qm0 {
    public final /* synthetic */ byte a;

    public /* synthetic */ s37(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void b(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // dq5
    public final boolean a(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // ov2
    public final void accept(Object obj) {
        in8 in8Var = (in8) obj;
        switch (this.a) {
            case 0:
                in8Var.a0();
                break;
            case 1:
            case 4:
            case 6:
            case 10:
            default:
                in8Var.stop();
                break;
            case 2:
                in8Var.E();
                break;
            case 3:
                in8Var.a();
                break;
            case 5:
                in8Var.t();
                break;
            case 7:
                in8Var.b();
                break;
            case 8:
                in8Var.L0();
                break;
            case 9:
                in8Var.S();
                break;
            case 11:
                in8Var.K0();
                break;
            case 12:
                in8Var.J0();
                break;
        }
    }

    @Override // qac
    public final Object apply(Object obj) {
        lk7 lk7Var = (lk7) obj;
        lk7Var.getClass();
        r39 r39Var = j39.a;
        r39Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            r39Var.b(lk7Var, byteArrayOutputStream);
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

    @Override // qm0
    public final int l(nvb nvbVar, boolean z) {
        boolean e = wc6.e(262144);
        float f = 0.85f;
        if (z) {
            if (!e) {
                f = 0.76f;
            }
        } else if (e) {
            f = 0.9f;
        }
        return c2e.m(f, svb.w0(svb.d6, nvbVar), svb.w0(svb.Ol, nvbVar));
    }

    @Override // d47
    public final Object m(m27 m27Var, l17 l17Var, int i) {
        switch (this.a) {
            case 1:
                m27Var.getClass();
                throw new ClassCastException();
            case 4:
                m27Var.getClass();
                throw new ClassCastException();
            case 6:
                m27Var.getClass();
                throw new ClassCastException();
            default:
                esf esfVar = m27Var.e;
                m27Var.q(l17Var);
                esfVar.getClass();
                return yve.c(new lha(-6));
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }
}
