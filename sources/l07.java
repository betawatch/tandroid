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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class l07 implements xt2, t07, NativeLifecycleLock.NativePointerCallable, Vector.TLDeserializer, p5c, yj0, sm5, CallAudioDevice.SamplesCallback, ed, zd3, loa, moa {
    public final /* synthetic */ byte a;

    public static /* bridge */ /* synthetic */ NotificationChannel c(Object obj) {
        return (NotificationChannel) obj;
    }

    public static /* synthetic */ void e(Object obj) {
        throw new AssertionError(obj);
    }

    @Override // yj0
    public final Object a(Bitmap bitmap) {
        return bitmap.getConfig() == Bitmap.Config.ALPHA_8 ? bitmap : bitmap.extractAlpha();
    }

    @Override // xt2
    public final void accept(Object obj) {
        qi8 qi8Var = (qi8) obj;
        switch (this.a) {
            case 1:
                qi8Var.K0();
                break;
            case 2:
                qi8Var.J0();
                break;
            default:
                qi8Var.stop();
                break;
        }
    }

    @Override // p5c
    public final Object apply(Object obj) {
        wg7 wg7Var = (wg7) obj;
        wg7Var.getClass();
        xy8 xy8Var = py8.a;
        xy8Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            xy8Var.b(wg7Var, byteArrayOutputStream);
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // moa
    public final void b(Object obj, float f) {
        hw7 hw7Var = (hw7) obj;
        switch (this.a) {
            case 26:
                hw7Var.f = f;
                if (!hw7Var.E || hw7Var.G) {
                    hw7Var.c.setStrokeWidth(gl.S1(hw7Var.w, hw7Var.x, f));
                    hw7Var.f();
                }
                hw7Var.invalidate();
                break;
            default:
                hw7Var.n = f;
                if (!hw7Var.E || hw7Var.G) {
                    hw7Var.f();
                }
                hw7Var.invalidate();
                break;
        }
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
            case 5:
                lambda$state$1 = MediaSource.lambda$state$1(j);
                return lambda$state$1;
            case 6:
                lambda$getId$11 = MediaStream.lambda$getId$11(j);
                return lambda$getId$11;
            case 7:
                lambda$enabled$2 = MediaStreamTrack.lambda$enabled$2(j);
                return lambda$enabled$2;
            case 8:
                lambda$state$4 = MediaStreamTrack.lambda$state$4(j);
                return lambda$state$4;
            case 9:
                lambda$kind$1 = MediaStreamTrack.lambda$kind$1(j);
                return lambda$kind$1;
            default:
                lambda$id$0 = MediaStreamTrack.lambda$id$0(j);
                return lambda$id$0;
        }
    }

    @Override // sm5
    public final boolean d(int i, int i2, int i3, int i4, int i5) {
        if (i2 == 67 && i3 == 79 && i4 == 77 && (i5 == 77 || i == 2)) {
            return true;
        }
        if (i2 == 77 && i3 == 76 && i4 == 76) {
            return i5 == 84 || i == 2;
        }
        return false;
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 11:
                return TLRPC.Peer.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_account.WebBrowserSettings.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TLRPC.MessageEntity.TLdeserialize(inputSerializedData, i, z);
            default:
                return TL_ephemeral.EphemeralMessage.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // loa
    public final float get(Object obj) {
        hw7 hw7Var = (hw7) obj;
        switch (this.a) {
            case 25:
                return hw7Var.f;
            case 26:
            default:
                return hw7Var.s;
            case 27:
                return hw7Var.n;
        }
    }

    @Override // t07
    public final Object m(cz6 cz6Var, by6 by6Var, int i) {
        pmf pmfVar = cz6Var.e;
        cz6Var.q(by6Var);
        pmfVar.getClass();
        return cqe.c(new tca(-6));
    }

    @Override // org.telegram.messenger.voip.CallAudioDevice.SamplesCallback
    public final void onSamples(byte[] bArr, int i, int i2) {
        NativeInstance.onRecordedSamples(bArr, i, i2);
    }

    @Override // ed
    public final void w(hd hdVar, int i) {
        switch (this.a) {
            case 22:
                hdVar.dismiss();
                break;
            default:
                e S = LaunchActivity.S();
                if (S != null) {
                    S.presentFragment(new otc());
                    break;
                }
                break;
        }
    }

    public /* synthetic */ l07(byte b) {
        this.a = b;
    }

    @Override // zd3
    public final void g(bz8 bz8Var) {
    }
}
