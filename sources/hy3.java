// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class hy3 extends View {
    public qo2 a;
    public boolean b;
    public final int c;
    public em d;
    public final iy3 e;
    public ImageReceiver f;
    public long h;
    public final gr5[] n;
    public ImageReceiver r;
    public final u51 s;
    public boolean w;

    public hy3(Context context, iy3 iy3Var) {
        super(context);
        this.c = ygc.t0;
        this.n = new gr5[2];
        this.s = new u51(this);
        setPadding(pl.M(2.0f), pl.M(2.0f), pl.M(2.0f), pl.M(2.0f));
        this.e = iy3Var;
    }

    public final void a(TLRPC.Document document, boolean z) {
        if (this.h != (document == null ? 0L : document.id)) {
            em emVar = this.d;
            if (emVar != null) {
                emVar.o(this);
            }
            if (document == null) {
                this.b = false;
                this.h = 0L;
                this.d = null;
                return;
            }
            this.b = true;
            this.h = document.id;
            int i = dz3.y1;
            em l = em.l(this.c, hc6.e(z ? 1 : 16388) ? 3 : 13, document);
            this.d = l;
            if (this.w) {
                l.b(this);
            }
        }
    }

    public float getScale() {
        return this.s.a(0.15f);
    }

    @Override // android.view.View
    public final void invalidate() {
        this.e.invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w = true;
        em emVar = this.d;
        if (emVar != null) {
            emVar.b(this);
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w = false;
        em emVar = this.d;
        if (emVar != null) {
            emVar.o(this);
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.i0(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.f.h(canvas, null);
            return;
        }
        em emVar = this.d;
        if (emVar != null) {
            emVar.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.d.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public void setDrawable(Drawable drawable) {
        em emVar = this.d;
        if (emVar != null) {
            emVar.o(this);
        }
        this.d = null;
        this.h = 0L;
        this.b = false;
        if (this.f == null) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            this.f = imageReceiver;
            imageReceiver.m0(7);
            ImageReceiver imageReceiver2 = this.f;
            imageReceiver2.S0 = true;
            if (this.w) {
                imageReceiver2.I();
            }
        }
        this.f.g0(drawable);
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.s.c(z);
    }

    public void setSticker(TLRPC.Document document) {
        this.b = false;
        if (document == null) {
            ImageReceiver imageReceiver = this.f;
            if (imageReceiver != null) {
                this.h = 0L;
                imageReceiver.f();
                return;
            }
            return;
        }
        long j = this.h;
        long j2 = document.id;
        if (j != j2) {
            this.h = j2;
            if (this.f == null) {
                ImageReceiver imageReceiver2 = new ImageReceiver(null);
                this.f = imageReceiver2;
                imageReceiver2.m0(7);
                ImageReceiver imageReceiver3 = this.f;
                imageReceiver3.S0 = true;
                if (this.w) {
                    imageReceiver3.I();
                }
            }
            this.f.p0(!this.b ? this : this.e);
            TLRPC.PhotoSize x = qe4.x(document.thumbs, 90, false, null, false);
            String str = "video/webm".equals(document.mime_type) ? "80_80_g" : "80_80";
            if (!hc6.e(1)) {
                str = str.concat("_firstframe");
            }
            this.f.Z(er5.b(document), str, er5.c(x, document), "80_80", null, 0L, null, document, 0);
        }
    }
}
