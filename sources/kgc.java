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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class kgc extends Drawable implements en, zy, kp7 {
    public final g35 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final wm h;
    public final jgc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    /* JADX WARN: Multi-variable type inference failed */
    public kgc(TLRPC.VideoSize videoSize, boolean z, int i) {
        g35 g35Var = new g35();
        this.a = g35Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = aec.t0;
        this.b = i;
        this.d = z;
        g35Var.d(co2.p(videoSize.background_colors.get(0).intValue(), op7.d4), videoSize.background_colors.size() > 1 ? co2.p(videoSize.background_colors.get(1).intValue(), op7.d4) : 0, videoSize.background_colors.size() > 2 ? co2.p(videoSize.background_colors.get(2).intValue(), op7.d4) : 0, videoSize.background_colors.size() > 3 ? co2.p(videoSize.background_colors.get(3).intValue(), op7.d4) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            wm wmVar = new wm((i == 1 && z) ? 7 : i == 2 ? 15 : 8, aec.t0, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id);
            this.h = wmVar;
            wmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            jgc jgcVar = new jgc(this);
            this.n = jgcVar;
            jgcVar.K0 = true;
            if (i == 1) {
                jgcVar.N(2);
            }
            d();
        }
    }

    @Override // zy
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            wm wmVar = this.h;
            if (wmVar != null) {
                wmVar.n(this);
            }
            jgc jgcVar = this.n;
            if (jgcVar != null) {
                jgcVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            op7.f(this.s).n(this, op7.B0);
        }
    }

    @Override // zy
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                wm wmVar = this.h;
                if (wmVar != null) {
                    wmVar.a(this);
                }
                jgc jgcVar = this.n;
                if (jgcVar != null) {
                    jgcVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                op7.f(this.s).b(this, op7.B0);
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
        iu6 d0 = iu6.d0(this.s);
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
                            this.n.Y(ep5.b(document2), str2, ep5.b(document), str, null, null, sq3.f(document2, brb.m6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.Z(ep5.b(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.Y(ep5.b(document2), str2, ep5.b(document), str, null, null, sq3.f(document2, brb.m6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != op7.B0 || this.w) {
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
        g35 g35Var = this.a;
        g35Var.b(f, f2, f3, f4);
        Paint paint = g35Var.c;
        if (this.e != null) {
            this.c = r1.X0[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(g35Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        wm wmVar = this.h;
        if (wmVar != null) {
            nm nmVar = wmVar.k;
            if (nmVar != null) {
                nmVar.q0((int) ((width << 1) * 0.13f));
            }
            wmVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            wmVar.draw(canvas);
        }
        jgc jgcVar = this.n;
        if (jgcVar != null) {
            float f6 = width << 1;
            jgcVar.q0((int) (0.13f * f6));
            jgcVar.i0(centerX - width, centerY - width, f6, f6);
            jgcVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this == obj) {
            return true;
        }
        if (obj == null || kgc.class != obj.getClass()) {
            return false;
        }
        kgc kgcVar = (kgc) obj;
        wm wmVar = kgcVar.h;
        if (this.b != kgcVar.b) {
            return false;
        }
        g35 g35Var = this.a;
        int i = g35Var.d;
        g35 g35Var2 = kgcVar.a;
        if (i != g35Var2.d || g35Var.e != g35Var2.e || g35Var.f != g35Var2.f || g35Var.g != g35Var2.g) {
            return false;
        }
        wm wmVar2 = this.h;
        if (wmVar2 != null && wmVar != null) {
            return wmVar2.h() == wmVar.h();
        }
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
        return tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = kgcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // en
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        wm wmVar = this.h;
        if (wmVar != null) {
            wmVar.setAlpha(i);
        }
    }

    @Override // zy
    public final void a(t49 t49Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
