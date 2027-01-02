// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class abf extends nz0 {
    public ImageView R1;
    public FrameLayout S1;
    public e61 T1;
    public CharSequence U1;
    public boolean V1;
    public CharSequence W1;
    public iu3 X1;
    public String Y1;
    public String Z1;
    public int a2;
    public String[] b2;
    public String[] c2;
    public jgf d2;
    public boolean e2;
    public int f2;
    public int g2;
    public int h2;

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, true, new taf(this, (byte) 0), this.K0);
        this.d2 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return "Translate";
    }

    @Override // nz0
    public final void H0(float f) {
        ImageView imageView = this.R1;
        float f2 = 1.0f - f;
        imageView.setAlpha(f2);
        imageView.setScaleX(pm.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(pm.V1(0.6f, 1.0f, f2));
    }

    public final void U0(uv5 uv5Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = eve.y8;
        int i2 = eve.z8;
        c8 c8Var = new c8(1, this.K0, getContext(), false, false);
        c8Var.setPadding(pm.M(18.0f), 0, pm.M(18.0f), 0);
        c8Var.setText(str);
        c8Var.setChecked(z);
        c8Var.d(eve.u0(i, this.K0), eve.u0(i2, this.K0));
        c8Var.setSelectorColor(eve.q1(0.12f, eve.u0(i, this.K0)));
        c8Var.setOnClickListener(new o(uv5Var, z, runnable, (byte) 1));
        linearLayout.addView(c8Var, f2i.o(-1, -2));
    }

    public final void V0() {
        if (this.f2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.f2, true);
            this.f2 = -1;
        }
    }

    public final void W0() {
        h1d h1dVar = new h1d();
        byte b = 1;
        byte b2 = 0;
        CharSequence[] charSequenceArr = {this.U1};
        h1dVar.entities = ut6.e0(this.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        h1dVar.text = charSequence == null ? "" : charSequence.toString();
        if (this.X1 != null) {
            this.T1.setLoading(true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) md6.M0(2131748415, null));
        spannableStringBuilder.setSpan(new hc6(null, pm.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
        this.W1 = spannableStringBuilder;
        this.V1 = true;
        ige igeVar = new ige();
        igeVar.to_lang = this.Z1;
        igeVar.flags |= 2;
        igeVar.text.add(h1dVar);
        int i = this.a2;
        if (i != 1) {
            igeVar.tone = this.b2[i];
        }
        this.f2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(igeVar, new mc(b2), new taf(this, b));
        this.d2.O(true);
    }

    @Override // nz0, ny0
    public final void b0() {
        super.b0();
        ValueAnimator valueAnimator = this.Q0;
        FrameLayout frameLayout = this.S1;
        if (valueAnimator != null) {
            frameLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            frameLayout.setTranslationY(0.0f);
        }
    }

    @Override // ny0
    public final void m0() {
        FrameLayout frameLayout = this.S1;
        try {
            super.m0();
            int u0 = eve.u0(eve.U6, this.K0);
            if (u0 != this.h2) {
                this.h2 = u0;
                p0(u0);
            }
            if (frameLayout == null || !(frameLayout.getBackground() instanceof GradientDrawable) || u0 == this.g2) {
                return;
            }
            this.g2 = u0;
            ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{eve.q1(0.0f, u0), u0, u0});
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        e61 e61Var = this.T1;
        super.show();
        kz0 kz0Var = this.n1;
        if (kz0Var != null) {
            kz0Var.setTitle("Translate");
        }
        this.d2.O(false);
        W0();
        if (this.X1 != null) {
            e61Var.setText("Use This Translation");
            e61Var.setOnClickListener(new saf(this, (byte) 3));
        }
    }
}
