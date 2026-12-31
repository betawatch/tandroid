// default package

import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLParseException;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_keyboard;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class une implements Vector.TLDeserializer, xq5, NativeLifecycleLock.NativeDisposer, te {
    public final /* synthetic */ byte a;

    public /* synthetic */ une(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void a() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void b(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void c(Throwable th) {
        throw new RuntimeException(th);
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if ((imageReceiver.n0 instanceof g94) || (imageReceiver.W instanceof g94) || (imageReceiver.e0 instanceof g94) || (imageReceiver.q0 instanceof g94)) {
            imageReceiver.r1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final Object deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        uud uudVar = null;
        jzb jzbVar = null;
        g9c g9cVar = null;
        wkb wkbVar = null;
        switch (this.a) {
            case 0:
                if (-103410961 != i) {
                    int i2 = uud.a;
                } else {
                    uudVar = new uud();
                }
                return (uud) TLObject.TLdeserialize("wallet.holderDc", uudVar, inputSerializedData, i, z);
            case 1:
                switch (i) {
                    case -1020528102:
                        wkbVar = wkb.a;
                        break;
                    case -247016673:
                        wkbVar = wkb.d;
                        break;
                    case 84480319:
                        wkbVar = wkb.c;
                        break;
                    case 2080104188:
                        wkbVar = wkb.b;
                        break;
                    case 2104224014:
                        wkbVar = wkb.e;
                        break;
                }
                if (wkbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "AttachMenuPeerType", i, z);
                }
                return wkbVar;
            case 2:
                return okb.a(inputSerializedData, i, z);
            case 3:
                return qlb.a(inputSerializedData, i, z);
            case 4:
                return rrc.a(inputSerializedData, i, z);
            case 5:
                return sad.a(inputSerializedData, i, z);
            case 6:
                return ksb.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return jvb.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TLRPC.PhotoSize.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TLRPC.Document.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return s8d.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return rqc.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_keyboard.KeyboardInlineButtonRow.TLdeserialize(inputSerializedData, i, z);
            case 13:
                if (2002815875 != i) {
                    int i3 = g9c.a;
                } else {
                    g9cVar = new g9c();
                    g9cVar.buttons = new ArrayList<>();
                }
                return (g9c) TLObject.TLdeserialize("keyboardButtonRow", g9cVar, inputSerializedData, i, z);
            case 14:
                return wjc.TLdeserialize(inputSerializedData, i, z);
            case 15:
                return TLRPC.Photo.TLdeserialize(inputSerializedData, i, z);
            case 16:
                switch (i) {
                    case -2093215828:
                        jzbVar = jzb.e;
                        break;
                    case -681130742:
                        jzbVar = jzb.c;
                        break;
                    case 238759180:
                        jzbVar = jzb.a;
                        break;
                    case 813821341:
                        jzbVar = jzb.f;
                        break;
                    case 1589952067:
                        jzbVar = jzb.d;
                        break;
                    case 1664413338:
                        jzbVar = jzb.b;
                        break;
                }
                if (jzbVar == null) {
                    TLParseException.doThrowOrLog(inputSerializedData, "InlineQueryPeerType", i, z);
                }
                return jzbVar;
            case 17:
                return TL_keyboard.KeyboardInlineButton.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return hwc.a(inputSerializedData, i, z);
            case 19:
                return xxc.a(inputSerializedData, i, z);
            case 20:
                return mfc.TLdeserialize(inputSerializedData, i, z);
            default:
                return e0d.a(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        TimestampAligner.lambda$dispose$1(j);
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        switch (this.a) {
            case 27:
                bfVar.dismiss();
                break;
            default:
                bfVar.dismiss();
                break;
        }
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }
}
