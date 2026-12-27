// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ip5 implements ax3 {
    public final boolean H;
    public boolean I;
    public TLRPC.MessageExtendedMedia J;
    public String K;
    public final RadialProgress2 L;
    public int M;
    public final int N;
    public final int O;
    public int P;
    public eod Q;
    public boolean R;
    public int a;
    public int b;
    public int c;
    public int d;
    public final wf2 e;
    public final ImageReceiver f;
    public boolean h;
    public final int n;
    public final int r;
    public final float[] s = new float[8];
    public final Path w = new Path();
    public String x;
    public final boolean y;

    public ip5(wf2 wf2Var, vh7 vh7Var, TLRPC.MessageExtendedMedia messageExtendedMedia, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        this.M = 4;
        this.O = 0;
        this.P = 0;
        this.e = wf2Var;
        this.y = z;
        this.H = false;
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
            z2 = (messageMedia instanceof TLRPC.TL_messageMediaDocument) && vh7.W4(messageMedia.document);
            this.H = z2;
            i3 = (int) Math.max(1L, Math.round(vh7.K0(messageMedia.document)));
            this.O = i3;
        } else if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            TLRPC.TL_messageExtendedMediaPreview tL_messageExtendedMediaPreview = (TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia;
            z2 = (tL_messageExtendedMediaPreview.flags & 4) != 0;
            this.H = z2;
            i3 = tL_messageExtendedMediaPreview.video_duration;
            this.O = i3;
        } else {
            i3 = 0;
            z2 = false;
        }
        if (z2) {
            this.P = i3;
            this.Q = new eod(an.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(wf2Var);
        this.f = imageReceiver;
        imageReceiver.r1 = null;
        this.n = i;
        this.r = i2;
        this.N = cx3.q(wf2Var.g6).k();
        c(messageExtendedMedia, vh7Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(wf2Var, wf2Var.getResourcesProvider());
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
    public final void c(TLRPC.MessageExtendedMedia messageExtendedMedia, vh7 vh7Var) {
        boolean z;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (this.J == messageExtendedMedia) {
            return;
        }
        this.J = messageExtendedMedia;
        this.I = false;
        int i = this.n;
        int i2 = this.r;
        String o = kl4.o(i, i2, "_");
        boolean z2 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
        ImageReceiver imageReceiver = this.f;
        if (z2) {
            this.h = true;
            this.x = null;
            imageReceiver.c0(oz5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb, vh7Var.k), o.concat("_b2"), null, null, vh7Var, 0);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.4f);
            an.h(colorMatrix, -0.1f);
            imageReceiver.r1 = new ColorMatrixColorFilter(colorMatrix);
            return;
        }
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia)) {
            return;
        }
        boolean z3 = vh7Var.k2;
        this.h = z3;
        if (z3) {
            o = o.concat("_b3");
        }
        imageReceiver.r1 = null;
        TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
        this.x = vh7.Y0(messageMedia);
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
            TLRPC.PhotoSize y = hk4.y(tL_messageMediaPhoto.photo.sizes, an.b1(false), true, null, true);
            TLRPC.PhotoSize y2 = hk4.y(tL_messageMediaPhoto.photo.sizes, Math.min(i, i2) / 100, false, y, false);
            oz5 i3 = oz5.i(y, tL_messageMediaPhoto.photo);
            oz5 i4 = oz5.i(y2, tL_messageMediaPhoto.photo);
            String str = o;
            imageReceiver.Y(i3, str, i4, str, null, 0L, null, vh7Var, 0);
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
            boolean z7 = pxa.a;
            if (il6.e(1024)) {
                z = true;
                this.I = z;
                if (z6 && z5 && (document2 = tL_messageMediaDocument.document) != null) {
                    TLRPC.PhotoSize y3 = hk4.y(document2.thumbs, an.b1(false), true, null, true);
                    TLRPC.PhotoSize y4 = hk4.y(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, y3, false);
                    oz5 b = oz5.b(tL_messageMediaDocument.document);
                    oz5 c = oz5.c(y3, tL_messageMediaDocument.document);
                    oz5 c2 = oz5.c(y4, tL_messageMediaDocument.document);
                    boolean z8 = this.I;
                    oz5 oz5Var = z8 ? b : null;
                    String str2 = o;
                    imageReceiver.X(oz5Var, o.concat(z8 ? "_g" : ""), c, str2, c2, str2, null, 0L, null, vh7Var, 0);
                    return;
                }
                document = tL_messageMediaDocument.document;
                if (document == null) {
                    TLRPC.PhotoSize y5 = hk4.y(document.thumbs, an.b1(false), true, null, true);
                    TLRPC.PhotoSize y6 = hk4.y(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, y5, false);
                    oz5 c3 = oz5.c(y5, tL_messageMediaDocument.document);
                    oz5 c4 = oz5.c(y6, tL_messageMediaDocument.document);
                    String str3 = o;
                    imageReceiver.Y(c3, str3, c4, str3, null, 0L, null, vh7Var, 0);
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

    @Override // ax3
    public final int getObserverTag() {
        return this.N;
    }

    @Override // ax3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.J.downloadProgress = min;
        this.L.n(true, min);
        b(min < 1.0f ? 3 : a());
        this.e.invalidate();
    }

    @Override // ax3
    public final void n(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.J.uploadProgress = min;
        this.L.n(true, min);
        b(min < 1.0f ? 3 : this.y ? 6 : a());
        this.e.invalidate();
    }

    @Override // ax3
    public final void F(boolean z) {
    }

    @Override // ax3
    public final void S(String str) {
    }
}
