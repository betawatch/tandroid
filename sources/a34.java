// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class a34 extends View {
    public jr2 a;
    public boolean b;
    public final int c;
    public pn d;
    public final b34 e;
    public ImageReceiver f;
    public long h;
    public ImageReceiver n;
    public final o71 r;
    public boolean s;

    public a34(Context context, b34 b34Var) {
        super(context);
        this.c = aee.w0;
        this.r = new o71(this);
        setPadding(an.M(2.0f), an.M(2.0f), an.M(2.0f), an.M(2.0f));
        this.e = b34Var;
    }

    public final void a(TLRPC.Document document, boolean z) {
        if (this.h != (document == null ? 0L : document.id)) {
            pn pnVar = this.d;
            if (pnVar != null) {
                pnVar.o(this);
            }
            if (document == null) {
                this.b = false;
                this.h = 0L;
                this.d = null;
                return;
            }
            this.b = true;
            this.h = document.id;
            int i = x34.B1;
            pn l = pn.l(this.c, gl6.e(z ? 1 : 16388) ? 3 : 13, document);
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
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.b(this);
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
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.o(this);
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
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.setBounds(getPaddingLeft(), getPaddingTop(), getWidth() - getPaddingRight(), getHeight() - getPaddingBottom());
            this.d.draw(canvas);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30);
        super.onMeasure(makeMeasureSpec, makeMeasureSpec);
    }

    public void setDrawable(Drawable drawable) {
        pn pnVar = this.d;
        if (pnVar != null) {
            pnVar.o(this);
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
            TLRPC.PhotoSize y = gk4.y(document.thumbs, 90, false, null, false);
            String str = "video/webm".equals(document.mime_type) ? "80_80_g" : "80_80";
            if (!gl6.e(1)) {
                str = str.concat("_firstframe");
            }
            this.f.Y(mz5.b(document), str, mz5.c(y, document), "80_80", null, 0L, null, document, 0);
        }
    }
}
