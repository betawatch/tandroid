// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class g34 extends View {
    public sr2 a;
    public boolean b;
    public final int c;
    public rn d;
    public final h34 e;
    public ImageReceiver f;
    public long h;
    public ImageReceiver n;
    public final v71 r;
    public boolean s;

    public g34(Context context, h34 h34Var) {
        super(context);
        this.c = hwc.w0;
        this.r = new v71(this);
        setPadding(cn.M(2.0f), cn.M(2.0f), cn.M(2.0f), cn.M(2.0f));
        this.e = h34Var;
    }

    public final void a(TLRPC.Document document, boolean z) {
        if (this.h != (document == null ? 0L : document.id)) {
            rn rnVar = this.d;
            if (rnVar != null) {
                rnVar.o(this);
            }
            if (document == null) {
                this.b = false;
                this.h = 0L;
                this.d = null;
                return;
            }
            this.b = true;
            this.h = document.id;
            int i = d44.B1;
            rn l = rn.l(this.c, ol6.e(z ? 1 : 16388) ? 3 : 13, document);
            this.d = l;
            if (this.s) {
                l.b(this);
            }
        }
    }

    public float getScale() {
        return this.r.a(0.15f);
    }

    @Override // android.view.View
    public final void invalidate() {
        this.e.invalidate();
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.s = true;
        rn rnVar = this.d;
        if (rnVar != null) {
            rnVar.b(this);
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.s = false;
        rn rnVar = this.d;
        if (rnVar != null) {
            rnVar.o(this);
        }
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ImageReceiver imageReceiver = this.f;
        if (imageReceiver != null) {
            imageReceiver.h0(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.f.g(canvas);
            return;
        }
        rn rnVar = this.d;
        if (rnVar != null) {
            rnVar.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.d.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public void setDrawable(Drawable drawable) {
        rn rnVar = this.d;
        if (rnVar != null) {
            rnVar.o(this);
        }
        this.d = null;
        this.h = 0L;
        this.b = false;
        if (this.f == null) {
            ImageReceiver imageReceiver = new ImageReceiver(null);
            this.f = imageReceiver;
            imageReceiver.l0(7);
            ImageReceiver imageReceiver2 = this.f;
            imageReceiver2.V0 = true;
            if (this.s) {
                imageReceiver2.H();
            }
        }
        this.f.f0(drawable);
    }

    @Override // android.view.View
    public void setPressed(boolean z) {
        super.setPressed(z);
        this.r.c(z);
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
                imageReceiver2.l0(7);
                ImageReceiver imageReceiver3 = this.f;
                imageReceiver3.V0 = true;
                if (this.s) {
                    imageReceiver3.H();
                }
            }
            this.f.o0(!this.b ? this : this.e);
            TLRPC.PhotoSize y = ok4.y(document.thumbs, 90, false, null, false);
            String str = "video/webm".equals(document.mime_type) ? "80_80_g" : "80_80";
            if (!ol6.e(1)) {
                str = str.concat("_firstframe");
            }
            this.f.Y(xz5.b(document), str, xz5.c(y, document), "80_80", null, 0L, null, document, 0);
        }
    }
}
