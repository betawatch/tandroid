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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pkf extends Drawable implements mn, uz, fq7 {
    public final k45 a;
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
    public final kbd x;

    /* JADX WARN: Multi-variable type inference failed */
    public pkf(hbd hbdVar, boolean z, int i) {
        k45 k45Var = new k45();
        this.a = k45Var;
        this.f = new HashSet();
        this.r = new ImageReceiver(null);
        this.s = yhf.w0;
        this.b = i;
        this.d = z;
        k45Var.d(im2.p(hbdVar.background_colors.get(0).intValue(), jq7.d4), hbdVar.background_colors.size() > 1 ? im2.p(hbdVar.background_colors.get(1).intValue(), jq7.d4) : 0, hbdVar.background_colors.size() > 2 ? im2.p(hbdVar.background_colors.get(2).intValue(), jq7.d4) : 0, hbdVar.background_colors.size() > 3 ? im2.p(hbdVar.background_colors.get(3).intValue(), jq7.d4) : 0);
        if (hbdVar instanceof jbd) {
            en enVar = new en((i == 1 && z) ? (byte) 7 : i == 2 ? (byte) 15 : (byte) 8, yhf.w0, ((jbd) hbdVar).emoji_id);
            this.h = enVar;
            enVar.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            return;
        }
        if (hbdVar instanceof kbd) {
            this.x = (kbd) hbdVar;
            vm vmVar = new vm(this, r1);
            this.n = vmVar;
            vmVar.N0 = true;
            if (i == 1) {
                vmVar.M(2);
            }
            d();
        }
    }

    @Override // uz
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
            jq7.f(this.s).n(this, jq7.D0);
        }
    }

    @Override // uz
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
                jq7.f(this.s).b(this, jq7.D0);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d() {
        dsb dsbVar;
        String str;
        String str2;
        String str3;
        ut6 e0 = ut6.e0(this.s);
        kbd kbdVar = this.x;
        jpd o0 = e0.o0(kbdVar.stickerset, false);
        if (o0 != null) {
            this.w = true;
            for (int i = 0; i < o0.documents.size(); i++) {
                if (o0.documents.get(i).id == kbdVar.sticker_id) {
                    dsb dsbVar2 = o0.documents.get(i);
                    boolean z = this.d;
                    byte b = this.b;
                    if (z && b == 1) {
                        str3 = "50_50";
                    } else {
                        if (b != 2) {
                            dsbVar = null;
                            str = null;
                            str2 = "50_50_firstframe";
                            this.n.W(vo5.b(dsbVar2), str2, vo5.b(dsbVar), str, null, null, iuh.e(dsbVar2, eve.g6, 0.2f, null), 0L, "tgs", dsbVar2, 0);
                            if (b != 3) {
                                this.r.X(vo5.b(dsbVar2), "100_100", null, null, null, 0L, "tgs", dsbVar2, 0);
                                return;
                            }
                            return;
                        }
                        str3 = "100_100";
                    }
                    str2 = str3;
                    str = "50_50_firstframe";
                    dsbVar = dsbVar2;
                    this.n.W(vo5.b(dsbVar2), str2, vo5.b(dsbVar), str, null, null, iuh.e(dsbVar2, eve.g6, 0.2f, null), 0L, "tgs", dsbVar2, 0);
                    if (b != 3) {
                    }
                }
            }
        }
    }

    @Override // fq7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i != jq7.D0 || this.w) {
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
        k45 k45Var = this.a;
        k45Var.b(f, f2, f3, f4);
        Paint paint = k45Var.c;
        if (this.e != null) {
            this.c = r1.a1[0];
        }
        float f5 = this.c;
        if (f5 == 0.0f) {
            canvas.drawRect(getBounds(), paint);
        } else {
            canvas.drawRoundRect(k45Var.h, f5, f5, paint);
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
        kbd kbdVar;
        if (this == obj) {
            return true;
        }
        if (obj == null || pkf.class != obj.getClass()) {
            return false;
        }
        pkf pkfVar = (pkf) obj;
        en enVar = pkfVar.h;
        if (this.b != pkfVar.b) {
            return false;
        }
        k45 k45Var = this.a;
        int i = k45Var.d;
        k45 k45Var2 = pkfVar.a;
        if (i != k45Var2.d || k45Var.e != k45Var2.e || k45Var.f != k45Var2.f || k45Var.g != k45Var2.g) {
            return false;
        }
        en enVar2 = this.h;
        if (enVar2 != null && enVar != null) {
            return enVar2.h() == enVar.h();
        }
        kbd kbdVar2 = this.x;
        return kbdVar2 != null && (kbdVar = pkfVar.x) != null && kbdVar2.stickerset.id == kbdVar.stickerset.id && kbdVar2.sticker_id == kbdVar.sticker_id;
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

    @Override // uz
    public final void a(p39 p39Var) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
