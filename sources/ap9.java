// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class ap9 extends no9 {
    public final boolean A0;
    public final boolean B0;
    public final wlc w0;
    public final TLRPC.Document x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public ap9(fp9 fp9Var, Rect rect, int i, wlc wlcVar, boolean z) {
        super(fp9Var, rect, i, z);
        int i2;
        int i3;
        int i4;
        this.w0 = wlcVar;
        TLRPC.Document s = fp9Var.s(wlcVar.video_id);
        this.x0 = s;
        boolean Y4 = z77.Y4(s);
        this.B0 = Y4;
        int i5 = 0;
        this.A0 = Y4 || z77.G3(s, false);
        int i6 = 100;
        if (s != null) {
            this.y0 = le4.y(s.thumbs, ws7.q5, false, null, true);
            this.z0 = le4.T(s.thumbs);
            while (true) {
                if (i5 >= this.x0.attributes.size()) {
                    i2 = 100;
                    i3 = 100;
                    break;
                }
                jvb jvbVar = this.x0.attributes.get(i5);
                if (jvbVar instanceof qvb) {
                    i3 = jvbVar.w;
                    i2 = jvbVar.h;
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
        Point point = pm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i9 = (int) ((max2 / Math.max(1, i2)) * i6);
            max = max2;
        }
        this.h0 = i9;
        this.i0 = max;
        n0();
    }

    @Override // no9
    public final boolean j0() {
        if (this.B0) {
            boolean z = oia.a;
            return a3i.e(1024);
        }
        boolean z2 = oia.a;
        return a3i.e(2048);
    }

    @Override // no9
    public final void k0(boolean z) {
        TLRPC.Document document = this.x0;
        if (document == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
        tq5 d = tL_photoStrippedSize != null ? tq5.d(tL_photoStrippedSize, document) : null;
        TLRPC.PhotoSize photoSize = this.y0;
        tq5 d2 = photoSize != null ? tq5.d(photoSize, document) : null;
        tq5 c = tq5.c(document);
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.R = c;
        fp9 fp9Var = this.a;
        if (!z || !this.A0 || (!j0() && !this.r0)) {
            imageReceiver.W(null, null, d2, null, d, "b1", null, document.size, "mp4", fp9Var.b, 1);
            return;
        }
        imageReceiver.x0 = true;
        imageReceiver.L(1);
        imageReceiver.W(tq5.c(document), "g", d2, null, d, "b1", null, document.size, "mp4", fp9Var.b, 1);
    }

    @Override // no9
    public final boolean l0() {
        TLRPC.Document document = this.x0;
        if (document == null) {
            return false;
        }
        if (this.A0) {
            return j0() && ls3.q(this.a.a).c(4, document.size);
        }
        return true;
    }

    @Override // no9
    public final boolean m0() {
        TLRPC.Document document = this.x0;
        if (document != null) {
            fp9 fp9Var = this.a;
            le4.I(fp9Var.a);
            File L = le4.L(document);
            le4.I(fp9Var.a);
            File M = le4.M(document, null, true, true);
            if ((L == null || !L.exists()) && (M == null || !M.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // no9
    public final wjc o0() {
        return this.w0;
    }

    @Override // no9
    public final String p0() {
        return le4.t(null, this.x0);
    }

    @Override // no9
    public final boolean q0() {
        return this.A0;
    }

    @Override // no9
    public final boolean r0() {
        return this.B0;
    }

    @Override // no9
    public final boolean s0() {
        wlc wlcVar = this.w0;
        return wlcVar != null && wlcVar.spoiler;
    }
}
