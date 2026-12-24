// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class o2a extends b2a {
    public final boolean A0;
    public final boolean B0;
    public final TL_iv.pageBlockVideo w0;
    public final TLRPC.Document x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public o2a(t2a t2aVar, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(t2aVar, rect, i, z);
        int i2;
        int i3;
        int i4;
        this.w0 = pageblockvideo;
        TLRPC.Document s = t2aVar.s(pageblockvideo.video_id);
        this.x0 = s;
        boolean W4 = fi7.W4(s);
        this.B0 = W4;
        int i5 = 0;
        this.A0 = W4 || fi7.E3(s, false);
        int i6 = 100;
        if (s != null) {
            this.y0 = ok4.y(s.thumbs, j38.q5, false, null, true);
            this.z0 = ok4.T(s.thumbs);
            while (true) {
                if (i5 >= this.x0.attributes.size()) {
                    i2 = 100;
                    i3 = 100;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.x0.attributes.get(i5);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i3 = documentAttribute.w;
                    i2 = documentAttribute.h;
                    break;
                }
                i5++;
            }
            if (i3 <= 0 || i2 <= 0) {
                TLRPC.PhotoSize photoSize = this.y0;
                if (photoSize != null) {
                    int i7 = photoSize.w;
                    i6 = photoSize.h;
                    i4 = i7;
                } else {
                    i4 = 100;
                }
                int i8 = i6;
                i6 = i4;
                i2 = i8;
            } else {
                i6 = i3;
            }
        } else {
            this.y0 = null;
            this.z0 = null;
            i2 = 100;
        }
        int i9 = this.c;
        int max = (int) ((i9 / Math.max(1, i6)) * i2);
        Point point = cn.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i9 = (int) ((max2 / Math.max(1, i2)) * i6);
            max = max2;
        }
        this.h0 = i9;
        this.i0 = max;
        n0();
    }

    @Override // b2a
    public final boolean j0() {
        if (this.B0) {
            boolean z = yxa.a;
            return ol6.e(1024);
        }
        boolean z2 = yxa.a;
        return ol6.e(2048);
    }

    @Override // b2a
    public final void k0(boolean z) {
        TLRPC.Document document = this.x0;
        if (document == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
        xz5 c = tL_photoStrippedSize != null ? xz5.c(tL_photoStrippedSize, document) : null;
        TLRPC.PhotoSize photoSize = this.y0;
        xz5 c2 = photoSize != null ? xz5.c(photoSize, document) : null;
        xz5 b = xz5.b(document);
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.R = b;
        t2a t2aVar = this.a;
        if (!z || !this.A0 || (!j0() && !this.r0)) {
            imageReceiver.X(null, null, c2, null, c, "b1", null, document.size, "mp4", t2aVar.b, 1);
            return;
        }
        imageReceiver.x0 = true;
        imageReceiver.L(1);
        imageReceiver.X(xz5.b(document), "g", c2, null, c, "b1", null, document.size, "mp4", t2aVar.b, 1);
    }

    @Override // b2a
    public final boolean l0() {
        TLRPC.Document document = this.x0;
        if (document == null) {
            return false;
        }
        if (this.A0) {
            return j0() && ix3.q(this.a.a).c(4, document.size);
        }
        return true;
    }

    @Override // b2a
    public final boolean m0() {
        TLRPC.Document document = this.x0;
        if (document != null) {
            t2a t2aVar = this.a;
            ok4.I(t2aVar.a);
            File L = ok4.L(document);
            ok4.I(t2aVar.a);
            File M = ok4.M(document, null, true, true);
            if ((L == null || !L.exists()) && (M == null || !M.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // b2a
    public final TL_iv.PageBlock o0() {
        return this.w0;
    }

    @Override // b2a
    public final String p0() {
        return ok4.t(null, this.x0);
    }

    @Override // b2a
    public final boolean q0() {
        return this.A0;
    }

    @Override // b2a
    public final boolean r0() {
        return this.B0;
    }

    @Override // b2a
    public final boolean s0() {
        TL_iv.pageBlockVideo pageblockvideo = this.w0;
        return pageblockvideo != null && pageblockvideo.spoiler;
    }
}
