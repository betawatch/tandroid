// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class fo9 extends eo9 {
    public final TL_iv.pageBlockPhoto t0;
    public final TLRPC.Photo u0;
    public final TLRPC.PhotoSize v0;
    public final TLRPC.TL_photoStrippedSize w0;

    public fo9(wo9 wo9Var, Rect rect, int i, TL_iv.pageBlockPhoto pageblockphoto, boolean z) {
        super(wo9Var, rect, i, z);
        int i2;
        int i3;
        this.t0 = pageblockphoto;
        TLRPC.Photo u = wo9Var.u(pageblockphoto.photo_id);
        this.u0 = u;
        TLRPC.PhotoSize photoSize = null;
        if (u != null) {
            photoSize = zc4.x(u.sizes, hl.Z0(false), false, null, false);
            this.v0 = photoSize;
            this.w0 = zc4.R(u.sizes);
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
        Point point = hl.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i4 = (int) ((max2 / Math.max(1, i3)) * i2);
            max = max2;
        }
        this.e0 = i4;
        this.f0 = max;
        n0();
    }

    @Override // eo9
    public final void k0(boolean z) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Photo photo = this.u0;
        if (photo == null || (photoSize = this.v0) == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.w0;
        mp5 i = tL_photoStrippedSize != null ? mp5.i(tL_photoStrippedSize, photo) : null;
        wo9 wo9Var = this.a;
        ImageReceiver imageReceiver = this.a0;
        if (z) {
            imageReceiver.Y(null, null, mp5.i(photoSize, photo), null, i, "b1", null, photoSize.size, null, wo9Var.b, 1);
        } else {
            imageReceiver.Y(null, null, null, null, i, "b1", null, photoSize.size, null, wo9Var.b, 1);
        }
    }

    @Override // eo9
    public final boolean m0() {
        TLRPC.PhotoSize photoSize = this.v0;
        if (photoSize != null) {
            wo9 wo9Var = this.a;
            zc4.H(wo9Var.a);
            File K = zc4.K(photoSize, null, true, true);
            zc4.H(wo9Var.a);
            File K2 = zc4.K(photoSize, null, false, true);
            if (!K.exists() && (K2 == null || !K2.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // eo9
    public final TL_iv.PageBlock o0() {
        return this.t0;
    }

    @Override // eo9
    public final String p0() {
        return zc4.s(null, this.v0);
    }

    @Override // eo9
    public final boolean s0() {
        TL_iv.pageBlockPhoto pageblockphoto = this.t0;
        return pageblockphoto != null && pageblockphoto.spoiler;
    }
}
