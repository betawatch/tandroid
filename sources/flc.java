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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class flc extends Drawable implements rm, ez, ut7 {
    public final n55 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final jm h;
    public final elc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    /* JADX WARN: Multi-variable type inference failed */
    public flc(TLRPC.VideoSize videoSize, boolean z, int i) {
        n55 n55Var = new n55();
        this.a = n55Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = uic.t0;
        this.b = i;
        this.d = z;
        n55Var.d(qo2.o(videoSize.background_colors.get(0).intValue(), yt7.d4), videoSize.background_colors.size() > 1 ? qo2.o(videoSize.background_colors.get(1).intValue(), yt7.d4) : 0, videoSize.background_colors.size() > 2 ? qo2.o(videoSize.background_colors.get(2).intValue(), yt7.d4) : 0, videoSize.background_colors.size() > 3 ? qo2.o(videoSize.background_colors.get(3).intValue(), yt7.d4) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            jm jmVar = new jm((i == 1 && z) ? 7 : i == 2 ? 15 : 8, uic.t0, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id);
            this.h = jmVar;
            jmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            elc elcVar = new elc(this);
            this.n = elcVar;
            elcVar.K0 = true;
            if (i == 1) {
                elcVar.N(2);
            }
            d();
        }
    }

    @Override // ez
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            jm jmVar = this.h;
            if (jmVar != null) {
                jmVar.n(this);
            }
            elc elcVar = this.n;
            if (elcVar != null) {
                elcVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            yt7.f(this.s).n(this, yt7.D0);
        }
    }

    @Override // ez
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                jm jmVar = this.h;
                if (jmVar != null) {
                    jmVar.a(this);
                }
                elc elcVar = this.n;
                if (elcVar != null) {
                    elcVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                yt7.f(this.s).b(this, yt7.D0);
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
        yw6 d0 = yw6.d0(this.s);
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
                            this.n.Y(sr5.b(document2), str2, sr5.b(document), str, null, null, sr3.f(document2, svb.m6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.Z(sr5.b(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.Y(sr5.b(document2), str2, sr5.b(document), str, null, null, sr3.f(document2, svb.m6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // ut7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != yt7.D0 || this.w) {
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
        n55 n55Var = this.a;
        n55Var.b(f, f2, f3, f4);
        Paint paint = n55Var.c;
        if (this.e != null) {
            this.c = r1.X0[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(n55Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        jm jmVar = this.h;
        if (jmVar != null) {
            am amVar = jmVar.k;
            if (amVar != null) {
                amVar.q0((int) ((width << 1) * 0.13f));
            }
            jmVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            jmVar.draw(canvas);
        }
        elc elcVar = this.n;
        if (elcVar != null) {
            float f6 = width << 1;
            elcVar.q0((int) (0.13f * f6));
            elcVar.i0(centerX - width, centerY - width, f6, f6);
            elcVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this == obj) {
            return true;
        }
        if (obj == null || flc.class != obj.getClass()) {
            return false;
        }
        flc flcVar = (flc) obj;
        jm jmVar = flcVar.h;
        if (this.b != flcVar.b) {
            return false;
        }
        n55 n55Var = this.a;
        int i = n55Var.d;
        n55 n55Var2 = flcVar.a;
        if (i != n55Var2.d || n55Var.e != n55Var2.e || n55Var.f != n55Var2.f || n55Var.g != n55Var2.g) {
            return false;
        }
        jm jmVar2 = this.h;
        if (jmVar2 != null && jmVar != null) {
            return jmVar2.h() == jmVar.h();
        }
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
        return tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = flcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // rm
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        jm jmVar = this.h;
        if (jmVar != null) {
            jmVar.setAlpha(i);
        }
    }

    @Override // ez
    public final void a(g99 g99Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
