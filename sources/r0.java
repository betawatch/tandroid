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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class r0 extends e11 {
    public final FrameLayout R1;
    public final FrameLayout S1;
    public final vg0 T1;
    public final p04 U1;
    public final p04 V1;
    public final FrameLayout W1;
    public final vk2 X1;
    public final FrameLayout Y1;
    public final FrameLayout Z1;
    public final y71 a2;
    public Long b2;
    public q0 c2;
    public TL_aicompose.TL_aiComposeTone d2;
    public g e2;
    public g f2;
    public int g2;
    public kce h2;
    public int i2;

    public r0(Context context, bqd bqdVar) {
        super(context, null, true, false, 2, bqdVar);
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_close_white);
        int i = fqd.A6;
        hrd.s(imageView, i, bqdVar, PorterDuff.Mode.SRC_ATOP);
        final byte b = 1;
        f3a d0 = fqd.d0(fqd.q1(0.1f, fqd.u0(i, this.K0)), 1, -1);
        drd K = hrd.K(0.1f, i);
        imageView.setBackground(d0);
        hrd.j(imageView, d0, null, K, bqdVar);
        this.n1.addView(imageView, hyg.d(54, 54.0f, 85, 0.0f, 0.0f, 8.0f, 0.0f));
        y4h.b(imageView, 0.1f, 1.5f);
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
        int M = an.M(100.0f);
        int i2 = fqd.X5;
        ShapeDrawable I = fqd.I(M, fqd.u0(i2, bqdVar));
        drd M2 = hrd.M(i2);
        frameLayout2.setBackground(I);
        hrd.j(frameLayout2, I, M2, null, bqdVar);
        y4h.a(frameLayout2);
        frameLayout.addView(frameLayout2, hyg.e(100, 100, 17));
        vg0 vg0Var = new vg0(context);
        this.T1 = vg0Var;
        W0();
        frameLayout2.addView(vg0Var, hyg.e(64, 64, 17));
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
        p04 p04Var = new p04(context, oo6.M0(2131754962, null), false, false, wp7.w1(this.a).r4.h0.f(), bqdVar);
        this.U1 = p04Var;
        p04Var.d.addTextChangedListener(new n0(this, (byte) 0));
        p04 p04Var2 = new p04(context, oo6.M0(2131754969, null), true, false, wp7.w1(this.a).r4.i0.f(), bqdVar);
        this.V1 = p04Var2;
        final byte b3 = 2;
        p04Var2.setShowLimitWhenNear(Math.max(100, wp7.w1(this.a).r4.i0.f() / 2));
        p04Var2.d.addTextChangedListener(new n0(this, (byte) 1));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
        linearLayout.setClipToPadding(false);
        linearLayout.setOrientation(0);
        int i3 = fqd.c6;
        f3a W = fqd.W(fqd.u0(i3, bqdVar), 24, 24);
        drd M3 = hrd.M(i3);
        linearLayout.setBackground(W);
        hrd.j(linearLayout, W, null, M3, bqdVar);
        vk2 vk2Var = new vk2(24, bqdVar, context);
        this.X1 = vk2Var;
        vk2Var.b(fqd.b7, fqd.d7, fqd.e7);
        vk2Var.setDrawUnchecked(true);
        vk2Var.a(false, false);
        vk2Var.setDrawBackgroundAsArc(10);
        linearLayout.addView(vk2Var, hyg.t(26, 26, 16, 0, 0, 0, 0));
        TextView textView = new TextView(context);
        hrd.X(textView, fqd.k5, bqdVar);
        rw2.q(14.0f, 1, 2131754979, textView, null);
        linearLayout.addView(textView, hyg.t(-2, -2, 16, 9, 0, 0, 0));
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
        frameLayout3.addView(linearLayout, hyg.d(-2, -2.0f, 17, 2.0f, 2.0f, 2.0f, 2.0f));
        int i4 = fqd.U6;
        this.d0 = i4;
        p0(fqd.u0(i4, this.K0));
        pn9 pn9Var = this.m1;
        int i5 = this.v0;
        pn9Var.setPadding(i5, 0, i5, an.M(66.0f));
        this.m1.setClipToPadding(false);
        this.m1.z1();
        this.m1.setOnItemClickListener(new k0(this, bqdVar, b2));
        this.E1 = false;
        this.D1 = an.M(12.0f);
        this.t1 = 0.35f;
        this.R0 = true;
        this.H1 = true;
        o0 o0Var = new o0(this);
        o0Var.m = false;
        o0Var.C = false;
        o0Var.o(c93.h);
        o0Var.n(350L);
        this.m1.setItemAnimator(o0Var);
        FrameLayout frameLayout4 = new FrameLayout(context);
        this.Y1 = frameLayout4;
        frameLayout4.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(12.0f));
        frameLayout4.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.q1(0.0f, fqd.u0(i4, this.K0)), fqd.u0(i4, this.K0), fqd.u0(i4, this.K0)}));
        FrameLayout.LayoutParams e = hyg.e(-1, -2, 80);
        int i6 = e.leftMargin;
        int i7 = this.v0;
        e.leftMargin = i6 + i7;
        e.rightMargin += i7;
        this.b.addView(frameLayout4, e);
        FrameLayout frameLayout5 = new FrameLayout(context);
        this.Z1 = frameLayout5;
        FrameLayout.LayoutParams d = hyg.d(-1, -2.0f, 80, 6.0f, 0.0f, 6.0f, 60.0f);
        int i8 = d.leftMargin;
        int i9 = this.v0;
        d.leftMargin = i8 + i9;
        d.rightMargin += i9;
        this.b.addView(frameLayout5, d);
        y71 g = uwb.g(24, bqdVar, context, true);
        this.a2 = g;
        g.setText(oo6.M0(2131754978, null));
        g.setOnClickListener(new s(this, bqdVar, b));
        frameLayout4.addView(g, hyg.e(-1, 48, q28.D1));
        V0();
        this.h2.O(false);
    }

    @Override // e11
    public final on9 C0(pn9 pn9Var) {
        kce kceVar = new kce(pn9Var, getContext(), this.a, 0, true, new d(this, (byte) 2), this.K0);
        this.h2 = kceVar;
        kceVar.r = false;
        return kceVar;
    }

    @Override // e11
    public final CharSequence F0() {
        return oo6.M0(this.d2 != null ? 2131754993 : 2131754985, null);
    }

    public final void U0() {
        if (this.c2 != null) {
            return;
        }
        p0 p0Var = new p0(this, getContext(), Integer.valueOf(an.M(150.0f)), this.K0, r6);
        p0Var.setSelected(this.b2);
        p0Var.setSaveState(1);
        q0 q0Var = new q0(this, p0Var);
        this.c2 = q0Var;
        gia[] giaVarArr = {q0Var};
        q0Var.showAsDropDown(this.S1, an.M(150.0f), -an.M(390.0f), 80);
        giaVarArr[0].a();
    }

    public final void V0() {
        this.a2.setEnabled(this.b2 != null && this.U1.getText().length() > 0 && this.V1.getText().length() > 0);
    }

    public final void W0() {
        this.g2 = 0;
        Long l = this.b2;
        vg0 vg0Var = this.T1;
        if (l == null) {
            vg0Var.setImageResource(R.drawable.menu_smile_add);
            vg0Var.setColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.Q5, this.K0), PorterDuff.Mode.SRC_IN));
        } else {
            vg0Var.setAnimatedEmojiDrawable(new pn(4, this.a, this.b2.longValue()));
            vg0Var.setColorFilter(null);
            vg0Var.setEmojiColorFilter(new PorterDuffColorFilter(fqd.u0(fqd.d5, this.K0), PorterDuff.Mode.SRC_IN));
        }
    }

    @Override // d01
    public final void k0(float f) {
        super.k0(f);
        this.Y1.setTranslationY(f);
    }

    @Override // d01
    public final void m0() {
        try {
            super.m0();
            int u0 = fqd.u0(fqd.U6, this.K0);
            if (u0 != this.i2) {
                this.i2 = u0;
                p0(u0);
                this.Y1.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{fqd.q1(0.0f, u0), u0, u0}));
            }
        } catch (Exception e) {
            lk4.g(e, true);
        }
        vg0 vg0Var = this.T1;
        if (vg0Var != null) {
            try {
                int u02 = fqd.u0(this.b2 == null ? fqd.Q5 : fqd.d5, this.K0);
                if (u02 != this.g2) {
                    this.g2 = u02;
                    if (this.b2 == null) {
                        vg0Var.setColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    } else {
                        vg0Var.setEmojiColorFilter(new PorterDuffColorFilter(u02, PorterDuff.Mode.SRC_IN));
                    }
                }
            } catch (Exception e2) {
                lk4.g(e2, true);
            }
        }
    }
}
