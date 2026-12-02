// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class fg5 implements qr3 {
    public final boolean E;
    public boolean F;
    public TLRPC.MessageExtendedMedia G;
    public String H;
    public final RadialProgress2 I;
    public int J;
    public final int K;
    public final int L;
    public int M;
    public upb N;
    public boolean O;
    public int a;
    public int b;
    public int c;
    public int d;
    public final yc2 e;
    public final ImageReceiver f;
    public boolean h;
    public final int n;
    public final int r;
    public final float[] s = new float[8];
    public final Path w = new Path();
    public String x;
    public final boolean y;

    public fg5(yc2 yc2Var, z77 z77Var, TLRPC.MessageExtendedMedia messageExtendedMedia, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        this.J = 4;
        this.L = 0;
        this.M = 0;
        this.e = yc2Var;
        this.y = z;
        this.E = false;
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
            z2 = (messageMedia instanceof TLRPC.TL_messageMediaDocument) && z77.J4(messageMedia.document);
            this.E = z2;
            i3 = (int) Math.max(1L, Math.round(z77.H0(messageMedia.document)));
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
            this.N = new upb(gl.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(yc2Var);
        this.f = imageReceiver;
        imageReceiver.p1 = null;
        this.n = i;
        this.r = i2;
        this.K = sr3.q(yc2Var.a6).k();
        c(messageExtendedMedia, z77Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(yc2Var, yc2Var.getResourcesProvider());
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
    public final void c(TLRPC.MessageExtendedMedia messageExtendedMedia, z77 z77Var) {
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
        String n = nf4.n(i, i2, "_");
        boolean z2 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
        ImageReceiver imageReceiver = this.f;
        if (z2) {
            this.h = true;
            this.x = null;
            imageReceiver.d0(iq5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb, z77Var.k), n.concat("_b2"), null, null, z77Var, 0);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.4f);
            gl.h(colorMatrix, -0.1f);
            imageReceiver.p1 = new ColorMatrixColorFilter(colorMatrix);
            return;
        }
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia)) {
            return;
        }
        boolean z3 = z77Var.j2;
        this.h = z3;
        if (z3) {
            n = n.concat("_b3");
        }
        imageReceiver.p1 = null;
        TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
        this.x = z77.U0(messageMedia);
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
            TLRPC.PhotoSize x = ud4.x(tL_messageMediaPhoto.photo.sizes, gl.Z0(false), true, null, true);
            TLRPC.PhotoSize x2 = ud4.x(tL_messageMediaPhoto.photo.sizes, Math.min(i, i2) / 100, false, x, false);
            iq5 i3 = iq5.i(x, tL_messageMediaPhoto.photo);
            iq5 i4 = iq5.i(x2, tL_messageMediaPhoto.photo);
            String str = n;
            imageReceiver.Z(i3, str, i4, str, null, 0L, null, z77Var, 0);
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
            boolean z7 = wja.a;
            if (mb6.e(1024)) {
                z = true;
                this.F = z;
                if (z6 && z5 && (document2 = tL_messageMediaDocument.document) != null) {
                    TLRPC.PhotoSize x3 = ud4.x(document2.thumbs, gl.Z0(false), true, null, true);
                    TLRPC.PhotoSize x4 = ud4.x(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, x3, false);
                    iq5 b = iq5.b(tL_messageMediaDocument.document);
                    iq5 c = iq5.c(x3, tL_messageMediaDocument.document);
                    iq5 c2 = iq5.c(x4, tL_messageMediaDocument.document);
                    boolean z8 = this.F;
                    iq5 iq5Var = z8 ? b : null;
                    String str2 = n;
                    imageReceiver.Y(iq5Var, n.concat(z8 ? "_g" : ""), c, str2, c2, str2, null, 0L, null, z77Var, 0);
                    return;
                }
                document = tL_messageMediaDocument.document;
                if (document == null) {
                    TLRPC.PhotoSize x5 = ud4.x(document.thumbs, gl.Z0(false), true, null, true);
                    TLRPC.PhotoSize x6 = ud4.x(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, x5, false);
                    iq5 c3 = iq5.c(x5, tL_messageMediaDocument.document);
                    iq5 c4 = iq5.c(x6, tL_messageMediaDocument.document);
                    String str3 = n;
                    imageReceiver.Z(c3, str3, c4, str3, null, 0L, null, z77Var, 0);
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

    @Override // qr3
    public final int getObserverTag() {
        return this.K;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.downloadProgress = min;
        this.I.o(true, min);
        b(min < 1.0f ? 3 : a());
        this.e.invalidate();
    }

    @Override // qr3
    public final void l(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.uploadProgress = min;
        this.I.o(true, min);
        b(min < 1.0f ? 3 : this.y ? 6 : a());
        this.e.invalidate();
    }

    @Override // qr3
    public final void B(boolean z) {
    }

    @Override // qr3
    public final void O(String str) {
    }
}
