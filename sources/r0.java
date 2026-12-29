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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class r0 extends d01 {
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final cg0 T1;
    public final qx3 U1;
    public final qx3 V1;
    public final FrameLayout W1;
    public final ki2 X1;
    public final FrameLayout Y1;
    public final FrameLayout Z1;
    public final w61 a2;
    public Long b2;
    public q0 c2;
    public urb d2;
    public g e2;
    public g f2;
    public int g2;
    public f8f h2;
    public int i2;

    public r0(Context context, ule uleVar) {
        super(context, null, true, false, 2, uleVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = yle.A6;
        ane.s(imageView, i, uleVar, PorterDuff.Mode.SRC_ATOP);
        final byte b = 1;
        qw9 d0 = yle.d0(yle.q1(0.1f, yle.u0(i, this.K0)), 1, -1);
        wme K = ane.K(0.1f, i);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, K, uleVar);
        this.n1.addView(imageView, euh.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        u0i.b(imageView, 0.1f, 1.5f);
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
        int M = nm.M(100.0f);
        int i2 = yle.X5;
        ShapeDrawable I = yle.I(M, yle.u0(i2, uleVar));
        wme M2 = ane.M(i2);
        frameLayout2.setBackground(I);
        ane.j(frameLayout2, I, M2, null, uleVar);
        u0i.a(frameLayout2);
        frameLayout.addView(frameLayout2, euh.e(100, 100, 17));
        cg0 cg0Var = new cg0(context);
        this.T1 = cg0Var;
        W0();
        frameLayout2.addView(cg0Var, euh.e(64, 64, 17));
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
        qx3 qx3Var = new qx3(context, fj6.M0(2131754962, null), false, false, mk7.w1(this.a).r4.i0.f(), uleVar);
        this.U1 = qx3Var;
        qx3Var.d.addTextChangedListener(new n0(this, (byte) 0));
        qx3 qx3Var2 = new qx3(context, fj6.M0(2131754969, null), true, false, mk7.w1(this.a).r4.j0.f(), uleVar);
        this.V1 = qx3Var2;
        final byte b3 = 2;
        qx3Var2.setShowLimitWhenNear(Math.max(100, mk7.w1(this.a).r4.j0.f() / 2));
        qx3Var2.d.addTextChangedListener(new n0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = yle.c6;
        qw9 W = yle.W(yle.u0(i3, uleVar), 24, 24);
        wme M3 = ane.M(i3);
        linearLayout.setBackground(W);
        ane.j(linearLayout, W, null, M3, uleVar);
        ki2 ki2Var = new ki2(24, uleVar, context);
        this.X1 = ki2Var;
        ki2Var.b(yle.b7, yle.d7, yle.e7);
        ki2Var.setDrawUnchecked(true);
        ki2Var.a(false, false);
        ki2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(ki2Var, euh.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        ane.X(textView, yle.k5, uleVar);
        eu2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, euh.t(-2, -2, 16, 9, 0, 0, 0));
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
        frameLayout3.addView(linearLayout, euh.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = yle.U6;
        this.d0 = i4;
        p0(yle.u0(i4, this.K0));
        ch9 ch9Var = this.m1;
        int i5 = this.v0;
        ch9Var.setPadding(i5, 0, i5, nm.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new k0(this, uleVar, b2));
        this.E1 = false;
        this.D1 = nm.M(12.0f);
        this.t1 = 0.35f;
        this.R0 = true;
        this.H1 = true;
        o0 o0Var = new o0(this);
        o0Var.m = false;
        o0Var.C = false;
        o0Var.o(i63.h);
        o0Var.n(350L);
        this.m1.setItemAnimator(o0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        frameLayout4.setPadding(nm.M(12.0f), nm.M(6.0f), nm.M(12.0f), nm.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, yle.u0(i4, this.K0)), yle.u0(i4, this.K0), yle.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = euh.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.Z1 = frameLayout5;
        FrameLayout.LayoutParams d = euh.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        w61 h = mob.h(24, uleVar, context, true);
        this.a2 = h;
        h.setText(fj6.M0(2131754978, null));
        h.setOnClickListener(new s(this, uleVar, b));
        frameLayout4.addView(h, euh.e(-1, 48, ex7.D1));
        V0();
        this.h2.O(false);
    }

    @Override // d01
    public final bh9 C0(ch9 ch9Var) {
        f8f f8fVar = new f8f(ch9Var, getContext(), this.a, 0, true, new d(this, (byte) 2), this.K0);
        this.h2 = f8fVar;
        f8fVar.r = false;
        return f8fVar;
    }

    @Override // d01
    public final CharSequence F0() {
        return fj6.M0(this.d2 != null ? 2131754993 : 2131754985, null);
    }

    public final void U0() {
        if (this.c2 != null) {
            return;
        }
        p0 p0Var = new p0(this, getContext(), Integer.valueOf(nm.M(150.0f)), this.K0, r6);
        p0Var.setSelected(this.b2);
        p0Var.setSaveState(1);
        q0 q0Var = new q0(this, p0Var);
        this.c2 = q0Var;
        hba[] hbaVarArr = {q0Var};
        q0Var.showAsDropDown(this.S1, nm.M(150.0f), -nm.M(390.0f), 80);
        hbaVarArr[0].a();
    }

    public final void V0() {
        this.a2.setEnabled(this.b2 != null && this.U1.getText().length() > 0 && this.V1.getText().length() > 0);
    }

    public final void W0() {
        this.g2 = 0;
        Long l = this.b2;
        cg0 cg0Var = this.T1;
        if (l == null) {
            cg0Var.setImageResource(R.drawable.menu_smile_add);
            cg0Var.setColorFilter(new PorterDuffColorFilter(yle.u0(yle.Q5, this.K0), PorterDuff.Mode.SRC_IN));
        } else {
            cg0Var.setAnimatedEmojiDrawable(new cn(4, this.a, this.b2.longValue()));
            cg0Var.setColorFilter(null);
            cg0Var.setEmojiColorFilter(new PorterDuffColorFilter(yle.u0(yle.d5, this.K0), PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // dz0
    public final void k0(float f) {
        super.k0(f);
        this.Y1.setTranslationY(f);
    }

    @Override // dz0
    public final void m0() {
        try {
            super.m0();
            int u0 = yle.u0(yle.U6, this.K0);
            if (u0 != this.i2) {
                this.i2 = u0;
                p0(u0);
                this.Y1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{yle.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            ug4.g(e, true);
        }
        cg0 cg0Var = this.T1;
        if (cg0Var != null) {
            try {
                int u02 = yle.u0(this.b2 == null ? yle.Q5 : yle.d5, this.K0);
                if (u02 != this.g2) {
                    this.g2 = u02;
                    if (this.b2 == null) {
                        cg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    } else {
                        cg0Var.setEmojiColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                ug4.g(e2, true);
            }
        }
    }
}
