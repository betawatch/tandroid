// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ck5 implements mt3 {
    public final boolean E;
    public boolean F;
    public TLRPC.MessageExtendedMedia G;
    public String H;
    public final RadialProgress2 I;
    public int J;
    public final int K;
    public final int L;
    public int M;
    public dxb N;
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

    public ck5(yd2 yd2Var, fc7 fc7Var, TLRPC.MessageExtendedMedia messageExtendedMedia, boolean z, int i, int i2) {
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
            z2 = (messageMedia instanceof TLRPC.TL_messageMediaDocument) && fc7.U4(messageMedia.document);
            this.E = z2;
            i3 = (int) Math.max(1L, Math.round(fc7.K0(messageMedia.document)));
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
            this.N = new dxb(bm.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(yd2Var);
        this.f = imageReceiver;
        imageReceiver.o1 = null;
        this.n = i;
        this.r = i2;
        this.K = ot3.q(yd2Var.d6).k();
        c(messageExtendedMedia, fc7Var);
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
    public final void c(TLRPC.MessageExtendedMedia messageExtendedMedia, fc7 fc7Var) {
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
        String m = ho4.m(i, i2, "_");
        boolean z2 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
        ImageReceiver imageReceiver = this.f;
        if (z2) {
            this.h = true;
            this.x = null;
            imageReceiver.b0(gu5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb, fc7Var.k), m.concat("_b2"), null, null, fc7Var, 0);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.4f);
            bm.h(colorMatrix, -0.1f);
            imageReceiver.o1 = new ColorMatrixColorFilter(colorMatrix);
            return;
        }
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia)) {
            return;
        }
        boolean z3 = fc7Var.k2;
        this.h = z3;
        if (z3) {
            m = m.concat("_b3");
        }
        imageReceiver.o1 = null;
        TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
        this.x = fc7.Y0(messageMedia);
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
            TLRPC.PhotoSize y = uf4.y(tL_messageMediaPhoto.photo.sizes, bm.b1(false), true, null, true);
            TLRPC.PhotoSize y2 = uf4.y(tL_messageMediaPhoto.photo.sizes, Math.min(i, i2) / 100, false, y, false);
            gu5 i3 = gu5.i(y, tL_messageMediaPhoto.photo);
            gu5 i4 = gu5.i(y2, tL_messageMediaPhoto.photo);
            String str = m;
            imageReceiver.X(i3, str, i4, str, null, 0L, null, fc7Var, 0);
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
            boolean z7 = hqa.a;
            if (nf6.e(1024)) {
                z = true;
                this.F = z;
                if (z6 && z5 && (document2 = tL_messageMediaDocument.document) != null) {
                    TLRPC.PhotoSize y3 = uf4.y(document2.thumbs, bm.b1(false), true, null, true);
                    TLRPC.PhotoSize y4 = uf4.y(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, y3, false);
                    gu5 b = gu5.b(tL_messageMediaDocument.document);
                    gu5 c = gu5.c(y3, tL_messageMediaDocument.document);
                    gu5 c2 = gu5.c(y4, tL_messageMediaDocument.document);
                    boolean z8 = this.F;
                    gu5 gu5Var = z8 ? b : null;
                    String str2 = m;
                    imageReceiver.W(gu5Var, m.concat(z8 ? "_g" : ""), c, str2, c2, str2, null, 0L, null, fc7Var, 0);
                    return;
                }
                document = tL_messageMediaDocument.document;
                if (document == null) {
                    TLRPC.PhotoSize y5 = uf4.y(document.thumbs, bm.b1(false), true, null, true);
                    TLRPC.PhotoSize y6 = uf4.y(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, y5, false);
                    gu5 c3 = gu5.c(y5, tL_messageMediaDocument.document);
                    gu5 c4 = gu5.c(y6, tL_messageMediaDocument.document);
                    String str3 = m;
                    imageReceiver.X(c3, str3, c4, str3, null, 0L, null, fc7Var, 0);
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

    @Override // mt3
    public final int getObserverTag() {
        return this.K;
    }

    @Override // mt3
    public final void h(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.downloadProgress = min;
        this.I.n(true, min);
        b(min < 1.0f ? 3 : a());
        this.e.invalidate();
    }

    @Override // mt3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.uploadProgress = min;
        this.I.n(true, min);
        b(min < 1.0f ? 3 : this.y ? 6 : a());
        this.e.invalidate();
    }

    @Override // mt3
    public final void C(boolean z) {
    }

    @Override // mt3
    public final void N(String str) {
    }
}
