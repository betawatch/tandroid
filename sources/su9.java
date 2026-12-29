// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class su9 extends fu9 {
    public final boolean A0;
    public final boolean B0;
    public final TL_iv.pageBlockVideo w0;
    public final TLRPC.Document x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public su9(xu9 xu9Var, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(xu9Var, rect, i, z);
        int i2;
        int i3;
        int i4;
        this.w0 = pageblockvideo;
        TLRPC.Document s = xu9Var.s(pageblockvideo.video_id);
        this.x0 = s;
        boolean Y4 = dc7.Y4(s);
        this.B0 = Y4;
        int i5 = 0;
        this.A0 = Y4 || dc7.G3(s, false);
        int i6 = 100;
        if (s != null) {
            this.y0 = pg4.y(s.thumbs, ex7.q5, false, null, true);
            this.z0 = pg4.T(s.thumbs);
            while (true) {
                if (i5 >= this.x0.attributes.size()) {
                    i2 = 100;
                    i3 = 100;
                    break;
                }
                u0c u0cVar = this.x0.attributes.get(i5);
                if (u0cVar instanceof b1c) {
                    i3 = u0cVar.w;
                    i2 = u0cVar.h;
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

    @Override // fu9
    public final boolean j0() {
        if (this.B0) {
            boolean z = apa.a;
            return tuh.e(1024);
        }
        boolean z2 = apa.a;
        return tuh.e(2048);
    }

    @Override // fu9
    public final void k0(boolean z) {
        TLRPC.Document document = this.x0;
        if (document == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
        au5 c = tL_photoStrippedSize != null ? au5.c(tL_photoStrippedSize, document) : null;
        TLRPC.PhotoSize photoSize = this.y0;
        au5 c2 = photoSize != null ? au5.c(photoSize, document) : null;
        au5 b = au5.b(document);
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.R = b;
        xu9 xu9Var = this.a;
        if (!z || !this.A0 || (!j0() && !this.r0)) {
            imageReceiver.W(null, null, c2, null, c, "b1", null, document.size, "mp4", xu9Var.b, 1);
            return;
        }
        imageReceiver.x0 = true;
        imageReceiver.L(1);
        imageReceiver.W(au5.b(document), "g", c2, null, c, "b1", null, document.size, "mp4", xu9Var.b, 1);
    }

    @Override // fu9
    public final boolean l0() {
        TLRPC.Document document = this.x0;
        if (document == null) {
            return false;
        }
        if (this.A0) {
            return j0() && bu3.q(this.a.a).c(4, document.size);
        }
        return true;
    }

    @Override // fu9
    public final boolean m0() {
        TLRPC.Document document = this.x0;
        if (document != null) {
            xu9 xu9Var = this.a;
            pg4.I(xu9Var.a);
            File L = pg4.L(document);
            pg4.I(xu9Var.a);
            File M = pg4.M(document, null, true, true);
            if ((L == null || !L.exists()) && (M == null || !M.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // fu9
    public final TL_iv.PageBlock o0() {
        return this.w0;
    }

    @Override // fu9
    public final String p0() {
        return pg4.t(null, this.x0);
    }

    @Override // fu9
    public final boolean q0() {
        return this.A0;
    }

    @Override // fu9
    public final boolean r0() {
        return this.B0;
    }

    @Override // fu9
    public final boolean s0() {
        TL_iv.pageBlockVideo pageblockvideo = this.w0;
        return pageblockvideo != null && pageblockvideo.spoiler;
    }
}
