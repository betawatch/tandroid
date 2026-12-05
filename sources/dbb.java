// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class dbb extends j64 {
    public final TLRPC.Document s0;
    public final Object t0;
    public final int u0;
    public boolean v0;
    public final um w0;
    public final sta x0;
    public final k66 y0;
    public final ImageReceiver z0;

    public dbb(Context context, PointF pointF, float f, float f2, sta staVar, TLRPC.Document document, Object obj) {
        super(context, pointF);
        this.u0 = -1;
        this.v0 = false;
        this.z0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.s0 = document;
        this.x0 = staVar;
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
        k66 k66Var = new k66(this, context);
        this.y0 = k66Var;
        addView(k66Var, j0f.c(-1.0f, -1));
        this.w0 = new um(k66Var, 0L, 500L, j63.h);
        ImageReceiver imageReceiver = this.z0;
        imageReceiver.S0 = true;
        imageReceiver.K0 = true;
        imageReceiver.p0(k66Var);
        this.z0.b0(lr5.b(document), null, lr5.c(ze4.x(document.thumbs, 90, false, null, false), document), null, "webp", obj, 1);
        this.z0.h1 = new eqa(this, (byte) 14);
        k();
    }

    @Override // j64
    public final i64 a() {
        ja9 ja9Var = new ja9(this, getContext(), (byte) 2);
        ja9Var.r = new RectF();
        return ja9Var;
    }

    public int getAnchor() {
        return this.u0;
    }

    public sta getBaseSize() {
        return this.x0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.z0;
        u89 y = imageReceiver.y();
        if (y != null) {
            return y.n();
        }
        if (imageReceiver.m() != null) {
            return r2.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.t0;
    }

    @Override // j64
    public rc9 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new rc9();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new rc9((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public TLRPC.Document getSticker() {
        return this.s0;
    }

    @Override // j64
    public final void k() {
        sta staVar = this.x0;
        float f = staVar.a / 2.0f;
        float f2 = staVar.b / 2.0f;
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
        sta staVar = this.x0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) staVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) staVar.b, TLObject.FLAG_30));
    }

    public final void r(boolean z) {
        boolean z2 = !this.v0;
        this.v0 = z2;
        if (!z) {
            this.w0.f(z2, true);
        }
        this.y0.invalidate();
    }

    public void q(u89 u89Var) {
    }

    public dbb(Context context, dbb dbbVar, PointF pointF) {
        this(context, pointF, dbbVar.getRotation(), dbbVar.getScale(), dbbVar.x0, dbbVar.s0, dbbVar.t0);
        if (dbbVar.v0) {
            r(false);
        }
    }
}
