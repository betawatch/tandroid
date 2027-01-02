// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class r0 extends nz0 {
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final vf0 T1;
    public final qu3 U1;
    public final qu3 V1;
    public final FrameLayout W1;
    public final cg2 X1;
    public final FrameLayout Y1;
    public final FrameLayout Z1;
    public final e61 a2;
    public Long b2;
    public q0 c2;
    public cfb d2;
    public g e2;
    public g f2;
    public int g2;
    public jgf h2;
    public int i2;

    public r0(Context context, ave aveVar) {
        super(context, null, true, false, 2, aveVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = eve.A6;
        fwe.s(imageView, i, aveVar, PorterDuff.Mode.SRC_ATOP);
        final byte b = 1;
        km9 d0 = eve.d0(eve.q1(0.1f, eve.u0(i, this.K0)), 1, -1);
        bwe K = fwe.K(0.1f, i);
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, K, aveVar);
        this.n1.addView(imageView, f2i.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        bai.b(imageView, 0.1f, 1.5f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: j0
            public final /* synthetic */ r0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                r0 r0Var = this.b;
                switch (b3) {
                    case 0:
                        r0Var.dismiss();
                        break;
                    case 1:
                        r0Var.U0();
                        break;
                    default:
                        r0Var.X1.a(!r1.a.q, true);
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.R1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.S1 = frameLayout2;
        int M = pm.M(100.0f);
        int i2 = eve.X5;
        ShapeDrawable I = eve.I(M, eve.u0(i2, aveVar));
        bwe M2 = fwe.M(i2);
        frameLayout2.setBackground(I);
        fwe.j(frameLayout2, I, M2, null, aveVar);
        bai.a(frameLayout2);
        frameLayout.addView(frameLayout2, f2i.e(100, 100, 17));
        vf0 vf0Var = new vf0(context);
        this.T1 = vf0Var;
        W0();
        frameLayout2.addView(vf0Var, f2i.e(64, 64, 17));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: j0
            public final /* synthetic */ r0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                r0 r0Var = this.b;
                switch (b3) {
                    case 0:
                        r0Var.dismiss();
                        break;
                    case 1:
                        r0Var.U0();
                        break;
                    default:
                        r0Var.X1.a(!r1.a.q, true);
                        break;
                }
            }
        });
        qu3 qu3Var = new qu3(context, md6.M0(2131754962, null), false, false, rd7.w1(this.a).r4.i0.f(), aveVar);
        this.U1 = qu3Var;
        qu3Var.d.addTextChangedListener(new n0(this, (byte) 0));
        qu3 qu3Var2 = new qu3(context, md6.M0(2131754969, null), true, false, rd7.w1(this.a).r4.j0.f(), aveVar);
        this.V1 = qu3Var2;
        final byte b3 = 2;
        qu3Var2.setShowLimitWhenNear(Math.max(100, rd7.w1(this.a).r4.j0.f() / 2));
        qu3Var2.d.addTextChangedListener(new n0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(pm.M(12.0f), pm.M(8.0f), pm.M(12.0f), pm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = eve.c6;
        km9 W = eve.W(eve.u0(i3, aveVar), 24, 24);
        bwe M3 = fwe.M(i3);
        linearLayout.setBackground(W);
        fwe.j(linearLayout, W, null, M3, aveVar);
        cg2 cg2Var = new cg2(24, aveVar, context);
        this.X1 = cg2Var;
        cg2Var.b(eve.b7, eve.d7, eve.e7);
        cg2Var.setDrawUnchecked(true);
        cg2Var.a(false, false);
        cg2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(cg2Var, f2i.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        fwe.X(textView, eve.k5, aveVar);
        s98.l(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, f2i.t(-2, -2, 16, 9, 0, 0, 0));
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: j0
            public final /* synthetic */ r0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                r0 r0Var = this.b;
                switch (b32) {
                    case 0:
                        r0Var.dismiss();
                        break;
                    case 1:
                        r0Var.U0();
                        break;
                    default:
                        r0Var.X1.a(!r1.a.q, true);
                        break;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.W1 = frameLayout3;
        frameLayout3.addView(linearLayout, f2i.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = eve.U6;
        this.d0 = i4;
        p0(eve.u0(i4, this.K0));
        a89 a89Var = this.m1;
        int i5 = this.v0;
        a89Var.setPadding(i5, 0, i5, pm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new k0(this, aveVar, b2));
        this.E1 = false;
        this.D1 = pm.M(12.0f);
        this.t1 = 0.35f;
        this.R0 = true;
        this.H1 = true;
        o0 o0Var = new o0(this);
        o0Var.m = false;
        o0Var.C = false;
        o0Var.o(q33.h);
        o0Var.n(350L);
        this.m1.setItemAnimator(o0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        frameLayout4.setPadding(pm.M(12.0f), pm.M(6.0f), pm.M(12.0f), pm.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, eve.u0(i4, this.K0)), eve.u0(i4, this.K0), eve.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = f2i.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.Z1 = frameLayout5;
        FrameLayout.LayoutParams d = f2i.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        e61 g = dja.g(24, aveVar, context, true);
        this.a2 = g;
        g.setText(md6.M0(2131754978, null));
        g.setOnClickListener(new s(this, aveVar, b));
        frameLayout4.addView(g, f2i.e(-1, 48, jq7.D1));
        V0();
        this.h2.O(false);
    }

    @Override // nz0
    public final z79 C0(a89 a89Var) {
        jgf jgfVar = new jgf(a89Var, getContext(), this.a, 0, true, new d(this, (byte) 2), this.K0);
        this.h2 = jgfVar;
        jgfVar.r = false;
        return jgfVar;
    }

    @Override // nz0
    public final CharSequence F0() {
        return md6.M0(this.d2 != null ? 2131754993 : 2131754985, null);
    }

    public final void U0() {
        if (this.c2 != null) {
            return;
        }
        p0 p0Var = new p0(this, getContext(), Integer.valueOf(pm.M(150.0f)), this.K0, r6);
        p0Var.setSelected(this.b2);
        p0Var.setSaveState(1);
        q0 q0Var = new q0(this, p0Var);
        this.c2 = q0Var;
        u0a[] u0aVarArr = {q0Var};
        q0Var.showAsDropDown(this.S1, pm.M(150.0f), -pm.M(390.0f), 80);
        u0aVarArr[0].a();
    }

    public final void V0() {
        this.a2.setEnabled(this.b2 != null && this.U1.getText().length() > 0 && this.V1.getText().length() > 0);
    }

    public final void W0() {
        this.g2 = 0;
        Long l = this.b2;
        vf0 vf0Var = this.T1;
        if (l == null) {
            vf0Var.setImageResource(R.drawable.menu_smile_add);
            vf0Var.setColorFilter(new PorterDuffColorFilter(eve.u0(eve.Q5, this.K0), PorterDuff.Mode.SRC_IN));
        } else {
            vf0Var.setAnimatedEmojiDrawable(new en(4, this.a, this.b2.longValue()));
            vf0Var.setColorFilter(null);
            vf0Var.setEmojiColorFilter(new PorterDuffColorFilter(eve.u0(eve.d5, this.K0), PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // ny0
    public final void k0(float f) {
        super.k0(f);
        this.Y1.setTranslationY(f);
    }

    @Override // ny0
    public final void m0() {
        try {
            super.m0();
            int u0 = eve.u0(eve.U6, this.K0);
            if (u0 != this.i2) {
                this.i2 = u0;
                p0(u0);
                this.Y1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{eve.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
        vf0 vf0Var = this.T1;
        if (vf0Var != null) {
            try {
                int u02 = eve.u0(this.b2 == null ? eve.Q5 : eve.d5, this.K0);
                if (u02 != this.g2) {
                    this.g2 = u02;
                    if (this.b2 == null) {
                        vf0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    } else {
                        vf0Var.setEmojiColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                xc4.g(e2, true);
            }
        }
    }
}
