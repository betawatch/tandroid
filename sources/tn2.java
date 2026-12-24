// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final class tn2 {
    public int a;
    public final gn b;
    public final ImageReceiver c;
    public sn2 d;
    public TextureView e;
    public boolean f;
    public jn2 h;
    public boolean m;
    public hkb n;
    public ValueAnimator o;
    public final /* synthetic */ un2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public tn2(un2 un2Var) {
        this.p = un2Var;
        this.b = new gn(un2Var, 0L, 1200L, a73.g);
        this.c = new ImageReceiver(un2Var);
    }

    public final void a(hkb hkbVar) {
        float f;
        sn2 sn2Var = this.d;
        if (sn2Var != null) {
            sn2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            bm.F2(textureView);
            this.e = null;
        }
        byte b = 0;
        this.f = false;
        this.n = hkbVar;
        StringBuilder sb = new StringBuilder();
        Point point = bm.q;
        sb.append((int) Math.ceil(point.x / bm.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / bm.p));
        String l = o40.l(sb, (hkbVar == null || !hkbVar.K) ? "" : "_g", "_exif");
        hkb hkbVar2 = this.n;
        un2 un2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (hkbVar2 == null) {
            imageReceiver.f();
        } else if (hkbVar2.K) {
            Bitmap bitmap = hkbVar2.M0;
            if (bitmap != null) {
                imageReceiver.d0(bitmap);
            } else {
                Bitmap bitmap2 = hkbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.d0(bitmap2);
                } else {
                    String str = hkbVar2.N;
                    if (str != null) {
                        imageReceiver.c0(str, l, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(un2Var.getContext());
            this.e = textureView2;
            un2Var.addView(textureView2);
            sn2 sn2Var2 = new sn2(this, b);
            this.d = sn2Var2;
            sn2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            sn2 sn2Var3 = this.d;
            if (!un2Var.w0) {
                hkb hkbVar3 = this.n;
                if (!hkbVar3.Y && un2Var.o0) {
                    f = hkbVar3.P;
                    sn2Var3.setVolume(f);
                    if (un2Var.o0 || un2Var.r0) {
                        this.d.play();
                    } else {
                        this.d.pause();
                    }
                }
            }
            f = 0.0f;
            sn2Var3.setVolume(f);
            if (un2Var.o0) {
            }
            this.d.play();
        } else {
            imageReceiver.c0(hkbVar2.L.getAbsolutePath(), l, null, null, 0L);
        }
        un2Var.invalidate();
    }

    public final void b(jn2 jn2Var, boolean z) {
        jn2 jn2Var2 = this.h;
        if (jn2Var != null) {
            this.h = jn2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        byte b = 1;
        RectF rectF = this.k;
        un2 un2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (z2) {
                bm.Z1(this.l, rectF2, rectF, rectF2);
            } else {
                un2Var.k(rectF2, jn2Var);
            }
            if (jn2Var == null) {
                un2Var.k(rectF, jn2Var2);
            } else {
                un2Var.j(rectF, jn2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new lf0(this, (byte) 2));
            this.o.addListener(new zi2(this, b));
            this.o.setInterpolator(a73.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            un2Var.j(rectF, jn2Var);
            this.l = 1.0f;
        }
        un2Var.invalidate();
        this.i = true;
    }
}
