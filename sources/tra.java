// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class tra extends FrameLayout {
    public final vf0 a;
    public final yra b;
    public final xo c;
    public qwc d;
    public wwc e;
    public float f;

    public tra(Context context) {
        super(context);
        vf0 vf0Var = new vf0(context);
        this.a = vf0Var;
        vf0Var.setRoundRadius(pm.M(13.0f));
        addView(vf0Var, f2i.d(26, 26.0f, 49, 0.0f, 11.33f, 0.0f, 0.0f));
        yra yraVar = new yra(context);
        this.b = yraVar;
        yraVar.e = pm.M(18.0f);
        yraVar.a.setStrokeWidth(pm.M(3.0f));
        addView(yraVar, f2i.d(48, 48.0f, 49, 0.0f, 0.66f, 0.0f, 0.0f));
        xo xoVar = new xo(context, false, false, false);
        this.c = xoVar;
        xoVar.setTypeface(pm.o());
        xoVar.setGravity(17);
        xoVar.setTextSize(pm.M(12.0f));
        xoVar.setTextColor(-1);
        addView(xoVar, f2i.d(-1, 14.0f, 48, 0.0f, 39.0f, 0.0f, 0.0f));
        c(false, 0.0f);
        bai.a(this);
    }

    public final void a(qwc qwcVar) {
        this.d = qwcVar;
        this.e = null;
        vf0 vf0Var = this.a;
        vf0Var.setScaleX(1.0f);
        vf0Var.setScaleY(1.0f);
        if (qwcVar == null) {
            vf0Var.setAlpha(1.0f);
            vf0Var.setImageDrawable(eve.I(pm.M(26.0f), eve.q1(0.25f, -1)));
            return;
        }
        vf0Var.setAlpha(1.0f);
        OvalShape ovalShape = new OvalShape();
        ovalShape.resize(pm.M(26.0f), pm.M(26.0f));
        ShapeDrawable shapeDrawable = new ShapeDrawable(ovalShape);
        shapeDrawable.setIntrinsicWidth(pm.M(26.0f));
        shapeDrawable.setIntrinsicHeight(pm.M(26.0f));
        shapeDrawable.getPaint().setShader(new RadialGradient(pm.M(13.0f), pm.M(13.0f), pm.M(13.0f), new int[]{qwcVar.center_color | (-16777216), qwcVar.edge_color | (-16777216)}, new float[]{0.0f, 1.0f}, Shader.TileMode.CLAMP));
        vf0Var.setImageDrawable(shapeDrawable);
    }

    public final void b(wwc wwcVar) {
        this.d = null;
        this.e = wwcVar;
        vf0 vf0Var = this.a;
        if (wwcVar == null) {
            vf0Var.setAlpha(0.25f);
            vf0Var.setScaleX(0.75f);
            vf0Var.setScaleY(0.75f);
            vf0Var.setTranslationY(0.0f);
            vf0Var.setAnimatedEmojiDrawable(null);
            vf0Var.setImageResource(R.drawable.mini_roll);
            return;
        }
        vf0Var.setAlpha(1.0f);
        vf0Var.setScaleX(0.95f);
        vf0Var.setScaleY(0.95f);
        vf0Var.setTranslationY(pm.M(2.0f));
        en l = en.l(yhf.w0, 9, wwcVar.document);
        l.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        vf0Var.setAnimatedEmojiDrawable(l);
    }

    public final void c(boolean z, float f) {
        this.f = f;
        yra yraVar = this.b;
        yraVar.d = f;
        if (!z) {
            yraVar.b.f(true, f);
        }
        yraVar.invalidate();
        this.c.c(Math.round(f * 100.0f) + "%", z, true);
    }
}
