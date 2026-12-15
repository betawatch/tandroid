// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import java.util.HashSet;
import java.util.Iterator;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class qnc extends Drawable implements ym, jz, nv7 {
    public final j75 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final qm h;
    public final pnc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    /* JADX WARN: Multi-variable type inference failed */
    public qnc(TLRPC.VideoSize videoSize, boolean z, int i) {
        j75 j75Var = new j75();
        this.a = j75Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = dlc.t0;
        this.b = i;
        this.d = z;
        j75Var.d(hp2.o(videoSize.background_colors.get(0).intValue(), rv7.d4), videoSize.background_colors.size() > 1 ? hp2.o(videoSize.background_colors.get(1).intValue(), rv7.d4) : 0, videoSize.background_colors.size() > 2 ? hp2.o(videoSize.background_colors.get(2).intValue(), rv7.d4) : 0, videoSize.background_colors.size() > 3 ? hp2.o(videoSize.background_colors.get(3).intValue(), rv7.d4) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            qm qmVar = new qm((i == 1 && z) ? 7 : i == 2 ? 15 : 8, dlc.t0, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id);
            this.h = qmVar;
            qmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            pnc pncVar = new pnc(this);
            this.n = pncVar;
            pncVar.K0 = true;
            if (i == 1) {
                pncVar.N(2);
            }
            d();
        }
    }

    @Override // jz
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            qm qmVar = this.h;
            if (qmVar != null) {
                qmVar.n(this);
            }
            pnc pncVar = this.n;
            if (pncVar != null) {
                pncVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            rv7.f(this.s).n(this, rv7.D0);
        }
    }

    @Override // jz
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                qm qmVar = this.h;
                if (qmVar != null) {
                    qmVar.a(this);
                }
                pnc pncVar = this.n;
                if (pncVar != null) {
                    pncVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                rv7.f(this.s).b(this, rv7.D0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        TLRPC.Document document;
        String str;
        String str2;
        String str3;
        py6 d0 = py6.d0(this.s);
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = this.x;
        TLRPC.TL_messages_stickerSet n0 = d0.n0(tL_videoSizeStickerMarkup.stickerset, false);
        if (n0 != null) {
            this.w = true;
            for (int i = 0; i < n0.documents.size(); i++) {
                if (n0.documents.get(i).id == tL_videoSizeStickerMarkup.sticker_id) {
                    TLRPC.Document document2 = n0.documents.get(i);
                    boolean z = this.d;
                    byte b = this.b;
                    if (z && b == 1) {
                        str3 = "50_50";
                    } else {
                        if (b != 2) {
                            document = null;
                            str = null;
                            str2 = "50_50_firstframe";
                            this.n.Y(st5.b(document2), str2, st5.b(document), str, null, null, ks3.f(document2, cyb.g6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.Z(st5.b(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.Y(st5.b(document2), str2, st5.b(document), str, null, null, ks3.f(document2, cyb.g6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // nv7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != rv7.D0 || this.w) {
            return;
        }
        d();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        float f = getBounds().left;
        float f2 = getBounds().top;
        float f3 = getBounds().right;
        float f4 = getBounds().bottom;
        j75 j75Var = this.a;
        j75Var.b(f, f2, f3, f4);
        Paint paint = j75Var.c;
        if (this.e != null) {
            this.c = r1.X0[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(j75Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        qm qmVar = this.h;
        if (qmVar != null) {
            hm hmVar = qmVar.k;
            if (hmVar != null) {
                hmVar.q0((int) ((width << 1) * 0.13f));
            }
            qmVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            qmVar.draw(canvas);
        }
        pnc pncVar = this.n;
        if (pncVar != null) {
            float f6 = width << 1;
            pncVar.q0((int) (0.13f * f6));
            pncVar.i0(centerX - width, centerY - width, f6, f6);
            pncVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this == obj) {
            return true;
        }
        if (obj == null || qnc.class != obj.getClass()) {
            return false;
        }
        qnc qncVar = (qnc) obj;
        qm qmVar = qncVar.h;
        if (this.b != qncVar.b) {
            return false;
        }
        j75 j75Var = this.a;
        int i = j75Var.d;
        j75 j75Var2 = qncVar.a;
        if (i != j75Var2.d || j75Var.e != j75Var2.e || j75Var.f != j75Var2.f || j75Var.g != j75Var2.g) {
            return false;
        }
        qm qmVar2 = this.h;
        if (qmVar2 != null && qmVar != null) {
            return qmVar2.h() == qmVar.h();
        }
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
        return tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = qncVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // ym
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        qm qmVar = this.h;
        if (qmVar != null) {
            qmVar.setAlpha(i);
        }
    }

    @Override // jz
    public final void a(gb9 gb9Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
