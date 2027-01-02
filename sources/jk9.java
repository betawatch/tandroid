// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class jk9 extends ik9 {
    public final bkc w0;
    public final TLRPC.Photo x0;
    public final qnc y0;
    public final znc z0;

    public jk9(al9 al9Var, Rect rect, int i, bkc bkcVar, boolean z) {
        super(al9Var, rect, i, z);
        int i2;
        int i3;
        this.w0 = bkcVar;
        TLRPC.Photo u = al9Var.u(bkcVar.photo_id);
        this.x0 = u;
        qnc qncVar = null;
        if (u != null) {
            qncVar = sc4.y(u.sizes, pm.b1(false), false, null, false);
            this.y0 = qncVar;
            this.z0 = sc4.T(u.sizes);
        } else {
            this.y0 = null;
            this.z0 = null;
        }
        if (qncVar != null) {
            i2 = qncVar.w;
            i3 = qncVar.h;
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

    @Override // ik9
    public final void k0(boolean z) {
        qnc qncVar;
        TLRPC.Photo photo = this.x0;
        if (photo == null || (qncVar = this.y0) == null) {
            return;
        }
        znc zncVar = this.z0;
        vo5 h = zncVar != null ? vo5.h(zncVar, photo) : null;
        vo5 h2 = vo5.h(qncVar, photo);
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.R = h2;
        al9 al9Var = this.a;
        if (z) {
            imageReceiver.W(null, null, vo5.h(qncVar, photo), null, h, "b1", null, qncVar.size, null, al9Var.b, 1);
        } else {
            imageReceiver.W(null, null, null, null, h, "b1", null, qncVar.size, null, al9Var.b, 1);
        }
    }

    @Override // ik9
    public final boolean m0() {
        qnc qncVar = this.y0;
        if (qncVar != null) {
            al9 al9Var = this.a;
            sc4.I(al9Var.a);
            File M = sc4.M(qncVar, null, true, true);
            sc4.I(al9Var.a);
            File M2 = sc4.M(qncVar, null, false, true);
            if (!M.exists() && (M2 == null || !M2.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // ik9
    public final oic o0() {
        return this.w0;
    }

    @Override // ik9
    public final String p0() {
        return sc4.t(null, this.y0);
    }

    @Override // ik9
    public final boolean s0() {
        bkc bkcVar = this.w0;
        return bkcVar != null && bkcVar.spoiler;
    }
}
