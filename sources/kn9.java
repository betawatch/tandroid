// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class kn9 extends xm9 {
    public final TL_iv.pageBlockVideo r0;
    public final TLRPC.Document s0;
    public final TLRPC.PhotoSize t0;
    public final TLRPC.TL_photoStrippedSize u0;
    public final boolean v0;
    public final boolean w0;

    public kn9(pn9 pn9Var, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(pn9Var, rect, i, z);
        int i2;
        int i3;
        int i4;
        this.r0 = pageblockvideo;
        TLRPC.Document s = pn9Var.s(pageblockvideo.video_id);
        this.s0 = s;
        boolean J4 = y57.J4(s);
        this.w0 = J4;
        int i5 = 0;
        this.v0 = J4 || y57.s3(s, false);
        int i6 = 100;
        if (s != null) {
            this.t0 = tc4.x(s.thumbs, ep7.q5, false, null, true);
            this.u0 = tc4.R(s.thumbs);
            while (true) {
                if (i5 >= this.s0.attributes.size()) {
                    i2 = 100;
                    i3 = 100;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.s0.attributes.get(i5);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i3 = documentAttribute.w;
                    i2 = documentAttribute.h;
                    break;
                }
                i5++;
            }
            if (i3 <= 0 || i2 <= 0) {
                TLRPC.PhotoSize photoSize = this.t0;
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
            this.t0 = null;
            this.u0 = null;
            i2 = 100;
        }
        int i9 = this.c;
        int max = (int) ((i9 / Math.max(1, i6)) * i2);
        Point point = gl.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i9 = (int) ((max2 / Math.max(1, i2)) * i6);
            max = max2;
        }
        this.c0 = i9;
        this.d0 = max;
        l0();
    }

    @Override // xm9
    public final boolean h0() {
        if (this.w0) {
            boolean z = kha.a;
            return l96.e(1024);
        }
        boolean z2 = kha.a;
        return l96.e(2048);
    }

    @Override // xm9
    public final void i0(boolean z) {
        TLRPC.Document document = this.s0;
        if (document == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.u0;
        io5 c = tL_photoStrippedSize != null ? io5.c(tL_photoStrippedSize, document) : null;
        TLRPC.PhotoSize photoSize = this.t0;
        io5 c2 = photoSize != null ? io5.c(photoSize, document) : null;
        ImageReceiver imageReceiver = this.Y;
        pn9 pn9Var = this.a;
        if (!z || !this.v0 || (!h0() && !this.m0)) {
            imageReceiver.Y(null, null, c2, null, c, "b1", null, document.size, "mp4", pn9Var.b, 1);
            return;
        }
        imageReceiver.u0 = true;
        imageReceiver.M(1);
        imageReceiver.Y(io5.b(document), "g", c2, null, c, "b1", null, document.size, "mp4", pn9Var.b, 1);
    }

    @Override // xm9
    public final boolean j0() {
        TLRPC.Document document = this.s0;
        if (document == null) {
            return false;
        }
        if (this.v0) {
            return h0() && vq3.q(this.a.a).c(4, document.size);
        }
        return true;
    }

    @Override // xm9
    public final boolean k0() {
        TLRPC.Document document = this.s0;
        if (document != null) {
            pn9 pn9Var = this.a;
            tc4.H(pn9Var.a);
            File J = tc4.J(document);
            tc4.H(pn9Var.a);
            File K = tc4.K(document, null, true, true);
            if ((J == null || !J.exists()) && (K == null || !K.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // xm9
    public final TL_iv.PageBlock m0() {
        return this.r0;
    }

    @Override // xm9
    public final String n0() {
        return tc4.s(null, this.s0);
    }

    @Override // xm9
    public final boolean o0() {
        return this.v0;
    }

    @Override // xm9
    public final boolean p0() {
        return this.w0;
    }

    @Override // xm9
    public final boolean q0() {
        TL_iv.pageBlockVideo pageblockvideo = this.r0;
        return pageblockvideo != null && pageblockvideo.spoiler;
    }
}
