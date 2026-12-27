// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class rp2 {
    public int a;
    public final go b;
    public final ImageReceiver c;
    public qp2 d;
    public TextureView e;
    public boolean f;
    public hp2 h;
    public boolean m;
    public vqb n;
    public ValueAnimator o;
    public final /* synthetic */ sp2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public rp2(sp2 sp2Var) {
        this.p = sp2Var;
        this.b = new go(sp2Var, 0L, 1200L, c93.g);
        this.c = new ImageReceiver(sp2Var);
    }

    public final void a(vqb vqbVar) {
        float f;
        qp2 qp2Var = this.d;
        if (qp2Var != null) {
            qp2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            an.F2(textureView);
            this.e = null;
        }
        byte b = 0;
        this.f = false;
        this.n = vqbVar;
        StringBuilder sb = new StringBuilder();
        Point point = an.q;
        sb.append((int) Math.ceil(point.x / an.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / an.p));
        String k = w50.k(sb, (vqbVar == null || !vqbVar.K) ? "" : "_g", "_exif");
        vqb vqbVar2 = this.n;
        sp2 sp2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (vqbVar2 == null) {
            imageReceiver.f();
        } else if (vqbVar2.K) {
            Bitmap bitmap = vqbVar2.M0;
            if (bitmap != null) {
                imageReceiver.e0(bitmap);
            } else {
                Bitmap bitmap2 = vqbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.e0(bitmap2);
                } else {
                    String str = vqbVar2.N;
                    if (str != null) {
                        imageReceiver.d0(str, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(sp2Var.getContext());
            this.e = textureView2;
            sp2Var.addView(textureView2);
            qp2 qp2Var2 = new qp2(this, b);
            this.d = qp2Var2;
            qp2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            qp2 qp2Var3 = this.d;
            if (!sp2Var.z0) {
                vqb vqbVar3 = this.n;
                if (!vqbVar3.Y && sp2Var.r0) {
                    f = vqbVar3.P;
                    qp2Var3.setVolume(f);
                    if (sp2Var.r0 || sp2Var.u0) {
                        this.d.play();
                    } else {
                        this.d.pause();
                    }
                }
            }
            f = 0.0f;
            qp2Var3.setVolume(f);
            if (sp2Var.r0) {
            }
            this.d.play();
        } else {
            imageReceiver.d0(vqbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        sp2Var.invalidate();
    }

    public final void b(hp2 hp2Var, boolean z) {
        hp2 hp2Var2 = this.h;
        if (hp2Var != null) {
            this.h = hp2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        sp2 sp2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (z2) {
                an.Z1(this.l, rectF2, rectF, rectF2);
            } else {
                sp2Var.k(rectF2, hp2Var);
            }
            if (hp2Var == null) {
                sp2Var.k(rectF, hp2Var2);
            } else {
                sp2Var.j(rectF, hp2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new ug0(this, (byte) 2));
            this.o.addListener(new pi2((Object) this, (byte) 4));
            this.o.setInterpolator(c93.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            sp2Var.j(rectF, hp2Var);
            this.l = 1.0f;
        }
        sp2Var.invalidate();
        this.i = true;
    }
}
