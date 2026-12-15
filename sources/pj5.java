// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class pj5 implements jt3 {
    public final boolean E;
    public boolean F;
    public TLRPC.MessageExtendedMedia G;
    public String H;
    public final RadialProgress2 I;
    public int J;
    public final int K;
    public final int L;
    public int M;
    public vub N;
    public boolean O;
    public int a;
    public int b;
    public int c;
    public int d;
    public final yd2 e;
    public final ImageReceiver f;
    public boolean h;
    public final int n;
    public final int r;
    public final float[] s = new float[8];
    public final Path w = new Path();
    public String x;
    public final boolean y;

    public pj5(yd2 yd2Var, bb7 bb7Var, TLRPC.MessageExtendedMedia messageExtendedMedia, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        this.J = 4;
        this.L = 0;
        this.M = 0;
        this.e = yd2Var;
        this.y = z;
        this.E = false;
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
            z2 = (messageMedia instanceof TLRPC.TL_messageMediaDocument) && bb7.M4(messageMedia.document);
            this.E = z2;
            i3 = (int) Math.max(1L, Math.round(bb7.H0(messageMedia.document)));
            this.L = i3;
        } else if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            TLRPC.TL_messageExtendedMediaPreview tL_messageExtendedMediaPreview = (TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia;
            z2 = (tL_messageExtendedMediaPreview.flags & 4) != 0;
            this.E = z2;
            i3 = tL_messageExtendedMediaPreview.video_duration;
            this.L = i3;
        } else {
            i3 = 0;
            z2 = false;
        }
        if (z2) {
            this.M = i3;
            this.N = new vub(bm.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(yd2Var);
        this.f = imageReceiver;
        imageReceiver.p1 = null;
        this.n = i;
        this.r = i2;
        this.K = lt3.q(yd2Var.d6).k();
        c(messageExtendedMedia, bb7Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(yd2Var, yd2Var.getResourcesProvider());
        this.I = radialProgress2;
        int a = a();
        this.J = a;
        radialProgress2.setIcon(a, false, false);
    }

    public final int a() {
        return (!this.E || this.F) ? 4 : 0;
    }

    public final void b(int i) {
        if (i != this.J) {
            this.J = i;
            this.I.setIcon(i, true, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.MessageExtendedMedia messageExtendedMedia, bb7 bb7Var) {
        boolean z;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (this.G == messageExtendedMedia) {
            return;
        }
        this.G = messageExtendedMedia;
        this.F = false;
        int i = this.n;
        int i2 = this.r;
        String m = jo4.m(i, i2, "_");
        boolean z2 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
        ImageReceiver imageReceiver = this.f;
        if (z2) {
            this.h = true;
            this.x = null;
            imageReceiver.d0(tt5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb, bb7Var.k), m.concat("_b2"), null, null, bb7Var, 0);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.4f);
            bm.h(colorMatrix, -0.1f);
            imageReceiver.p1 = new ColorMatrixColorFilter(colorMatrix);
            return;
        }
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia)) {
            return;
        }
        boolean z3 = bb7Var.j2;
        this.h = z3;
        if (z3) {
            m = m.concat("_b3");
        }
        imageReceiver.p1 = null;
        TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
        this.x = bb7.V0(messageMedia);
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
            TLRPC.PhotoSize x = xf4.x(tL_messageMediaPhoto.photo.sizes, bm.a1(false), true, null, true);
            TLRPC.PhotoSize x2 = xf4.x(tL_messageMediaPhoto.photo.sizes, Math.min(i, i2) / 100, false, x, false);
            tt5 i3 = tt5.i(x, tL_messageMediaPhoto.photo);
            tt5 i4 = tt5.i(x2, tL_messageMediaPhoto.photo);
            String str = m;
            imageReceiver.Z(i3, str, i4, str, null, 0L, null, bb7Var, 0);
            return;
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
            return;
        }
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
        boolean z4 = this.h;
        boolean z5 = this.E;
        boolean z6 = this.y;
        if (!z4 && !z6 && z5) {
            boolean z7 = hoa.a;
            if (ze6.e(1024)) {
                z = true;
                this.F = z;
                if (z6 && z5 && (document2 = tL_messageMediaDocument.document) != null) {
                    TLRPC.PhotoSize x3 = xf4.x(document2.thumbs, bm.a1(false), true, null, true);
                    TLRPC.PhotoSize x4 = xf4.x(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, x3, false);
                    tt5 b = tt5.b(tL_messageMediaDocument.document);
                    tt5 c = tt5.c(x3, tL_messageMediaDocument.document);
                    tt5 c2 = tt5.c(x4, tL_messageMediaDocument.document);
                    boolean z8 = this.F;
                    tt5 tt5Var = z8 ? b : null;
                    String str2 = m;
                    imageReceiver.Y(tt5Var, m.concat(z8 ? "_g" : ""), c, str2, c2, str2, null, 0L, null, bb7Var, 0);
                    return;
                }
                document = tL_messageMediaDocument.document;
                if (document == null) {
                    TLRPC.PhotoSize x5 = xf4.x(document.thumbs, bm.a1(false), true, null, true);
                    TLRPC.PhotoSize x6 = xf4.x(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, x5, false);
                    tt5 c3 = tt5.c(x5, tL_messageMediaDocument.document);
                    tt5 c4 = tt5.c(x6, tL_messageMediaDocument.document);
                    String str3 = m;
                    imageReceiver.Z(c3, str3, c4, str3, null, 0L, null, bb7Var, 0);
                    return;
                }
                return;
            }
        }
        z = false;
        this.F = z;
        if (z6) {
        }
        document = tL_messageMediaDocument.document;
        if (document == null) {
        }
    }

    @Override // jt3
    public final int getObserverTag() {
        return this.K;
    }

    @Override // jt3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.downloadProgress = min;
        this.I.n(true, min);
        b(min < 1.0f ? 3 : a());
        this.e.invalidate();
    }

    @Override // jt3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.uploadProgress = min;
        this.I.n(true, min);
        b(min < 1.0f ? 3 : this.y ? 6 : a());
        this.e.invalidate();
    }

    @Override // jt3
    public final void C(boolean z) {
    }

    @Override // jt3
    public final void O(String str) {
    }
}
