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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class jie extends Drawable implements xn, o00, a38 {
    public final dd5 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final pn h;
    public final iie n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    /* JADX WARN: Multi-variable type inference failed */
    public jie(TLRPC.VideoSize videoSize, boolean z, int i) {
        dd5 dd5Var = new dd5();
        this.a = dd5Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = mfe.w0;
        this.b = i;
        this.d = z;
        dd5Var.d(gr2.p(videoSize.background_colors.get(0).intValue(), e38.d4), videoSize.background_colors.size() > 1 ? gr2.p(videoSize.background_colors.get(1).intValue(), e38.d4) : 0, videoSize.background_colors.size() > 2 ? gr2.p(videoSize.background_colors.get(2).intValue(), e38.d4) : 0, videoSize.background_colors.size() > 3 ? gr2.p(videoSize.background_colors.get(3).intValue(), e38.d4) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            pn pnVar = new pn((i == 1 && z) ? 7 : i == 2 ? 15 : 8, mfe.w0, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id);
            this.h = pnVar;
            pnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            iie iieVar = new iie(this);
            this.n = iieVar;
            iieVar.N0 = true;
            if (i == 1) {
                iieVar.M(2);
            }
            d();
        }
    }

    @Override // o00
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            pn pnVar = this.h;
            if (pnVar != null) {
                pnVar.n(this);
            }
            iie iieVar = this.n;
            if (iieVar != null) {
                iieVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            e38.f(this.s).n(this, e38.D0);
        }
    }

    @Override // o00
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                pn pnVar = this.h;
                if (pnVar != null) {
                    pnVar.a(this);
                }
                iie iieVar = this.n;
                if (iieVar != null) {
                    iieVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                e38.f(this.s).b(this, e38.D0);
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
        q57 e0 = q57.e0(this.s);
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup = this.x;
        TLRPC.TL_messages_stickerSet o0 = e0.o0(tL_videoSizeStickerMarkup.stickerset, false);
        if (o0 != null) {
            this.w = true;
            for (int i = 0; i < o0.documents.size(); i++) {
                if (o0.documents.get(i).id == tL_videoSizeStickerMarkup.sticker_id) {
                    TLRPC.Document document2 = o0.documents.get(i);
                    boolean z = this.d;
                    byte b = this.b;
                    if (z && b == 1) {
                        str3 = "50_50";
                    } else {
                        if (b != 2) {
                            document = null;
                            str = null;
                            str2 = "50_50_firstframe";
                            this.n.X(oz5.b(document2), str2, oz5.b(document), str, null, null, bw3.f(document2, ord.g6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.Y(oz5.b(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.X(oz5.b(document2), str2, oz5.b(document), str, null, null, bw3.f(document2, ord.g6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // a38
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != e38.D0 || this.w) {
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
        dd5 dd5Var = this.a;
        dd5Var.b(f, f2, f3, f4);
        Paint paint = dd5Var.c;
        if (this.e != null) {
            this.c = r1.a1[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(dd5Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        pn pnVar = this.h;
        if (pnVar != null) {
            gn gnVar = pnVar.k;
            if (gnVar != null) {
                gnVar.p0((int) ((width << 1) * 0.13f));
            }
            pnVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            pnVar.draw(canvas);
        }
        iie iieVar = this.n;
        if (iieVar != null) {
            float f6 = width << 1;
            iieVar.p0((int) (0.13f * f6));
            iieVar.h0(centerX - width, centerY - width, f6, f6);
            iieVar.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this == obj) {
            return true;
        }
        if (obj == null || jie.class != obj.getClass()) {
            return false;
        }
        jie jieVar = (jie) obj;
        pn pnVar = jieVar.h;
        if (this.b != jieVar.b) {
            return false;
        }
        dd5 dd5Var = this.a;
        int i = dd5Var.d;
        dd5 dd5Var2 = jieVar.a;
        if (i != dd5Var2.d || dd5Var.e != dd5Var2.e || dd5Var.f != dd5Var2.f || dd5Var.g != dd5Var2.g) {
            return false;
        }
        pn pnVar2 = this.h;
        if (pnVar2 != null && pnVar != null) {
            return pnVar2.h() == pnVar.h();
        }
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
        return tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = jieVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // xn
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        pn pnVar = this.h;
        if (pnVar != null) {
            pnVar.setAlpha(i);
        }
    }

    @Override // o00
    public final void a(tj9 tj9Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
