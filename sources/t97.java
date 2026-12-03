// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class t97 extends View implements otb {
    public final tn a;
    public final rtb b;
    public final p97 c;
    public boolean d;
    public boolean e;
    public final String f;
    public final String h;
    public final int n;

    public t97(Context context, int i, String str, int i2, String str2, rtb rtbVar) {
        super(context);
        this.d = true;
        this.f = str;
        this.h = str2;
        this.b = rtbVar;
        int i3 = wtb.i6;
        eg0 f0 = wtb.f0(wtb.v0(i3, rtbVar), 2, -1);
        qub M = uub.M(i3);
        setBackground(f0);
        uub.j(this, f0, null, M, rtbVar);
        tn tnVar = new tn(true, true, true);
        this.a = tnVar;
        tnVar.n(0.35f, 300L, j63.h);
        tnVar.w(ol.M(16.0f));
        tnVar.u(wtb.v0(wtb.E8, rtbVar));
        tnVar.setCallback(this);
        tnVar.q(!of6.a0);
        if (of6.a0) {
            tnVar.b = 5;
        }
        float M2 = ol.M(77.0f);
        TextPaint textPaint = tnVar.a;
        int max = (int) (Math.max(textPaint.measureText(str), textPaint.measureText(str2)) + M2);
        this.n = max;
        tnVar.N = max;
        p97 p97Var = new p97((byte) 0);
        k79 k79Var = new k79(i, ol.M(24.0f), ol.M(24.0f));
        p97Var.c = k79Var;
        k79Var.N(this);
        k79Var.F(true);
        k79Var.h = true;
        k79Var.G(0);
        k79 k79Var2 = new k79(i2, ol.M(24.0f), ol.M(24.0f));
        p97Var.d = k79Var2;
        k79Var2.N(this);
        k79Var2.F(true);
        k79Var2.h = true;
        k79Var2.G(0);
        p97Var.e = k79Var;
        this.c = p97Var;
        uub.x(this, p97Var, wtb.F8, rtbVar, PorterDuff.Mode.SRC_IN);
    }

    public final void a(boolean z, boolean z2) {
        if (this.d || z != this.e) {
            this.e = z;
            String str = z ? this.f : this.h;
            boolean z3 = z2 && !of6.a0;
            tn tnVar = this.a;
            tnVar.t(str, z3, true);
            p97 p97Var = this.c;
            k79 k79Var = (k79) p97Var.d;
            k79 k79Var2 = (k79) p97Var.c;
            p97Var.b = z;
            if (z2) {
                p97Var.e = z ? k79Var2 : k79Var;
                k79Var2.I(0);
                k79Var.I(0);
                ((k79) p97Var.e).start();
            } else {
                if (z) {
                    k79Var = k79Var2;
                }
                p97Var.e = k79Var;
                k79Var.I(k79Var.e[0] - 1);
            }
            this.d = false;
            setContentDescription(tnVar.i);
        }
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.E8));
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        boolean z = of6.a0;
        tn tnVar = this.a;
        p97 p97Var = this.c;
        if (z) {
            p97Var.setBounds(getMeasuredWidth() - ol.M(41.0f), np8.D(24.0f, getMeasuredHeight(), 2), getMeasuredWidth() - ol.M(17.0f), (ol.M(24.0f) + getMeasuredHeight()) / 2);
            tnVar.setBounds(0, 0, getMeasuredWidth() - ol.M(59.0f), getMeasuredHeight());
        } else {
            p97Var.setBounds(ol.M(17.0f), np8.D(24.0f, getMeasuredHeight(), 2), ol.M(41.0f), (ol.M(24.0f) + getMeasuredHeight()) / 2);
            tnVar.setBounds(ol.M(59.0f), 0, getMeasuredWidth(), getMeasuredHeight());
        }
        tnVar.draw(canvas);
        p97Var.draw(canvas);
    }

    public boolean getState() {
        return this.e;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i);
        int i3 = this.n;
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(mode == 1073741824 ? Math.max(View.MeasureSpec.getSize(i), i3) : Math.min(View.MeasureSpec.getSize(i), i3), mode), View.MeasureSpec.makeMeasureSpec(ol.M(48.0f), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (getVisibility() != 0 || getAlpha() < 0.5f) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // otb
    public final void updateColors() {
        try {
            tn tnVar = this.a;
            if (tnVar != null) {
                tnVar.u(wtb.v0(wtb.E8, this.b));
                invalidate();
            }
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.a || super.verifyDrawable(drawable);
    }
}
