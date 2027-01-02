// default package

import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class p1b extends y34 {
    public final ala A0;
    public final nia B0;
    public final ImageReceiver C0;
    public final dsb v0;
    public final Object w0;
    public final int x0;
    public boolean y0;
    public final un z0;

    public p1b(Context context, PointF pointF, float f, float f2, ala alaVar, dsb dsbVar, Object obj) {
        super(context, pointF);
        this.x0 = -1;
        this.y0 = false;
        this.C0 = new ImageReceiver(null);
        setRotation(f);
        setScale(f2);
        this.v0 = dsbVar;
        this.A0 = alaVar;
        this.w0 = obj;
        int i = 0;
        while (true) {
            if (i >= dsbVar.attributes.size()) {
                break;
            }
            esb esbVar = dsbVar.attributes.get(i);
            if (esbVar instanceof msb) {
                l8c l8cVar = ((msb) esbVar).mask_coords;
                if (l8cVar != null) {
                    this.x0 = l8cVar.n;
                }
            } else {
                i++;
            }
        }
        nia niaVar = new nia(this, context);
        this.B0 = niaVar;
        addView(niaVar, f2i.c(-1.0f, -1));
        this.z0 = new un(niaVar, 0L, 500L, q33.h);
        ImageReceiver imageReceiver = this.C0;
        imageReceiver.V0 = true;
        imageReceiver.N0 = true;
        imageReceiver.n0(niaVar);
        this.C0.Z(vo5.b(dsbVar), null, vo5.c(sc4.y(dsbVar.thumbs, 90, false, null, false), dsbVar), null, "webp", obj, 1);
        this.C0.k1 = new mr9(this, (byte) 26);
        k();
    }

    @Override // y34
    public final x34 a() {
        z49 z49Var = new z49(this, getContext(), (byte) 2);
        z49Var.r = new RectF();
        return z49Var;
    }

    public int getAnchor() {
        return this.x0;
    }

    public ala getBaseSize() {
        return this.A0;
    }

    public long getDuration() {
        ImageReceiver imageReceiver = this.C0;
        n39 x = imageReceiver.x();
        if (x != null) {
            return x.n();
        }
        if (imageReceiver.l() != null) {
            return r2.d[4];
        }
        return 0L;
    }

    public Object getParentObject() {
        return this.w0;
    }

    @Override // y34
    public z69 getSelectionBounds() {
        ViewGroup viewGroup = (ViewGroup) getParent();
        if (viewGroup == null) {
            return new z69();
        }
        float scaleX = viewGroup.getScaleX();
        float scale = (getScale() + 0.5f) * getMeasuredWidth();
        float f = scale / 2.0f;
        float f2 = scale * scaleX;
        return new z69((getPositionX() - f) * scaleX, (getPositionY() - f) * scaleX, f2, f2);
    }

    public dsb getSticker() {
        return this.v0;
    }

    @Override // y34
    public final void k() {
        ala alaVar = this.A0;
        float f = alaVar.a / 2.0f;
        float f2 = alaVar.b / 2.0f;
        setX(getPositionX() - f);
        setY(getPositionY() - f2);
        m();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.C0.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.C0.J();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        ala alaVar = this.A0;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) alaVar.a, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((int) alaVar.b, TLObject.FLAG_30));
    }

    public final void r(boolean z) {
        boolean z2 = !this.y0;
        this.y0 = z2;
        if (!z) {
            this.z0.g(z2, true);
        }
        this.B0.invalidate();
    }

    public void q(n39 n39Var) {
    }

    public p1b(Context context, p1b p1bVar, PointF pointF) {
        this(context, pointF, p1bVar.getRotation(), p1bVar.getScale(), p1bVar.A0, p1bVar.v0, p1bVar.w0);
        if (p1bVar.y0) {
            r(false);
        }
    }
}
