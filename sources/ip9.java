// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class ip9 extends hp9 {
    public final TL_iv.pageBlockPhoto t0;
    public final TLRPC.Photo u0;
    public final TLRPC.PhotoSize v0;
    public final TLRPC.TL_photoStrippedSize w0;

    public ip9(zp9 zp9Var, Rect rect, int i, TL_iv.pageBlockPhoto pageblockphoto, boolean z) {
        super(zp9Var, rect, i, z);
        int i2;
        int i3;
        this.t0 = pageblockphoto;
        TLRPC.Photo u = zp9Var.u(pageblockphoto.photo_id);
        this.u0 = u;
        TLRPC.PhotoSize photoSize = null;
        if (u != null) {
            photoSize = vd4.x(u.sizes, gl.Z0(false), false, null, false);
            this.v0 = photoSize;
            this.w0 = vd4.S(u.sizes);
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
        Point point = gl.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i4 = (int) ((max2 / Math.max(1, i3)) * i2);
            max = max2;
        }
        this.e0 = i4;
        this.f0 = max;
        n0();
    }

    @Override // hp9
    public final void k0(boolean z) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Photo photo = this.u0;
        if (photo == null || (photoSize = this.v0) == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.w0;
        jq5 i = tL_photoStrippedSize != null ? jq5.i(tL_photoStrippedSize, photo) : null;
        zp9 zp9Var = this.a;
        ImageReceiver imageReceiver = this.a0;
        if (z) {
            imageReceiver.Y(null, null, jq5.i(photoSize, photo), null, i, "b1", null, photoSize.size, null, zp9Var.b, 1);
        } else {
            imageReceiver.Y(null, null, null, null, i, "b1", null, photoSize.size, null, zp9Var.b, 1);
        }
    }

    @Override // hp9
    public final boolean m0() {
        TLRPC.PhotoSize photoSize = this.v0;
        if (photoSize != null) {
            zp9 zp9Var = this.a;
            vd4.H(zp9Var.a);
            File L = vd4.L(photoSize, null, true, true);
            vd4.H(zp9Var.a);
            File L2 = vd4.L(photoSize, null, false, true);
            if (!L.exists() && (L2 == null || !L2.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // hp9
    public final TL_iv.PageBlock o0() {
        return this.t0;
    }

    @Override // hp9
    public final String p0() {
        return vd4.s(null, this.v0);
    }

    @Override // hp9
    public final boolean s0() {
        TL_iv.pageBlockPhoto pageblockphoto = this.t0;
        return pageblockphoto != null && pageblockphoto.spoiler;
    }
}
