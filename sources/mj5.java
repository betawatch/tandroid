// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class mj5 implements gt3 {
    public final boolean E;
    public boolean F;
    public TLRPC.MessageExtendedMedia G;
    public String H;
    public final RadialProgress2 I;
    public int J;
    public final int K;
    public final int L;
    public int M;
    public mub N;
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

    public mj5(yd2 yd2Var, xa7 xa7Var, TLRPC.MessageExtendedMedia messageExtendedMedia, boolean z, int i, int i2) {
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
            z2 = (messageMedia instanceof TLRPC.TL_messageMediaDocument) && xa7.M4(messageMedia.document);
            this.E = z2;
            i3 = (int) Math.max(1L, Math.round(xa7.H0(messageMedia.document)));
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
            this.N = new mub(bm.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(yd2Var);
        this.f = imageReceiver;
        imageReceiver.p1 = null;
        this.n = i;
        this.r = i2;
        this.K = it3.q(yd2Var.d6).k();
        c(messageExtendedMedia, xa7Var);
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
    public final void c(TLRPC.MessageExtendedMedia messageExtendedMedia, xa7 xa7Var) {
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
        String m = go4.m(i, i2, "_");
        boolean z2 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
        ImageReceiver imageReceiver = this.f;
        if (z2) {
            this.h = true;
            this.x = null;
            imageReceiver.d0(qt5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb, xa7Var.k), m.concat("_b2"), null, null, xa7Var, 0);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.4f);
            bm.h(colorMatrix, -0.1f);
            imageReceiver.p1 = new ColorMatrixColorFilter(colorMatrix);
            return;
        }
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia)) {
            return;
        }
        boolean z3 = xa7Var.j2;
        this.h = z3;
        if (z3) {
            m = m.concat("_b3");
        }
        imageReceiver.p1 = null;
        TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
        this.x = xa7.V0(messageMedia);
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
            TLRPC.PhotoSize x = uf4.x(tL_messageMediaPhoto.photo.sizes, bm.a1(false), true, null, true);
            TLRPC.PhotoSize x2 = uf4.x(tL_messageMediaPhoto.photo.sizes, Math.min(i, i2) / 100, false, x, false);
            qt5 i3 = qt5.i(x, tL_messageMediaPhoto.photo);
            qt5 i4 = qt5.i(x2, tL_messageMediaPhoto.photo);
            String str = m;
            imageReceiver.Z(i3, str, i4, str, null, 0L, null, xa7Var, 0);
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
            boolean z7 = doa.a;
            if (we6.e(1024)) {
                z = true;
                this.F = z;
                if (z6 && z5 && (document2 = tL_messageMediaDocument.document) != null) {
                    TLRPC.PhotoSize x3 = uf4.x(document2.thumbs, bm.a1(false), true, null, true);
                    TLRPC.PhotoSize x4 = uf4.x(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, x3, false);
                    qt5 b = qt5.b(tL_messageMediaDocument.document);
                    qt5 c = qt5.c(x3, tL_messageMediaDocument.document);
                    qt5 c2 = qt5.c(x4, tL_messageMediaDocument.document);
                    boolean z8 = this.F;
                    qt5 qt5Var = z8 ? b : null;
                    String str2 = m;
                    imageReceiver.Y(qt5Var, m.concat(z8 ? "_g" : ""), c, str2, c2, str2, null, 0L, null, xa7Var, 0);
                    return;
                }
                document = tL_messageMediaDocument.document;
                if (document == null) {
                    TLRPC.PhotoSize x5 = uf4.x(document.thumbs, bm.a1(false), true, null, true);
                    TLRPC.PhotoSize x6 = uf4.x(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, x5, false);
                    qt5 c3 = qt5.c(x5, tL_messageMediaDocument.document);
                    qt5 c4 = qt5.c(x6, tL_messageMediaDocument.document);
                    String str3 = m;
                    imageReceiver.Z(c3, str3, c4, str3, null, 0L, null, xa7Var, 0);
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

    @Override // gt3
    public final int getObserverTag() {
        return this.K;
    }

    @Override // gt3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.downloadProgress = min;
        this.I.n(true, min);
        b(min < 1.0f ? 3 : a());
        this.e.invalidate();
    }

    @Override // gt3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.uploadProgress = min;
        this.I.n(true, min);
        b(min < 1.0f ? 3 : this.y ? 6 : a());
        this.e.invalidate();
    }

    @Override // gt3
    public final void C(boolean z) {
    }

    @Override // gt3
    public final void O(String str) {
    }
}
