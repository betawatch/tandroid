// default package

import android.app.NotificationChannel;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.webrtc.MediaSource;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.NativeLifecycleLock;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class c17 implements tu2, m17, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, z5c, yk0, nn5, CallAudioDevice.SamplesCallback, fe, af3 {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ NotificationChannel b(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* synthetic */ void c(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // yk0
    public final Object a(Bitmap bitmap) {
        return bitmap.getConfig() == Bitmap.Config.ALPHA_8 ? bitmap : bitmap.extractAlpha();
    }

    @Override // tu2
    public final void accept(Object obj) {
        zi8 zi8Var = (zi8) obj;
        switch (this.a) {
            case 0:
                zi8Var.t();
                break;
            case 1:
            case 5:
            default:
                zi8Var.stop();
                break;
            case 2:
                zi8Var.b();
                break;
            case 3:
                zi8Var.L0();
                break;
            case 4:
                zi8Var.S();
                break;
            case 6:
                zi8Var.K0();
                break;
            case 7:
                zi8Var.J0();
                break;
        }
    }

    @Override // z5c
    public final Object apply(Object obj) {
        sh7 sh7Var = (sh7) obj;
        sh7Var.getClass();
        gz8 gz8Var = yy8.a;
        gz8Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            gz8Var.b(sh7Var, byteArrayOutputStream);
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
            case 10:
                lambda$state$1 = MediaSource.lambda$state$1(j);
                return lambda$state$1;
            case 11:
                lambda$getId$11 = MediaStream.lambda$getId$11(j);
                return lambda$getId$11;
            case 12:
                lambda$enabled$2 = MediaStreamTrack.lambda$enabled$2(j);
                return lambda$enabled$2;
            case 13:
                lambda$state$4 = MediaStreamTrack.lambda$state$4(j);
                return lambda$state$4;
            case 14:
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
            case 16:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 17:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // nn5
    public final boolean e(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // m17
    public final Object k(vz6 vz6Var, uy6 uy6Var, int i) {
        switch (this.a) {
            case 1:
                vz6Var.getClass();
                throw new ClassCastException();
            default:
                bnf bnfVar = vz6Var.e;
                vz6Var.q(uy6Var);
                bnfVar.getClass();
                return pqe.c(new zca(-6));
        }
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 27:
                ieVar.dismiss();
                break;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new ytc());
                    break;
                }
                break;
        }
    }

    public /* synthetic */ c17(byte b) {
        this.a = b;
    }

    @Override // af3
    public final void g(kz8 kz8Var) {
    }
}
