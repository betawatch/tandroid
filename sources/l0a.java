// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class l0a extends k0a {
    public final TL_iv.pageBlockPhoto w0;
    public final TLRPC.Photo x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public l0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockPhoto pageblockphoto, boolean z) {
        super(d1aVar, rect, i, z);
        int i2;
        int i3;
        this.w0 = pageblockphoto;
        TLRPC.Photo u = d1aVar.u(pageblockphoto.photo_id);
        this.x0 = u;
        TLRPC.PhotoSize photoSize = null;
        if (u != null) {
            photoSize = kj4.x(u.sizes, cm.a1(false), false, null, false);
            this.y0 = photoSize;
            this.z0 = kj4.S(u.sizes);
        } else {
            this.y0 = null;
            this.z0 = null;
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
        Point point = cm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i4 = (int) ((max2 / Math.max(1, i3)) * i2);
            max = max2;
        }
        this.h0 = i4;
        this.i0 = max;
        n0();
    }

    @Override // k0a
    public final void k0(boolean z) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Photo photo = this.x0;
        if (photo == null || (photoSize = this.y0) == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
        qy5 i = tL_photoStrippedSize != null ? qy5.i(tL_photoStrippedSize, photo) : null;
        qy5 i2 = qy5.i(photoSize, photo);
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.R = i2;
        d1a d1aVar = this.a;
        if (z) {
            imageReceiver.X(null, null, qy5.i(photoSize, photo), null, i, "b1", null, photoSize.size, null, d1aVar.b, 1);
        } else {
            imageReceiver.X(null, null, null, null, i, "b1", null, photoSize.size, null, d1aVar.b, 1);
        }
    }

    @Override // k0a
    public final boolean m0() {
        TLRPC.PhotoSize photoSize = this.y0;
        if (photoSize != null) {
            d1a d1aVar = this.a;
            kj4.H(d1aVar.a);
            File L = kj4.L(photoSize, null, true, true);
            kj4.H(d1aVar.a);
            File L2 = kj4.L(photoSize, null, false, true);
            if (!L.exists() && (L2 == null || !L2.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // k0a
    public final TL_iv.PageBlock o0() {
        return this.w0;
    }

    @Override // k0a
    public final String p0() {
        return kj4.s(null, this.y0);
    }

    @Override // k0a
    public final boolean s0() {
        TL_iv.pageBlockPhoto pageblockphoto = this.w0;
        return pageblockphoto != null && pageblockphoto.spoiler;
    }
}
