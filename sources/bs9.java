// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class bs9 extends or9 {
    public final TL_iv.pageBlockVideo t0;
    public final TLRPC.Document u0;
    public final TLRPC.PhotoSize v0;
    public final TLRPC.TL_photoStrippedSize w0;
    public final boolean x0;
    public final boolean y0;

    public bs9(gs9 gs9Var, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(gs9Var, rect, i, z);
        int i2;
        int i3;
        int i4;
        this.t0 = pageblockvideo;
        TLRPC.Document s = gs9Var.s(pageblockvideo.video_id);
        this.u0 = s;
        boolean K4 = k97.K4(s);
        this.y0 = K4;
        int i5 = 0;
        this.x0 = K4 || k97.t3(s, false);
        int i6 = 100;
        if (s != null) {
            this.v0 = df4.x(s.thumbs, yt7.q5, false, null, true);
            this.w0 = df4.S(s.thumbs);
            while (true) {
                if (i5 >= this.u0.attributes.size()) {
                    i2 = 100;
                    i3 = 100;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.u0.attributes.get(i5);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i3 = documentAttribute.w;
                    i2 = documentAttribute.h;
                    break;
                }
                i5++;
            }
            if (i3 <= 0 || i2 <= 0) {
                TLRPC.PhotoSize photoSize = this.v0;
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
            this.v0 = null;
            this.w0 = null;
            i2 = 100;
        }
        int i9 = this.c;
        int max = (int) ((i9 / Math.max(1, i6)) * i2);
        Point point = ul.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i9 = (int) ((max2 / Math.max(1, i2)) * i6);
            max = max2;
        }
        this.e0 = i9;
        this.f0 = max;
        n0();
    }

    @Override // or9
    public final boolean j0() {
        if (this.y0) {
            boolean z = fma.a;
            return wc6.e(1024);
        }
        boolean z2 = fma.a;
        return wc6.e(2048);
    }

    @Override // or9
    public final void k0(boolean z) {
        TLRPC.Document document = this.u0;
        if (document == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.w0;
        sr5 c = tL_photoStrippedSize != null ? sr5.c(tL_photoStrippedSize, document) : null;
        TLRPC.PhotoSize photoSize = this.v0;
        sr5 c2 = photoSize != null ? sr5.c(photoSize, document) : null;
        sr5 b = sr5.b(document);
        ImageReceiver imageReceiver = this.a0;
        imageReceiver.O = b;
        gs9 gs9Var = this.a;
        if (!z || !this.x0 || (!j0() && !this.o0)) {
            imageReceiver.Y(null, null, c2, null, c, "b1", null, document.size, "mp4", gs9Var.b, 1);
            return;
        }
        imageReceiver.u0 = true;
        imageReceiver.M(1);
        imageReceiver.Y(sr5.b(document), "g", c2, null, c, "b1", null, document.size, "mp4", gs9Var.b, 1);
    }

    @Override // or9
    public final boolean l0() {
        TLRPC.Document document = this.u0;
        if (document == null) {
            return false;
        }
        if (this.x0) {
            return j0() && ss3.q(this.a.a).c(4, document.size);
        }
        return true;
    }

    @Override // or9
    public final boolean m0() {
        TLRPC.Document document = this.u0;
        if (document != null) {
            gs9 gs9Var = this.a;
            df4.H(gs9Var.a);
            File K = df4.K(document);
            df4.H(gs9Var.a);
            File L = df4.L(document, null, true, true);
            if ((K == null || !K.exists()) && (L == null || !L.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // or9
    public final TL_iv.PageBlock o0() {
        return this.t0;
    }

    @Override // or9
    public final String p0() {
        return df4.s(null, this.u0);
    }

    @Override // or9
    public final boolean q0() {
        return this.x0;
    }

    @Override // or9
    public final boolean r0() {
        return this.y0;
    }

    @Override // or9
    public final boolean s0() {
        TL_iv.pageBlockVideo pageblockvideo = this.t0;
        return pageblockvideo != null && pageblockvideo.spoiler;
    }
}
