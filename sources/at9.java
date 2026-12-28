// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class at9 extends ns9 {
    public final boolean A0;
    public final boolean B0;
    public final TL_iv.pageBlockVideo w0;
    public final TLRPC.Document x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public at9(ft9 ft9Var, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(ft9Var, rect, i, z);
        int i2;
        int i3;
        int i4;
        this.w0 = pageblockvideo;
        TLRPC.Document s = ft9Var.s(pageblockvideo.video_id);
        this.x0 = s;
        boolean X4 = xa7.X4(s);
        this.B0 = X4;
        int i5 = 0;
        this.A0 = X4 || xa7.F3(s, false);
        int i6 = 100;
        if (s != null) {
            this.y0 = og4.y(s.thumbs, yv7.q5, false, null, true);
            this.z0 = og4.T(s.thumbs);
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
        Point point = nm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i9 = (int) ((max2 / Math.max(1, i2)) * i6);
            max = max2;
        }
        this.h0 = i9;
        this.i0 = max;
        n0();
    }

    @Override // ns9
    public final boolean j0() {
        if (this.B0) {
            boolean z = fna.a;
            return crh.e(1024);
        }
        boolean z2 = fna.a;
        return crh.e(2048);
    }

    @Override // ns9
    public final void k0(boolean z) {
        TLRPC.Document document = this.x0;
        if (document == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
        yt5 c = tL_photoStrippedSize != null ? yt5.c(tL_photoStrippedSize, document) : null;
        TLRPC.PhotoSize photoSize = this.y0;
        yt5 c2 = photoSize != null ? yt5.c(photoSize, document) : null;
        yt5 b = yt5.b(document);
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.R = b;
        ft9 ft9Var = this.a;
        if (!z || !this.A0 || (!j0() && !this.r0)) {
            imageReceiver.W(null, null, c2, null, c, "b1", null, document.size, "mp4", ft9Var.b, 1);
            return;
        }
        imageReceiver.x0 = true;
        imageReceiver.L(1);
        imageReceiver.W(yt5.b(document), "g", c2, null, c, "b1", null, document.size, "mp4", ft9Var.b, 1);
    }

    @Override // ns9
    public final boolean l0() {
        TLRPC.Document document = this.x0;
        if (document == null) {
            return false;
        }
        if (this.A0) {
            return j0() && au3.q(this.a.a).c(4, document.size);
        }
        return true;
    }

    @Override // ns9
    public final boolean m0() {
        TLRPC.Document document = this.x0;
        if (document != null) {
            ft9 ft9Var = this.a;
            og4.I(ft9Var.a);
            File L = og4.L(document);
            og4.I(ft9Var.a);
            File M = og4.M(document, null, true, true);
            if ((L == null || !L.exists()) && (M == null || !M.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // ns9
    public final TL_iv.PageBlock o0() {
        return this.w0;
    }

    @Override // ns9
    public final String p0() {
        return og4.t(null, this.x0);
    }

    @Override // ns9
    public final boolean q0() {
        return this.A0;
    }

    @Override // ns9
    public final boolean r0() {
        return this.B0;
    }

    @Override // ns9
    public final boolean s0() {
        TL_iv.pageBlockVideo pageblockvideo = this.w0;
        return pageblockvideo != null && pageblockvideo.spoiler;
    }
}
