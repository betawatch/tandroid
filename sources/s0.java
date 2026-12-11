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
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class s0 extends wz0 {
    public final FrameLayout O1;
    public final FrameLayout P1;
    public final lf0 Q1;
    public final jw3 R1;
    public final jw3 S1;
    public final FrameLayout T1;
    public final mi2 U1;
    public final FrameLayout V1;
    public final FrameLayout W1;
    public final l61 X1;
    public Long Y1;
    public r0 Z1;
    public TL_aicompose.TL_aiComposeTone a2;
    public h b2;
    public h c2;
    public int d2;
    public rhc e2;
    public int f2;

    public s0(Context context, ewb ewbVar) {
        super(context, null, true, false, 2, ewbVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = jwb.G6;
        hxb.s(imageView, i, ewbVar, PorterDuff.Mode.SRC_ATOP);
        final byte b = 1;
        pg0 f0 = jwb.f0(jwb.r1(0.1f, jwb.w0(i, this.H0)), 1, -1);
        dxb K = hxb.K(0.1f, i);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, K, ewbVar);
        this.k1.addView(imageView, b1f.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        n7f.b(imageView, 0.1f, 1.5f);
        final byte b2 = 0;
        imageView.setOnClickListener(new View.OnClickListener(this) { // from class: k0
            public final /* synthetic */ s0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b2;
                s0 s0Var = this.b;
                switch (b3) {
                    case 0:
                        s0Var.dismiss();
                        break;
                    case 1:
                        s0Var.T0();
                        break;
                    default:
                        s0Var.U1.a(!r1.a.q, true);
                        break;
                }
            }
        });
        FrameLayout frameLayout = new FrameLayout(context);
        this.O1 = frameLayout;
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.P1 = frameLayout2;
        int M = am.M(100.0f);
        int i2 = jwb.d6;
        ShapeDrawable K2 = jwb.K(M, jwb.w0(i2, ewbVar));
        dxb M2 = hxb.M(i2);
        frameLayout2.setBackground(K2);
        hxb.j(frameLayout2, K2, M2, null, ewbVar);
        n7f.a(frameLayout2);
        frameLayout.addView(frameLayout2, b1f.e(100, 100, 17));
        lf0 lf0Var = new lf0(context);
        this.Q1 = lf0Var;
        V0();
        frameLayout2.addView(lf0Var, b1f.e(64, 64, 17));
        frameLayout2.setOnClickListener(new View.OnClickListener(this) { // from class: k0
            public final /* synthetic */ s0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b3 = b;
                s0 s0Var = this.b;
                switch (b3) {
                    case 0:
                        s0Var.dismiss();
                        break;
                    case 1:
                        s0Var.T0();
                        break;
                    default:
                        s0Var.U1.a(!r1.a.q, true);
                        break;
                }
            }
        });
        jw3 jw3Var = new jw3(context, jh6.M0(2131754962, null), false, false, li7.s1(this.a).n4.d0.f(), ewbVar);
        this.R1 = jw3Var;
        jw3Var.d.addTextChangedListener(new o0(this, (byte) 0));
        jw3 jw3Var2 = new jw3(context, jh6.M0(2131754969, null), true, false, li7.s1(this.a).n4.e0.f(), ewbVar);
        this.S1 = jw3Var2;
        final byte b3 = 2;
        jw3Var2.setShowLimitWhenNear(Math.max(100, li7.s1(this.a).n4.e0.f() / 2));
        jw3Var2.d.addTextChangedListener(new o0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(am.M(12.0f), am.M(8.0f), am.M(12.0f), am.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = jwb.i6;
        pg0 Y = jwb.Y(jwb.w0(i3, ewbVar), 24, 24);
        dxb M3 = hxb.M(i3);
        linearLayout.setBackground(Y);
        hxb.j(linearLayout, Y, null, M3, ewbVar);
        mi2 mi2Var = new mi2(24, ewbVar, context);
        this.U1 = mi2Var;
        mi2Var.b(jwb.h7, jwb.j7, jwb.k7);
        mi2Var.setDrawUnchecked(true);
        mi2Var.a(false, false);
        mi2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(mi2Var, b1f.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        hxb.X(textView, jwb.q5, ewbVar);
        ku2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, b1f.t(-2, -2, 16, 9, 0, 0, 0));
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: k0
            public final /* synthetic */ s0 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                byte b32 = b3;
                s0 s0Var = this.b;
                switch (b32) {
                    case 0:
                        s0Var.dismiss();
                        break;
                    case 1:
                        s0Var.T0();
                        break;
                    default:
                        s0Var.U1.a(!r1.a.q, true);
                        break;
                }
            }
        });
        FrameLayout frameLayout3 = new FrameLayout(context);
        this.T1 = frameLayout3;
        frameLayout3.addView(linearLayout, b1f.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = jwb.a7;
        this.a0 = i4;
        o0(jwb.w0(i4, this.H0));
        ye9 ye9Var = this.j1;
        int i5 = this.s0;
        ye9Var.setPadding(i5, 0, i5, am.M(66.0f));
        this.j1.setClipToPadding(false);
        this.j1.y1();
        this.j1.setOnItemClickListener(new l0(this, ewbVar, b2));
        this.B1 = false;
        this.A1 = am.M(12.0f);
        this.q1 = 0.35f;
        this.O0 = true;
        this.E1 = true;
        p0 p0Var = new p0(this);
        p0Var.m = false;
        p0Var.C = false;
        p0Var.o(r63.h);
        p0Var.n(350L);
        this.j1.setItemAnimator(p0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.V1 = frameLayout4;
        frameLayout4.setPadding(am.M(12.0f), am.M(6.0f), am.M(12.0f), am.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.r1(0.0f, jwb.w0(i4, this.H0)), jwb.w0(i4, this.H0), jwb.w0(i4, this.H0)}));
        FrameLayout.LayoutParams e = b1f.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.s0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.W1 = frameLayout5;
        FrameLayout.LayoutParams d = b1f.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.s0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        l61 i10 = gwb.i(24, ewbVar, context, true);
        this.X1 = i10;
        i10.setText(jh6.M0(2131754978, null));
        i10.setOnClickListener(new t(this, ewbVar, b));
        frameLayout4.addView(i10, b1f.e(-1, 48, ru7.D1));
        U0();
        this.e2.O(false);
    }

    @Override // wz0
    public final xe9 B0(ye9 ye9Var) {
        rhc rhcVar = new rhc(ye9Var, getContext(), this.a, 0, true, new c(this, (byte) 2), this.H0);
        this.e2 = rhcVar;
        rhcVar.r = false;
        return rhcVar;
    }

    @Override // wz0
    public final CharSequence E0() {
        return jh6.M0(this.a2 != null ? 2131754993 : 2131754985, null);
    }

    public final void T0() {
        if (this.Z1 != null) {
            return;
        }
        q0 q0Var = new q0(this, getContext(), Integer.valueOf(am.M(150.0f)), this.H0, r6);
        q0Var.setSelected(this.Y1);
        q0Var.setSaveState(1);
        r0 r0Var = new r0(this, q0Var);
        this.Z1 = r0Var;
        u8a[] u8aVarArr = {r0Var};
        r0Var.showAsDropDown(this.P1, am.M(150.0f), -am.M(390.0f), 80);
        u8aVarArr[0].a();
    }

    public final void U0() {
        this.X1.setEnabled(this.Y1 != null && this.R1.getText().length() > 0 && this.S1.getText().length() > 0);
    }

    public final void V0() {
        this.d2 = 0;
        Long l = this.Y1;
        lf0 lf0Var = this.Q1;
        if (l == null) {
            lf0Var.setImageResource(R.drawable.menu_smile_add);
            lf0Var.setColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.W5, this.H0), PorterDuff.Mode.SRC_IN));
        } else {
            lf0Var.setAnimatedEmojiDrawable(new pm(4, this.a, this.Y1.longValue()));
            lf0Var.setColorFilter(null);
            lf0Var.setEmojiColorFilter(new PorterDuffColorFilter(jwb.w0(jwb.j5, this.H0), PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // vy0
    public final void j0(float f) {
        super.j0(f);
        this.V1.setTranslationY(f);
    }

    @Override // vy0
    public final void l0() {
        try {
            super.l0();
            int w0 = jwb.w0(jwb.a7, this.H0);
            if (w0 != this.f2) {
                this.f2 = w0;
                o0(w0);
                this.V1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{jwb.r1(0.0f, w0), w0, w0}));
            }
        } catch (Exception e) {
            lf4.g(e, true);
        }
        lf0 lf0Var = this.Q1;
        if (lf0Var != null) {
            try {
                int w02 = jwb.w0(this.Y1 == null ? jwb.W5 : jwb.j5, this.H0);
                if (w02 != this.d2) {
                    this.d2 = w02;
                    if (this.Y1 == null) {
                        lf0Var.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
                    } else {
                        lf0Var.setEmojiColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                lf4.g(e2, true);
            }
        }
    }
}
