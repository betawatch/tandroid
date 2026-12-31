// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class gr4 extends FrameLayout implements ka4, tue {
    public ShapeDrawable a;
    public final wue b;
    public final p5b c;
    public final TextView d;
    public final zn0 e;

    public gr4(Context context, wue wueVar) {
        super(context);
        this.e = new zn0(0, this, t43.h, 380L, false);
        this.b = wueVar;
        p5b p5bVar = new p5b(wueVar, context, false);
        this.c = p5bVar;
        addView(p5bVar, g2i.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, g2i.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    @Override // ka4
    public final void Q(int i, float f, float f2, la4 la4Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = ave.Z(pm.M(10.0f), en2.p(ave.u0(ave.Fl, this.b), 25));
        }
        zn0 zn0Var = this.e;
        if (zn0Var.f != z || z2) {
            zn0Var.a(z, z2);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.Fl));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            zn0 zn0Var = this.e;
            if (zn0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                ct3.b(canvas, this.a, pm.V1(0.9f, 1.0f, zn0Var.e));
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final boolean isSelected() {
        return this.e.f;
    }

    public void setPack(dpd dpdVar) {
        this.d.setText(dpdVar.set.short_name);
        this.c.d(!dpdVar.documents.isEmpty() ? dpdVar.documents.get(0) : null, null, null, null, false, false);
    }

    @Override // tue
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        wue wueVar = this.b;
        if (shapeDrawable != null) {
            ave.B1(en2.p(ave.u0(ave.Fl, wueVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(en2.p(ave.u0(ave.Fl, wueVar), ws7.F3));
    }

    @Override // ka4
    public final void G0(float f, int i) {
    }
}
