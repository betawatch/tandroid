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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class rwc extends Drawable implements zm, oz, r18 {
    public final ac5 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final rm h;
    public final qwc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    /* JADX WARN: Multi-variable type inference failed */
    public rwc(TLRPC.VideoSize videoSize, boolean z, int i) {
        ac5 ac5Var = new ac5();
        this.a = ac5Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = ztc.w0;
        this.b = i;
        this.d = z;
        ac5Var.d(lq2.o(videoSize.background_colors.get(0).intValue(), v18.d4), videoSize.background_colors.size() > 1 ? lq2.o(videoSize.background_colors.get(1).intValue(), v18.d4) : 0, videoSize.background_colors.size() > 2 ? lq2.o(videoSize.background_colors.get(2).intValue(), v18.d4) : 0, videoSize.background_colors.size() > 3 ? lq2.o(videoSize.background_colors.get(3).intValue(), v18.d4) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            rm rmVar = new rm((i == 1 && z) ? 7 : i == 2 ? 15 : 8, ztc.w0, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id);
            this.h = rmVar;
            rmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            qwc qwcVar = new qwc(this);
            this.n = qwcVar;
            qwcVar.N0 = true;
            if (i == 1) {
                qwcVar.M(2);
            }
            d();
        }
    }

    @Override // oz
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            rm rmVar = this.h;
            if (rmVar != null) {
                rmVar.n(this);
            }
            qwc qwcVar = this.n;
            if (qwcVar != null) {
                qwcVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            v18.f(this.s).n(this, v18.D0);
        }
    }

    @Override // oz
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                rm rmVar = this.h;
                if (rmVar != null) {
                    rmVar.a(this);
                }
                qwc qwcVar = this.n;
                if (qwcVar != null) {
                    qwcVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                v18.f(this.s).b(this, v18.D0);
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
        l47 d0 = l47.d0(this.s);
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
                            this.n.X(qy5.b(document2), str2, qy5.b(document), str, null, null, av3.f(document2, j6c.g6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.Y(qy5.b(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.X(qy5.b(document2), str2, qy5.b(document), str, null, null, av3.f(document2, j6c.g6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // r18
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != v18.D0 || this.w) {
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
        ac5 ac5Var = this.a;
        ac5Var.b(f, f2, f3, f4);
        Paint paint = ac5Var.c;
        if (this.e != null) {
            this.c = r1.a1[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(ac5Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        rm rmVar = this.h;
        if (rmVar != null) {
            im imVar = rmVar.k;
            if (imVar != null) {
                imVar.p0((int) ((width << 1) * 0.13f));
            }
            rmVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            rmVar.draw(canvas);
        }
        qwc qwcVar = this.n;
        if (qwcVar != null) {
            float f6 = width << 1;
            qwcVar.p0((int) (0.13f * f6));
            qwcVar.h0(centerX - width, centerY - width, f6, f6);
            qwcVar.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this == obj) {
            return true;
        }
        if (obj == null || rwc.class != obj.getClass()) {
            return false;
        }
        rwc rwcVar = (rwc) obj;
        rm rmVar = rwcVar.h;
        if (this.b != rwcVar.b) {
            return false;
        }
        ac5 ac5Var = this.a;
        int i = ac5Var.d;
        ac5 ac5Var2 = rwcVar.a;
        if (i != ac5Var2.d || ac5Var.e != ac5Var2.e || ac5Var.f != ac5Var2.f || ac5Var.g != ac5Var2.g) {
            return false;
        }
        rm rmVar2 = this.h;
        if (rmVar2 != null && rmVar != null) {
            return rmVar2.h() == rmVar.h();
        }
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
        return tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = rwcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // zm
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        rm rmVar = this.h;
        if (rmVar != null) {
            rmVar.setAlpha(i);
        }
    }

    @Override // oz
    public final void a(ei9 ei9Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
