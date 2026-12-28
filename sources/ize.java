// default package

import android.animation.ValueAnimator;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ize extends d01 {
    public ImageView R1;
    public FrameLayout S1;
    public v61 T1;
    public CharSequence U1;
    public boolean V1;
    public CharSequence W1;
    public hx3 X1;
    public String Y1;
    public String Z1;
    public int a2;
    public String[] b2;
    public String[] c2;
    public o4f d2;
    public boolean e2;
    public int f2;
    public int g2;
    public int h2;

    @Override // d01
    public final jf9 C0(kf9 kf9Var) {
        o4f o4fVar = new o4f(kf9Var, getContext(), this.a, 0, true, new bze(this, (byte) 0), this.K0);
        this.d2 = o4fVar;
        o4fVar.r = false;
        return o4fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return "Translate";
    }

    @Override // d01
    public final void H0(float f) {
        ImageView imageView = this.R1;
        float f2 = 1.0f - f;
        imageView.setAlpha(f2);
        imageView.setScaleX(nm.V1(0.6f, 1.0f, f2));
        imageView.setScaleY(nm.V1(0.6f, 1.0f, f2));
    }

    public final void U0(g16 g16Var, LinearLayout linearLayout, boolean z, String str, Runnable runnable) {
        int i = aje.y8;
        int i2 = aje.z8;
        a8 a8Var = new a8(1, this.K0, getContext(), false, false);
        a8Var.setPadding(nm.M(18.0f), 0, nm.M(18.0f), 0);
        a8Var.setText(str);
        a8Var.setChecked(z);
        a8Var.d(aje.u0(i, this.K0), aje.u0(i2, this.K0));
        a8Var.setSelectorColor(aje.q1(0.12f, aje.u0(i, this.K0)));
        a8Var.setOnClickListener(new o(g16Var, z, runnable, (byte) 1));
        linearLayout.addView(a8Var, nqh.o(-1, -2));
    }

    public final void V0() {
        if (this.f2 >= 0) {
            ConnectionsManager.getInstance(this.a).cancelRequest(this.f2, true);
            this.f2 = -1;
        }
    }

    public final void W0() {
        TLRPC.TL_textWithEntities tL_textWithEntities = new TLRPC.TL_textWithEntities();
        byte b = 1;
        byte b2 = 0;
        CharSequence[] charSequenceArr = {this.U1};
        tL_textWithEntities.entities = sy6.e0(this.a).Z(charSequenceArr, true, true);
        CharSequence charSequence = charSequenceArr[0];
        tL_textWithEntities.text = charSequence == null ? "" : charSequence.toString();
        if (this.X1 != null) {
            this.T1.setLoading(true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) ki6.M0(2131748418, null));
        spannableStringBuilder.setSpan(new th6(null, nm.M(120.0f), 0, null), 0, spannableStringBuilder.length(), 33);
        this.W1 = spannableStringBuilder;
        this.V1 = true;
        c4e c4eVar = new c4e();
        c4eVar.to_lang = this.Z1;
        c4eVar.flags |= 2;
        c4eVar.text.add(tL_textWithEntities);
        int i = this.a2;
        if (i != 1) {
            c4eVar.tone = this.b2[i];
        }
        this.f2 = ConnectionsManager.getInstance(this.a).sendRequestTyped(c4eVar, new lc(b2), new bze(this, b));
        this.d2.O(true);
    }

    @Override // d01, dz0
    public final void c0() {
        super.c0();
        ValueAnimator valueAnimator = this.Q0;
        FrameLayout frameLayout = this.S1;
        if (valueAnimator != null) {
            frameLayout.setTranslationY(-((Float) valueAnimator.getAnimatedValue()).floatValue());
        } else {
            frameLayout.setTranslationY(0.0f);
        }
    }

    @Override // dz0
    public final void m0() {
        FrameLayout frameLayout = this.S1;
        try {
            super.m0();
            int u0 = aje.u0(aje.U6, this.K0);
            if (u0 != this.h2) {
                this.h2 = u0;
                p0(u0);
            }
            if (frameLayout == null || !(frameLayout.getBackground() instanceof GradientDrawable) || u0 == this.g2) {
                return;
            }
            this.g2 = u0;
            ((GradientDrawable) frameLayout.getBackground()).setColors(new int[]{aje.q1(0.0f, u0), u0, u0});
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // dz0, android.app.Dialog
    public final void show() {
        v61 v61Var = this.T1;
        super.show();
        a01 a01Var = this.n1;
        if (a01Var != null) {
            a01Var.setTitle("Translate");
        }
        this.d2.O(false);
        W0();
        if (this.X1 != null) {
            v61Var.setText("Use This Translation");
            v61Var.setOnClickListener(new aze(this, (byte) 3));
        }
    }
}
