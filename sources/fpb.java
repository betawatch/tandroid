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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_toncenter;
import org.telegram.tgnet.tl.TL_wallet;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.TimestampAligner;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class fpb implements Vector.TLDeserializer, xr5, NativeLifecycleLock.NativeDisposer, td, nwb, owb, p36, bdc, os2 {
    public final /* synthetic */ byte a;

    public /* synthetic */ fpb(byte b) {
        this.a = b;
    }

    public static /* synthetic */ void b() {
        throw new IllegalStateException();
    }

    public static /* synthetic */ void c(String str) {
        throw new IllegalStateException(str);
    }

    public static /* synthetic */ void d(Throwable th) {
        throw new RuntimeException(th);
    }

    @Override // os2
    public final Object d0(vn2 vn2Var) {
        xcc lambda$getComponents$0;
        xcc lambda$getComponents$1;
        xcc lambda$getComponents$2;
        switch (this.a) {
            case 27:
                lambda$getComponents$0 = TransportRegistrar.lambda$getComponents$0(vn2Var);
                return lambda$getComponents$0;
            case 28:
                lambda$getComponents$1 = TransportRegistrar.lambda$getComponents$1(vn2Var);
                return lambda$getComponents$1;
            default:
                lambda$getComponents$2 = TransportRegistrar.lambda$getComponents$2(vn2Var);
                return lambda$getComponents$2;
        }
    }

    @Override // org.telegram.tgnet.Vector.TLDeserializer
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 0:
                return TL_stories.StoryReaction.TLdeserialize(inputSerializedData, i, z);
            case 1:
                return TL_stories.StoryView.TLdeserialize(inputSerializedData, i, z);
            case 2:
                return TL_toncenter.onrampProviderInfo.TLdeserialize(inputSerializedData, i, z);
            case 3:
                return TL_toncenter.onrampMethodAvailability.TLdeserialize(inputSerializedData, i, z);
            case 4:
                return TLRPC.TL_folderPeer.TLdeserialize(inputSerializedData, i, z);
            case 5:
                return TLRPC.PeerLocated.TLdeserialize(inputSerializedData, i, z);
            case 6:
                return TL_wallet.cardSticker.TLdeserialize(inputSerializedData, i, z);
            case 7:
                return TL_wallet.currencyRate.TLdeserialize(inputSerializedData, i, z);
            case 8:
                return TL_wallet.holderDc.TLdeserialize(inputSerializedData, i, z);
            case 9:
                return TL_wallet.nftAttribute.TLdeserialize(inputSerializedData, i, z);
            case 10:
                return TL_wallet.nftItem.TLdeserialize(inputSerializedData, i, z);
            case 11:
                return TL_wallet.tonConnectRequest.TLdeserialize(inputSerializedData, i, z);
            case 12:
                return TL_wallet.tonConnectSession.TLdeserialize(inputSerializedData, i, z);
            case 13:
                return TL_wallet.walletUserAddress.TLdeserialize(inputSerializedData, i, z);
            case 14:
                return TL_wallet.walletTransaction.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.PollAnswer.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override // org.webrtc.NativeLifecycleLock.NativeDisposer
    public final void dispose(long j) {
        TimestampAligner.lambda$dispose$1(j);
    }

    @Override // owb
    public final void e(int i, View view) {
        dac dacVar = (dac) view;
        ShapeDrawable shapeDrawable = dacVar.j0;
        if (shapeDrawable != null) {
            shapeDrawable.getPaint().setColor(i);
            dacVar.j0.invalidateSelf();
        }
    }

    @Override // nwb
    public final int h(View view) {
        ShapeDrawable shapeDrawable = ((dac) view).j0;
        if (shapeDrawable != null) {
            return shapeDrawable.getPaint().getColor();
        }
        return 0;
    }

    @Override // p36
    public final void n(Exception exc) {
        if4.g(exc, true);
    }

    @Override // td
    public final void r(wd wdVar, int i) {
        switch (this.a) {
            case 19:
                wdVar.dismiss();
                break;
            default:
                wdVar.dismiss();
                break;
        }
    }

    @Override // xr5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        if ((imageReceiver.k0 instanceof u94) || (imageReceiver.T instanceof u94) || (imageReceiver.b0 instanceof u94) || (imageReceiver.n0 instanceof u94)) {
            imageReceiver.p1 = new ColorMatrixColorFilter(new float[]{-1.0f, 0.0f, 0.0f, 0.0f, 255.0f, 0.0f, -1.0f, 0.0f, 0.0f, 255.0f, 0.0f, 0.0f, -1.0f, 0.0f, 255.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f});
        }
    }

    @Override // bdc
    public final void a(Exception exc) {
    }

    @Override // xr5
    public final void t(ImageReceiver imageReceiver) {
    }

    @Override // xr5
    public final void D(int i, Drawable drawable) {
    }
}
