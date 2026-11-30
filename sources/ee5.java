// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ee5 implements tq3 {
    public final boolean E;
    public boolean F;
    public TLRPC.MessageExtendedMedia G;
    public String H;
    public final RadialProgress2 I;
    public int J;
    public final int K;
    public final int L;
    public int M;
    public enb N;
    public boolean O;
    public int a;
    public int b;
    public int c;
    public int d;
    public final ec2 e;
    public final ImageReceiver f;
    public boolean h;
    public final int n;
    public final int r;
    public final float[] s = new float[8];
    public final Path w = new Path();
    public String x;
    public final boolean y;

    public ee5(ec2 ec2Var, y57 y57Var, TLRPC.MessageExtendedMedia messageExtendedMedia, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        this.J = 4;
        this.L = 0;
        this.M = 0;
        this.e = ec2Var;
        this.y = z;
        this.E = false;
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
            z2 = (messageMedia instanceof TLRPC.TL_messageMediaDocument) && y57.J4(messageMedia.document);
            this.E = z2;
            i3 = (int) Math.max(1L, Math.round(y57.H0(messageMedia.document)));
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
            this.N = new enb(gl.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(ec2Var);
        this.f = imageReceiver;
        imageReceiver.p1 = null;
        this.n = i;
        this.r = i2;
        this.K = vq3.q(ec2Var.a6).k();
        c(messageExtendedMedia, y57Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(ec2Var, ec2Var.getResourcesProvider());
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
    public final void c(TLRPC.MessageExtendedMedia messageExtendedMedia, y57 y57Var) {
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
        String m = me4.m(i, i2, "_");
        boolean z2 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
        ImageReceiver imageReceiver = this.f;
        if (z2) {
            this.h = true;
            this.x = null;
            imageReceiver.d0(io5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb, y57Var.k), m.concat("_b2"), null, null, y57Var, 0);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.4f);
            gl.h(colorMatrix, -0.1f);
            imageReceiver.p1 = new ColorMatrixColorFilter(colorMatrix);
            return;
        }
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia)) {
            return;
        }
        boolean z3 = y57Var.j2;
        this.h = z3;
        if (z3) {
            m = m.concat("_b3");
        }
        imageReceiver.p1 = null;
        TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
        this.x = y57.U0(messageMedia);
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
            TLRPC.PhotoSize x = tc4.x(tL_messageMediaPhoto.photo.sizes, gl.Z0(false), true, null, true);
            TLRPC.PhotoSize x2 = tc4.x(tL_messageMediaPhoto.photo.sizes, Math.min(i, i2) / 100, false, x, false);
            io5 i3 = io5.i(x, tL_messageMediaPhoto.photo);
            io5 i4 = io5.i(x2, tL_messageMediaPhoto.photo);
            String str = m;
            imageReceiver.Z(i3, str, i4, str, null, 0L, null, y57Var, 0);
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
            boolean z7 = kha.a;
            if (l96.e(1024)) {
                z = true;
                this.F = z;
                if (z6 && z5 && (document2 = tL_messageMediaDocument.document) != null) {
                    TLRPC.PhotoSize x3 = tc4.x(document2.thumbs, gl.Z0(false), true, null, true);
                    TLRPC.PhotoSize x4 = tc4.x(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, x3, false);
                    io5 b = io5.b(tL_messageMediaDocument.document);
                    io5 c = io5.c(x3, tL_messageMediaDocument.document);
                    io5 c2 = io5.c(x4, tL_messageMediaDocument.document);
                    boolean z8 = this.F;
                    io5 io5Var = z8 ? b : null;
                    String str2 = m;
                    imageReceiver.Y(io5Var, m.concat(z8 ? "_g" : ""), c, str2, c2, str2, null, 0L, null, y57Var, 0);
                    return;
                }
                document = tL_messageMediaDocument.document;
                if (document == null) {
                    TLRPC.PhotoSize x5 = tc4.x(document.thumbs, gl.Z0(false), true, null, true);
                    TLRPC.PhotoSize x6 = tc4.x(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, x5, false);
                    io5 c3 = io5.c(x5, tL_messageMediaDocument.document);
                    io5 c4 = io5.c(x6, tL_messageMediaDocument.document);
                    String str3 = m;
                    imageReceiver.Z(c3, str3, c4, str3, null, 0L, null, y57Var, 0);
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

    @Override // tq3
    public final int getObserverTag() {
        return this.K;
    }

    @Override // tq3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.downloadProgress = min;
        this.I.o(true, min);
        b(min < 1.0f ? 3 : a());
        this.e.invalidate();
    }

    @Override // tq3
    public final void l(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.uploadProgress = min;
        this.I.o(true, min);
        b(min < 1.0f ? 3 : this.y ? 6 : a());
        this.e.invalidate();
    }

    @Override // tq3
    public final void B(boolean z) {
    }

    @Override // tq3
    public final void M(String str) {
    }
}
