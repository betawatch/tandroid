// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class ks9 extends js9 {
    public final TL_iv.pageBlockPhoto t0;
    public final TLRPC.Photo u0;
    public final TLRPC.PhotoSize v0;
    public final TLRPC.TL_photoStrippedSize w0;

    public ks9(bt9 bt9Var, Rect rect, int i, TL_iv.pageBlockPhoto pageblockphoto, boolean z) {
        super(bt9Var, rect, i, z);
        int i2;
        int i3;
        this.t0 = pageblockphoto;
        TLRPC.Photo u = bt9Var.u(pageblockphoto.photo_id);
        this.u0 = u;
        TLRPC.PhotoSize photoSize = null;
        if (u != null) {
            photoSize = hf4.x(u.sizes, bm.a1(false), false, null, false);
            this.v0 = photoSize;
            this.w0 = hf4.S(u.sizes);
        } else {
            this.v0 = null;
            this.w0 = null;
        }
        if (photoSize != null) {
            i2 = photoSize.w;
            i3 = photoSize.h;
        } else {
            i2 = 100;
            i3 = 100;
        }
        int i4 = this.c;
        int max = (int) ((i4 / Math.max(1, i2)) * i3);
        Point point = bm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i4 = (int) ((max2 / Math.max(1, i3)) * i2);
            max = max2;
        }
        this.e0 = i4;
        this.f0 = max;
        n0();
    }

    @Override // js9
    public final void k0(boolean z) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Photo photo = this.u0;
        if (photo == null || (photoSize = this.v0) == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.w0;
        ws5 i = tL_photoStrippedSize != null ? ws5.i(tL_photoStrippedSize, photo) : null;
        ws5 i2 = ws5.i(photoSize, photo);
        ImageReceiver imageReceiver = this.a0;
        imageReceiver.O = i2;
        bt9 bt9Var = this.a;
        if (z) {
            imageReceiver.Y(null, null, ws5.i(photoSize, photo), null, i, "b1", null, photoSize.size, null, bt9Var.b, 1);
        } else {
            imageReceiver.Y(null, null, null, null, i, "b1", null, photoSize.size, null, bt9Var.b, 1);
        }
    }

    @Override // js9
    public final boolean m0() {
        TLRPC.PhotoSize photoSize = this.v0;
        if (photoSize != null) {
            bt9 bt9Var = this.a;
            hf4.H(bt9Var.a);
            File L = hf4.L(photoSize, null, true, true);
            hf4.H(bt9Var.a);
            File L2 = hf4.L(photoSize, null, false, true);
            if (!L.exists() && (L2 == null || !L2.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // js9
    public final TL_iv.PageBlock o0() {
        return this.t0;
    }

    @Override // js9
    public final String p0() {
        return hf4.s(null, this.v0);
    }

    @Override // js9
    public final boolean s0() {
        TL_iv.pageBlockPhoto pageblockphoto = this.t0;
        return pageblockphoto != null && pageblockphoto.spoiler;
    }
}
