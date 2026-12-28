// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uj5 implements yt3 {
    public final boolean H;
    public boolean I;
    public efc J;
    public String K;
    public final RadialProgress2 L;
    public int M;
    public final int N;
    public final int O;
    public int P;
    public qfe Q;
    public boolean R;
    public int a;
    public int b;
    public int c;
    public int d;
    public final od2 e;
    public final ImageReceiver f;
    public boolean h;
    public final int n;
    public final int r;
    public final float[] s = new float[8];
    public final Path w = new Path();
    public String x;
    public final boolean y;

    public uj5(od2 od2Var, xa7 xa7Var, efc efcVar, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        this.M = 4;
        this.O = 0;
        this.P = 0;
        this.e = od2Var;
        this.y = z;
        this.H = false;
        if (efcVar instanceof ffc) {
            TLRPC.MessageMedia messageMedia = ((ffc) efcVar).media;
            z2 = (messageMedia instanceof TLRPC.TL_messageMediaDocument) && xa7.X4(messageMedia.document);
            this.H = z2;
            i3 = (int) Math.max(1L, Math.round(xa7.K0(messageMedia.document)));
            this.O = i3;
        } else if (efcVar instanceof gfc) {
            gfc gfcVar = (gfc) efcVar;
            z2 = (gfcVar.flags & 4) != 0;
            this.H = z2;
            i3 = gfcVar.video_duration;
            this.O = i3;
        } else {
            i3 = 0;
            z2 = false;
        }
        if (z2) {
            this.P = i3;
            this.Q = new qfe(nm.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(od2Var);
        this.f = imageReceiver;
        imageReceiver.r1 = null;
        this.n = i;
        this.r = i2;
        this.N = au3.q(od2Var.g6).k();
        c(efcVar, xa7Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(od2Var, od2Var.getResourcesProvider());
        this.L = radialProgress2;
        int a = a();
        this.M = a;
        radialProgress2.setIcon(a, false, false);
    }

    public final int a() {
        return (!this.H || this.I) ? 4 : 0;
    }

    public final void b(int i) {
        if (i != this.M) {
            this.M = i;
            this.L.setIcon(i, true, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(efc efcVar, xa7 xa7Var) {
        boolean z;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (this.J == efcVar) {
            return;
        }
        this.J = efcVar;
        this.I = false;
        int i = this.n;
        int i2 = this.r;
        String o = rh4.o(i, i2, "_");
        boolean z2 = efcVar instanceof gfc;
        ImageReceiver imageReceiver = this.f;
        if (z2) {
            this.h = true;
            this.x = null;
            imageReceiver.b0(yt5.f(((gfc) efcVar).thumb, xa7Var.k), o.concat("_b2"), null, null, xa7Var, 0);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.4f);
            nm.h(colorMatrix, -0.1f);
            imageReceiver.r1 = new ColorMatrixColorFilter(colorMatrix);
            return;
        }
        if (!(efcVar instanceof ffc)) {
            return;
        }
        boolean z3 = xa7Var.k2;
        this.h = z3;
        if (z3) {
            o = o.concat("_b3");
        }
        imageReceiver.r1 = null;
        TLRPC.MessageMedia messageMedia = ((ffc) efcVar).media;
        this.x = xa7.Y0(messageMedia);
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
            TLRPC.PhotoSize y = og4.y(tL_messageMediaPhoto.photo.sizes, nm.b1(false), true, null, true);
            TLRPC.PhotoSize y2 = og4.y(tL_messageMediaPhoto.photo.sizes, Math.min(i, i2) / 100, false, y, false);
            yt5 i3 = yt5.i(y, tL_messageMediaPhoto.photo);
            yt5 i4 = yt5.i(y2, tL_messageMediaPhoto.photo);
            String str = o;
            imageReceiver.X(i3, str, i4, str, null, 0L, null, xa7Var, 0);
            return;
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
            return;
        }
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
        boolean z4 = this.h;
        boolean z5 = this.H;
        boolean z6 = this.y;
        if (!z4 && !z6 && z5) {
            boolean z7 = fna.a;
            if (crh.e(1024)) {
                z = true;
                this.I = z;
                if (z6 && z5 && (document2 = tL_messageMediaDocument.document) != null) {
                    TLRPC.PhotoSize y3 = og4.y(document2.thumbs, nm.b1(false), true, null, true);
                    TLRPC.PhotoSize y4 = og4.y(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, y3, false);
                    yt5 b = yt5.b(tL_messageMediaDocument.document);
                    yt5 c = yt5.c(y3, tL_messageMediaDocument.document);
                    yt5 c2 = yt5.c(y4, tL_messageMediaDocument.document);
                    boolean z8 = this.I;
                    yt5 yt5Var = z8 ? b : null;
                    String str2 = o;
                    imageReceiver.W(yt5Var, o.concat(z8 ? "_g" : ""), c, str2, c2, str2, null, 0L, null, xa7Var, 0);
                    return;
                }
                document = tL_messageMediaDocument.document;
                if (document == null) {
                    TLRPC.PhotoSize y5 = og4.y(document.thumbs, nm.b1(false), true, null, true);
                    TLRPC.PhotoSize y6 = og4.y(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, y5, false);
                    yt5 c3 = yt5.c(y5, tL_messageMediaDocument.document);
                    yt5 c4 = yt5.c(y6, tL_messageMediaDocument.document);
                    String str3 = o;
                    imageReceiver.X(c3, str3, c4, str3, null, 0L, null, xa7Var, 0);
                    return;
                }
                return;
            }
        }
        z = false;
        this.I = z;
        if (z6) {
        }
        document = tL_messageMediaDocument.document;
        if (document == null) {
        }
    }

    @Override // yt3
    public final int getObserverTag() {
        return this.N;
    }

    @Override // yt3
    public final void j(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.J.downloadProgress = min;
        this.L.n(true, min);
        b(min < 1.0f ? 3 : a());
        this.e.invalidate();
    }

    @Override // yt3
    public final void n(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.J.uploadProgress = min;
        this.L.n(true, min);
        b(min < 1.0f ? 3 : this.y ? 6 : a());
        this.e.invalidate();
    }

    @Override // yt3
    public final void H(boolean z) {
    }

    @Override // yt3
    public final void T(String str) {
    }
}
