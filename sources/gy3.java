// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class gy3 extends View {
    public po2 a;
    public boolean b;
    public final int c;
    public dm d;
    public final hy3 e;
    public ImageReceiver f;
    public long h;
    public final fr5[] n;
    public ImageReceiver r;
    public final t51 s;
    public boolean w;

    public gy3(Context context, hy3 hy3Var) {
        super(context);
        this.c = ygc.t0;
        this.n = new fr5[2];
        this.s = new t51(this);
        setPadding(ol.M(2.0f), ol.M(2.0f), ol.M(2.0f), ol.M(2.0f));
        this.e = hy3Var;
    }

    public final void a(TLRPC.Document document, boolean z) {
        if (this.h != (document == null ? 0L : document.id)) {
            dm dmVar = this.d;
            if (dmVar != null) {
                dmVar.o(this);
            }
            if (document == null) {
                this.b = false;
                this.h = 0L;
                this.d = null;
                return;
            }
            this.b = true;
            this.h = document.id;
            int i = cz3.y1;
            dm l = dm.l(this.c, gc6.e(z ? 1 : 16388) ? 3 : 13, document);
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
        dm dmVar = this.d;
        if (dmVar != null) {
            dmVar.b(this);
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
        dm dmVar = this.d;
        if (dmVar != null) {
            dmVar.o(this);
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
        dm dmVar = this.d;
        if (dmVar != null) {
            dmVar.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.d.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public void setDrawable(Drawable drawable) {
        dm dmVar = this.d;
        if (dmVar != null) {
            dmVar.o(this);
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
            if (!gc6.e(1)) {
                str = str.concat("_firstframe");
            }
            this.f.Z(dr5.b(document), str, dr5.c(x, document), "80_80", null, 0L, null, document, 0);
        }
    }
}
