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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ncf extends Drawable implements kn, zz, ax7 {
    public final b95 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final cn h;
    public final mcf n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    /* JADX WARN: Multi-variable type inference failed */
    public ncf(TLRPC.VideoSize videoSize, boolean z, int i) {
        b95 b95Var = new b95();
        this.a = b95Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = t9f.w0;
        this.b = i;
        this.d = z;
        b95Var.d(so2.p(videoSize.background_colors.get(0).intValue(), ex7.d4), videoSize.background_colors.size() > 1 ? so2.p(videoSize.background_colors.get(1).intValue(), ex7.d4) : 0, videoSize.background_colors.size() > 2 ? so2.p(videoSize.background_colors.get(2).intValue(), ex7.d4) : 0, videoSize.background_colors.size() > 3 ? so2.p(videoSize.background_colors.get(3).intValue(), ex7.d4) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            cn cnVar = new cn((i == 1 && z) ? 7 : i == 2 ? 15 : 8, t9f.w0, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id);
            this.h = cnVar;
            cnVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            mcf mcfVar = new mcf(this);
            this.n = mcfVar;
            mcfVar.N0 = true;
            if (i == 1) {
                mcfVar.M(2);
            }
            d();
        }
    }

    @Override // zz
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            cn cnVar = this.h;
            if (cnVar != null) {
                cnVar.n(this);
            }
            mcf mcfVar = this.n;
            if (mcfVar != null) {
                mcfVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            ex7.f(this.s).n(this, ex7.D0);
        }
    }

    @Override // zz
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                cn cnVar = this.h;
                if (cnVar != null) {
                    cnVar.a(this);
                }
                mcf mcfVar = this.n;
                if (mcfVar != null) {
                    mcfVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                ex7.f(this.s).b(this, ex7.D0);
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
        zz6 e0 = zz6.e0(this.s);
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
                            this.n.W(au5.b(document2), str2, au5.b(document), str, null, null, bt3.f(document2, yle.g6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.X(au5.b(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.W(au5.b(document2), str2, au5.b(document), str, null, null, bt3.f(document2, yle.g6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // ax7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ex7.D0 || this.w) {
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
        b95 b95Var = this.a;
        b95Var.b(f, f2, f3, f4);
        Paint paint = b95Var.c;
        if (this.e != null) {
            this.c = r1.a1[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(b95Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        cn cnVar = this.h;
        if (cnVar != null) {
            tm tmVar = cnVar.k;
            if (tmVar != null) {
                tmVar.o0((int) ((width << 1) * 0.13f));
            }
            cnVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            cnVar.draw(canvas);
        }
        mcf mcfVar = this.n;
        if (mcfVar != null) {
            float f6 = width << 1;
            mcfVar.o0((int) (0.13f * f6));
            mcfVar.g0(centerX - width, centerY - width, f6, f6);
            mcfVar.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this == obj) {
            return true;
        }
        if (obj == null || ncf.class != obj.getClass()) {
            return false;
        }
        ncf ncfVar = (ncf) obj;
        cn cnVar = ncfVar.h;
        if (this.b != ncfVar.b) {
            return false;
        }
        b95 b95Var = this.a;
        int i = b95Var.d;
        b95 b95Var2 = ncfVar.a;
        if (i != b95Var2.d || b95Var.e != b95Var2.e || b95Var.f != b95Var2.f || b95Var.g != b95Var2.g) {
            return false;
        }
        cn cnVar2 = this.h;
        if (cnVar2 != null && cnVar != null) {
            return cnVar2.h() == cnVar.h();
        }
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
        return tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = ncfVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // kn
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        cn cnVar = this.h;
        if (cnVar != null) {
            cnVar.setAlpha(i);
        }
    }

    @Override // zz
    public final void a(lc9 lc9Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
