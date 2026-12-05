// default package

import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.view.TextureView;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class an2 {
    public int a;
    public final um b;
    public final ImageReceiver c;
    public zm2 d;
    public TextureView e;
    public boolean f;
    public qm2 h;
    public boolean m;
    public lfb n;
    public ValueAnimator o;
    public final /* synthetic */ bn2 p;
    public volatile long g = -1;
    public boolean i = false;
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public float l = 1.0f;

    public an2(bn2 bn2Var) {
        this.p = bn2Var;
        this.b = new um(bn2Var, 0L, 1200L, j63.g);
        this.c = new ImageReceiver(bn2Var);
    }

    public final void a(lfb lfbVar) {
        float f;
        zm2 zm2Var = this.d;
        if (zm2Var != null) {
            zm2Var.pause();
            this.d.release(null);
            this.d = null;
        }
        TextureView textureView = this.e;
        if (textureView != null) {
            pl.D2(textureView);
            this.e = null;
        }
        byte b = 0;
        this.f = false;
        this.n = lfbVar;
        StringBuilder sb = new StringBuilder();
        Point point = pl.q;
        sb.append((int) Math.ceil(point.x / pl.p));
        sb.append("_");
        sb.append((int) Math.ceil(point.y / pl.p));
        String k = a10.k(sb, (lfbVar == null || !lfbVar.K) ? "" : "_g", "_exif");
        lfb lfbVar2 = this.n;
        bn2 bn2Var = this.p;
        ImageReceiver imageReceiver = this.c;
        if (lfbVar2 == null) {
            imageReceiver.f();
        } else if (lfbVar2.K) {
            Bitmap bitmap = lfbVar2.M0;
            if (bitmap != null) {
                imageReceiver.f0(bitmap);
            } else {
                Bitmap bitmap2 = lfbVar2.b1;
                if (bitmap2 != null) {
                    imageReceiver.f0(bitmap2);
                } else {
                    String str = lfbVar2.N;
                    if (str != null) {
                        imageReceiver.e0(str, k, null, null, 0L);
                    } else {
                        imageReceiver.f();
                    }
                }
            }
            TextureView textureView2 = new TextureView(bn2Var.getContext());
            this.e = textureView2;
            bn2Var.addView(textureView2);
            zm2 zm2Var2 = new zm2(this, b);
            this.d = zm2Var2;
            zm2Var2.allowMultipleInstances(true);
            this.d.with(this.e);
            this.d.preparePlayer(Uri.fromFile(this.n.L), false, 1.0f);
            zm2 zm2Var3 = this.d;
            if (!bn2Var.w0) {
                lfb lfbVar3 = this.n;
                if (!lfbVar3.Y && bn2Var.o0) {
                    f = lfbVar3.P;
                    zm2Var3.setVolume(f);
                    if (bn2Var.o0 || bn2Var.r0) {
                        this.d.play();
                    } else {
                        this.d.pause();
                    }
                }
            }
            f = 0.0f;
            zm2Var3.setVolume(f);
            if (bn2Var.o0) {
            }
            this.d.play();
        } else {
            imageReceiver.e0(lfbVar2.L.getAbsolutePath(), k, null, null, 0L);
        }
        bn2Var.invalidate();
    }

    public final void b(qm2 qm2Var, boolean z) {
        qm2 qm2Var2 = this.h;
        if (qm2Var != null) {
            this.h = qm2Var;
        }
        ValueAnimator valueAnimator = this.o;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.o = null;
        }
        byte b = 1;
        RectF rectF = this.k;
        bn2 bn2Var = this.p;
        if (z) {
            boolean z2 = this.i;
            RectF rectF2 = this.j;
            if (z2) {
                pl.X1(this.l, rectF2, rectF, rectF2);
            } else {
                bn2Var.k(rectF2, qm2Var);
            }
            if (qm2Var == null) {
                bn2Var.k(rectF, qm2Var2);
            } else {
                bn2Var.j(rectF, qm2Var);
            }
            this.l = 0.0f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            this.o = ofFloat;
            ofFloat.addUpdateListener(new af0(this, (byte) 3));
            this.o.addListener(new ei2(this, b));
            this.o.setInterpolator(j63.h);
            this.o.setDuration(360L);
            this.o.start();
        } else {
            bn2Var.j(rectF, qm2Var);
            this.l = 1.0f;
        }
        bn2Var.invalidate();
        this.i = true;
    }
}
