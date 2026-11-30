// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public class r7b extends t44 {
    public final TLRPC.Document s0;
    public final Object t0;
    public final int u0;
    public boolean v0;
    public final mm w0;
    public final jqa x0;
    public final i46 y0;
    public final ImageReceiver z0;

    public r7b(Context context, PointF pointF, float f, float f2, jqa jqaVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.s0 = document;
        this.x0 = jqaVar;
        this.t0 = obj;
        int i = 0;
        while (true) {
            if (i >= document.attributes.size()) {
                break;
            }
            TLRPC.DocumentAttribute documentAttribute = document.attributes.get(i);
            if (documentAttribute instanceof TLRPC.TL_documentAttributeSticker) {
                TLRPC.TL_maskCoords tL_maskCoords = documentAttribute.mask_coords;
                if (tL_maskCoords != null) {
                    this.u0 = tL_maskCoords.n;
                }
            } else {
                i++;
            }
        }
        i46 i46Var = new i46(this, context);
        this.y0 = i46Var;
        addView(i46Var, rwe.c(-1.0f, -1));
        this.w0 = new mm(i46Var, 0L, 500L, v43.h);
        ImageReceiver imageReceiver = this.z0;
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(i46Var);
        this.z0.b0(mp5.b(document), null, mp5.c(zc4.x(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.z0.h1 = new bna(this, (byte) 14);
        k();
    }

    @Override // t44
    public final s44 a() {
        f79 f79Var = new f79(this, getContext(), (byte) 2);
        f79Var.r = new RectF();
        return f79Var;
    }

    public int getAnchor() {
        return this.u0;
    }

    public jqa getBaseSize() {
        return this.x0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.z0;
        p59 y = imageReceiver.y();
        if (y != null) {
            return y.m();
        }
        if (imageReceiver.m() != null) {
            return r2.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.t0;
    }

    @Override // t44
    public o99 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new o99();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new o99((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.s0;
    }

    @Override // t44
    public final void k() {
        jqa jqaVar = this.x0;
        float f = jqaVar.a / 2.0f;
        float f2 = jqaVar.b / 2.0f;
        setX(getPositionX() - f);
        setY(getPositionY() - f2);
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.z0.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.z0.K();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        jqa jqaVar = this.x0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) jqaVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) jqaVar.b, TLObject.FLAG_30));
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.f(z2, true);
        }
        this.y0.invalidate();
    }

    public void q(p59 p59Var) {
    }

    public r7b(Context context, r7b r7bVar, PointF pointF) {
        this(context, pointF, r7bVar.getRotation(), r7bVar.getScale(), r7bVar.x0, r7bVar.s0, r7bVar.t0);
        if (r7bVar.v0) {
            r(false);
        }
    }
}
