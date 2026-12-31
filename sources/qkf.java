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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qkf extends Drawable implements mn, vz, ss7 {
    public final g65 a;
    public final byte b;
    public float c;
    public final boolean d;
    public ImageReceiver e;
    public final HashSet f;
    public final en h;
    public final vm n;
    public final ImageReceiver r;
    public final int s;
    public boolean w;
    public final gbd x;

    /* JADX WARN: Multi-variable type inference failed */
    public qkf(dbd dbdVar, boolean z, int i) {
        g65 g65Var = new g65();
        this.a = g65Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = zhf.w0;
        this.b = i;
        this.d = z;
        g65Var.d(en2.p(dbdVar.background_colors.get(0).intValue(), ws7.d4), dbdVar.background_colors.size() > 1 ? en2.p(dbdVar.background_colors.get(1).intValue(), ws7.d4) : 0, dbdVar.background_colors.size() > 2 ? en2.p(dbdVar.background_colors.get(2).intValue(), ws7.d4) : 0, dbdVar.background_colors.size() > 3 ? en2.p(dbdVar.background_colors.get(3).intValue(), ws7.d4) : 0);
        if (dbdVar instanceof fbd) {
            en enVar = new en((i == 1 && z) ? 7 : i == 2 ? 15 : 8, zhf.w0, ((fbd) dbdVar).emoji_id);
            this.h = enVar;
            enVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (dbdVar instanceof gbd) {
            this.x = (gbd) dbdVar;
            vm vmVar = new vm(this, (byte) 6);
            this.n = vmVar;
            vmVar.N0 = true;
            if (i == 1) {
                vmVar.M(2);
            }
            d();
        }
    }

    @Override // vz
    public final void b(ImageReceiver imageReceiver) {
        HashSet hashSet = this.f;
        hashSet.remove(imageReceiver);
        if (hashSet.isEmpty()) {
            en enVar = this.h;
            if (enVar != null) {
                enVar.n(this);
            }
            vm vmVar = this.n;
            if (vmVar != null) {
                vmVar.J();
            }
            ImageReceiver imageReceiver2 = this.r;
            if (imageReceiver2 != null) {
                imageReceiver2.J();
            }
        }
        if (this.x != null) {
            ws7.f(this.s).n(this, ws7.D0);
        }
    }

    @Override // vz
    public final void c(ImageReceiver imageReceiver) {
        if (imageReceiver != null) {
            this.c = imageReceiver.a1[0];
            HashSet hashSet = this.f;
            if (hashSet.isEmpty()) {
                en enVar = this.h;
                if (enVar != null) {
                    enVar.a(this);
                }
                vm vmVar = this.n;
                if (vmVar != null) {
                    vmVar.H();
                }
                ImageReceiver imageReceiver2 = this.r;
                if (imageReceiver2 != null) {
                    imageReceiver2.H();
                }
            }
            hashSet.add(imageReceiver);
            if (this.x != null) {
                ws7.f(this.s).b(this, ws7.D0);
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
        cw6 e0 = cw6.e0(this.s);
        gbd gbdVar = this.x;
        dpd o0 = e0.o0(gbdVar.stickerset, false);
        if (o0 != null) {
            this.w = true;
            for (int i = 0; i < o0.documents.size(); i++) {
                if (o0.documents.get(i).id == gbdVar.sticker_id) {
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
                            this.n.W(tq5.c(document2), str2, tq5.c(document), str, null, null, lr3.f(document2, ave.g6, 0.2f, null), 0L, "tgs", document2, 0);
                            if (b != 3) {
                                this.r.X(tq5.c(document2), "100_100", null, null, null, 0L, "tgs", document2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    document = document2;
                    this.n.W(tq5.c(document2), str2, tq5.c(document), str, null, null, lr3.f(document2, ave.g6, 0.2f, null), 0L, "tgs", document2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // ss7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != ws7.D0 || this.w) {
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
        g65 g65Var = this.a;
        g65Var.b(f, f2, f3, f4);
        Paint paint = g65Var.c;
        if (this.e != null) {
            this.c = r1.a1[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(g65Var.h, f5, f5, paint);
        }
        int centerX = getBounds().centerX();
        int centerY = getBounds().centerY();
        int width = ((int) (getBounds().width() * 0.7f)) >> 1;
        en enVar = this.h;
        if (enVar != null) {
            vm vmVar = enVar.k;
            if (vmVar != null) {
                vmVar.o0((int) ((width << 1) * 0.13f));
            }
            enVar.setBounds(centerX - width, centerY - width, centerX + width, centerY + width);
            enVar.draw(canvas);
        }
        vm vmVar2 = this.n;
        if (vmVar2 != null) {
            float f6 = width << 1;
            vmVar2.o0((int) (0.13f * f6));
            vmVar2.g0(centerX - width, centerY - width, f6, f6);
            vmVar2.g(canvas);
        }
    }

    public final boolean equals(Object obj) {
        gbd gbdVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || qkf.class != obj.getClass()) {
            return false;
        }
        qkf qkfVar = (qkf) obj;
        en enVar = qkfVar.h;
        if (this.b != qkfVar.b) {
            return false;
        }
        g65 g65Var = this.a;
        int i = g65Var.d;
        g65 g65Var2 = qkfVar.a;
        if (i != g65Var2.d || g65Var.e != g65Var2.e || g65Var.f != g65Var2.f || g65Var.g != g65Var2.g) {
            return false;
        }
        en enVar2 = this.h;
        if (enVar2 != null && enVar != null) {
            return enVar2.h() == enVar.h();
        }
        gbd gbdVar2 = this.x;
        return gbdVar2 != null && (gbdVar = qkfVar.x) != null && gbdVar2.stickerset.id == gbdVar.stickerset.id && gbdVar2.sticker_id == gbdVar.sticker_id;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return 0;
    }

    @Override // mn
    public final void invalidate() {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            ((ImageReceiver) it.next()).invalidate();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.c.setAlpha(i);
        en enVar = this.h;
        if (enVar != null) {
            enVar.setAlpha(i);
        }
    }

    @Override // vz
    public final void a(d79 d79Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
