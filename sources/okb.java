// default package

import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import com.google.firebase.datatransport.TransportRegistrar;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;
import org.webrtc.TurnCustomizer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class okb implements Vector.TLDeserializer, jp5, NativeLifecycleLock.NativeDisposer, fe, xrb, yrb, a16, j8c, zr2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ okb(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void c() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void e(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void g(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void h(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void i(Throwable th) {
        throw new RuntimeException(th);
    }

    @Override // yrb
    public final void a(int i, View view) {
        m5c m5cVar = (m5c) view;
        ShapeDrawable shapeDrawable = m5cVar.f0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            m5cVar.f0.invalidateSelf();
        }
    }

    @Override // zr2
    public final Object b0(hn2 hn2Var) {
        f8c lambda$getComponents$0;
        f8c lambda$getComponents$1;
        f8c lambda$getComponents$2;
        switch (this.a) {
            case 20:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(hn2Var);
                return lambda$getComponents$0;
            case 21:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(hn2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(hn2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TL_wallet.currencyRate.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TL_wallet.holderDc.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TL_wallet.nftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TL_wallet.tonConnectRequest.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TL_wallet.walletUserAddress.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            case 18:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            default:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 11:
                TimestampAligner.lambda$dispose$1(j);
                break;
            default:
                TurnCustomizer.lambda$dispose$0(j);
                break;
        }
    }

    @Override // xrb
    public final int f(View view) {
        ShapeDrawable shapeDrawable = ((m5c) view).f0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // a16
    public final void n(Exception exc) {
        fd4.g(exc, true);
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        switch (this.a) {
            case 12:
                ieVar.dismiss();
                break;
            default:
                ieVar.dismiss();
                break;
        }
    }

    @Override // jp5
    public final void w(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if ((imageReceiver.k0 instanceof s84) || (imageReceiver.T instanceof s84) || (imageReceiver.b0 instanceof s84) || (imageReceiver.n0 instanceof s84)) {
            imageReceiver.p1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
    }

    @Override // j8c
    public final void d(Exception exc) {
    }

    @Override // jp5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // jp5
    public final void G(int i, Drawable drawable) {
    }
}
