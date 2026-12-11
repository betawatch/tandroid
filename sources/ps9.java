// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class ps9 extends cs9 {
    public final TL_iv.pageBlockVideo t0;
    public final TLRPC.Document u0;
    public final TLRPC.PhotoSize v0;
    public final TLRPC.TL_photoStrippedSize w0;
    public final boolean x0;
    public final boolean y0;

    public ps9(us9 us9Var, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(us9Var, rect, i, z);
        int i2;
        int i3;
        int i4;
        this.t0 = pageblockvideo;
        TLRPC.Document s = us9Var.s(pageblockvideo.video_id);
        this.u0 = s;
        boolean K4 = ca7.K4(s);
        this.y0 = K4;
        int i5 = 0;
        this.x0 = K4 || ca7.t3(s, false);
        int i6 = 100;
        if (s != null) {
            this.v0 = gf4.x(s.thumbs, ru7.q5, false, null, true);
            this.w0 = gf4.S(s.thumbs);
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
        Point point = am.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i9 = (int) ((max2 / Math.max(1, i2)) * i6);
            max = max2;
        }
        this.e0 = i9;
        this.f0 = max;
        n0();
    }

    @Override // cs9
    public final boolean j0() {
        if (this.y0) {
            boolean z = uma.a;
            return ae6.e(1024);
        }
        boolean z2 = uma.a;
        return ae6.e(2048);
    }

    @Override // cs9
    public final void k0(boolean z) {
        TLRPC.Document document = this.u0;
        if (document == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.w0;
        vs5 c = tL_photoStrippedSize != null ? vs5.c(tL_photoStrippedSize, document) : null;
        TLRPC.PhotoSize photoSize = this.v0;
        vs5 c2 = photoSize != null ? vs5.c(photoSize, document) : null;
        vs5 b = vs5.b(document);
        ImageReceiver imageReceiver = this.a0;
        imageReceiver.O = b;
        us9 us9Var = this.a;
        if (!z || !this.x0 || (!j0() && !this.o0)) {
            imageReceiver.Y(null, null, c2, null, c, "b1", null, document.size, "mp4", us9Var.b, 1);
            return;
        }
        imageReceiver.u0 = true;
        imageReceiver.M(1);
        imageReceiver.Y(vs5.b(document), "g", c2, null, c, "b1", null, document.size, "mp4", us9Var.b, 1);
    }

    @Override // cs9
    public final boolean l0() {
        TLRPC.Document document = this.u0;
        if (document == null) {
            return false;
        }
        if (this.x0) {
            return j0() && us3.q(this.a.a).c(4, document.size);
        }
        return true;
    }

    @Override // cs9
    public final boolean m0() {
        TLRPC.Document document = this.u0;
        if (document != null) {
            us9 us9Var = this.a;
            gf4.H(us9Var.a);
            File K = gf4.K(document);
            gf4.H(us9Var.a);
            File L = gf4.L(document, null, true, true);
            if ((K == null || !K.exists()) && (L == null || !L.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // cs9
    public final TL_iv.PageBlock o0() {
        return this.t0;
    }

    @Override // cs9
    public final String p0() {
        return gf4.s(null, this.u0);
    }

    @Override // cs9
    public final boolean q0() {
        return this.x0;
    }

    @Override // cs9
    public final boolean r0() {
        return this.y0;
    }

    @Override // cs9
    public final boolean s0() {
        TL_iv.pageBlockVideo pageblockvideo = this.t0;
        return pageblockvideo != null && pageblockvideo.spoiler;
    }
}
