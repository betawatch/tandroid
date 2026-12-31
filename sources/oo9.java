// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class oo9 extends no9 {
    public final jlc w0;
    public final TLRPC.Photo x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public oo9(fp9 fp9Var, Rect rect, int i, jlc jlcVar, boolean z) {
        super(fp9Var, rect, i, z);
        int i2;
        int i3;
        this.w0 = jlcVar;
        TLRPC.Photo u = fp9Var.u(jlcVar.photo_id);
        this.x0 = u;
        TLRPC.PhotoSize photoSize = null;
        if (u != null) {
            photoSize = le4.y(u.sizes, pm.b1(false), false, null, false);
            this.y0 = photoSize;
            this.z0 = le4.T(u.sizes);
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
        Point point = pm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i4 = (int) ((max2 / Math.max(1, i3)) * i2);
            max = max2;
        }
        this.h0 = i4;
        this.i0 = max;
        n0();
    }

    @Override // no9
    public final void k0(boolean z) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Photo photo = this.x0;
        if (photo == null || (photoSize = this.y0) == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
        tq5 j = tL_photoStrippedSize != null ? tq5.j(tL_photoStrippedSize, photo) : null;
        tq5 j2 = tq5.j(photoSize, photo);
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.R = j2;
        fp9 fp9Var = this.a;
        if (z) {
            imageReceiver.W(null, null, tq5.j(photoSize, photo), null, j, "b1", null, photoSize.size, null, fp9Var.b, 1);
        } else {
            imageReceiver.W(null, null, null, null, j, "b1", null, photoSize.size, null, fp9Var.b, 1);
        }
    }

    @Override // no9
    public final boolean m0() {
        TLRPC.PhotoSize photoSize = this.y0;
        if (photoSize != null) {
            fp9 fp9Var = this.a;
            le4.I(fp9Var.a);
            File M = le4.M(photoSize, null, true, true);
            le4.I(fp9Var.a);
            File M2 = le4.M(photoSize, null, false, true);
            if (!M.exists() && (M2 == null || !M2.exists())) {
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
        return le4.t(null, this.y0);
    }

    @Override // no9
    public final boolean s0() {
        jlc jlcVar = this.w0;
        return jlcVar != null && jlcVar.spoiler;
    }
}
