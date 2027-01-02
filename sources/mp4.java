// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class mp4 extends FrameLayout implements s84, xue {
    public ShapeDrawable a;
    public final ave b;
    public final p0b c;
    public final TextView d;
    public final wn0 e;

    public mp4(Context context, ave aveVar) {
        super(context);
        this.e = new wn0(0, this, q33.h, 380L, false);
        this.b = aveVar;
        p0b p0bVar = new p0b(aveVar, context, false);
        this.c = p0bVar;
        addView(p0bVar, f2i.d(45, 45.0f, 49, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setTextSize(1, 10.0f);
        textView.setGravity(17);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        addView(textView, f2i.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 5.0f));
        updateColors();
    }

    @Override // s84
    public final void K(int i, float f, float f2, t84 t84Var) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            shapeDrawable.setAlpha((int) (f * 255.0f));
        }
        invalidate();
    }

    public final void a(boolean z, boolean z2) {
        if (z && this.a == null) {
            this.a = eve.Z(pm.M(10.0f), im2.p(eve.u0(eve.Fl, this.b), 25));
        }
        wn0 wn0Var = this.e;
        if (wn0Var.f != z || z2) {
            wn0Var.a(z, z2);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.Fl));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ShapeDrawable shapeDrawable = this.a;
        if (shapeDrawable != null) {
            wn0 wn0Var = this.e;
            if (wn0Var.e > 0.0f) {
                shapeDrawable.setBounds(0, 0, getWidth(), getHeight());
                sr3.b(canvas, this.a, pm.V1(0.9f, 1.0f, wn0Var.e));
            }
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public final boolean isSelected() {
        return this.e.f;
    }

    public void setPack(jpd jpdVar) {
        this.d.setText(jpdVar.set.short_name);
        this.c.d(!jpdVar.documents.isEmpty() ? jpdVar.documents.get(0) : null, null, null, null, false, false);
    }

    @Override // xue
    public final void updateColors() {
        ShapeDrawable shapeDrawable = this.a;
        ave aveVar = this.b;
        if (shapeDrawable != null) {
            eve.B1(im2.p(eve.u0(eve.Fl, aveVar), 25), shapeDrawable);
            this.a.setAlpha((int) (this.e.e * 255.0f));
            invalidate();
        }
        this.d.setTextColor(im2.p(eve.u0(eve.Fl, aveVar), jq7.F3));
    }

    @Override // s84
    public final void f0(float f, int i) {
    }
}
