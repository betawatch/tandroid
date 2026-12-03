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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class jnb implements Vector.TLDeserializer, hr5, NativeLifecycleLock.NativeDisposer, md, rub, sub, z26, gbc, js2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ jnb(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void c() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void f(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void g(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void h(Throwable th) {
        throw new RuntimeException(th);
    }

    @Override // hr5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if ((imageReceiver.k0 instanceof q94) || (imageReceiver.T instanceof q94) || (imageReceiver.b0 instanceof q94) || (imageReceiver.n0 instanceof q94)) {
            imageReceiver.p1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
    }

    @Override // js2
    public final Object X(rn2 rn2Var) {
        cbc lambda$getComponents$0;
        cbc lambda$getComponents$1;
        cbc lambda$getComponents$2;
        switch (this.a) {
            case 21:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(rn2Var);
                return lambda$getComponents$0;
            case 22:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(rn2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(rn2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // sub
    public final void a(int i, View view) {
        i8c i8cVar = (i8c) view;
        ShapeDrawable shapeDrawable = i8cVar.j0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            i8cVar.j0.invalidateSelf();
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TL_wallet.cardSticker.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TL_wallet.currencyRate.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TL_wallet.holderDc.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_wallet.nftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TL_wallet.tonConnectRequest.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_wallet.walletUserAddress.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            case 19:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
            default:
                return Vector.Int.TLDeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 12:
                TimestampAligner.lambda$dispose$1(j);
                break;
            default:
                TurnCustomizer.lambda$dispose$0(j);
                break;
        }
    }

    @Override // rub
    public final int e(View view) {
        ShapeDrawable shapeDrawable = ((i8c) view).j0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // z26
    public final void l(Exception exc) {
        ue4.g(exc, true);
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 13:
                pdVar.dismiss();
                break;
            default:
                pdVar.dismiss();
                break;
        }
    }

    @Override // gbc
    public final void d(Exception exc) {
    }

    @Override // hr5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // hr5
    public final void H(int i, Drawable drawable) {
    }
}
