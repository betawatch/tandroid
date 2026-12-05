// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ih5 implements ms3 {
    public final boolean E;
    public boolean F;
    public TLRPC.MessageExtendedMedia G;
    public String H;
    public final RadialProgress2 I;
    public int J;
    public final int K;
    public final int L;
    public int M;
    public asb N;
    public boolean O;
    public int a;
    public int b;
    public int c;
    public int d;
    public final ld2 e;
    public final ImageReceiver f;
    public boolean h;
    public final int n;
    public final int r;
    public final float[] s = new float[8];
    public final Path w = new Path();
    public String x;
    public final boolean y;

    public ih5(ld2 ld2Var, e97 e97Var, TLRPC.MessageExtendedMedia messageExtendedMedia, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        this.J = 4;
        this.L = 0;
        this.M = 0;
        this.e = ld2Var;
        this.y = z;
        this.E = false;
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
            z2 = (messageMedia instanceof TLRPC.TL_messageMediaDocument) && e97.K4(messageMedia.document);
            this.E = z2;
            i3 = (int) Math.max(1L, Math.round(e97.H0(messageMedia.document)));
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
            this.N = new asb(pl.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(ld2Var);
        this.f = imageReceiver;
        imageReceiver.p1 = null;
        this.n = i;
        this.r = i2;
        this.K = os3.q(ld2Var.d6).k();
        c(messageExtendedMedia, e97Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(ld2Var, ld2Var.getResourcesProvider());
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
    public final void c(TLRPC.MessageExtendedMedia messageExtendedMedia, e97 e97Var) {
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
        String n = tg4.n(i, i2, "_");
        boolean z2 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
        ImageReceiver imageReceiver = this.f;
        if (z2) {
            this.h = true;
            this.x = null;
            imageReceiver.d0(lr5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb, e97Var.k), n.concat("_b2"), null, null, e97Var, 0);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.4f);
            pl.h(colorMatrix, -0.1f);
            imageReceiver.p1 = new ColorMatrixColorFilter(colorMatrix);
            return;
        }
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia)) {
            return;
        }
        boolean z3 = e97Var.j2;
        this.h = z3;
        if (z3) {
            n = n.concat("_b3");
        }
        imageReceiver.p1 = null;
        TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
        this.x = e97.V0(messageMedia);
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
            TLRPC.PhotoSize x = ze4.x(tL_messageMediaPhoto.photo.sizes, pl.Z0(false), true, null, true);
            TLRPC.PhotoSize x2 = ze4.x(tL_messageMediaPhoto.photo.sizes, Math.min(i, i2) / 100, false, x, false);
            lr5 i3 = lr5.i(x, tL_messageMediaPhoto.photo);
            lr5 i4 = lr5.i(x2, tL_messageMediaPhoto.photo);
            String str = n;
            imageReceiver.Z(i3, str, i4, str, null, 0L, null, e97Var, 0);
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
            boolean z7 = tla.a;
            if (rc6.e(1024)) {
                z = true;
                this.F = z;
                if (z6 && z5 && (document2 = tL_messageMediaDocument.document) != null) {
                    TLRPC.PhotoSize x3 = ze4.x(document2.thumbs, pl.Z0(false), true, null, true);
                    TLRPC.PhotoSize x4 = ze4.x(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, x3, false);
                    lr5 b = lr5.b(tL_messageMediaDocument.document);
                    lr5 c = lr5.c(x3, tL_messageMediaDocument.document);
                    lr5 c2 = lr5.c(x4, tL_messageMediaDocument.document);
                    boolean z8 = this.F;
                    lr5 lr5Var = z8 ? b : null;
                    String str2 = n;
                    imageReceiver.Y(lr5Var, n.concat(z8 ? "_g" : ""), c, str2, c2, str2, null, 0L, null, e97Var, 0);
                    return;
                }
                document = tL_messageMediaDocument.document;
                if (document == null) {
                    TLRPC.PhotoSize x5 = ze4.x(document.thumbs, pl.Z0(false), true, null, true);
                    TLRPC.PhotoSize x6 = ze4.x(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, x5, false);
                    lr5 c3 = lr5.c(x5, tL_messageMediaDocument.document);
                    lr5 c4 = lr5.c(x6, tL_messageMediaDocument.document);
                    String str3 = n;
                    imageReceiver.Z(c3, str3, c4, str3, null, 0L, null, e97Var, 0);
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

    @Override // ms3
    public final int getObserverTag() {
        return this.K;
    }

    @Override // ms3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.downloadProgress = min;
        this.I.o(true, min);
        b(min < 1.0f ? 3 : a());
        this.e.invalidate();
    }

    @Override // ms3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.uploadProgress = min;
        this.I.o(true, min);
        b(min < 1.0f ? 3 : this.y ? 6 : a());
        this.e.invalidate();
    }

    @Override // ms3
    public final void C(boolean z) {
    }

    @Override // ms3
    public final void O(String str) {
    }
}
