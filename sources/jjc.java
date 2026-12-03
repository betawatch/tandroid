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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class jjc extends Drawable implements lm, yy, as7 {
    public final y45 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final dm h;
    public final ijc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    /* JADX WARN: Multi-variable type inference failed */
    public jjc(TLRPC.VideoSize videoSize, boolean z, int i) {
        y45 y45Var = new y45();
        this.a = y45Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = ygc.t0;
        this.b = i;
        this.d = z;
        y45Var.d(lo2.o(videoSize.background_colors.get(0).intValue(), es7.d4), videoSize.background_colors.size() > 1 ? lo2.o(videoSize.background_colors.get(1).intValue(), es7.d4) : 0, videoSize.background_colors.size() > 2 ? lo2.o(videoSize.background_colors.get(2).intValue(), es7.d4) : 0, videoSize.background_colors.size() > 3 ? lo2.o(videoSize.background_colors.get(3).intValue(), es7.d4) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            dm dmVar = new dm((i == 1 && z) ? 7 : i == 2 ? 15 : 8, ygc.t0, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id);
            this.h = dmVar;
            dmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            ijc ijcVar = new ijc(this);
            this.n = ijcVar;
            ijcVar.K0 = true;
            if (i == 1) {
                ijcVar.N(2);
            }
            d();
        }
    }

    @Override // yy
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            dm dmVar = this.h;
            if (dmVar != null) {
                dmVar.n(this);
            }
            ijc ijcVar = this.n;
            if (ijcVar != null) {
                ijcVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            es7.f(this.s).n(this, es7.B0);
        }
    }

    @Override // yy
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                dm dmVar = this.h;
                if (dmVar != null) {
                    dmVar.a(this);
                }
                ijc ijcVar = this.n;
                if (ijcVar != null) {
                    ijcVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                es7.f(this.s).b(this, es7.B0);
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
        hw6 d0 = hw6.d0(this.s);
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
                            this.n.Y(dr5.b(document2), str2, dr5.b(document), str, null, null, mr3.f(document2, xtb.m6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.Z(dr5.b(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.Y(dr5.b(document2), str2, dr5.b(document), str, null, null, mr3.f(document2, xtb.m6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != es7.B0 || this.w) {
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
        y45 y45Var = this.a;
        y45Var.b(f, f2, f3, f4);
        Paint paint = y45Var.c;
        if (this.e != null) {
            this.c = r1.X0[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(y45Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        dm dmVar = this.h;
        if (dmVar != null) {
            ul ulVar = dmVar.k;
            if (ulVar != null) {
                ulVar.q0((int) ((width << 1) * 0.13f));
            }
            dmVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            dmVar.draw(canvas);
        }
        ijc ijcVar = this.n;
        if (ijcVar != null) {
            float f6 = width << 1;
            ijcVar.q0((int) (0.13f * f6));
            ijcVar.i0(centerX - width, centerY - width, f6, f6);
            ijcVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this == obj) {
            return true;
        }
        if (obj == null || jjc.class != obj.getClass()) {
            return false;
        }
        jjc jjcVar = (jjc) obj;
        dm dmVar = jjcVar.h;
        if (this.b != jjcVar.b) {
            return false;
        }
        y45 y45Var = this.a;
        int i = y45Var.d;
        y45 y45Var2 = jjcVar.a;
        if (i != y45Var2.d || y45Var.e != y45Var2.e || y45Var.f != y45Var2.f || y45Var.g != y45Var2.g) {
            return false;
        }
        dm dmVar2 = this.h;
        if (dmVar2 != null && dmVar != null) {
            return dmVar2.h() == dmVar.h();
        }
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
        return tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = jjcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // lm
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        dm dmVar = this.h;
        if (dmVar != null) {
            dmVar.setAlpha(i);
        }
    }

    @Override // yy
    public final void a(o79 o79Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
