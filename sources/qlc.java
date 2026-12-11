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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class qlc extends Drawable implements xm, iz, nu7 {
    public final r65 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final pm h;
    public final plc n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final TLRPC.TL_videoSizeStickerMarkup x;

    /* JADX WARN: Multi-variable type inference failed */
    public qlc(TLRPC.VideoSize videoSize, boolean z, int i) {
        r65 r65Var = new r65();
        this.a = r65Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = djc.t0;
        this.b = i;
        this.d = z;
        r65Var.d(vo2.o(videoSize.background_colors.get(0).intValue(), ru7.d4), videoSize.background_colors.size() > 1 ? vo2.o(videoSize.background_colors.get(1).intValue(), ru7.d4) : 0, videoSize.background_colors.size() > 2 ? vo2.o(videoSize.background_colors.get(2).intValue(), ru7.d4) : 0, videoSize.background_colors.size() > 3 ? vo2.o(videoSize.background_colors.get(3).intValue(), ru7.d4) : 0);
        if (videoSize instanceof TLRPC.TL_videoSizeEmojiMarkup) {
            pm pmVar = new pm((i == 1 && z) ? 7 : i == 2 ? 15 : 8, djc.t0, ((TLRPC.TL_videoSizeEmojiMarkup) videoSize).emoji_id);
            this.h = pmVar;
            pmVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (videoSize instanceof TLRPC.TL_videoSizeStickerMarkup) {
            this.x = (TLRPC.TL_videoSizeStickerMarkup) videoSize;
            plc plcVar = new plc(this);
            this.n = plcVar;
            plcVar.K0 = true;
            if (i == 1) {
                plcVar.N(2);
            }
            d();
        }
    }

    @Override // iz
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            pm pmVar = this.h;
            if (pmVar != null) {
                pmVar.n(this);
            }
            plc plcVar = this.n;
            if (plcVar != null) {
                plcVar.K();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.K();
            }
        }
        if (this.x != null) {
            ru7.f(this.s).n(this, ru7.D0);
        }
    }

    @Override // iz
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.X0[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                pm pmVar = this.h;
                if (pmVar != null) {
                    pmVar.a(this);
                }
                plc plcVar = this.n;
                if (plcVar != null) {
                    plcVar.I();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.I();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                ru7.f(this.s).b(this, ru7.D0);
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
        rx6 d0 = rx6.d0(this.s);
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
                            this.n.Y(vs5.b(document2), str2, vs5.b(document), str, null, null, ur3.f(document2, jwb.m6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.Z(vs5.b(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.Y(vs5.b(document2), str2, vs5.b(document), str, null, null, ur3.f(document2, jwb.m6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // nu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ru7.D0 || this.w) {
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
        r65 r65Var = this.a;
        r65Var.b(f, f2, f3, f4);
        Paint paint = r65Var.c;
        if (this.e != null) {
            this.c = r1.X0[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(r65Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        pm pmVar = this.h;
        if (pmVar != null) {
            gm gmVar = pmVar.k;
            if (gmVar != null) {
                gmVar.q0((int) ((width << 1) * 0.13f));
            }
            pmVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            pmVar.draw(canvas);
        }
        plc plcVar = this.n;
        if (plcVar != null) {
            float f6 = width << 1;
            plcVar.q0((int) (0.13f * f6));
            plcVar.i0(centerX - width, centerY - width, f6, f6);
            plcVar.h(canvas, null);
        }
    }

    public final boolean equals(Object obj) {
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup;
        if (this == obj) {
            return true;
        }
        if (obj == null || qlc.class != obj.getClass()) {
            return false;
        }
        qlc qlcVar = (qlc) obj;
        pm pmVar = qlcVar.h;
        if (this.b != qlcVar.b) {
            return false;
        }
        r65 r65Var = this.a;
        int i = r65Var.d;
        r65 r65Var2 = qlcVar.a;
        if (i != r65Var2.d || r65Var.e != r65Var2.e || r65Var.f != r65Var2.f || r65Var.g != r65Var2.g) {
            return false;
        }
        pm pmVar2 = this.h;
        if (pmVar2 != null && pmVar != null) {
            return pmVar2.h() == pmVar.h();
        }
        TLRPC.TL_videoSizeStickerMarkup tL_videoSizeStickerMarkup2 = this.x;
        return tL_videoSizeStickerMarkup2 != null && (tL_videoSizeStickerMarkup = qlcVar.x) != null && tL_videoSizeStickerMarkup2.stickerset.id == tL_videoSizeStickerMarkup.stickerset.id && tL_videoSizeStickerMarkup2.sticker_id == tL_videoSizeStickerMarkup.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // xm
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        pm pmVar = this.h;
        if (pmVar != null) {
            pmVar.setAlpha(i);
        }
    }

    @Override // iz
    public final void a(ca9 ca9Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
