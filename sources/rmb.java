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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class rmb implements Vector.TLDeserializer, nq5, NativeLifecycleLock.NativeDisposer, ed, ztb, aub, f26, oac, wr2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ rmb(byte b) {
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

    @Override // wr2
    public final Object X(dn2 dn2Var) {
        kac lambda$getComponents$0;
        kac lambda$getComponents$1;
        kac lambda$getComponents$2;
        switch (this.a) {
            case 22:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(dn2Var);
                return lambda$getComponents$0;
            case 23:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(dn2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(dn2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // aub
    public final void a(int i, View view) {
        q7c q7cVar = (q7c) view;
        ShapeDrawable shapeDrawable = q7cVar.j0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            q7cVar.j0.invalidateSelf();
        }
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if ((imageReceiver.k0 instanceof v84) || (imageReceiver.T instanceof v84) || (imageReceiver.b0 instanceof v84) || (imageReceiver.n0 instanceof v84)) {
            imageReceiver.p1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TLRPC.PeerLocated.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TL_wallet.cardSticker.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TL_wallet.currencyRate.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_wallet.holderDc.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TL_wallet.nftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TL_wallet.tonConnectRequest.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TL_wallet.walletUserAddress.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        switch (this.a) {
            case 13:
                TimestampAligner.lambda$dispose$1(j);
                break;
            default:
                TurnCustomizer.lambda$dispose$0(j);
                break;
        }
    }

    @Override // ztb
    public final int e(View view) {
        ShapeDrawable shapeDrawable = ((q7c) view).j0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // f26
    public final void l(Exception exc) {
        zd4.g(exc, true);
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        switch (this.a) {
            case 14:
                hdVar.dismiss();
                break;
            default:
                hdVar.dismiss();
                break;
        }
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // oac
    public final void d(Exception exc) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }
}
