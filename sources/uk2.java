// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class uk2 {
    public int a;
    public final un b;
    public final ImageReceiver c;
    public bx d;
    public TextureView e;
    public boolean f;
    public lk2 h;
    public boolean m;
    public s5b n;
    public ValueAnimator o;
    public final /* synthetic */ vk2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public uk2(vk2 vk2Var) {
        this.p = vk2Var;
        this.b = new un(vk2Var, 0L, 1200L, q33.g);
        this.c = new ImageReceiver(vk2Var);
    }

    public final void a(s5b s5bVar) {
        float f;
        bx bxVar = this.d;
        if (bxVar != null) {
            bxVar.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            pm.F2(textureView);
            this.e = null;
        }
        this.f = false;
        this.n = s5bVar;
        StringBuilder sb = new StringBuilder();
        Point point = pm.q;
        sb.append((int) Math.ceil(point.x / pm.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / pm.p));
        String k = b50.k(sb, (s5bVar == null || !s5bVar.K) ? "" : "_g", "_exif");
        s5b s5bVar2 = this.n;
        vk2 vk2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (s5bVar2 == null) {
            imageReceiver.f();
        } else if (s5bVar2.K) {
            Bitmap bitmap = s5bVar2.M0;
            if (bitmap != null) {
                imageReceiver.d0(bitmap);
            } else {
                Bitmap bitmap2 = s5bVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.d0(bitmap2);
                } else {
                    String str = s5bVar2.N;
                    if (str != null) {
                        imageReceiver.c0(str, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(vk2Var.getContext());
            this.e = textureView2;
            vk2Var.addView(textureView2);
            bx bxVar2 = new bx(this, (byte) 1);
            this.d = bxVar2;
            bxVar2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            bx bxVar3 = this.d;
            if (!vk2Var.z0) {
                s5b s5bVar3 = this.n;
                if (!s5bVar3.Y && vk2Var.r0) {
                    f = s5bVar3.P;
                    bxVar3.setVolume(f);
                    if (vk2Var.r0 || vk2Var.u0) {
                        this.d.play();
                    } else {
                        this.d.pause();
                    }
                }
            }
            f = 0.0f;
            bxVar3.setVolume(f);
            if (vk2Var.r0) {
            }
            this.d.play();
        } else {
            imageReceiver.c0(s5bVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        vk2Var.invalidate();
    }

    public final void b(lk2 lk2Var, boolean z) {
        lk2 lk2Var2 = this.h;
        if (lk2Var != null) {
            this.h = lk2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        RectF rectF = this.k;
        vk2 vk2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (z2) {
                pm.Z1(this.l, rectF2, rectF, rectF2);
            } else {
                vk2Var.k(rectF2, lk2Var);
            }
            if (lk2Var == null) {
                vk2Var.k(rectF, lk2Var2);
            } else {
                vk2Var.j(rectF, lk2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new uf0(this, (byte) 2));
            this.o.addListener(new ve2((Object) this, (byte) 3));
            this.o.setInterpolator(q33.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            vk2Var.j(rectF, lk2Var);
            this.l = 1.0f;
        }
        vk2Var.invalidate();
        this.i = true;
    }
}
